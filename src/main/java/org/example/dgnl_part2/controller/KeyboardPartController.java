package org.example.dgnl_part2.controller;

import jakarta.validation.Valid;
import org.example.dgnl_part2.model.KeyboardPart;
import org.example.dgnl_part2.service.ComponentCategoryService;
import org.example.dgnl_part2.service.KeyboardPartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/parts")
public class KeyboardPartController {

    @Autowired
    private KeyboardPartService service;

    @Autowired
    private ComponentCategoryService categoryService;

    @GetMapping("")
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            @PageableDefault(size = 5) Pageable pageable,
            Model model
    ){
        Page<KeyboardPart> page;

        if(keyword.isEmpty()){
            page = service.getAll(pageable);
        } else {
            page = service.search(keyword, pageable);
        }

        model.addAttribute("parts", page);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categoryService.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("part", new KeyboardPart());
        model.addAttribute("categories", categoryService.findAll());
        return "form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("part") KeyboardPart part,
            BindingResult result,
            Model model
    ){
        if(result.hasErrors()){
            model.addAttribute("categories", categoryService.findAll());
            return "form";
        }

        service.save(part);
        return "redirect:/parts";
    }
    @GetMapping("/edit/{id}")
    public String edit(
            @PathVariable Long id,
            Model model
    ){
        KeyboardPart part = service.findById(id);

        if(part == null){
            return "redirect:/parts";
        }

        model.addAttribute("part", part);
        model.addAttribute("categories", categoryService.findAll());

        return "form";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "redirect:/parts";
    }
}