package com.vector.update_app.utils;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class DrawableUtil {
    private DrawableUtil() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static GradientDrawable getSolidRectDrawable(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(i);
        gradientDrawable.setColor(i2);
        gradientDrawable.setGradientType(1);
        return gradientDrawable;
    }

    public static GradientDrawable getStrokeRectDrawable(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(i4, i3);
        gradientDrawable.setColor(i2);
        gradientDrawable.setCornerRadius(i);
        gradientDrawable.setGradientType(1);
        return gradientDrawable;
    }

    public static StateListDrawable getStateListDrawable(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842910, 16842919}, drawable);
        stateListDrawable.addState(new int[]{16842910}, drawable2);
        stateListDrawable.addState(new int[0], getSolidRectDrawable(10, -7829368));
        return stateListDrawable;
    }

    public static StateListDrawable getDrawable(int i, int i2, int i3) {
        return getStateListDrawable(getSolidRectDrawable(i, i2), getSolidRectDrawable(i, i3));
    }

    public static StateListDrawable getStrokeSolidDrawable(int i, int i2, int i3, int i4) {
        return getStateListDrawable(getSolidRectDrawable(i, i3), getStrokeRectDrawable(i, i4, i3, i2));
    }

    public static StateListDrawable getSolidStrokeDrawable(int i, int i2, int i3, int i4) {
        return getStateListDrawable(getStrokeRectDrawable(i, i3, i4, i2), getSolidRectDrawable(i, i4));
    }

    public static StateListDrawable getDrawable(int i, int i2) {
        return getDrawable(i, ColorUtil.colorDeep(i2), i2);
    }

    public static StateListDrawable getDrawable(int i) {
        return getDrawable(i, ColorUtil.getRandomColor());
    }

    public static StateListDrawable getDrawable() {
        return getDrawable(10);
    }

    public static StateListDrawable getRandomColorDrawable(int i) {
        return getDrawable(i, ColorUtil.getRandomColor(), ColorUtil.getRandomColor());
    }

    public static StateListDrawable getRandomColorDrawable() {
        return getRandomColorDrawable(10);
    }

    public static StateListDrawable getStrokeRandomColorDrawable() {
        return getStrokeSolidDrawable(10, 4, ColorUtil.getRandomColor(), 0);
    }

    public static void setTextStrokeTheme(TextView textView, int i, int i2, int i3) {
        textView.setBackgroundDrawable(getStrokeSolidDrawable(i2, i, i3, -1));
        textView.setTextColor(ColorUtil.getColorStateList(-1, i3));
        textView.getPaint().setFlags(32);
    }

    public static void setTextStrokeTheme(TextView textView, int i, int i2) {
        setTextStrokeTheme(textView, i, i2, ColorUtil.getRandomColor());
    }

    public static void setTextStrokeTheme(TextView textView) {
        setTextStrokeTheme(textView, 6, 10);
    }

    public static void setTextStrokeTheme(TextView textView, int i) {
        setTextStrokeTheme(textView, 6, 10, i);
    }

    public static void setTextSolidTheme(TextView textView, int i, int i2, int i3) {
        textView.setBackgroundDrawable(getSolidStrokeDrawable(i2, i, -1, i3));
        textView.setTextColor(ColorUtil.getColorStateList(i3, -1));
        textView.getPaint().setFlags(32);
    }

    public static void setTextSolidTheme(TextView textView, int i, int i2) {
        setTextSolidTheme(textView, i, i2, ColorUtil.getRandomColor());
    }

    public static void setTextSolidTheme(TextView textView) {
        setTextSolidTheme(textView, 6, 10);
    }
}
