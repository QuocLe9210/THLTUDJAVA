package nhom10.laquoc.controllers;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nhom10.laquoc.entities.User;
import nhom10.laquoc.services.UserService;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Trang đăng nhập
    @GetMapping("/login")
    public String login() {
        return "user/login";
    }

    // Trang đăng ký
    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "user/register";
    }

    // Xử lý đăng ký
    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user,
            BindingResult result,
            Model model) {
        // Kiểm tra lỗi nhập liệu (vd: trùng username, email sai định dạng...)
        if (result.hasErrors()) {
            var errors = result.getAllErrors()
                    .stream()
                    .map(DefaultMessageSourceResolvable::getDefaultMessage)
                    .toArray(String[]::new);
            model.addAttribute("errors", errors);
            return "user/register";
        }

        userService.save(user); // Lưu người dùng vào CSDL
        return "redirect:/login"; // Chuyển hướng về trang đăng nhập
    }
}
