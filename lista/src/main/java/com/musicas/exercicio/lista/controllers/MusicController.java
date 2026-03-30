package com.musicas.exercicio.lista.controllers;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.musicas.exercicio.lista.models.Music;

@RestController
@RequestMapping("/musics")
public class MusicController {
    private ArrayList<Music> musics = new ArrayList<>();

        public MusicController(){
        //Declara um variavel do tipo Music
        //Cria um objeto do tipo Music e atribui a variavel
        Music p1 = new Music(1L,"I Don't Know", "Erika", 2003, 317);
        Music p2 = new Music(2L,"As Dores Lá de Trás", "Maycon Maycon");
        Music p3 = new Music();
        p3.setId(3L);
        p3.setName("Hava Nagila");
        p3.setAutor("Abraham Zevi Idelsohn");
        p3.setLaunchYear(1918);
        p3.setLenght(246);

        musics.add(p1);
        musics.add(p2);   
        musics.add(p3);
    }

    @GetMapping("/{id}")
    public Music getMusicById(@PathVariable long id) {
        return musics
            .stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElse(null);
    }

    @GetMapping
    public ArrayList<Music> getMusics() {        
        return musics;
    }

}
