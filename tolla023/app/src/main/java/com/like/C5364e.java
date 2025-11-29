package com.like;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import com.like.p338f.C5365a;
import java.util.ArrayList;
import java.util.List;
import p006b.p059r.p060a.p061a.C1362i;

/* renamed from: com.like.e */
/* loaded from: classes.dex */
public class C5364e {
    /* renamed from: a */
    public static double m8780a(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    /* renamed from: b */
    public static float m8779b(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public static Bitmap m8778c(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof C1362i) {
            return m8776e((C1362i) drawable, i, i2);
        }
        if (!(drawable instanceof VectorDrawable)) {
            throw new IllegalArgumentException("Unsupported drawable type");
        }
        return m8777d((VectorDrawable) drawable, i, i2);
    }

    @TargetApi(21)
    /* renamed from: d */
    private static Bitmap m8777d(VectorDrawable vectorDrawable, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: e */
    private static Bitmap m8776e(C1362i c1362i, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        c1362i.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        c1362i.draw(canvas);
        return createBitmap;
    }

    /* renamed from: f */
    public static List<C5360a> m8775f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C5360a(C5365a.f20740b, C5365a.f20739a, EnumC5361b.Heart));
        arrayList.add(new C5360a(C5365a.f20742d, C5365a.f20741c, EnumC5361b.Star));
        arrayList.add(new C5360a(C5365a.f20744f, C5365a.f20743e, EnumC5361b.Thumb));
        return arrayList;
    }

    /* renamed from: g */
    public static double m8774g(double d, double d2, double d3, double d4, double d5) {
        return d4 + (((d - d2) / (d3 - d2)) * (d5 - d4));
    }

    /* renamed from: h */
    public static Drawable m8773h(Context context, Drawable drawable, int i, int i2) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(m8778c(drawable, i, i2), i, i2, true));
    }
}
