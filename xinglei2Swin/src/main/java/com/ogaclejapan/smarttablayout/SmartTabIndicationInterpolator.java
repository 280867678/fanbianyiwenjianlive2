package com.ogaclejapan.smarttablayout;

public abstract class SmartTabIndicationInterpolator {
    static final int ID_LINEAR = 1;
    static final int ID_SMART = 0;
    public static final SmartTabIndicationInterpolator LINEAR = new SmartTabIndicationInterpolator$LinearIndicationInterpolator();
    public static final SmartTabIndicationInterpolator SMART = new SmartTabIndicationInterpolator$SmartIndicationInterpolator();

    public abstract float getLeftEdge(float f);

    public abstract float getRightEdge(float f);

    public float getThickness(float f) {
        return 1.0f;
    }

    public static SmartTabIndicationInterpolator of(int i) {
        if (i == 0) {
            return SMART;
        }
        if (i == 1) {
            return LINEAR;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown id: ");
        stringBuilder.append(i);
        throw new IllegalArgumentException(stringBuilder.toString());
    }
}
