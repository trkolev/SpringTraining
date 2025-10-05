package com.paintingscollectors.web;

import com.paintingscollectors.web.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class IndexController {

    @GetMapping("/")
    public String getIndexPage() {

        return "index";
    }

    @GetMapping("/register")
    public ModelAndView getRegisterPage() {

        ModelAndView mv = new ModelAndView();
        mv.setViewName("register");
        mv.addObject("registerRequest", new RegisterRequest());

        return mv;
    }

    @PostMapping("/register")
    public ModelAndView register(RedirectAttributes redirectAttributes, @Valid RegisterRequest registerRequest, BindingResult bindingResult) {

        if (bindingResult.hasErrors() || !registerRequest.getPassword1().equals(registerRequest.getPassword2())) {
            return new ModelAndView("register");
        }



        return new ModelAndView();
    }
}

