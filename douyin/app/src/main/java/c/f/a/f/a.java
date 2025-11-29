package c.f.a.f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import okhttp3.d0;
import okhttp3.e0;

/* compiled from: BitmapConvert.java */
/* loaded from: classes2.dex */
public class a implements b<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private int f2796a;

    /* renamed from: b  reason: collision with root package name */
    private int f2797b;

    /* renamed from: c  reason: collision with root package name */
    private Bitmap.Config f2798c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView.ScaleType f2799d;

    public a() {
        this(1000, 1000, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    private Bitmap a(byte[] bArr) throws OutOfMemoryError {
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f2796a == 0 && this.f2797b == 0) {
            options.inPreferredConfig = this.f2798c;
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        int a2 = a(this.f2796a, this.f2797b, i, i2, this.f2799d);
        int a3 = a(this.f2797b, this.f2796a, i2, i, this.f2799d);
        options.inJustDecodeBounds = false;
        options.inSampleSize = a(i, i2, a2, a3);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (decodeByteArray == null) {
            return decodeByteArray;
        }
        if (decodeByteArray.getWidth() <= a2 && decodeByteArray.getHeight() <= a3) {
            return decodeByteArray;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, a2, a3, true);
        decodeByteArray.recycle();
        return createScaledBitmap;
    }

    public a(int i, int i2) {
        this(i, i2, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // c.f.a.f.b
    public Bitmap convertResponse(d0 d0Var) throws Throwable {
        e0 Q = d0Var.Q();
        if (Q == null) {
            return null;
        }
        return a(Q.R());
    }

    public a(int i, int i2, Bitmap.Config config, ImageView.ScaleType scaleType) {
        this.f2796a = i;
        this.f2797b = i2;
        this.f2798c = config;
        this.f2799d = scaleType;
    }

    private static int a(int i, int i2, int i3, int i4, ImageView.ScaleType scaleType) {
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
            double d2 = i4 / i3;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d3 = i2;
                return ((double) i) * d2 < d3 ? (int) (d3 / d2) : i;
            }
            double d4 = i2;
            return ((double) i) * d2 > d4 ? (int) (d4 / d2) : i;
        }
    }

    private static int a(int i, int i2, int i3, int i4) {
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
