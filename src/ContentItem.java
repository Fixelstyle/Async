public abstract class ContentItem {

    protected int id;              // unique object number
    protected static int idGen = 1;// total ID counter

    protected String title;
    protected int year;
    protected int durationMinutes;

    // Constructor
    public ContentItem(String title, int year, int durationMinutes) {
        this.id = idGen++;         // assign an id and increment the counter
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }

    // GETTERS
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    // SETTERS
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title is empty");
        }
        this.title = title;
    }

    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue();
        if (year < 1990 || year > currentYear) {
            throw new IllegalArgumentException("Wrong year");
        }
        this.year = year;
    }

    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be > 0");
        }
        this.durationMinutes = durationMinutes;
    }

    // Content age
    public int getAge(int currentYear) {
        return currentYear - year;
    }

    // Abstract method - implementation will be in child classes
    public abstract double getLicenseCost(int currentYear);

    @Override
    public String toString() {
        return "ID=" + id +
               ", title='" + title + ''' +
               ", year=" + year +
               ", duration=" + durationMinutes + "min";
    }
}
