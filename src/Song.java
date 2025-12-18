public class Song {
    String title;
    int duration;
    Artist artist;

    String getTitle() {
        return title;
    }
    int getDuration() {
        return duration;
    }
    void setTitle(String title) {
        this.title = title;
    }
    void setDuration(int duration) {
        this.duration = duration;
    }
    Song(String title, int duration, Artist artist) {
        this.title = title;
        this.duration = duration;
        this.artist = artist;
    }

    void showSong() {
        System.out.println(
                "Song: " + title +
                        ", Duration: " + duration + " sec" +
                        ", Artist: " + artist.name
        );
    }
}