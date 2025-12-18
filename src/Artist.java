public class Artist {
    String name;
    String country;

    Artist(String name, String country) {
        this.name = name;
        this.country = country;
    }

    void showArtist() {
        System.out.println("Artist: " + name + ", Country: " + country);
    }
}
