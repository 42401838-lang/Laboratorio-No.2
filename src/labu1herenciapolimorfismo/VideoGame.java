/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labu1herenciapolimorfismo;

/**
 *
 * @author HP
 */
public class VideoGame extends Media {
    private String platform;

    public VideoGame(String Titulo, String Autor,  String platform) {
        super(Titulo, Autor);
        this.platform = platform;

    }
     @Override
    public void play() {
        System.out.println("Playing video game: " + getTitulo() + " by " + getAutor() +
                           " on " + platform);
    }

}
