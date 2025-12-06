package com.example.demo.controller;

import  com.example.demo.entity.Runner;
import com.example.demo.repository.RunnerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/mcsr")
public class RunnerController {
    
    @Autowired
    RunnerRepository runnerRepository;

    @GetMapping("/runner/list")
    public String listRunner(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        
        List<Runner> runnerList;

        if (keyword != null && !keyword.isEmpty()) {
            runnerList = runnerRepository.findByNameContainingIgnoreCase(keyword);
        } else {
            runnerList = runnerRepository.findAll();
        }

        model.addAttribute("runnerList", runnerList);
        model.addAttribute("keyword", keyword);
        return "runnermcsr/list";
    }
    
    @GetMapping("/runner/add") 
    public String addRunner(Model model) {
        model.addAttribute("runner", new Runner());
        return "runnermcsr/create";
    }

    @PostMapping("/runner/add")
    public String addRunner(@ModelAttribute Runner runner, Model model) {
        runnerRepository.save(runner);
        return "redirect:/mcsr/runner/list";
    }

    @GetMapping("runner/delete/{id}")
    public String deleteRunner(@PathVariable Long id){
        runnerRepository.deleteById(id);
        return "redirect:/mcsr/runner/list";
    }

    @GetMapping("/runner/edit/{id}")
    public String editRunner(@PathVariable Long id, Model model) {

        Optional<Runner> optionalRunner = runnerRepository.findById(id);

        if (optionalRunner.isPresent()) {
            model.addAttribute("runner", optionalRunner.get());
            return "runnermcsr/edit";
        }
        return "redirect:/mcsr/runner/list";
    }

    @PostMapping("/runner/update")
    public String updateRunner(@ModelAttribute Runner runner) {
        runner.setId(runner.getId());

        runnerRepository.save(runner);
        return "redirect:/mcsr/runner/list";
    }
}
