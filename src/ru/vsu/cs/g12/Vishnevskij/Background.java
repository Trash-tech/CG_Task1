package ru.vsu.cs.g12.Vishnevskij;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Background implements DrawObj{

    private int width;
    private int height;
    private int mode;

    private final Color purple = new Color(128, 0, 128);
    private final Color orange = new Color(204, 92, 26);

    private final Color[] arrColor = {Color.RED, orange, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, purple};

    private Color currRandom = Color.WHITE;

    Random rnd = new Random();

    public Background(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public void draw(Graphics2D g, int tick) {
        Color currColor;

        if (mode >= 1 && mode <= arrColor.length) {
            currColor = arrColor[mode - 1];
        } else {
            switch (mode) {
                case 8 -> {
                    int currTick = (tick / 2) % arrColor.length;
                    currColor = arrColor[currTick];
                }
                case 9 -> {
                    int r = (tick * 2) % 256;
                    int gCol = (100 + tick * 3) % 256;
                    int b = (200 + tick * 5) % 256;
                    currColor = new Color(r, gCol, b);
                }
                case 10 -> {
                    if (tick % 2 == 0) {
                        int r = rnd.nextInt(0, 256);
                        int gCol = rnd.nextInt(0, 250);
                        int b = rnd.nextInt(0, 256);
                        currRandom = new Color(r, gCol, b);
                    }
                    currColor = currRandom;
                }
                case 11 -> {
                    BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

                    double centerX = width / 2.0;
                    double centerY = height / 2.0;

                    for (int y = 0; y < height; y++) {
                        for (int x = 0; x < width; x++) {
                            double dx = x - centerX;
                            double dy = y - centerY;

                            double angle = Math.atan2(dy, dx);

                            double dist = Math.sqrt(dx * dx + dy * dy);

                            float hue = (float) ((angle / (2 * Math.PI)) + (tick * 0.02) + dist * 0.002);

                            int rgb = Color.HSBtoRGB(hue % 1.0f, 1.0f, 1.0f); //hue, saturation, brightness

                            img.setRGB(x, y, rgb);
                        }
                    }
                    g.drawImage(img, 0, 0, null);
                    return;
                }
                default -> currColor = Color.WHITE;
            }
        }

        g.setColor(currColor);
        g.fillRect(0, 0, width, height);
    }
}