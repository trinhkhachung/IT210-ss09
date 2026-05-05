package controller;

import model.GameDisk;
import org.springframework.beans.factory.annotation.Autowired;
import service.GameService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;


@Controller
@RequestMapping("/games")
public class GameController {
@Autowired
    private GameService service;

    @GetMapping
    public String list(Model model){
        model.addAtribute("games",service.getAll());
        return "list";
    }

    @GetMapping("/add")
    public String showForm(Model model){
        model.addAtribute("game",new GameDisk());
        return "form";
    }

    @PostMapping("save")
    public String save(@ModelAtribute GameDisk game){
        service.add(game);
        return "redirect:/games";
    }

    @GetMapping("/delete/{id}")
    public String delete (@PathVariable Long id){
        service.delete(id);
        return "redirect:/games";
    }
}
