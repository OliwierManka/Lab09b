package edu.shapes;

import java.awt.Color;

public class PolyAngle extends AbstractPoly {
    protected int a;
    protected int b;
    protected int g;

    public PolyAngle(int x0, int y0, Color f, Color border, int a, int b, int g) {
        super(x0, y0, f, border, 6);
        this.a = a;
        this.b = b;
        this.g = g;
    }

    @Override
    protected void updateCoordinates() {
        px[0] = X0;     py[0] = Y0;
        px[1] = X0 + a; py[1] = Y0;
        px[2] = X0 + a; py[2] = Y0 - g;
        px[3] = X0 + g; py[3] = Y0 - g;
        px[4] = X0 + g; py[4] = Y0 - b;
        px[5] = X0;     py[5] = Y0 - b;
    }
}