import org.opencv.core.Core;

public class BloodGroupDetector {

    static {
        System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
    }

    public static void main(String[] args) {
        String imagePath = "images/sample.jpg";
        ImageProcessor processor = new ImageProcessor();
        String bloodGroup = processor.detectBloodGroup(imagePath);
        System.out.println("Detected Blood Group: " + bloodGroup);
    }
}
