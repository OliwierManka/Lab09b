package edu.lab9;

import edu.libpanel.PaintPanel;
import edu.shapes.*;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class MainForm extends JFrame {
    private JPanel mainPanel;
    private JPanel graphicArea;
    Dokument document;

    public MainForm() {
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        document = new Dokument((PaintPanel) graphicArea);

        // Koła
        document.addShape(new ShapeCircle(150, 150, Color.lightGray, Color.RED, 60));
        document.addShape(new ShapeCircle(320, 150, Color.YELLOW, Color.BLUE, 70));

        // Trójkąty prostokątne
        document.addShape(new PolyRTriangle(450, 220, Color.YELLOW, Color.BLUE, 170, 125));
        document.addShape(new PolyRTriangle(680, 220, Color.GRAY, Color.BLACK, 90, 180));

        // Kątowniki (profil 1)
        document.addShape(new PolyAngle(100, 480, Color.CYAN, Color.BLACK, 120, 150, 30));
        document.addShape(new PolyAngle(260, 480, Color.ORANGE, Color.DARK_GRAY, 90, 110, 25));

        // Ceowniki (profil 3)
        document.addShape(new PolyChannel(420, 480, Color.PINK, Color.RED, 100, 160, 25));
        document.addShape(new PolyChannel(560, 480, Color.GREEN, Color.BLACK, 80, 130, 20));

        // Teowniki (profil 4)
        document.addShape(new PolyTee(720, 320, Color.MAGENTA, Color.BLACK, 140, 160, 30));
        document.addShape(new PolyTee(900, 320, Color.LIGHT_GRAY, Color.BLUE, 110, 130, 25));

        // Napisy (Zadanie 2)
        document.addShape(new ShapeText(880, 150, "Profile konstrukcyjne", new Font("Arial", Font.BOLD, 32), Color.BLUE));
        document.addShape(new ShapeText(880, 210, "Lab 09b", new Font("Serif", Font.BOLD, 36), Color.RED));

        document.redraw();

        graphicArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                graphicAreaMousePressed(e);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                graphicAreaMouseReleased();
            }
        });

        graphicArea.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                graphicAreaMouseDragged(e);
            }
        });
    }

    private void createUIComponents() {
        graphicArea = new PaintPanel();
    }

    private void graphicAreaMousePressed(MouseEvent evt) {
        if (evt.getButton() == MouseEvent.BUTTON1) {
            if (document.selectShape(evt.getX(), evt.getY())) {
                document.redraw();
            }
        }
    }

    private void graphicAreaMouseReleased() {
        document.deselectShape();
        document.redraw();
    }

    private void graphicAreaMouseDragged(MouseEvent evt) {
        document.moveSelectedTo(evt.getX(), evt.getY());
        long time = document.redraw();
        if (time > 0) {
            setTitle(String.format("Kształtowniki, czas rysowania %d ms", time));
        }
    }
}