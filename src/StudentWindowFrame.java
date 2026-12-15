import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class StudentWindowFrame extends JFrame {

    private JLabel titleLabel;
    private FormCardPanel formCard;
    private ListCardPanel listCard;
    private StudentRecordManager recordManager;

    public StudentWindowFrame() {
        Color bgDark = new Color(24, 26, 36);
        Color textLight = new Color(240, 242, 248);
        Font titleFont = new Font("Arial", Font.BOLD, 24);

        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(bgDark);
        setSize(760, 560);
        setLayout(null);
        setResizable(false);

        // ল্যাপটপ স্ক্রিনের ঠিক মাঝখানে বসানো
        ScreenCenterHelper.centerWindow(this);

        titleLabel = new JLabel("Student Management System", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(textLight);
        titleLabel.setBounds(130, 15, 500, 35);
        add(titleLabel);

        formCard = new FormCardPanel();
        listCard = new ListCardPanel();
        recordManager = new StudentRecordManager();

        add(formCard);
        add(listCard);

        EventHandlers.attachAll(formCard, listCard, recordManager);

        setVisible(true);
    }
}
