package nhom10.laquoc.utils;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;
import nhom10.laquoc.services.UserService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserService userService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        var auth = new DaoAuthenticationProvider(userService);
        auth.setPasswordEncoder(passwordEncoder());
        return auth;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // Tắt CSRF để test API
                .authorizeHttpRequests(auth -> auth
                // Cho phép Google trả mã về (QUAN TRỌNG)
                .requestMatchers("/oauth2/**", "/login/**", "/register", "/error", "/css/**", "/js/**", "/").permitAll()
                // Cho phép API test thoải mái
                .requestMatchers("/api/**").permitAll()
                // --- FIX QUAN TRỌNG CHỖ NÀY ---
                // Chỉ cần đăng nhập (Google hoặc DB) là được xem sách và giỏ hàng
                // Thay vì bắt buộc phải có role "USER" (vì Google login mặc định chưa có role này)
                .requestMatchers("/books", "/cart/**").authenticated()
                // Riêng thêm/xóa/sửa vẫn cần quyền ADMIN
                .requestMatchers("/books/add", "/books/edit/**", "/books/delete/**").hasAuthority("ADMIN")
                .anyRequest().authenticated()
                )
                .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login")
                .deleteCookies("JSESSIONID")
                .invalidateHttpSession(true)
                .clearAuthentication(true)
                .permitAll()
                )
                .formLogin(formLogin -> formLogin
                .loginPage("/login")
                .defaultSuccessUrl("/books", true)
                .failureUrl("/login?error=true")
                .permitAll()
                )
                .oauth2Login(oauth2 -> oauth2
                .loginPage("/login")
                .defaultSuccessUrl("/books", true) // Google login xong về trang sách
                .failureUrl("/login?error=true")
                )
                .rememberMe(rememberMe -> rememberMe
                .key("hutech")
                .tokenValiditySeconds(86400)
                .userDetailsService(userService)
                )
                .exceptionHandling(exception -> exception.accessDeniedPage("/403"))
                .build();
    }
}
