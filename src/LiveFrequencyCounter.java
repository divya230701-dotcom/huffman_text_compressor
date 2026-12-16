import java.awt.BorderLayout;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * Feature 4: Live Character Frequency Counter
 * Opens a small window. As the user types, the frequency table
 * updates after every keystroke.
 * (A console Scanner cannot react to single keystrokes, so Swing is used.)
 */
public class LiveFrequencyCounter {

    // Core logic - sorted by frequency (high to low), then by character
    public List<Map.Entry<Character, Integer>> countFrequencies(String text) {

        Map<Character, Integer> map = new TreeMap<>();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a, b) -> {
            int cmp = Integer.compare(b.getValue(), a.getValue());
            return cmp != 0 ? cmp : Character.compare(a.getKey(), b.getKey());
        });

        return list;
    }

    // Show invisible characters in a readable way
    public String printable(char ch) {
        if (ch == ' ') return "[space]";
        if (ch == '\n') return "[newline]";
        if (ch == '\t') return "[tab]";
        return String.valueOf(ch);
    }

    // Menu entry point called from Main - blocks until the window is closed
    public void start() {

        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("No display available - live counter needs a window.");
            return;
        }

        Object lock = new Object();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Live Character Frequency Counter");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(500, 500);
            frame.setLayout(new BorderLayout(5, 5));

            JTextArea input = new JTextArea(5, 30);
            input.setLineWrap(true);

            DefaultTableModel model = new DefaultTableModel(
                    new String[]{"Character", "Frequency"}, 0) {
                @Override
                public boolean isCellEditable(int r, int c) {
                    return false;
                }
            };
            JTable table = new JTable(model);

            JLabel status = new JLabel("Total characters: 0   |   Unique: 0");

            input.getDocument().addDocumentListener(new DocumentListener() {

                private void refresh() {
                    String text = input.getText();
                    model.setRowCount(0);

                    List<Map.Entry<Character, Integer>> freq = countFrequencies(text);

                    for (Map.Entry<Character, Integer> e : freq) {
                        model.addRow(new Object[]{printable(e.getKey()), e.getValue()});
                    }

                    status.setText("Total characters: " + text.length()
                            + "   |   Unique: " + freq.size());
                }

                public void insertUpdate(DocumentEvent e) { refresh(); }
                public void removeUpdate(DocumentEvent e) { refresh(); }
                public void changedUpdate(DocumentEvent e) { refresh(); }
            });

            frame.add(new JScrollPane(input), BorderLayout.NORTH);
            frame.add(new JScrollPane(table), BorderLayout.CENTER);
            frame.add(status, BorderLayout.SOUTH);

            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    synchronized (lock) {
                        lock.notifyAll();
                    }
                }
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });

        System.out.println("Live counter window opened. Close it to return to the menu.");

        synchronized (lock) {
            try {
                lock.wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
