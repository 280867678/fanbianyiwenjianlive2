package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.slzhibo.library.ui.view.widget.danmu.p020tv.cjump.jni.NativeBitmapFactory;
import java.lang.reflect.Array;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.g */
/* loaded from: classes2.dex */
public class DrawingCacheHolder {

    /* renamed from: a */
    public Canvas f19483a;

    /* renamed from: b */
    public Bitmap f19484b;

    /* renamed from: c */
    public Bitmap[][] f19485c;

    /* renamed from: d */
    public int f19486d;

    /* renamed from: e */
    public int f19487e;

    /* renamed from: f */
    public int f19488f;

    /* renamed from: a */
    public void m2317a(int i, int i2, int i3, boolean z, int i4) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i > this.f19486d || i2 > this.f19487e : !(i == this.f19486d && i2 == this.f19487e)) {
            z2 = false;
        }
        if (!z2 || (bitmap = this.f19484b) == null) {
            if (this.f19484b != null) {
                m2319a();
            }
            this.f19486d = i;
            this.f19487e = i2;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            if (i4 == 32) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.f19484b = NativeBitmapFactory.m14056a(i, i2, config);
            if (i3 > 0) {
                this.f19488f = i3;
                this.f19484b.setDensity(i3);
            }
            Canvas canvas = this.f19483a;
            if (canvas == null) {
                this.f19483a = new Canvas(this.f19484b);
                this.f19483a.setDensity(i3);
                return;
            }
            canvas.setBitmap(this.f19484b);
            return;
        }
        bitmap.eraseColor(0);
        this.f19483a.setBitmap(this.f19484b);
        m2315b();
    }

    /* renamed from: b */
    public final void m2315b() {
        Bitmap[][] bitmapArr = this.f19485c;
        this.f19485c = null;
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
    public synchronized void m2319a() {
        Bitmap bitmap = this.f19484b;
        this.f19484b = null;
        this.f19487e = 0;
        this.f19486d = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        m2315b();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void m2318a(int i, int i2, int i3, int i4) {
        int i5;
        m2315b();
        int i6 = this.f19486d;
        if (i6 > 0 && (i5 = this.f19487e) > 0 && this.f19484b != null) {
            if (i6 > i3 || i5 > i4) {
                int min = Math.min(i3, i);
                int min2 = Math.min(i4, i2);
                int i7 = this.f19486d;
                int i8 = i7 / min;
                int i9 = i7 % min;
                int i10 = 1;
                int i11 = i8 + (i9 == 0 ? 0 : 1);
                int i12 = this.f19487e;
                int i13 = i12 / min2;
                if (i12 % min2 == 0) {
                    i10 = 0;
                }
                int i14 = i13 + i10;
                int i15 = this.f19486d / i11;
                int i16 = this.f19487e / i14;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, i14, i11);
                if (this.f19483a == null) {
                    this.f19483a = new Canvas();
                    int i17 = this.f19488f;
                    if (i17 > 0) {
                        this.f19483a.setDensity(i17);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i18 = 0; i18 < i14; i18++) {
                    for (int i19 = 0; i19 < i11; i19++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i18];
                        Bitmap a = NativeBitmapFactory.m14056a(i15, i16, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i19] = a;
                        int i20 = this.f19488f;
                        if (i20 > 0) {
                            a.setDensity(i20);
                        }
                        this.f19483a.setBitmap(a);
                        int i21 = i19 * i15;
                        int i22 = i18 * i16;
                        rect.set(i21, i22, i21 + i15, i22 + i16);
                        rect2.set(0, 0, a.getWidth(), a.getHeight());
                        this.f19483a.drawBitmap(this.f19484b, rect, rect2, (Paint) null);
                    }
                }
                this.f19483a.setBitmap(this.f19484b);
                this.f19485c = bitmapArr;
            }
        }
    }

    /* renamed from: a */
    public final synchronized boolean m2316a(Canvas canvas, float f, float f2, Paint paint) {
        if (this.f19485c != null) {
            for (int i = 0; i < this.f19485c.length; i++) {
                for (int i2 = 0; i2 < this.f19485c[i].length; i2++) {
                    Bitmap bitmap = this.f19485c[i][i2];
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
        } else if (this.f19484b == null) {
            return false;
        } else {
            canvas.drawBitmap(this.f19484b, f, f2, paint);
            return true;
        }
    }
}
