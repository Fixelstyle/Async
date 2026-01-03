
public class PodcastEpisode extends ContentItem implements Downloadable {

    private String hostName; // host's name

    public PodcastEpisode(String title, int year, int durationMinutes, String hostName) {
        super(title, year, durationMinutes);
        this.hostName = hostName;
    }

    // Podcast License Cost

    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        int ageFactor = (age <= 2) ? 3 : 1;
        return 0.03 * durationMinutes + ageFactor;
    }

    public void download() {
        System.out.println("Downloading podcast by " + hostName);
    }

    public int getMaxDownloadsPerDay() {
        return 10;
    }

    public String toString() {
        return "PodcastEpisode{" + super.toString() +
               ", host='" + hostName + "'}";
    }
}
