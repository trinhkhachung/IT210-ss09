package service;

import model.GameDisk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repository.GameRepository;

import java.util.List;

@Service
public class GameService {
    @Autowired
    private GameRepository repo;

    public List<GameDisk> getAll(){
        return repo.findAll();
    }

    public void add(GameDisk game){
        repo.save(game);
    }

    public void delete(Long id){
        repo.delete(id);
    }

    public GameDisk findById(Long id){
        return repo.findById(id);
    }
}
