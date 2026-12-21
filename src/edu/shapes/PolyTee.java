package edu.shapes;

import java.awt.Color;

public class PolyTee extends AbstractPoly {
    protected int a;
    protected int h;
    protected int g;

    public PolyTee(int x0, int y0, Color f, Color border, int a, int h, int g) {
        super(x0, y0, f, border, 8);
        this.a = a;
        this.h = h;
        this.g = g;
    }

    @Override
    protected void updateCoordinates() {
        int leftWeb = (a - g) / 2;
        int rightWeb = (a + g) / 2;

        px[0] = X0;            py[0] = Y0;
        px[1] = X0 + a;        py[1] = Y0;
        px[2] = X0 + a;        py[2] = Y0 + g;
        px[3] = X0 + rightWeb; py[3] = Y0 + g;
        px[4] = X0 + rightWeb; py[4] = Y0 + h;
        px[5] = X0 + leftWeb;  py[5] = Y0 + h;
        px[6] = X0 + leftWeb;  py[6] = Y0 + g;
        px[7] = X0;            py[7] = Y0 + g;
    }
}