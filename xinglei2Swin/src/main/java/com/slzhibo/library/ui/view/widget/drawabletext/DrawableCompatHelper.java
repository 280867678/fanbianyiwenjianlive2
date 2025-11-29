package com.slzhibo.library.ui.view.widget.drawabletext;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Build.VERSION;
import java.lang.reflect.Field;

public class DrawableCompatHelper {
    public static int[] getColors(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return new int[0];
        }
        if (VERSION.SDK_INT >= 24) {
            int[] colors = gradientDrawable.getColors();
            if (colors != null) {
                return colors;
            }
            if (gradientDrawable.getColor() == null) {
                return null;
            }
            gradientDrawable = gradientDrawable.getColor().getDefaultColor();
            return new int[]{gradientDrawable, gradientDrawable};
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mGradientState");
            declaredField.setAccessible(true);
            Field declaredField2 = declaredField.get(gradientDrawable).getClass().getDeclaredField("mGradientColors");
            declaredField2.setAccessible(true);
            return (int[]) declaredField2.get(declaredField.get(gradientDrawable));
        } catch (NoSuchFieldException e) {
            gradientDrawable = e;
            gradientDrawable.printStackTrace();
            return new int[0];
        } catch (IllegalAccessException e2) {
            gradientDrawable = e2;
            gradientDrawable.printStackTrace();
            return new int[0];
        }
    }

    public static ColorStateList getColorStateList(GradientDrawable gradientDrawable) {
        if (VERSION.SDK_INT >= 24) {
            return gradientDrawable.getColor();
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mGradientState");
            declaredField.setAccessible(true);
            Field declaredField2 = declaredField.get(gradientDrawable).getClass().getDeclaredField("mColorStateList");
            declaredField2.setAccessible(true);
            return (ColorStateList) declaredField2.get(declaredField.get(gradientDrawable));
        } catch (NoSuchFieldException e) {
            gradientDrawable = e;
            gradientDrawable.printStackTrace();
            return null;
        } catch (IllegalAccessException e2) {
            gradientDrawable = e2;
            gradientDrawable.printStackTrace();
            return null;
        }
    }

    public static float[] getPositions(GradientDrawable gradientDrawable, boolean z) {
        if (!z) {
            return null;
        }
        z = new float[true];
        z[0] = null;
        float f = 0.5f;
        if (VERSION.SDK_INT >= 24) {
            f = gradientDrawable.getGradientCenterX();
        } else {
            try {
                Field declaredField = GradientDrawable.class.getDeclaredField("mGradientState");
                declaredField.setAccessible(true);
                Field declaredField2 = declaredField.get(gradientDrawable).getClass().getDeclaredField("mCenterX");
                declaredField2.setAccessible(true);
                f = ((Float) declaredField2.get(declaredField.get(gradientDrawable))).floatValue();
            } catch (NoSuchFieldException e) {
                gradientDrawable = e;
                gradientDrawable.printStackTrace();
                z[1] = f;
                z[2] = 1065353216;
                return z;
            } catch (IllegalAccessException e2) {
                gradientDrawable = e2;
                gradientDrawable.printStackTrace();
                z[1] = f;
                z[2] = 1065353216;
                return z;
            }
        }
        z[1] = f;
        z[2] = 1065353216;
        return z;
    }
}
