import java.util.ArrayList;

 //The main class to demonstrate how the program works

    public class ContentDemo {

    public static void main(String[] args) {

        //One list - different objects
        ArrayList<ContentItem> items = new ArrayList<>();

        items.add(new VideoLecture("OOP Basics", 2024, 60, "HD"));
        items.add(new VideoLecture("Java Advanced", 2022, 90, "4K"));
        items.add(new PodcastEpisode("Tech Talk", 2023, 45, "Alice"));
        items.add(new PodcastEpisode("Daily Dev", 2021, 30, "Bob"));

        int currentYear = java.time.Year.now().getValue();

        //through the list
        for (ContentItem item : items) {

            System.out.println(item);
            System.out.println("License cost = " +
                    item.getLicenseCost(currentYear));

            // check if it's possible to download
            if (item instanceof Downloadable) {
                Downloadable d = (Downloadable) item;
                d.download();
                System.out.println("Max downloads per day = " +
                        d.getMaxDownloadsPerDay());
            }

            System.out.println("-------------------");
        }
    }
}
