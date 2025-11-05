package ru.vsu.cs.g12.Vishnevskij;

import java.awt.*;
import java.awt.geom.*;

public class HypnoFrog implements DrawObj{

    private int x, y, width, height;

    private final Color brown = new Color(127, 72, 41);
    private final Color lightBrown = new Color(177, 121, 44);
    private final Color sand = new Color(191, 158, 90);
    private final Color purple = new Color(128, 0, 128);
    private final Color silver = new Color(192, 192, 192);
    private final Color lightGreen = new Color(0, 150, 0);

    private Polygon polygon = new Polygon();

    public HypnoFrog(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void draw(Graphics2D g2d, int tick) {
        //background
        g2d.setColor(Color.white);

        //rt and lt contour of collar
        g2d.setColor(Color.black);
        g2d.drawOval(462, 523, 14, 14);
        g2d.drawOval(608, 432, 14, 14);

        //body contour
        g2d.setColor(Color.black);
        g2d.drawOval(661, 446, 20, 20);
        g2d.setColor(lightBrown);
        g2d.fillOval(661, 446, 20, 20);

        g2d.setColor(Color.black);
        g2d.drawOval(623, 435, 20, 20);
        g2d.setColor(lightBrown);
        g2d.fillOval(623, 435, 20, 20);

        g2d.setColor(Color.black);
        g2d.drawOval(610, 520, 120, 120); //okorok

        int[] xPoints = {470, 420, 458, 575, 625, 670, 694, 680, 662, 612, 600, 470};
        int[] yPoints = {400, 475, 485, 490, 640, 640, 530, 460, 450, 440, 400, 400};
        g2d.drawPolyline(xPoints, yPoints, 12);
        g2d.setColor(lightBrown);
        g2d.fillPolygon(xPoints, yPoints, xPoints.length);
        polygon.reset();

        g2d.fillOval(610, 520, 120, 120);

        //right leg
        g2d.setColor(Color.black);
        g2d.drawOval(750, 525, 59, 50); //knee

        polygon.addPoint(722, 550);
        polygon.addPoint(780, 525);
        polygon.addPoint(802, 565);
        polygon.addPoint(745, 625);
        polygon.addPoint(765, 640);
        polygon.addPoint(738, 640);
        polygon.addPoint(740, 668);
        polygon.addPoint(715, 640);
        polygon.addPoint(700, 665);
        polygon.addPoint(704, 630);
        polygon.addPoint(722, 550);
        g2d.drawPolygon(polygon);
        g2d.setColor(brown);
        g2d.fillPolygon(polygon);
        polygon.reset();

        g2d.fillOval(750, 525, 59, 50);

        g2d.setColor(Color.black);
        g2d.drawLine(773, 562, 789, 567); //fold
        g2d.drawLine(704, 630, 782, 565);

        g2d.drawOval(468, 555, 30, 30);
        g2d.setColor(lightBrown);
        g2d.fillOval(468, 555, 30, 30);

        //shadow under mouth
        /*g2d.setColor(shadowBrown);
        g2d.fillOval(458, 478, 115, 20);*/

        //belly
        g2d.setColor(Color.black);
        g2d.drawOval(475, 560, 80, 80);

        polygon.addPoint(458, 485);
        polygon.addPoint(575, 490);
        polygon.addPoint(625, 640);
        polygon.addPoint(505, 640);
        polygon.addPoint(458, 485);
        g2d.drawPolygon(polygon);
        g2d.setColor(sand);
        g2d.fillPolygon(polygon);
        polygon.reset();

        g2d.fillOval(475, 560, 80, 80);

        //left leg + left hand
        g2d.drawOval(472, 634, 10, 10);

        g2d.setColor(Color.black);
        polygon.addPoint(482, 560);
        polygon.addPoint(468, 568);
        polygon.addPoint(460, 575);
        polygon.addPoint(468, 620);
        polygon.addPoint(455, 622);
        polygon.addPoint(448, 630);
        polygon.addPoint(458, 627);
        polygon.addPoint(448, 638);
        polygon.addPoint(458, 627);
        polygon.addPoint(448, 638);
        polygon.addPoint(446, 642);
        polygon.addPoint(462, 636);
        polygon.addPoint(456, 646);
        polygon.addPoint(472, 638);
        polygon.addPoint(500, 655);
        polygon.addPoint(505, 680);
        polygon.addPoint(510, 662);
        polygon.addPoint(530, 680);
        polygon.addPoint(522, 658);
        polygon.addPoint(540, 662);
        polygon.addPoint(515, 639);
        polygon.addPoint(490, 630);
        polygon.addPoint(490, 580);
        polygon.addPoint(482, 560);
        g2d.drawPolygon(polygon);
        g2d.setColor(lightBrown);
        g2d.fillPolygon(polygon);
        polygon.reset();

        g2d.fillOval(472, 634, 10, 10);
        g2d.fillRect(470, 562, 12, 12);


        g2d.setColor(Color.black);
        g2d.drawLine(472, 638, 474, 600);
        g2d.drawLine(468, 570, 474, 600);

        //under eyes
        g2d.drawOval(475, 360,40, 40);
        g2d.setColor(brown);
        g2d.fillOval(475, 360,40, 40);
        g2d.setColor(Color.black);
        g2d.drawOval(535, 360, 40, 40);
        g2d.setColor(brown);
        g2d.fillOval(535, 360, 40, 40);

        //brown spot on nose
        g2d.setColor(Color.black);
        g2d.drawOval(490, 437, 10, 10);

        polygon.addPoint(470, 405);
        polygon.addPoint(490, 444);
        polygon.addPoint(499, 446);
        polygon.addPoint(580, 420);
        g2d.drawPolygon(polygon);
        g2d.setColor(brown);

        g2d.fillOval(490, 437, 10, 10);

        //high head (brown head)
        g2d.setColor(Color.black);
        g2d.drawOval(470, 380,130, 50);
        g2d.setColor(brown);
        g2d.fillOval(470, 380,130, 50);

        g2d.fillPolygon(polygon);
        polygon.reset();

        //purple collar
        g2d.setColor(purple);
        g2d.setStroke(new BasicStroke(15.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        QuadCurve2D.Double collarArc = new QuadCurve2D.Double(
                470, 530, // левая точка
                610, 560, // контрольная, задаёт провис
                615, 440  // правая точка, центр дуги
        );
        g2d.draw(collarArc);

        //Обводка ошейника сверху и снизу
        g2d.setStroke(new BasicStroke(1.0f));  //return standart stroke
        g2d.setColor(Color.black);

        //Up line
        QuadCurve2D.Double topEdge = new QuadCurve2D.Double(
                470, 523,   // левый край чуть выше
                610, 550,   // контрольная чуть выше
                608, 437    // правая точка: сместил немного влево
        );
        g2d.draw(topEdge);

        //Down line
        QuadCurve2D.Double bottomEdge = new QuadCurve2D.Double(
                470, 537,   // левый край чуть ниже
                610, 570,   // контрольная чуть ниже
                622, 442    // правая точка: сместил немного вправо
        );
        g2d.draw(bottomEdge);

        //brown spots on body
        g2d.setColor(brown);
        g2d.fillOval(650, 545, 36, 28);
        g2d.fillOval(630, 525, 26, 20);
        g2d.fillOval(675, 540, 18, 14);
        g2d.fillOval(660, 570, 30, 22);
        g2d.fillOval(700, 550, 24, 56);
        g2d.fillOval(695, 585, 32, 32);
        g2d.fillOval(630, 460, 35, 25);
        g2d.fillOval(660, 490, 20, 15);
        g2d.fillOval(580, 430, 16, 36);

        //mouth
        g2d.setColor(Color.black);
        g2d.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawLine(458, 485, 575, 490);

        g2d.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        //fold in lt edge on mouth
        Arc2D.Double mouthCorner = new Arc2D.Double(
                575, 480,  // X и Y рамки
                20, 20,    // ширина/высота маленькой окружности
                90, 180,   // градус поворота
                Arc2D.OPEN
        );
        g2d.draw(mouthCorner);

        g2d.setStroke(new BasicStroke(1.0f));

        g2d.setColor(lightBrown);
        g2d.fillRect(570, 470, 20, 15);

        //the fold under mouth
        g2d.setColor(Color.black);
        //g2d.drawLine(515, 495, 540,  496);

        //Hole in collar
        g2d.setColor(Color.black);
        int holeSize = 6;

        // Control dot for curve (те же, что и у collarArc)
        double x1 = 470, y1 = 530;
        double cx = 610, cy = 560;  // контрольная точка
        double x2 = 615, y2 = 440;  // конец кривой

        // Функция для расчета точки по параметру t
        for (double t : new double[]{0.2, 0.35, 0.5, 0.65, 0.8}) {
            double xt = Math.pow(1 - t, 2) * x1 + 2 * (1 - t) * t * cx + Math.pow(t, 2) * x2;
            double yt = Math.pow(1 - t, 2) * y1 + 2 * (1 - t) * t * cy + Math.pow(t, 2) * y2;

            // center of hole
            g2d.fillOval((int) xt - holeSize / 2, (int) yt - holeSize / 2, holeSize, holeSize);
        }

        //tokens on collar
        int rectW = 15;
        int rectH = 20;

        //Точка крепления на дуге
        double tMed = 0.46;
        double xt = Math.pow(1 - tMed, 2) * x1 + 2 * (1 - tMed) * tMed * cx + Math.pow(tMed, 2) * x2;
        double yt = Math.pow(1 - tMed, 2) * y1 + 2 * (1 - tMed) * tMed * cy + Math.pow(tMed, 2) * y2;

        //first token
        Graphics2D g2dCopy = (Graphics2D) g2d.create();
        g2dCopy.translate(xt, yt);    // точка крепления (левее)
        g2dCopy.rotate(Math.toRadians(-20)); // наклон влево
        g2dCopy.setColor(silver);
        g2dCopy.fillRect(-rectW/2, 0, rectW, rectH);
        g2dCopy.setColor(Color.black);
        g2dCopy.drawRect(-rectW/2, 0, rectW, rectH);
        g2dCopy.dispose();

        //second token
        g2dCopy = (Graphics2D) g2d.create();
        g2dCopy.translate(xt, yt);
        g2dCopy.rotate(Math.toRadians(20)); // наклон вправо
        g2dCopy.setColor(silver);
        g2dCopy.fillRect(-rectW/2, 0, rectW, rectH);
        g2dCopy.setColor(Color.black);
        g2dCopy.drawRect(-rectW/2, 0, rectW, rectH);
        g2dCopy.dispose();

        //Обводка шнурка
        g2d.setColor(Color.black);
        g2d.setStroke(new BasicStroke(4.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        int startX = (int) xt;
        int startY = (int) yt + 5;

        int endX = (int) xt;
        int endY = (int) yt - 10;

        g2d.drawLine(startX, startY, endX, endY);

        //шнур
        g2d.setColor(lightGreen);
        g2d.setStroke(new BasicStroke(3.0f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        g2d.drawLine(startX, startY, endX, endY);

        g2d.setStroke(new BasicStroke(1.0f));

        //eyes
        g2d.setColor(Color.black);
        g2d.drawOval(450, 350,50, 50); //left
        g2d.setColor(Color.yellow);
        g2d.fillOval(450, 350, 50, 50);
        g2d.setColor(Color.black);
        g2d.drawOval(550, 350,50, 50); //right
        g2d.setColor(Color.yellow);
        g2d.fillOval(550, 350, 50, 50);

        //right hand
        g2d.setColor(Color.black);
        //g2d.drawOval(618, 645, 30, 30);

        polygon.addPoint(675, 640);
        polygon.addPoint(640, 670);
        polygon.addPoint(620, 690);
        polygon.addPoint(624, 672);
        polygon.addPoint(598, 676);
        polygon.addPoint(620, 656);
        polygon.addPoint(600, 652);
        polygon.addPoint(630, 645);
        polygon.addPoint(640, 640);
        polygon.addPoint(675, 640);
        g2d.drawPolygon(polygon);
        g2d.setColor(lightBrown);
        g2d.fillPolygon(polygon);
        polygon.reset();

        //правое плечо
        g2d.setColor(Color.black);
        g2d.drawLine(675, 640, 682, 630);
        g2d.drawArc(647, 600, 35, 60, 0, 90); // контур
        g2d.drawLine(640, 640, 644, 625);
        //g2d.fillOval(618, 645, 30, 30);

        //nose
        g2d.setColor(Color.black);
        //left
        g2d.fillOval(490, 413, 5, 5);
        //right
        g2d.fillOval(512, 415, 5, 5);
    }
}