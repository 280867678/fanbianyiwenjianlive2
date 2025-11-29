package d.c.b.a.b;

import a.b.a.h0;
import a.b.a.t;
import a.b.a.w0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import d.c.b.a.d.b;
import d.c.b.a.e.c;
import d.c.b.a.e.h;
import d.c.b.a.e.m;
import d.c.b.a.e.p;
import d.c.b.a.e.r;
import d.c.b.a.f.f;

/* compiled from: ImageRequest.java */
/* loaded from: classes.dex */
public class e extends c<Bitmap> {
    private static final Object B = new Object();
    private final ImageView.ScaleType A;
    private final Object v = new Object();
    @h0
    @t("mLock")
    private p.a<Bitmap> w;
    private final Bitmap.Config x;
    private final int y;
    private final int z;

    public e(String str, p.a<Bitmap> aVar, int i2, int i3, ImageView.ScaleType scaleType, Bitmap.Config config) {
        super(0, str, aVar);
        setRetryPolicy(new h(1000, 2, 2.0f));
        this.w = aVar;
        this.x = config;
        this.y = i2;
        this.z = i3;
        this.A = scaleType;
        setShouldCache(false);
    }

    private static int a(int i2, int i3, int i4, int i5, ImageView.ScaleType scaleType) {
        if (i2 == 0 && i3 == 0) {
            return i4;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i2 == 0 ? i4 : i2;
        }
        if (i2 == 0) {
            double d2 = i3;
            double d3 = i5;
            Double.isNaN(d2);
            Double.isNaN(d3);
            double d4 = i4;
            Double.isNaN(d4);
            return (int) (d4 * (d2 / d3));
        } else if (i3 == 0) {
            return i2;
        } else {
            double d5 = i5;
            double d6 = i4;
            Double.isNaN(d5);
            Double.isNaN(d6);
            double d7 = d5 / d6;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                double d8 = i2;
                Double.isNaN(d8);
                double d9 = i3;
                if (d8 * d7 >= d9) {
                    return i2;
                }
                Double.isNaN(d9);
                return (int) (d9 / d7);
            }
            double d10 = i2;
            Double.isNaN(d10);
            double d11 = i3;
            if (d10 * d7 <= d11) {
                return i2;
            }
            Double.isNaN(d11);
            return (int) (d11 / d7);
        }
    }

    private p<Bitmap> b(m mVar) {
        Bitmap bitmap;
        byte[] bArr = mVar.f7446b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.y == 0 && this.z == 0) {
            options.inPreferredConfig = this.x;
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int a2 = a(this.y, this.z, i2, i3, this.A);
            int a3 = a(this.z, this.y, i3, i2, this.A);
            options.inJustDecodeBounds = false;
            options.inSampleSize = a(i2, i3, a2, a3);
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmap != null && (bitmap.getWidth() > a2 || bitmap.getHeight() > a3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, a2, a3, true);
                bitmap.recycle();
                bitmap = createScaledBitmap;
            }
        }
        if (bitmap == null) {
            return p.a(new f(mVar));
        }
        return p.a(bitmap, b.a(mVar));
    }

    @Override // d.c.b.a.e.c
    public void cancel() {
        super.cancel();
        synchronized (this.v) {
            this.w = null;
        }
    }

    @Override // d.c.b.a.e.c
    public c.EnumC0190c getPriority() {
        return c.EnumC0190c.LOW;
    }

    @Override // d.c.b.a.e.c
    protected p<Bitmap> a(m mVar) {
        p<Bitmap> b2;
        synchronized (B) {
            try {
                try {
                    b2 = b(mVar);
                } catch (OutOfMemoryError e2) {
                    r.c("Caught OOM for %d byte image, url=%s", Integer.valueOf(mVar.f7446b.length), getUrl());
                    return p.a(new f(e2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b2;
    }

    @Override // d.c.b.a.e.c
    protected void a(p<Bitmap> pVar) {
        p.a<Bitmap> aVar;
        synchronized (this.v) {
            aVar = this.w;
        }
        if (aVar != null) {
            aVar.a(pVar);
        }
    }

    @w0
    static int a(int i2, int i3, int i4, int i5) {
        double d2 = i2;
        double d3 = i4;
        Double.isNaN(d2);
        Double.isNaN(d3);
        double d4 = i3;
        double d5 = i5;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double min = Math.min(d2 / d3, d4 / d5);
        float f2 = 1.0f;
        while (true) {
            float f3 = 2.0f * f2;
            if (f3 > min) {
                return (int) f2;
            }
            f2 = f3;
        }
    }
}
