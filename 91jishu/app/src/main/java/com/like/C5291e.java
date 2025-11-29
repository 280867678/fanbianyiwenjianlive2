package com.like;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import com.like.p333f.C5292a;
import java.util.ArrayList;
import java.util.List;
import p006b.p059r.p060a.p061a.C1354i;

/* renamed from: com.like.e */
/* loaded from: classes.dex */
public class C5291e {
    /* renamed from: a */
    public static double m7870a(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    /* renamed from: b */
    public static float m7869b(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public static Bitmap m7868c(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof C1354i) {
            return m7866e((C1354i) drawable, i, i2);
        }
        if (!(drawable instanceof VectorDrawable)) {
            throw new IllegalArgumentException("Unsupported drawable type");
        }
        return m7867d((VectorDrawable) drawable, i, i2);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static Bitmap m7867d(VectorDrawable vectorDrawable, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: e */
    private static Bitmap m7866e(C1354i c1354i, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        c1354i.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        c1354i.draw(canvas);
        return createBitmap;
    }

    /* renamed from: f */
    public static List<C5287a> m7865f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5287a(C5292a.f20567b, C5292a.f20566a, EnumC5288b.Heart));
        arrayList.add(new C5287a(C5292a.f20569d, C5292a.f20568c, EnumC5288b.Star));
        arrayList.add(new C5287a(C5292a.f20571f, C5292a.f20570e, EnumC5288b.Thumb));
        return arrayList;
    }

    /* renamed from: g */
    public static double m7864g(double d, double d2, double d3, double d4, double d5) {
        return d4 + (((d - d2) / (d3 - d2)) * (d5 - d4));
    }

    /* renamed from: h */
    public static Drawable m7863h(Context context, Drawable drawable, int i, int i2) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(m7868c(drawable, i, i2), i, i2, true));
    }
}
