import uk.ac.leedsbeckett.oop.LBUGraphics;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;



public class TurtleGraphics extends LBUGraphics {

    private final ArrayList<String> commandHistory = new ArrayList<>();
    private boolean isImageSaved = false;
    private boolean isCommandSaved = false;

    public static void main(String[] args) {
        new TurtleGraphics();
    }

    public TurtleGraphics() {
        JFrame frame = new JFrame("Turtle Command Console");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        frame.add(this);

        JTextField input = new JTextField(30);
        input.addActionListener(e -> {
            String command = input.getText().trim();
            if (!command.isEmpty()) {
                processCommand(command);
                commandHistory.add(command);
                isCommandSaved = false;
                isImageSaved = false;
                input.setText("");
            }
        });

        frame.add(input);
        frame.pack();
        frame.setVisible(true);

        reset();
    }
    private void drawSquare(int length) {
        for (int i = 0; i < 4; i++) {
            forward(length);
            right(90);
        }
    }
    private void penSize(int width) {
        if (width < 1 || width > 50) {
            throw new IllegalArgumentException("Pen width must be between 1 and 50.");
        }
        setStroke(width);
    }



    @Override
    public void processCommand(String command) {
        try {
            String[] parts = command.trim().split("\\s+");
            for (int i = 0; i < parts.length; i++) {
                parts[i] = parts[i].toLowerCase();
            }

            String mainCommand = parts[0];


            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
            System.out.println("[" + now.format(formatter) + "] Executed: " + command);

            switch (mainCommand) {
                case "square":
                    if (parts.length == 2) {
                        int length = Integer.parseInt(parts[1]);
                        drawSquare(length);
                    } else {
                        throw new IllegalArgumentException("Usage: square <length>");
                    }
                    break;
                case "pensize":
                    if (parts.length == 2) {
                        int width = Integer.parseInt(parts[1]);
                        setStroke(width);
                    } else {
                        throw new IllegalArgumentException("Usage: pensize <width>");
                    }
                    break;
                case "penup":
                    drawOff();
                    break;
                case "spin":
                    right(358);
                    break;
                case "pendown":
                    drawOn();
                    break;
                case "left":
                    if (parts.length == 2) {
                        int angle = Integer.parseInt(parts[1]);
                        if (angle <= 0 || angle > 360)
                            throw new IllegalArgumentException("Angle must be 1–360.");
                        left(angle);
                    } else {
                        throw new IllegalArgumentException("Usage: left <degrees>");
                    }
                    break;
                case "right":
                    if (parts.length == 2) {
                        int angle = Integer.parseInt(parts[1]);
                        if (angle <= 0 || angle > 360)
                            throw new IllegalArgumentException("Angle must be 1–360.");
                        right(angle);
                    } else {
                        throw new IllegalArgumentException("Usage: right <degrees>");
                    }
                    break;
                case "move":
                    if (parts.length == 2) {
                        int dist = Integer.parseInt(parts[1]);
                        if (dist <= 0 || dist > 1000)
                            throw new IllegalArgumentException("Distance must be 1–1000.");
                        forward(dist);
                    } else {
                        throw new IllegalArgumentException("Usage: move <distance>");
                    }
                    break;
                case "reverse":
                    if (parts.length == 2) {
                        int dist = Integer.parseInt(parts[1]);
                        if (dist <= 0 || dist > 1000)
                            throw new IllegalArgumentException("Distance must be 1–1000.");
                        forward(-dist);
                    } else {
                        throw new IllegalArgumentException("Usage: reverse <distance>");
                    }
                    break;
                case "black":
                    setPenColour(Color.BLACK);
                    break;
                case "red":
                    setPenColour(Color.RED);
                    break;
                case "green":
                    setPenColour(Color.GREEN);
                    break;
                case "white":
                    setPenColour(Color.WHITE);
                    break;
                case "clear":
                    if (!isImageSaved || !isCommandSaved) {
                        int option = JOptionPane.showConfirmDialog(this,
                                "Current work not saved. Continue clearing?", "Warning",
                                JOptionPane.YES_NO_OPTION);
                        if (option != JOptionPane.YES_OPTION) return;
                    }
                    clear();
                    break;

                case "reset":
                    reset();
                    break;
                case "about":
                    about();
                    break;
                case "saveimage":
                    saveImage();
                    break;
                case "loadimage":
                    if (!isImageSaved) {
                        int option = JOptionPane.showConfirmDialog(this,
                                "Current image not saved. Save it first?", "Warning",
                                JOptionPane.YES_NO_CANCEL_OPTION);
                        if (option == JOptionPane.CANCEL_OPTION) return;
                        if (option == JOptionPane.YES_OPTION) saveImage();
                    }
                    loadImage();
                    break;
                case "savecommands":
                    saveCommands();
                    break;
                case "loadcommands":
                    if (!isCommandSaved) {
                        int option = JOptionPane.showConfirmDialog(this,
                                "Commands not saved. Save them first?", "Warning",
                                JOptionPane.YES_NO_CANCEL_OPTION);
                        if (option == JOptionPane.CANCEL_OPTION) return;
                        if (option == JOptionPane.YES_OPTION) saveCommands();
                    }
                    loadCommands();
                    break;
                case "exit":
                    System.exit(0);
                    break;

                default:
                    throw new IllegalArgumentException("Unknown command: " + command);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "You must enter a number (e.g. 'move 100').",
                    "Invalid Input", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage(),
                    "Command Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveImage() {
        try {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = image.createGraphics();
                paintComponent(g2d);
                g2d.dispose();
                ImageIO.write(image, "png", new File(file.getAbsolutePath() + ".png"));
                isImageSaved = true;
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving image: " + e.getMessage());
        }
    }

    private void loadImage() {
        try {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                BufferedImage image = ImageIO.read(chooser.getSelectedFile());
                Graphics g = getGraphics();
                g.drawImage(image, 0, 0, this);
                isImageSaved = true;
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading image: " + e.getMessage());
        }
    }

    private void saveCommands() {
        try {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                FileWriter writer = new FileWriter(chooser.getSelectedFile() + ".txt");
                for (String cmd : commandHistory) writer.write(cmd + "\n");
                writer.close();
                isCommandSaved = true;
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving commands: " + e.getMessage());
        }
    }

    private void loadCommands() {
        try {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                BufferedReader reader = new BufferedReader(new FileReader(chooser.getSelectedFile()));
                String line;
                while ((line = reader.readLine()) != null) {
                    processCommand(line);
                }
                reader.close();
                isCommandSaved = true;
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading commands: " + e.getMessage());
        }
    }
}
