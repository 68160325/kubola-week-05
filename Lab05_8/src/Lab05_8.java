import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_8 {

    static File currentFile = null;

    public static void main(String[] args) {

        JFrame frame = new JFrame("พัฒนาการ พันพุด 68160325 n46");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem saveAsItem = new JMenuItem("Save As");
        JMenuItem exitItem = new JMenuItem("Exit");

        newItem.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
        });

        openItem.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(frame);

            if (result == JFileChooser.APPROVE_OPTION) {
                currentFile = chooser.getSelectedFile();

                try (BufferedReader br = new BufferedReader(
                        new InputStreamReader(
                                new FileInputStream(currentFile), "UTF-8"))) {

                    textArea.setText("");
                    String line;
                    while ((line = br.readLine()) != null) {
                        textArea.append(line + "\n");
                    }

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Cannot open file");
                }
            }
        });

        saveItem.addActionListener(e -> {
            if (currentFile == null) {
                saveAs(frame, textArea);
            } else {
                saveToFile(frame, textArea, currentFile);
            }
        });

        saveAsItem.addActionListener(e -> saveAs(frame, textArea));

        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);

        frame.setVisible(true);
    }

    static void saveAs(JFrame frame, JTextArea textArea) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(frame);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            saveToFile(frame, textArea, currentFile);
        }
    }

    static void saveToFile(JFrame frame, JTextArea textArea, File file) {
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(file), "UTF-8"))) {

            bw.write(textArea.getText());
            JOptionPane.showMessageDialog(frame, "Save successfully");

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Cannot save file");
        }
    }
}
