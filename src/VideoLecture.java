
public class VideoLecture extends ContentItem implements Downloadable {

    private String quality; // video quality

    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        this.quality = quality;
    }

    // Video license cost
    @Override
    public double getLicenseCost(int currentYear) {
        int age = getAge(currentYear);
        int ageFactor = (age <= 2) ? 5 : 2;
        return 0.05 * durationMinutes + ageFactor;
    }

    // Implementation of downloading
    @Override
    public void download() {
        System.out.println("Downloading video (" + quality + ")");
    }

    @Override
    public int getMaxDownloadsPerDay() {
        return 3;
    }

    @Override
    public String toString() {
        return "VideoLecture{" + super.toString() +
               ", quality='" + quality + "'}";
    }
}
