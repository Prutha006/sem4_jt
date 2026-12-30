class FileDownload extends Thread {
    public FileDownload(String fileName) {
        super(fileName);  // Set the thread name
    }
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " : Downloaded " + (i * 20) + "%");
                wait(1000);  // Pause for 1 second
            }
            System.out.println(getName() + " : Download completed!");
        } catch (InterruptedException e) {
            System.out.println(getName() + " : Download cancelled!");
        }
    }
}
public class DownloadManager {
    public static void main(String[] args) throws InterruptedException {
        FileDownload d1 = new FileDownload("JavaNotes.pdf");
        FileDownload d2 = new FileDownload("PythonTutorial.pdf");
        FileDownload d3 = new FileDownload("DBMSNotes.pdf");
        // Start all three downloads
        d1.start();
        d2.start();
        d3.start();
        // Check whether the first download is still active
        System.out.println("Download 1 active: " + d1.isAlive());
        // Wait for all downloads to finish
        d1.join();
        d2.join();
        d3.join();
        System.out.println("All downloads finished.");
    }
}
