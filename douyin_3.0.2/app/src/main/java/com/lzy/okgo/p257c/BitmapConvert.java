package com.lzy.okgo.p257c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import okhttp3.C6415ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.a */
/* loaded from: classes2.dex */
public class BitmapConvert implements Converter<Bitmap> {

    /* renamed from: a */
    private int f26075a;

    /* renamed from: b */
    private int f26076b;

    /* renamed from: c */
    private Bitmap.Config f26077c;

    /* renamed from: d */
    private ImageView.ScaleType f26078d;

    public BitmapConvert() {
        this(1000, 1000, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int i, int i2) {
        this(i, i2, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f26075a = i;
        this.f26076b = i2;
        this.f26077c = config;
        this.f26078d = scaleType;
    }

    /* renamed from: a */
    public Bitmap convertResponse(C6415ad adVar) throws Throwable {
        ResponseBody h = adVar.m1846h();
        if (h == null) {
            return null;
        }
        return m10341a(h.m1812f());
    }

    /* renamed from: a */
    private Bitmap m10341a(byte[] bArr) throws OutOfMemoryError {
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f26075a == 0 && this.f26076b == 0) {
            options.inPreferredConfig = this.f26077c;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        int a = m10343a(this.f26075a, this.f26076b, i, i2, this.f26078d);
        int a2 = m10343a(this.f26076b, this.f26075a, i2, i, this.f26078d);
        options.inJustDecodeBounds = false;
        options.inSampleSize = m10344a(i, i2, a, a2);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (decodeByteArray == null) {
            return decodeByteArray;
        }
        if (decodeByteArray.getWidth() <= a && decodeByteArray.getHeight() <= a2) {
            return decodeByteArray;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, a, a2, true);
        decodeByteArray.recycle();
        return createScaledBitmap;
    }

    /* renamed from: a */
    private static int m10343a(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i == 0 ? i3 : i;
        }
        if (i == 0) {
            return (int) (i3 * (i2 / i4));
        } else if (i2 == 0) {
            return i;
        } else {
            double d = i4 / i3;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d2 = i2;
                return ((double) i) * d < d2 ? (int) (d2 / d) : i;
            }
            double d3 = i2;
            return ((double) i) * d > d3 ? (int) (d3 / d) : i;
        }
    }

    /* renamed from: a */
    private static int m10344a(int i, int i2, int i3, int i4) {
        double min = Math.min(i / i3, i2 / i4);
        float f = 1.0f;
        while (true) {
            float f2 = 2.0f * f;
            if (f2 > min) {
                return (int) f;
            }
            f = f2;
        }
    }
}
