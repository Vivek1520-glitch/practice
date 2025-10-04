package com.aurionpro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DemoController {

    @RequestMapping("/showForm")
    public String showForm() {
        return "helloworld-Form"; 
    }

//    @RequestMapping("/processForm")
//    public String processForm() {
//        return "helloworld";  
//    }
    
    @RequestMapping("/processFormVersionTwo")
//    public String letsShoutDude(HttpServletRequest request, Model model) {
//        String theName = request.getParameter("uname");
//        
//        theName = theName.toUpperCase();
//        String result = "Yo! " + theName;
//        
//      
//        model.addAttribute("message", result);
//        
//        return "helloworld";  
//    }
    
    public String letsShoutDude(@RequestParam("uname") String theName , Model model) {
        
        
       
        
      
        model.addAttribute("message", theName.toUpperCase());
        
        return "helloworld";  
    }

}
