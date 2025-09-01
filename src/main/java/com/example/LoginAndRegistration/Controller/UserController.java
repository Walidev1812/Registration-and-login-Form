package com.example.LoginAndRegistration.Controller;

import com.example.LoginAndRegistration.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import com.example.LoginAndRegistration.Entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

//it is used to control http request
//it is a class which manage web request and response
//and we also have to provide view in application.properties
@Controller
public class UserController {
    @Autowired
    private UserService service;

    @GetMapping("/regPage")
    public String openRegPage(Model model)

    {
        model.addAttribute("user",new User());
        return "register";
    }


@PostMapping("/regForm")
    public String submitRegForm(@ModelAttribute("user") User user,Model model)
    {
        System.out.println("Phone: " + user.getPhoneno());
        boolean status=service.registerUser(user);
        if(status)
        {
            model.addAttribute("successMessage","User Registered Successfully");

        }
        else {
            model.addAttribute("errorMessage","User Registration Failed");

        }
        return "register" ;
    }
    @GetMapping("/loginPage")
    public String openLoginPage(Model model)
    {
        model.addAttribute("user",new User());
        return "login";
    }

@PostMapping("/loginPage")
    public String sumbitLoginform(@ModelAttribute("user") User user,Model model)
    {
        User validUser=service.loginUser(user.getEmail(),user.getPassword());
        if(validUser !=null) {
            model.addAttribute("modelName",validUser.getName());
            return "profile";
        }
        else {
            model.addAttribute("errorMessage","Email and Password didn't matched");
            return "login";
        }


    }
@GetMapping("/logout")
    public String logout(HttpServletRequest request)
    {
        HttpSession session=request.getSession(false);
        if(session !=null)
            session.invalidate();
        return "login";
    }

}
