// Java Imports
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

public class app {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(app::createGui);
    }
    private static void createGui() {
        // Setup
        JFrame frame = new JFrame("Simple File Explorer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 500);
        frame.setLayout(new BorderLayout());
        //JLabel label = new JLabel("Welcome to Simple File Explorer.");

        // Header controls
        //JTextField folderField = new JTextField(System.getProperty("user.home"), 30);
        JTextField folderField = new JTextField(System.getProperty("user.dir"), 30);
        //Path workingDir = Paths.get(folderField.toString().trim());
        JButton upButton = new JButton("Up");

        // Button for folder field
        JButton goButton = new JButton("Go");

        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        //topPanel.add(label);
        
        // Table for file data
        String[] columnNames = {"Name", "Date Modified", "Size", "Path"};
        DefaultTableModel resultRows = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table cells non-editable
            }
            @Override public Class<?> getColumnClass(int c) {
                switch (c) {
                    case 1: return Date.class;
                    case 2: return Long.class;
                    default: return String.class;
                }
            }
        };

        // Table to hold results
        JTable table = new JTable(resultRows);

        // Scroll pane
        JScrollPane scrollPane = new JScrollPane(table);

        // Drive shortcuts
        DefaultListModel<String> drives = new DefaultListModel<>();
        JList<String> drivesList = new JList<>(drives);
        for (File drive : File.listRoots()) {
            //System.out.println(drive);
            drives.addElement(drive.getAbsolutePath());
            
        }

        // History 
        DefaultListModel<String> history = new DefaultListModel<>();
        JList<String> historyList = new JList<>(history);

        // Results
        //DefaultListModel<String> results = new DefaultListModel<>();
        //JList<String> resultList = new JList<>(results);

        // Directory controls
        topPanel.add(upButton);
        topPanel.add(new JLabel("Folder:"));
        topPanel.add(folderField);
        topPanel.add(goButton);

        // Divider
        topPanel.add(new JSeparator(SwingConstants.VERTICAL));

        // Search controls
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);

        // Add GUI elements to frame
        JLabel status = new JLabel(" ");
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(status, BorderLayout.SOUTH);
        frame.add(new JScrollPane(drivesList), BorderLayout.WEST);
        frame.add(new JScrollPane(historyList), BorderLayout.EAST);

        // Get contents of working directory
        Runnable runWorkingDir = () -> {
            
            Path workingDir = Paths.get(folderField.getText());

            // Check directory exists
            if (!Files.isDirectory(workingDir)) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("error_log.txt", true))) {
                    writer.write(new Date() + " - Folder not found: " + workingDir + "\n");
                } catch (IOException logEx) {
                    // If logging fails, print to console
                    System.err.println("Could not write to log file: " + logEx.getMessage());
                }
                status.setText("Folder not found: " + workingDir);
                return;
            }

            // Safe previous path in history
            if (folderField.getText().trim() != null && !folderField.getText().trim().isEmpty()) {
                String currentPath = folderField.getText().trim();
                if (!history.contains(currentPath)) {
                    history.addElement(currentPath);
                }
            }

            //Path root = Paths.get(folderField.getText().trim());
            resultRows.setRowCount(0); // Clear previous results
            searchButton.setEnabled(false);
            status.setText("Working...");

            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() throws IOException {
                    // Working directory
                    //workingDir = Paths.get(folderField.getText());
                    //System.out.println("Working directory: " + workingDir.toString());
                    //JTextField workingDirField = new JTextField(workingDir.toString(), 30);

                    try (Stream<Path> resultsStream = Files.list(workingDir)) {
                        // Process each path
                        resultsStream.forEach(path -> publish(toRow(path)));
                    }
                    return null;
                }

                @Override
                protected void process(List<Object[]> rows) {
                    rows.forEach(resultRows::addRow);
                }
                @Override
                protected void done() {
                    searchButton.setEnabled(true);
                    status.setText(resultRows.getRowCount() + " item(s).");
                }
            }.execute();
        };

        // Searching
        Runnable runSearch = () -> {
            String query = searchField.getText().trim().toLowerCase();

            // Check if query is empty
            if (query.isEmpty()) {
                status.setText("Search query is empty.");
                return;
            }

            Path root = Paths.get(folderField.getText().trim());
            //System.out.println("Searching for: " + query + " in " + root.toString());

            if (!Files.isDirectory(root)) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("error_log.txt", true))) {
                    writer.write(new Date() + " - Folder not found: " + root + "\n");
                } catch (IOException logEx) {
                    // If logging fails, print to console
                    System.err.println("Could not write to log file: " + logEx.getMessage());
                }
                status.setText("Folder not found: " + root);
                return;
            }
            resultRows.setRowCount(0); // Clear previous results
            searchButton.setEnabled(false);
            status.setText("Searching...");
            new SwingWorker<Void, Object[]>() {
                @Override
                protected Void doInBackground() throws IOException {
                    Files.walkFileTree(root, new SimpleFileVisitor<Path>() {
                        // Include directories themselves
                        @Override 
                        public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
                            //System.out.println(dir.getFileName().toString());
                            if (dir.getFileName().toString().toLowerCase().contains(query)) {
                                publish(toRow(dir));
                            }
                            return FileVisitResult.CONTINUE;
                        }

                        // Checking files for matches
                        @Override
                        public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
                            //System.out.println(file.getFileName().toString());
                            if (file.getFileName().toString().toLowerCase().contains(query)) {
                                publish(toRow(file));
                            }
                            return FileVisitResult.CONTINUE;
                        }

                        @Override
                        public FileVisitResult visitFileFailed(Path file, IOException e) {
                            return FileVisitResult.CONTINUE; // skip folders we can't read
                        }
                    });
                    return null;
                }
                @Override
                protected void process(List<Object[]> rows) {
                    rows.forEach(resultRows::addRow);
                }
                @Override
                protected void done() {
                    searchButton.setEnabled(true);
                    status.setText(resultRows.getRowCount() + " result(s) found.");
                }
            }.execute();
        };
        
        // Runnable to change to parent directory
        Runnable upDir = () -> {
            String currentPath = folderField.getText();
            File currentDir = new File(currentPath);
            File parentDir = currentDir.getParentFile();
            if (parentDir != null) {
                folderField.setText(parentDir.getAbsolutePath());
                runWorkingDir.run();
            } else {
                status.setText("No parent directory.");
            }
        };
        
        // Backspace to go up a directory
        bindKey(table, KeyEvent.VK_BACK_SPACE, "goUp", upDir);

        // Runnable to open selected file or change directory
        Runnable openSelected = () -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                File f = new File((String) resultRows.getValueAt(modelRow, 3));
                try {
                    if (f.isDirectory()) {
                        folderField.setText(f.getAbsolutePath());
                        runWorkingDir.run();
                    } else {
                        Desktop.getDesktop().open(f);
                    }
                } catch (IOException ex) {
                    try (BufferedWriter writer = new BufferedWriter(new FileWriter("error_log.txt", true))) {
                        writer.write(new Date() + " - Could not open file: " + f.getAbsolutePath() + " - " + ex.getMessage() + "\n");
                    } catch (IOException logEx) {
                        // If logging fails, print to console
                        System.err.println("Could not write to log file: " + logEx.getMessage());
                    }
                    status.setText("Could not open file: " + ex.getMessage());
                }
            }
        };
        
        // Enter key to open files or change directories
        bindKey(table, KeyEvent.VK_ENTER, "open", openSelected);

        // Runnable to change directory to selected drive
        Runnable openDrive = () -> {
            String selectedDrive = drivesList.getSelectedValue();
            if (selectedDrive != null) {
                folderField.setText(selectedDrive);
                runWorkingDir.run();
            }
        };

        // Bind enter key to open selected drive
        bindKey(drivesList,  KeyEvent.VK_ENTER, "open", openDrive);

        // Runnable to change directory to selected history path
        Runnable openHistory = () -> {
            String selected = historyList.getSelectedValue();
            if (selected != null) {
                folderField.setText(selected);
                runWorkingDir.run();
            }
        };

        // Bind enter key to open selected history path
        bindKey(historyList, KeyEvent.VK_ENTER, "open", openHistory);

        // Search button and enter key trigger search
        searchButton.addActionListener(e -> runSearch.run());
        searchField.addActionListener(e -> runSearch.run()); // pressing Enter also searches
       
        // Back button returns up to parent directory
        upButton.addActionListener(e -> upDir.run());

        // Typing path in folder field and pressing enter updates working directory
        folderField.addActionListener(e -> runWorkingDir.run());
        // Also works with go button
        goButton.addActionListener(e -> runWorkingDir.run());

        // Double-click a result to open it or change directory
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // On double click
                if (e.getClickCount() == 2 && table.getSelectedRow() >= 0) {
                    openSelected.run();
                }
            }
        });

        // Double-click a drive to change working directory to the drive root
        drivesList.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // On double click
                if (e.getClickCount() == 2 && drivesList.getSelectedIndex() >= 0) {
                    String selectedDrive = drivesList.getSelectedValue();
                    folderField.setText(selectedDrive);
                    runWorkingDir.run();
                }
            }
        });

        // Double-click a history item to change working directory to that path
        historyList.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // On double click
                if (e.getClickCount() == 2 && historyList.getSelectedIndex() >= 0) {
                    String selectedPath = historyList.getSelectedValue();
                    folderField.setText(selectedPath);
                    runWorkingDir.run();
                }
            }
        });

        // Run the working directory on startup
        runWorkingDir.run();

        frame.setVisible(true);
    }

    // Helper to convert paths to rows for table
    private static Object[] toRow(Path p) {
        String name = p.getFileName() != null ? p.getFileName().toString() : p.toString();
        try {
            BasicFileAttributes a = Files.readAttributes(p, BasicFileAttributes.class);
            return new Object[] {
                name,
                new Date(a.lastModifiedTime().toMillis()),
                a.isDirectory() ? 0L : a.size(),
                p.toString()
            };
        } catch (IOException e) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("error_log.txt", true))) {
                writer.write(new Date() + " - Could not read attributes for: " + p.toString() + " - " + e.getMessage() + "\n");
            } catch (IOException logEx) {
                // If logging fails, print to console
                System.err.println("Could not write to log file: " + logEx.getMessage());
            }
            return new Object[] { name, null, 0L, p.toString() };
        }
    }

    // Helper to bind a key to a Runnable on any component
    private static void bindKey(JComponent c, int keyCode, String name, Runnable action) {
    c.getInputMap(JComponent.WHEN_FOCUSED)
     .put(KeyStroke.getKeyStroke(keyCode, 0), name);
    c.getActionMap().put(name, new AbstractAction() {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            action.run();
        }
    });
}
}