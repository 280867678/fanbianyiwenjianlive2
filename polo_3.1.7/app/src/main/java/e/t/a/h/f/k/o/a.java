package e.t.a.h.f.k.o;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import java.lang.reflect.Field;

/* compiled from: DrawableCompatHelper.java */
/* loaded from: classes2.dex */
public class a {
    public static int[] a(GradientDrawable gradientDrawable) {
        if (gradientDrawable == null) {
            return new int[0];
        }
        if (Build.VERSION.SDK_INT >= 24) {
            int[] colors = gradientDrawable.getColors();
            if (colors != null) {
                return colors;
            }
            if (gradientDrawable.getColor() == null) {
                return null;
            }
            int defaultColor = gradientDrawable.getColor().getDefaultColor();
            return new int[]{defaultColor, defaultColor};
        }
        try {
            Field declaredField = GradientDrawable.class.getDeclaredField("mGradientState");
            declaredField.setAccessible(true);
            Field declaredField2 = declaredField.get(gradientDrawable).getClass().getDeclaredField("mGradientColors");
            declaredField2.setAccessible(true);
            return (int[]) declaredField2.get(declaredField.get(gradientDrawable));
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            e2.printStackTrace();
            return new int[0];
        }
    }

    public static float[] a(GradientDrawable gradientDrawable, boolean z) {
        if (!z) {
            return null;
        }
        float[] fArr = new float[3];
        fArr[0] = 0.0f;
        float f2 = 0.5f;
        if (Build.VERSION.SDK_INT >= 24) {
            f2 = gradientDrawable.getGradientCenterX();
        } else {
            try {
                Field declaredField = GradientDrawable.class.getDeclaredField("mGradientState");
                declaredField.setAccessible(true);
                Field declaredField2 = declaredField.get(gradientDrawable).getClass().getDeclaredField("mCenterX");
                declaredField2.setAccessible(true);
                f2 = ((Float) declaredField2.get(declaredField.get(gradientDrawable))).floatValue();
            } catch (IllegalAccessException | NoSuchFieldException e2) {
                e2.printStackTrace();
            }
        }
        fArr[1] = f2;
        fArr[2] = 1.0f;
        return fArr;
    }
}
