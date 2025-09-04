package org.example.jpaonetoonee24a.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UnicodeRestController {

    @GetMapping("/unicode/{i}")
    public String unicodeToChar(@PathVariable int i) {
        char c = (char)i;
        return "unicode=" + i + " char=" + c;
    }

    @GetMapping("/char/{i}")
    public String charUnicode(@PathVariable char i) {
        int unicode = i;
        return "char=" + i + " unicode=" + unicode;
    }
}
