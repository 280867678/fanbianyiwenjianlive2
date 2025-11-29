package com.like;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import androidx.vectordrawable.p058a.p059a.VectorDrawableCompat;
import com.like.view.C4371R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Utils.java */
/* renamed from: com.like.d */
/* loaded from: classes.dex */
public class C4370d {
    /* renamed from: a */
    public static double m11754a(double d, double d2, double d3, double d4, double d5) {
        return d4 + (((d - d2) / (d3 - d2)) * (d5 - d4));
    }

    /* renamed from: a */
    public static double m11755a(double d, double d2, double d3) {
        return Math.min(Math.max(d, d2), d3);
    }

    /* renamed from: a */
    public static List<Icon> m11756a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Icon(C4371R.C4372drawable.heart_on, C4371R.C4372drawable.heart_off, IconType.Heart));
        arrayList.add(new Icon(C4371R.C4372drawable.star_on, C4371R.C4372drawable.star_off, IconType.Star));
        arrayList.add(new Icon(C4371R.C4372drawable.thumb_on, C4371R.C4372drawable.thumb_off, IconType.Thumb));
        return arrayList;
    }

    /* renamed from: a */
    public static Drawable m11752a(Context context, Drawable drawable, int i, int i2) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(m11751a(drawable, i, i2), i, i2, true));
    }

    /* renamed from: a */
    public static Bitmap m11751a(Drawable drawable, int i, int i2) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof VectorDrawableCompat) {
            return m11749a((VectorDrawableCompat) drawable, i, i2);
        }
        if (drawable instanceof VectorDrawable) {
            return m11750a((VectorDrawable) drawable, i, i2);
        }
        throw new IllegalArgumentException("Unsupported drawable type");
    }

    @TargetApi(21)
    /* renamed from: a */
    private static Bitmap m11750a(VectorDrawable vectorDrawable, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    private static Bitmap m11749a(VectorDrawableCompat iVar, int i, int i2) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        iVar.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        iVar.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static float m11753a(Context context, float f) {
        return TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }
}
