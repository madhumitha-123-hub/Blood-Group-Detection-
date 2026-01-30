import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public class ImageProcessor {

    public String detectBloodGroup(String imagePath) {

        Mat image = Imgcodecs.imread(imagePath);

        if (image.empty()) {
            return "Image not found!";
        }

        // Convert to grayscale
        Mat gray = new Mat();
        Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);

        // Apply threshold to detect clots
        Mat thresh = new Mat();
        Imgproc.threshold(gray, thresh, 120, 255, Imgproc.THRESH_BINARY_INV);

        // Divide image into 3 regions (Anti-A, Anti-B, Anti-D)
        int width = thresh.width() / 3;
        Mat regionA = thresh.colRange(0, width);
        Mat regionB = thresh.colRange(width, width * 2);
        Mat regionD = thresh.colRange(width * 2, thresh.width());

        boolean reactA = hasReaction(regionA);
        boolean reactB = hasReaction(regionB);

        if (reactA && reactB) return "AB";
        if (reactA) return "A";
        if (reactB) return "B";
        return "O";
    }

    private boolean hasReaction(Mat region) {
        int nonZeroPixels = Core.countNonZero(region);
        return nonZeroPixels > 500; // threshold value
    }
}
