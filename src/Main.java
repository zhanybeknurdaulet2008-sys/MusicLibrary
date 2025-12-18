public class Main {
    public static void main(String[] args) {

        Artist artist1 = new Artist("Ed Sheeran", "UK");
        Artist artist2 = new Artist("Imagine Dragons", "USA");

        Song song1 = new Song("Shape of You", 240, artist1);
        Song song2 = new Song("Believer", 204, artist2);

        Playlist playlist1 = new Playlist("My Favorites");

        playlist1.addSong(song1);
        playlist1.addSong(song2);
        playlist1.showPlaylist();

        System.out.println();

        if (song1.getDuration() > song2.getDuration()) {
            System.out.println(song1.getTitle() + " is longer than " + song2.getTitle());
        } else if (song1.getDuration() < song2.getDuration()) {
            System.out.println(song2.getTitle() + " is longer than " + song1.getTitle());
        } else {
            System.out.println("Both songs have the same duration");
        }
    }
}
