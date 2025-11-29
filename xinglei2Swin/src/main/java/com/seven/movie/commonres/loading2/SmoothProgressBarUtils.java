package com.seven.movie.commonres.loading2;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import java.util.Locale;

public final class SmoothProgressBarUtils {
    private SmoothProgressBarUtils() {
    }

    public static Drawable generateDrawableWithColors(int[] iArr, float f) {
        if (iArr != null) {
            if (iArr.length != 0) {
                return new ShapeDrawable(new ColorsShape(f, iArr));
            }
        }
        return null;
    }

    static void checkSpeed(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Speed must be >= 0");
        }
    }

    static void checkColors(int[] iArr) {
        if (iArr == null || iArr.length == null) {
            throw new IllegalArgumentException("You must provide at least 1 color");
        }
    }

    static void checkAngle(int i) {
        if (i < 0 || i > 360) {
            throw new IllegalArgumentException(String.format(Locale.US, "Illegal angle %d: must be >=0 and <= 360", new Object[]{Integer.valueOf(i)}));
        }
    }

    static void checkPositiveOrZero(float f, String str) {
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s %d must be positive", new Object[]{str, Float.valueOf(f)}));
        }
    }

    static void checkPositive(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s must not be null", new Object[]{str}));
        }
    }

    static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s must be not null", new Object[]{str}));
        }
    }
}
