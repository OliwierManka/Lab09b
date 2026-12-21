package edu.shapes;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.font.FontRenderContext;
import java.awt.geom.Rectangle2D;

public class ShapeText implements IShape {
    private int x0;
    private int y0;
    private int offsetX;
    private int offsetY;
    private final String text;
    private final Font font;
    private final Color color;
    private final Rectangle2D bounds;

    public ShapeText(int x0, int y0, String text, Font font, Color color) {
        this.x0 = x0;
        this.y0 = y0;
        this.text = text;
        this.font = font;
        this.color = color;
        FontRenderContext frc = new FontRenderContext(null, true, true);
        this.bounds = font.getStringBounds(text, frc);
    }

    @Override
    public void draw(Graphics graphics, boolean selected) {
        Graphics2D g2d = (Graphics2D) graphics;
        g2d.setFont(font);
        g2d.setColor(color);
        g2d.drawString(text, x0, y0);

        if (selected) {
            g2d.setStroke(new BasicStroke(2));
            g2d.drawRect(
                    (int) (x0 + bounds.getX()),
                    (int) (y0 + bounds.getY()),
                    (int) bounds.getWidth(),
                    (int) bounds.getHeight()
            );
        }
    }

    @Override
    public void moveBy(int dx, int dy) {
        x0 = dx - offsetX;
        y0 = dy - offsetY;
    }

    @Override
    public void moveTo(int x, int y) {
        x0 = x - offsetX;
        y0 = y - offsetY;
    }

    @Override
    public boolean select(int xk, int yk) {
        double left = x0 + bounds.getX();
        double top = y0 + bounds.getY();
        boolean res = xk >= left && xk <= left + bounds.getWidth()
                && yk >= top && yk <= top + bounds.getHeight();

        if (res) {
            offsetX = xk - x0;
            offsetY = yk - y0;
        } else {
            offsetX = 0;
            offsetY = 0;
        }
        return res;
    }
}