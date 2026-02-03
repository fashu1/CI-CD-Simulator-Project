//Name: Favour Ashu
//Date: 6-30-2025

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.*;

public class CI_CD_Simulator {
    public static void main(String[] args) {
        // Start the dashboard on the GUI thread
        SwingUtilities.invokeLater(() -> new Dashboard().createGUI());
    }
}

class Dashboard {
    JFrame frame; // Main window
    JTextField jobNameField; // Input for job name
    JComboBox<String> jobTypeBox; // Dropdown for job type
    JRadioButton manualBtn, autoBtn;// Radio buttons for trigger type
    JCheckBox logCheck; // Checkbox to enable logs
    JTextArea logArea;  // Area to show messages/logs
    JButton uploadBtn;  // Button to upload proof
    JLabel uploadStatus; // Shows upload result
    File proofFile = null; // Stores uploaded file
    Queue<Map<String, String>> jobQueue = new LinkedList<>();// Job queue

    void createGUI() {
        frame = new JFrame("Simple CI/CD Simulator");
        frame.setSize(550, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        //Top Panel with Inputs
        JPanel panel = new JPanel(new GridLayout(6, 2));

        jobNameField = new JTextField(); // Job name input
        jobTypeBox = new JComboBox<>(new String[]{"Build", "Test", "Deploy"}); // Job type

        //Trigger options
        manualBtn = new JRadioButton("Manual");
        autoBtn = new JRadioButton("Automated");
        ButtonGroup group = new ButtonGroup();
        group.add(manualBtn);
        group.add(autoBtn);

        //Log checkbox
        logCheck = new JCheckBox("Enable Logs");

        //Upload proof button
        uploadBtn = new JButton("Upload Proof");
        uploadStatus = new JLabel("No file uploaded");

        uploadBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(frame);
            if (result == JFileChooser.APPROVE_OPTION) {
                proofFile = chooser.getSelectedFile();
                uploadStatus.setText("Uploaded: " + proofFile.getName());
                log("Proof uploaded: " + proofFile.getName());
            }
        });

        // Add Job button
        JButton addJobBtn = new JButton("Add Job");
        addJobBtn.addActionListener(e -> addJob());

        // Adding items to the panel
        panel.add(new JLabel("Job Name:"));
        panel.add(jobNameField);
        panel.add(new JLabel("Job Type:"));
        panel.add(jobTypeBox);
        panel.add(new JLabel("Trigger Type:"));

        JPanel radioPanel = new JPanel(new FlowLayout());
        radioPanel.add(manualBtn);
        radioPanel.add(autoBtn);
        panel.add(radioPanel);

        panel.add(logCheck);
        panel.add(addJobBtn);
        panel.add(uploadBtn);
        panel.add(uploadStatus);

        // --- Log Area ---
        logArea = new JTextArea();
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);

        // Add panels to the frame
        frame.add(panel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    void addJob() {
        // Check that all required inputs are filled
        if (jobNameField.getText().trim().isEmpty()) {
            log("Please enter a job name.");
            return;
        }

        if (!manualBtn.isSelected() && !autoBtn.isSelected()) {
            log("Please select a trigger type.");
            return;
        }

        if (proofFile == null) {
            log("Please upload a proof file before continuing.");
            return;
        }

        // Creates the job and add it to the queue
        Map<String, String> job = new HashMap<>();
        job.put("name", jobNameField.getText());
        job.put("type", (String) jobTypeBox.getSelectedItem());
        job.put("trigger", manualBtn.isSelected() ? "Manual" : "Automated");
        jobQueue.add(job);

        log("Job added: " + job.get("name"));
        processJobs();
    }

    void processJobs() {
        // Processes all jobs in the queue
        while (!jobQueue.isEmpty()) {
            Map<String, String> job = jobQueue.poll();
            log("Processing job: " + job.get("name") + " (" + job.get("type") + ")");
            log("Job done!\n");
        }
    }

    void log(String sMessage) {
        // Shows message in the log area if enabled
        if (logCheck.isSelected()) {
            logArea.append(sMessage + "\n");
        }
    }
}