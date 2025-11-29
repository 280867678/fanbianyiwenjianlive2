package master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.lang.reflect.Array;
import tv.cjump.jni.NativeBitmapFactory;

/* renamed from: master.flame.danmaku.danmaku.model.android.g */
/* loaded from: classes.dex */
public class C19886g {

    /* renamed from: a */
    public Canvas f60840a;

    /* renamed from: b */
    public Bitmap f60841b;

    /* renamed from: c */
    public Bitmap[][] f60842c;

    /* renamed from: d */
    public Object f60843d;

    /* renamed from: e */
    public int f60844e;

    /* renamed from: f */
    public int f60845f;

    /* renamed from: g */
    public boolean f60846g;

    /* renamed from: h */
    private int f60847h;

    /* renamed from: a */
    public void m8951a(int i, int i2, int i3, boolean z, int i4) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i > this.f60844e || i2 > this.f60845f : !(i == this.f60844e && i2 == this.f60845f)) {
            z2 = false;
        }
        if (!z2 || (bitmap = this.f60841b) == null) {
            if (this.f60841b != null) {
                m8948b();
            }
            this.f60844e = i;
            this.f60845f = i2;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            if (i4 == 32) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.f60841b = NativeBitmapFactory.m170a(i, i2, config);
            if (i3 > 0) {
                this.f60847h = i3;
                this.f60841b.setDensity(i3);
            }
            Canvas canvas = this.f60840a;
            if (canvas == null) {
                this.f60840a = new Canvas(this.f60841b);
                this.f60840a.setDensity(i3);
                return;
            }
            canvas.setBitmap(this.f60841b);
            return;
        }
        bitmap.eraseColor(0);
        this.f60840a.setBitmap(this.f60841b);
        m8946d();
    }

    /* renamed from: a */
    public void m8953a() {
        m8950a(this.f60841b);
        m8947c();
    }

    /* renamed from: b */
    public synchronized void m8948b() {
        Bitmap bitmap = this.f60841b;
        this.f60841b = null;
        this.f60845f = 0;
        this.f60844e = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        m8946d();
        this.f60843d = null;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m8952a(int i, int i2, int i3, int i4) {
        int i5;
        m8946d();
        int i6 = this.f60844e;
        if (i6 > 0 && (i5 = this.f60845f) > 0 && this.f60841b != null) {
            if (i6 > i3 || i5 > i4) {
                int min = Math.min(i3, i);
                int min2 = Math.min(i4, i2);
                int i7 = this.f60844e;
                int i8 = i7 / min;
                int i9 = i7 % min;
                int i10 = 1;
                int i11 = i8 + (i9 == 0 ? 0 : 1);
                int i12 = this.f60845f;
                int i13 = i12 / min2;
                if (i12 % min2 == 0) {
                    i10 = 0;
                }
                int i14 = i13 + i10;
                int i15 = this.f60844e / i11;
                int i16 = this.f60845f / i14;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, i14, i11);
                if (this.f60840a == null) {
                    this.f60840a = new Canvas();
                    int i17 = this.f60847h;
                    if (i17 > 0) {
                        this.f60840a.setDensity(i17);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i18 = 0; i18 < i14; i18++) {
                    for (int i19 = 0; i19 < i11; i19++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i18];
                        Bitmap a = NativeBitmapFactory.m170a(i15, i16, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i19] = a;
                        int i20 = this.f60847h;
                        if (i20 > 0) {
                            a.setDensity(i20);
                        }
                        this.f60840a.setBitmap(a);
                        int i21 = i19 * i15;
                        int i22 = i18 * i16;
                        rect.set(i21, i22, i21 + i15, i22 + i16);
                        rect2.set(0, 0, a.getWidth(), a.getHeight());
                        this.f60840a.drawBitmap(this.f60841b, rect, rect2, (Paint) null);
                    }
                }
                this.f60840a.setBitmap(this.f60841b);
                this.f60842c = bitmapArr;
            }
        }
    }

    /* renamed from: a */
    private void m8950a(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
    }

    /* renamed from: c */
    private void m8947c() {
        if (this.f60842c != null) {
            for (int i = 0; i < this.f60842c.length; i++) {
                int i2 = 0;
                while (true) {
                    Bitmap[][] bitmapArr = this.f60842c;
                    if (i2 < bitmapArr[i].length) {
                        m8950a(bitmapArr[i][i2]);
                        i2++;
                    }
                }
            }
        }
    }

    /* renamed from: d */
    private void m8946d() {
        Bitmap[][] bitmapArr = this.f60842c;
        this.f60842c = null;
        if (bitmapArr != null) {
            for (int i = 0; i < bitmapArr.length; i++) {
                for (int i2 = 0; i2 < bitmapArr[i].length; i2++) {
                    if (bitmapArr[i][i2] != null) {
                        bitmapArr[i][i2].recycle();
                        bitmapArr[i][i2] = null;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final synchronized boolean m8949a(Canvas canvas, float f, float f2, Paint paint) {
        if (this.f60842c != null) {
            for (int i = 0; i < this.f60842c.length; i++) {
                for (int i2 = 0; i2 < this.f60842c[i].length; i2++) {
                    Bitmap bitmap = this.f60842c[i][i2];
                    if (bitmap != null) {
                        float width = (bitmap.getWidth() * i2) + f;
                        if (width <= canvas.getWidth() && bitmap.getWidth() + width >= 0.0f) {
                            float height = (bitmap.getHeight() * i) + f2;
                            if (height <= canvas.getHeight() && bitmap.getHeight() + height >= 0.0f) {
                                canvas.drawBitmap(bitmap, width, height, paint);
                            }
                        }
                    }
                }
            }
            return true;
        } else if (this.f60841b == null) {
            return false;
        } else {
            canvas.drawBitmap(this.f60841b, f, f2, paint);
            return true;
        }
    }
}
