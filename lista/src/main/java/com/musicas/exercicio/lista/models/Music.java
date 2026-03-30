package com.musicas.exercicio.lista.models;

public class Music {
    private Long id;
    private String name;
    private String autor;
    private Integer launchYear;
    private Integer lenght;

    public Music(){
        
    }

    public Music(Long id, String name, String autor, Integer launchYear, Integer lenght)
    {
        this.id = id;
        this.name = name;
        this.autor = autor;
        this.launchYear = launchYear;
        this.lenght = lenght;
    }

    //Musica não lançada
    public Music(Long id, String name, String autor)
    {
        this.id = id;
        this.name = name;
        this.autor = autor;
        launchYear = 0000;
        lenght = 0;

    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
        public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
        public Integer getLaunchYear() {
        return launchYear;
    }
    public void setLaunchYear(Integer launchYear) {
        this.launchYear = launchYear;
    }
        public Integer getLenght() {
        return lenght;
    }
    public void setLenght(Integer lenght) {
        this.lenght = lenght;
    }

}
