package pt.ipbeja.estig.po2.snowman.ui;

import javax.print.attribute.standard.Media;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class BackGroundMusic {

    private String musicPathe;
    private Clip clip;

    public BackGroundMusic(String musicPathe) {
        this.musicPathe = musicPathe;

        this.play(musicPathe);
    }

    private void play(String musicPathe) {
        File musicFile = new File(musicPathe);

        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(musicPathe));

            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            gainControl.setValue(-15.0f);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();

        } catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }
}
