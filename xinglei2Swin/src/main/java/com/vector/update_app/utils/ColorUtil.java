package com.vector.update_app.utils;

import android.content.res.ColorStateList;
import android.graphics.Color;
import java.util.Random;

public class ColorUtil {

    public static class RandomColor {
        int alpha;
        int lower;
        int upper;

        public RandomColor(int i, int i2, int i3) {
            if (i3 > i2) {
                setAlpha(i);
                setLower(i2);
                setUpper(i3);
                return;
            }
            throw new IllegalArgumentException("must be lower < upper");
        }

        public int getColor() {
            return Color.argb(getAlpha(), getLower() + new Random().nextInt((getUpper() - getLower()) + 1), getLower() + new Random().nextInt((getUpper() - getLower()) + 1), getLower() + new Random().nextInt((getUpper() - getLower()) + 1));
        }

        public int getAlpha() {
            return this.alpha;
        }

        public void setAlpha(int i) {
            if (i > 255) {
                i = 255;
            }
            if (i < 0) {
                i = 0;
            }
            this.alpha = i;
        }

        public int getLower() {
            return this.lower;
        }

        public void setLower(int i) {
            if (i < 0) {
                i = 0;
            }
            this.lower = i;
        }

        public int getUpper() {
            return this.upper;
        }

        public void setUpper(int i) {
            if (i > 255) {
                i = 255;
            }
            this.upper = i;
        }
    }

    public static ColorStateList getColorStateList(int i, int i2) {
        r2 = new int[3][];
        r2[1] = new int[]{16842910};
        r2[2] = new int[0];
        return new ColorStateList(r2, new int[]{i, i2, -1});
    }

    public static int colorDeep(int i) {
        return Color.argb(Color.alpha(i), (int) (((float) Color.red(i)) * 0.8f), (int) (((float) Color.green(i)) * 0.8f), (int) (((float) Color.blue(i)) * 1061997773));
    }

    public static boolean isTextColorDark(int i) {
        return ((((float) Color.red(i)) * 0.299f) + (((float) Color.green(i)) * 0.587f)) + (((float) Color.blue(i)) * 1038710997) > 1127481344;
    }

    public static int getRandomColor(int i, int i2, int i3) {
        return new RandomColor(i, i2, i3).getColor();
    }

    public static int getRandomColor() {
        return new RandomColor(255, 80, 200).getColor();
    }
}
