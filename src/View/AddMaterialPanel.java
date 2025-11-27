package View;

import javax.swing.*;
import Model.Material;
import Service.MaterialManager;
import Service.UserManager;
import java.awt.*;

public class AddMaterialPanel extends JPanel {

    private MainFrame parent;
    private JLabel headerLabel;
    private JLabel courseLabel;
    private JTextField titleField;
    private JTextArea bodyArea;
    private JButton saveBtn;
    private JButton cancelBtn;
    private String courseCode;

    public AddMaterialPanel(MainFrame parent) {
        this.parent = parent;
        initialize();
    }

    private void initialize() {
        setLayout(new BorderLayout(8,8));

        headerLabel = new JLabel("Add Material");
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerLabel.setFont(headerLabel.getFont().deriveFont(Font.BOLD, 18f));
        add(headerLabel, BorderLayout.NORTH);

        JPanel form = new JPanel(new BorderLayout(6,6));

        courseLabel = new JLabel("Course: ");
        form.add(courseLabel, BorderLayout.NORTH);

        JPanel fields = new JPanel(new BorderLayout(6,6));
        titleField = new JTextField();
        titleField.setBorder(BorderFactory.createTitledBorder("Title"));
        bodyArea = new JTextArea(10, 40);
        bodyArea.setBorder(BorderFactory.createTitledBorder("Content"));
        fields.add(titleField, BorderLayout.NORTH);
        fields.add(new JScrollPane(bodyArea), BorderLayout.CENTER);

        form.add(fields, BorderLayout.CENTER);

        add(form, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");
        buttons.add(saveBtn);
        buttons.add(cancelBtn);
        add(buttons, BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> {
            String title = titleField.getText().trim();
            String body = bodyArea.getText().trim();
            if (title.isEmpty() || body.isEmpty()) {
                JOptionPane.showMessageDialog(parent, "Please provide both title and content.");
                return;
            }

            String uploader = "";
            if (UserManager.getCurrentUser() != null && UserManager.getCurrentUser().getEmail() != null) {
                uploader = UserManager.getCurrentUser().getEmail();
            }

                long ts = System.currentTimeMillis();
                Material m = new Material(courseCode, uploader, title, body, ts);
                boolean ok = parent.getMaterialManager() != null && parent.getMaterialManager().saveMaterial(m);
            if (ok) {
                JOptionPane.showMessageDialog(parent, "Material saved.");
                // clear fields
                titleField.setText("");
                bodyArea.setText("");
            } else {
                JOptionPane.showMessageDialog(parent, "Failed to save material. See console for details.");
            }
            parent.openCoursePage(courseCode);
        });

        cancelBtn.addActionListener(e -> parent.openCoursePage(courseCode));
    }

    public void setCourseCode(String code) {
        this.courseCode = code;
        courseLabel.setText("Course: " + code);
    }
}
