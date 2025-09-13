package com.scm.smart_contact_manager.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.scm.smart_contact_manager.services.impl.SecurityCustomerUserDetailsService;


@Configuration
public class SecurityConfig {

    // UserDetails user1=User
    // .withUsername("admin123")
    // .password("admin123")
    // .roles("ADMIN","USER")
    // .build();

    // UserDetails user2=User
    // .withUsername("user123")
    // .password("user123")
    // .build();
    
    // @Bean
    // public UserDetailsService userDetails()
    // {
    //     var im =new InMemoryUserDetailsManager(user1,user2);
    //     return im;
    // }

    @Autowired
    private SecurityCustomerUserDetailsService userDetailsService;

    @Bean
    public AuthenticationProvider authenticationProvider()
    {
        DaoAuthenticationProvider daoAuthenticationProvider=new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
    {
        httpSecurity.authorizeHttpRequests(authorize->{
        //     authorize.requestMatchers("/home","/about","/services","/contact","/sign","login").permitAll();

        authorize.requestMatchers("user/**").authenticated();
        authorize.anyRequest().permitAll();

        });

        httpSecurity.formLogin(formLogin->{
            formLogin.loginPage("/login");
            formLogin.loginProcessingUrl("/auth");
             formLogin.defaultSuccessUrl("/user/profile", true);
            formLogin.failureForwardUrl("/login?error=true");
            formLogin.usernameParameter("uemail");
            formLogin.passwordParameter("upwd");

        }


        );
        httpSecurity.csrf(AbstractHttpConfigurer::disable);
        httpSecurity.logout(logoutForm->{
                logoutForm.logoutUrl("/logout");
                logoutForm.logoutSuccessUrl("/login?logout=true");
        });
          return httpSecurity.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }
}
