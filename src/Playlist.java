import java.util.ArrayList;

public class Playlist {

    String name;
    ArrayList<Song> songs;

    Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    void addSong(Song song) {
        songs.add(song);
        System.out.println(song.title + " added to playlist");
    }

    void showPlaylist() {
        System.out.println("Playlist: " + name);
        for (Song song : songs) {
            System.out.println("- " + song.title + " (" + song.duration + " sec) by " + song.artist.name);
        }
    }
}