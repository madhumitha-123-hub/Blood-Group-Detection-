import javax.swing.*;
import java.awt.*;
import java.awt.event.FileDialog;

public class GUI extends JFrame {

    JLabel imageLabel, resultLabel;
    ImageProcessor processor = new ImageProcessor();

    public GUI() {
        setTitle("Blood Group Detection System");
        setSize(500, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton uploadBtn = new JButton("Upload Blood Sample Image");
        uploadBtn.addActionListener(e -> uploadImage());

        imageLabel = new JLabel("No Image Selected", JLabel.CENTER);
        resultLabel = new JLabel("Detected Blood Group: ", JLabel.CENTER);

        add(uploadBtn, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void uploadImage() {
        FileDialog fd = new FileDialog(this, "Select Image", FileDialog.LOAD);
        fd.setVisible(true);

        if (fd.getFile() != null) {
            String path = fd.getDirectory() + fd.getFile();
            imageLabel.setText(fd.getFile());

            String result = processor.detectBloodGroup(path);
            resultLabel.setText("Detected Blood Group: " + result);
        }
    }
}
