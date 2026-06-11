package org.example.project3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfigSecurity {



    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )

                // إعدادات صلاحيات الوصول للمسارات
                //احذر من وجود أي تكرار!
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/v1/customer/register", "/api/v1/employee/register").permitAll()

                        .requestMatchers(
                                "/api/v1/customer/get",
                                "/api/v1/customer/update",
                                "/api/v1/customer/delete",
                                "/api/v1/account/get-all",
                                "/api/v1/account/add",
                                "/api/v1/account/update/{account_id}",
                                "/api/v1/account/delete/{account_id}",
                                "/api/v1/account/activate/{account_id}",
                                "/api/v1/account/block/{account_id}",
                                "/api/v1/account/deposit/{account_id}",
                                "/api/v1/account/withdraw/{account_id}",
                                "/api/v1/account/transfer/{from_account_id}/{to_account_id}"
                        ).hasAuthority("CUSTOMER")

                        .requestMatchers(
                                "/api/v1/employee/get",
                                "/api/v1/employee/update",
                                "/api/v1/employee/delete"
                        ).hasAuthority("EMPLOYEE")

                        .requestMatchers(
                                "/api/v1/customer/get-all",
                                "/api/v1/employee/get-all"
                        ).hasAuthority("ADMIN")

                        .anyRequest().authenticated()
                )

                // إعدادات تسجيل الخروج (Logout)
                .logout(logout -> logout
                        .logoutUrl("/api/v1/user/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )

                // تفعيل نظام الحماية الأساسي HTTP Basic
                .httpBasic(httpBasic -> {});

        return http.build();
    }
}
