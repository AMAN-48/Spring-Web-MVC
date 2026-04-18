package com.Web.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MsgController {
    @GetMapping("/welcome")
    public ModelAndView getWelcomeMsg(){
        ModelAndView mav=new ModelAndView();
        mav.addObject("msg","Welcome to spring boot");
        mav.setViewName("message");// message is the file name where the message should be display  messege.jsp that is jsp file .

        return mav;

    }
   @GetMapping ("/greeting")
    public ModelAndView getGreetMsg(){
        ModelAndView mav=new ModelAndView();
        mav.addObject("msg","good evening");
        mav.setViewName("message");
        return mav;
    }



}
