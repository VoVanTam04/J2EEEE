package com.courseregistration.security;

import com.courseregistration.model.Role;
import com.courseregistration.model.Student;
import com.courseregistration.repository.RoleRepository;
import com.courseregistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");

        Student student = null;
        if (email != null) {
            Optional<Student> studentOpt = studentRepository.findByEmail(email);
            if (!studentOpt.isPresent()) {
                Student newStudent = new Student();
                newStudent.setEmail(email);
                newStudent.setUsername(email);
                newStudent.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));

                Role role = roleRepository.findByName("ROLE_STUDENT").orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setName("ROLE_STUDENT");
                    return roleRepository.save(newRole);
                });
                newStudent.setRoles(Collections.singleton(role));

                student = studentRepository.save(newStudent);
            } else {
                student = studentOpt.get();
            }
        }

        if (student == null) {
            return oAuth2User;
        }

        Set<GrantedAuthority> authorities = student.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toCollection(LinkedHashSet::new));

        String nameAttributeKey = userRequest.getClientRegistration().getProviderDetails()
                .getUserInfoEndpoint().getUserNameAttributeName();
        Map<String, Object> attributes = new LinkedHashMap<>(oAuth2User.getAttributes());
        attributes.put("username", student.getUsername());

        return new DefaultOAuth2User(authorities, attributes, nameAttributeKey);
    }
}
