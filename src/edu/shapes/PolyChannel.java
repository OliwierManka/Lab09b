package edu.shapes;

import java.awt.Color;

public class PolyChannel extends AbstractPoly {
    protected int a;
    protected int h;
    protected int g;

    public PolyChannel(int x0, int y0, Color f, Color border, int a, int h, int g) {
        super(x0, y0, f, border, 8);
        this.a = a;
        this.h = h;
        this.g = g;
    }

    @Override
    protected void updateCoordinates() {
        px[0] = X0;     py[0] = Y0;
        px[1] = X0 + a; py[1] = Y0;
        px[2] = X0 + a; py[2] = Y0 - g;
        px[3] = X0 + g; py[3] = Y0 - g;
        px[4] = X0 + g; py[4] = Y0 - h + g;
        px[5] = X0 + a; py[5] = Y0 - h + g;
        px[6] = X0 + a; py[6] = Y0 - h;
        px[7] = X0;     py[7] = Y0 - h;
    }
}