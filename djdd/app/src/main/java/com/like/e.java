package com.like;

import a.b.m.a.j;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import com.like.f.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Utils.java */
/* loaded from: classes.dex */
public class e {
    public static double a(double d2, double d3, double d4) {
        return Math.min(Math.max(d2, d3), d4);
    }

    public static double a(double d2, double d3, double d4, double d5, double d6) {
        return d5 + (((d2 - d3) / (d4 - d3)) * (d6 - d5));
    }

    /* renamed from: ًًَََُُُُِِِِِّْْْٕٜٟٕٟٕٖٓٗٞٝ٘ٙٝٙٚٛٞٙٛٙٞ  reason: not valid java name and contains not printable characters */
    private static int m4555(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 882916469;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَََِِّّْٟٜٖٕٗٞٔٙٚٙٚٞٛٗٝ٘ٝٗٔٛٞٔٙٚٓٝٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4556(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 39935));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60966));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21768));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static List<a> a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(b.f.heart_on, b.f.heart_off, b.Heart));
        arrayList.add(new a(b.f.star_on, b.f.star_off, b.Star));
        arrayList.add(new a(b.f.thumb_on, b.f.thumb_off, b.Thumb));
        return arrayList;
    }

    public static Drawable a(Context context, Drawable drawable, int i2, int i3) {
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(a(drawable, i2, i3), i2, i3, true));
    }

    public static Bitmap a(Drawable drawable, int i2, int i3) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable instanceof j) {
            return a((j) drawable, i2, i3);
        }
        if (drawable instanceof VectorDrawable) {
            return a((VectorDrawable) drawable, i2, i3);
        }
        throw new IllegalArgumentException(m4556("鮪\uee48啻ﾊ鮏\uee56啧ﾍ鮋\uee43啬\uffdf鮛\uee54啩ﾈ鮞\uee44啤ﾚ鯟\uee52啱ﾏ鮚").intern());
    }

    @TargetApi(21)
    private static Bitmap a(VectorDrawable vectorDrawable, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return createBitmap;
    }

    private static Bitmap a(j jVar, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        jVar.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        jVar.draw(canvas);
        return createBitmap;
    }

    public static float a(Context context, float f2) {
        return TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }
}
