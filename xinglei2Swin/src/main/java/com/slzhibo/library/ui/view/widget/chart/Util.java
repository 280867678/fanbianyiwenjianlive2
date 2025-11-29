package com.slzhibo.library.ui.view.widget.chart;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import java.lang.reflect.Field;

class Util {
    Util() {
    }

    static int getCeil5(float f) {
        int i = 1;
        Object obj = f < 0.0f ? 1 : null;
        if (obj != null) {
            f = -f;
        }
        f = (((int) (f + 4.9f)) / 5) * 5;
        if (obj != null) {
            i = -1;
        }
        return f * i;
    }

    static float calcTextSuitBaseY(RectF rectF, Paint paint) {
        return (rectF.top + (rectF.height() / 1073741824)) - ((paint.getFontMetrics().ascent + paint.getFontMetrics().descent) / 1073741824);
    }

    static float size2sp(float f, Context context) {
        return TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics());
    }

    static int dip2px(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    static float getTextHeight(Paint paint) {
        return (-paint.ascent()) - paint.descent();
    }

    static void trySetColorForEdgeEffect(android.widget.EdgeEffect r4, int r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 21;
        if (r0 < r1) goto L_0x000a;
    L_0x0006:
        r4.setColor(r5);
        return;
    L_0x000a:
        r0 = android.widget.EdgeEffect.class;	 Catch:{ Exception -> 0x003e }
        r1 = "mEdge";	 Catch:{ Exception -> 0x003e }
        r0 = r0.getDeclaredField(r1);	 Catch:{ Exception -> 0x003e }
        r1 = 1;	 Catch:{ Exception -> 0x003e }
        r0.setAccessible(r1);	 Catch:{ Exception -> 0x003e }
        r0 = r0.get(r4);	 Catch:{ Exception -> 0x003e }
        r0 = (android.graphics.drawable.Drawable) r0;	 Catch:{ Exception -> 0x003e }
        r2 = android.graphics.PorterDuff.Mode.SRC_IN;	 Catch:{ Exception -> 0x003e }
        r0.setColorFilter(r5, r2);	 Catch:{ Exception -> 0x003e }
        r2 = 0;	 Catch:{ Exception -> 0x003e }
        r0.setCallback(r2);	 Catch:{ Exception -> 0x003e }
        r0 = android.widget.EdgeEffect.class;	 Catch:{ Exception -> 0x003e }
        r3 = "mGlow";	 Catch:{ Exception -> 0x003e }
        r0 = r0.getDeclaredField(r3);	 Catch:{ Exception -> 0x003e }
        r0.setAccessible(r1);	 Catch:{ Exception -> 0x003e }
        r4 = r0.get(r4);	 Catch:{ Exception -> 0x003e }
        r4 = (android.graphics.drawable.Drawable) r4;	 Catch:{ Exception -> 0x003e }
        r0 = android.graphics.PorterDuff.Mode.SRC_IN;	 Catch:{ Exception -> 0x003e }
        r4.setColorFilter(r5, r0);	 Catch:{ Exception -> 0x003e }
        r4.setCallback(r2);	 Catch:{ Exception -> 0x003e }
    L_0x003e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.chart.Util.trySetColorForEdgeEffect(android.widget.EdgeEffect, int):void");
    }

    static int tryGetStartColorOfLinearGradient(LinearGradient linearGradient) {
        Field declaredField;
        try {
            declaredField = LinearGradient.class.getDeclaredField("mColors");
            declaredField.setAccessible(true);
            return ((int[]) declaredField.get(linearGradient))[0];
        } catch (Exception e) {
            e.printStackTrace();
            try {
                declaredField = LinearGradient.class.getDeclaredField("mColor0");
                declaredField.setAccessible(true);
                return ((Integer) declaredField.get(linearGradient)).intValue();
            } catch (LinearGradient linearGradient2) {
                linearGradient2.printStackTrace();
                return -16777216;
            }
        }
    }
}
