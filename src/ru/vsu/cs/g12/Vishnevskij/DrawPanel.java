package ru.vsu.cs.g12.Vishnevskij;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import java.util.List;

public class DrawPanel extends JPanel implements ActionListener {

    private final int PANEL_WIDTH;
    private final int PANEL_HEIGHT;
    private final int TIMER_DELAY;
    private Timer timer;
    private int ticksFromStart = 0;
    List<DrawObj> objects;

    public DrawPanel(final int width, final int height, final int timerDelay, List<DrawObj> objects, Background bg) {
        this.PANEL_WIDTH = width;
        this.PANEL_HEIGHT = height;
        this.TIMER_DELAY = timerDelay;

        this.objects = objects;

        timer = new Timer(timerDelay, this);
        timer.start();

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("1"), "bgRed");
        this.getActionMap().put("bgRed", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(1);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("2"), "bgOrange");
        this.getActionMap().put("bgOrange", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(2);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("3"), "bgYellow");
        this.getActionMap().put("bgYellow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(3);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("4"), "bgGreen");
        this.getActionMap().put("bgGreen", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(4);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("5"), "bgCyan");
        this.getActionMap().put("bgCyan", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(5);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("6"), "bgBlue");
        this.getActionMap().put("bgBlue", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(6);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("7"), "bgPurple");
        this.getActionMap().put("bgPurple", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(7);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("8"), "bgRainbow");
        this.getActionMap().put("bgRainbow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(8);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("9"), "bgSlow");
        this.getActionMap().put("bgSlow", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(9);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("0"), "bgRnd");
        this.getActionMap().put("bgRnd", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(10);
            }
        });

        this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "bgHypno");
        this.getActionMap().put("bgHypno", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bg.setMode(11);
            }
        });
    }

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);
        Graphics2D g2d = (Graphics2D) gr;

        int panelW = getWidth();
        int panelH = getHeight();

        int baseW = 1200;
        int baseH = 800;

        double scaleX = panelW / (double) baseW;
        double scaleY = panelH / (double) baseH;

        AffineTransform old = g2d.getTransform();

        g2d.scale(scaleX, scaleY);

        for (DrawObj obj : objects) {
            obj.draw(g2d, ticksFromStart);
        }

        g2d.setTransform(old);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == timer) {
            ++ticksFromStart;
            repaint();
        }
    }
}
