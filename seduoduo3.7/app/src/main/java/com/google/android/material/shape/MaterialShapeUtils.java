package com.google.android.material.shape;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.ViewUtils;

/* loaded from: classes.dex */
public class MaterialShapeUtils {
    @NonNull
    /* renamed from: a */
    public static CornerTreatment m20144a(int i) {
        if (i == 0) {
            return new RoundedCornerTreatment();
        }
        if (i != 1) {
            return m20145a();
        }
        return new CutCornerTreatment();
    }

    @NonNull
    /* renamed from: b */
    public static EdgeTreatment m20140b() {
        return new EdgeTreatment();
    }

    @NonNull
    /* renamed from: a */
    public static CornerTreatment m20145a() {
        return new RoundedCornerTreatment();
    }

    /* renamed from: a */
    public static void m20142a(@NonNull View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) background).m20185b(f);
        }
    }

    /* renamed from: a */
    public static void m20143a(@NonNull View view) {
        Drawable background = view.getBackground();
        if (background instanceof MaterialShapeDrawable) {
            m20141a(view, (MaterialShapeDrawable) background);
        }
    }

    /* renamed from: a */
    public static void m20141a(@NonNull View view, @NonNull MaterialShapeDrawable materialShapeDrawable) {
        if (materialShapeDrawable.m20146z()) {
            materialShapeDrawable.m20173d(ViewUtils.m20475d(view));
        }
    }
}
