package com.like;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import com.like.p334f.C5267a;
import java.util.ArrayList;
import java.util.List;
import p006b.p059r.p060a.p061a.C1336i;

/* renamed from: com.like.e */
/* loaded from: classes.dex */
public class C5266e {
    /* renamed from: a */
    public static double m23363a(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    /* renamed from: b */
    public static float m23364b(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public static Bitmap m23365c(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof C1336i) {
            return m23367e((C1336i) drawable, i, i2);
        }
        if (!(drawable instanceof VectorDrawable)) {
            throw new IllegalArgumentException("Unsupported drawable type");
        }
        return m23366d((VectorDrawable) drawable, i, i2);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static Bitmap m23366d(VectorDrawable vectorDrawable, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: e */
    private static Bitmap m23367e(C1336i c1336i, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        c1336i.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        c1336i.draw(canvas);
        return createBitmap;
    }

    /* renamed from: f */
    public static List<C5262a> m23368f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5262a(C5267a.f20286b, C5267a.f20285a, EnumC5263b.Heart));
        arrayList.add(new C5262a(C5267a.f20288d, C5267a.f20287c, EnumC5263b.Star));
        arrayList.add(new C5262a(C5267a.f20290f, C5267a.f20289e, EnumC5263b.Thumb));
        return arrayList;
    }

    /* renamed from: g */
    public static double m23369g(double d, double d2, double d3, double d4, double d5) {
        return d4 + (((d - d2) / (d3 - d2)) * (d5 - d4));
    }

    /* renamed from: h */
    public static Drawable m23370h(Context context, Drawable drawable, int i, int i2) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(m23365c(drawable, i, i2), i, i2, true));
    }
}
