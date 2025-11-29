package com.amazonaws.mobile.auth.core.signin.p090ui;

import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.DisplayMetrics;

/* renamed from: com.amazonaws.mobile.auth.core.signin.ui.DisplayUtils */
/* loaded from: classes2.dex */
public class DisplayUtils {

    /* renamed from: a */
    private static final DisplayMetrics f6539a = Resources.getSystem().getDisplayMetrics();

    /* renamed from: b */
    private static int f6540b = f6539a.densityDpi / 160;

    /* renamed from: a */
    public static int m65699a(int i) {
        return i * f6540b;
    }

    /* renamed from: b */
    public static Shape m65697b(int i) {
        float f = i;
        return new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null);
    }

    /* renamed from: a */
    public static ShapeDrawable m65698a(int i, int i2) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(m65697b(i));
        shapeDrawable.getPaint().setColor(i2);
        return shapeDrawable;
    }
}
