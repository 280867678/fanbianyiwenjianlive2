package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.android.volley.AbstractC3116l;
import com.android.volley.C3102d;
import com.android.volley.C3108h;
import com.android.volley.C3112j;
import com.android.volley.C3117m;
import com.android.volley.ParseError;
import com.android.volley.Request;

/* renamed from: com.android.volley.toolbox.l */
/* loaded from: classes2.dex */
public class C3147l extends Request<Bitmap> {

    /* renamed from: a */
    private static final int f9423a = 1000;

    /* renamed from: b */
    private static final int f9424b = 2;

    /* renamed from: c */
    private static final float f9425c = 2.0f;

    /* renamed from: h */
    private static final Object f9426h = new Object();

    /* renamed from: d */
    private final C3112j.AbstractC3114b<Bitmap> f9427d;

    /* renamed from: e */
    private final Bitmap.Config f9428e;

    /* renamed from: f */
    private final int f9429f;

    /* renamed from: g */
    private final int f9430g;

    public C3147l(String str, C3112j.AbstractC3114b<Bitmap> bVar, int i, int i2, Bitmap.Config config, C3112j.AbstractC3113a aVar) {
        super(0, str, aVar);
        m61756a((AbstractC3116l) new C3102d(1000, 2, f9425c));
        this.f9427d = bVar;
        this.f9428e = config;
        this.f9429f = i;
        this.f9430g = i2;
    }

    @Override // com.android.volley.Request
    /* renamed from: u */
    public Request.Priority mo61604u() {
        return Request.Priority.LOW;
    }

    /* renamed from: b */
    private static int m61606b(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0) {
            return i3;
        }
        if (i == 0) {
            double d = i2;
            double d2 = i4;
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = i3;
            Double.isNaN(d3);
            return (int) (d3 * (d / d2));
        } else if (i2 == 0) {
            return i;
        } else {
            double d4 = i4;
            double d5 = i3;
            Double.isNaN(d4);
            Double.isNaN(d5);
            double d6 = d4 / d5;
            double d7 = i;
            Double.isNaN(d7);
            double d8 = i2;
            if (d7 * d6 <= d8) {
                return i;
            }
            Double.isNaN(d8);
            return (int) (d8 / d6);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.Request
    /* renamed from: a */
    public C3112j<Bitmap> mo61587a(C3108h hVar) {
        C3112j<Bitmap> b;
        synchronized (f9426h) {
            try {
                try {
                    b = m61605b(hVar);
                } catch (OutOfMemoryError e) {
                    C3117m.m61697c("Caught OOM for %d byte image, url=%s", Integer.valueOf(hVar.f9322b.length), m61743f());
                    return C3112j.m61710a(new ParseError(e));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b;
    }

    /* renamed from: b */
    private C3112j<Bitmap> m61605b(C3108h hVar) {
        Bitmap bitmap;
        byte[] bArr = hVar.f9322b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f9429f == 0 && this.f9430g == 0) {
            options.inPreferredConfig = this.f9428e;
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            int b = m61606b(this.f9429f, this.f9430g, i, i2);
            int b2 = m61606b(this.f9430g, this.f9429f, i2, i);
            options.inJustDecodeBounds = false;
            options.inSampleSize = m61608a(i, i2, b, b2);
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmap != null && (bitmap.getWidth() > b || bitmap.getHeight() > b2)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, b, b2, true);
                bitmap.recycle();
                bitmap = createScaledBitmap;
            }
        }
        if (bitmap == null) {
            return C3112j.m61710a(new ParseError(hVar));
        }
        return C3112j.m61709a(bitmap, C3134h.m61648a(hVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo61586b(Bitmap bitmap) {
        this.f9427d.mo61588a(bitmap);
    }

    /* renamed from: a */
    static int m61608a(int i, int i2, int i3, int i4) {
        double d = i;
        double d2 = i3;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = i2;
        double d4 = i4;
        Double.isNaN(d3);
        Double.isNaN(d4);
        double min = Math.min(d / d2, d3 / d4);
        float f = 1.0f;
        while (true) {
            float f2 = f9425c * f;
            if (f2 > min) {
                return (int) f;
            }
            f = f2;
        }
    }
}
