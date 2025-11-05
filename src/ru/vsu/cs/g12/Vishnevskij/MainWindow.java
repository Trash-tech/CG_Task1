package ru.vsu.cs.g12.Vishnevskij;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class MainWindow extends JFrame {

    private final int width = 1200, height = 800;
    private DrawPanel panel;
    private List<DrawObj> obj = new ArrayList<>();

    public MainWindow() throws HeadlessException {
        Background bg = new Background(width, height);
        DrawObj frog = new HypnoFrog(0, 0, 1200, 800);
        DrawObj eyeRight = new Eyes(576, 376, 0);
        DrawObj eyeLeft = new Eyes(476, 376, 1);

        obj.add(bg);
        obj.add(frog);
        obj.add(eyeRight);
        obj.add(eyeLeft);

        this.panel = new DrawPanel(width, height, 50, obj, bg);
        this.add(panel);
    }
}