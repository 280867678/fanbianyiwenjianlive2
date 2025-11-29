package com.lzy.okgo.p281c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import okhttp3.C7483ad;
import okhttp3.ResponseBody;

/* renamed from: com.lzy.okgo.c.a */
/* loaded from: classes2.dex */
public class BitmapConvert implements Converter<Bitmap> {

    /* renamed from: a */
    private int f28259a;

    /* renamed from: b */
    private int f28260b;

    /* renamed from: c */
    private Bitmap.Config f28261c;

    /* renamed from: d */
    private ImageView.ScaleType f28262d;

    public BitmapConvert() {
        this(1000, 1000, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int i, int i2) {
        this(i, i2, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f28259a = i;
        this.f28260b = i2;
        this.f28261c = config;
        this.f28262d = scaleType;
    }

    /* renamed from: a */
    public Bitmap convertResponse(C7483ad adVar) throws Throwable {
        ResponseBody h = adVar.m1846h();
        if (h == null) {
            return null;
        }
        return m12754a(h.m1812f());
    }

    /* renamed from: a */
    private Bitmap m12754a(byte[] bArr) throws OutOfMemoryError {
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f28259a == 0 && this.f28260b == 0) {
            options.inPreferredConfig = this.f28261c;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        int a = m12756a(this.f28259a, this.f28260b, i, i2, this.f28262d);
        int a2 = m12756a(this.f28260b, this.f28259a, i2, i, this.f28262d);
        options.inJustDecodeBounds = false;
        options.inSampleSize = m12757a(i, i2, a, a2);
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
    private static int m12756a(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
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
    private static int m12757a(int i, int i2, int i3, int i4) {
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
