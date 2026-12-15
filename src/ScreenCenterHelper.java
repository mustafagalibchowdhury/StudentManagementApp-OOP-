import java.awt.Dimension;
import java.awt.Toolkit;
import javax.swing.JFrame;

public class ScreenCenterHelper {

    public static void centerWindow(JFrame frame) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int centerX = (screenSize.width - frame.getWidth()) / 2;
        int centerY = (screenSize.height - frame.getHeight()) / 2;
        frame.setLocation(centerX, centerY);
    }
}
