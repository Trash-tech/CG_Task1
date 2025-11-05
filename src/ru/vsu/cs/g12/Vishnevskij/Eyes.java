package ru.vsu.cs.g12.Vishnevskij;

import java.awt.*;
import java.awt.geom.Path2D;

public class Eyes implements DrawObj{

    private int cx, cy;
    private int numPhase;
    private double omg = 0.1; //скорость изменения
    private double base1 = 5; //радиус
    private double amp1 = 15; //амплитуда
    private double base2 = 7; //радиус
    private double amp2 = 16; //амплитуда

    public Eyes(int cx, int cy, int numPhase) {
        this.cx = cx;
        this.cy = cy;
        this.numPhase = numPhase;
    }

    public void draw(Graphics2D g, int tick) {
        double power = 2.8;
        double a1, a2, b1, b2, c1, c2, d1, d2, z1, z2, v1, v2;
        if (numPhase == 0) {
            a1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick, 0)), power);
            b1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick, 1)), power);
            c1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 1)), power);
            d1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 0)), power);
            z1 = base2 + amp2 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 0);
            v1 = base2+ amp2 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 1);

            a2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick, 0)), power);
            b2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick, 1)), power);
            c2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 1)), power);
            d2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 0)), power);
            z2 = base1 + amp1 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 0);
            v2 = base1 + amp1 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 1);
        } else {
            a1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick, 1)), power);
            b1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick, 0)), power);
            c1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 0)), power);
            d1 = base2 + amp2 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 1)), power);
            z1 = base2 + amp2 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 1);
            v1 = base2+ amp2 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 0);

            a2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick, 1)), power);
            b2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick, 0)), power);
            c2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 0)), power);
            d2 = base1 + amp1 * Math.pow(Math.abs(antifaseForEye(omg * tick + Math.PI / 8, 1)), power);
            z2 = base1 + amp1 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 1);
            v2 = base1 + amp1 * antifaseForEye((omg * tick + Math.PI / 2) * 1.5, 0);
        }


        double n = 1.5 + 0.2 * Math.sin(omg * tick);

        g.setStroke(new BasicStroke(2.0f));

        g.setColor(Color.RED);
        Shape conEll1 = buildEll(a1, b1);
        g.fill(conEll1);
        Shape conEll2 = buildEll(c1, d1);
        g.fill(conEll2);
        Shape conEyeShape = buildSE(z1, v1, n);
        g.fill(conEyeShape);

        g.setStroke(new BasicStroke(1.0f));
        g.setColor(Color.black);

        Shape ell1 = buildEll(a2, b2);
        g.fill(ell1);

        Shape ell2 = buildEll(c2, d2);
        g.fill(ell2);

        Shape eyeShape = buildSE(z2, v2, n);
        g.fill(eyeShape);


    }

    private Shape buildEll(double a, double b) {
        Path2D path = new Path2D.Double();
        for (double t = 0; t < 2 * Math.PI; t += 0.05) {
            double x = cx + a * Math.cos(t);
            double y = cy + b * Math.sin(t);
            if (t == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }
        path.closePath();
        return path;
    }

    private Shape buildSE(double z, double v, double n) {
        Path2D path = new Path2D.Double();
        for (double t = 0; t < 2 * Math.PI; t += 0.05) {
            double cosT = Math.cos(t), sinT = Math.sin(t);

            double signX = Math.signum(cosT);
            double signY = Math.signum(sinT);

            // формула суперэллипса
            double x = cx + z * signX * Math.pow(Math.abs(cosT), 2 / n);
            double y = cy + v * signY * Math.pow(Math.abs(sinT), 2 / n);

            if (t == 0) path.moveTo(x, y);
            else path.lineTo(x, y);
        }
        path.closePath();
        return path;
    }

    private double antifaseForEye(double value, int var) {
        double res;
        if (var == 0) {
            res = Math.cos(value);
        } else {
            res = Math.sin(value);
        }
        return(res);
    }
}
