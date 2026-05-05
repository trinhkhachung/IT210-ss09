package repository;


import model.GameDisk;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class GameRepository {
    private List<GameDisk> list = new ArrayList<>();
    public List<GameDisk> findAll(){
        return list;
    }

    public void save(GameDisk game){
        list.add(game);
    }

    public void delete(Long id){
        list.removeIf(g->g.getId().equals(id));
    }

    public GameDisk findById(Long id){
        return list.stream().filter(g->g.getId().equals(id)).findFirst().orElse(null);
    }
}
