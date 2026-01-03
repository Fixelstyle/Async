//Says the object can be downloaded

public interface Downloadable {

    void download();              // What happens when downloading

    int getMaxDownloadsPerDay();  // daily download limit
}
