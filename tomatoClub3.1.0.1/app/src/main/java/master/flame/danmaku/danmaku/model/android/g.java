package master.flame.danmaku.danmaku.model.android;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.lang.reflect.Array;
import tv.cjump.jni.NativeBitmapFactory;

/* compiled from: DrawingCacheHolder.java */
/* loaded from: classes2.dex */
public class g {
    public Canvas a;
    public Bitmap b;
    public Bitmap[][] c;
    public int d;
    public int e;
    private int f;

    private void b() {
        Bitmap[][] bitmapArr = this.c;
        this.c = null;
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

    public void a(int i, int i2, int i3, boolean z, int i4) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i > this.d || i2 > this.e : !(i == this.d && i2 == this.e)) {
            z2 = false;
        }
        if (!z2 || (bitmap = this.b) == null) {
            if (this.b != null) {
                a();
            }
            this.d = i;
            this.e = i2;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            if (i4 == 32) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.b = NativeBitmapFactory.a(i, i2, config);
            if (i3 > 0) {
                this.f = i3;
                this.b.setDensity(i3);
            }
            Canvas canvas = this.a;
            if (canvas == null) {
                this.a = new Canvas(this.b);
                this.a.setDensity(i3);
                return;
            }
            canvas.setBitmap(this.b);
            return;
        }
        bitmap.eraseColor(0);
        this.a.setBitmap(this.b);
        b();
    }

    public synchronized void a() {
        Bitmap bitmap = this.b;
        this.b = null;
        this.e = 0;
        this.d = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        b();
    }

    @SuppressLint({"NewApi"})
    public void a(int i, int i2, int i3, int i4) {
        int i5;
        b();
        int i6 = this.d;
        if (i6 > 0 && (i5 = this.e) > 0 && this.b != null) {
            if (i6 > i3 || i5 > i4) {
                int min = Math.min(i3, i);
                int min2 = Math.min(i4, i2);
                int i7 = this.d;
                int i8 = i7 / min;
                int i9 = i7 % min;
                int i10 = 1;
                int i11 = i8 + (i9 == 0 ? 0 : 1);
                int i12 = this.e;
                int i13 = i12 / min2;
                if (i12 % min2 == 0) {
                    i10 = 0;
                }
                int i14 = i13 + i10;
                int i15 = this.d / i11;
                int i16 = this.e / i14;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, i14, i11);
                if (this.a == null) {
                    this.a = new Canvas();
                    int i17 = this.f;
                    if (i17 > 0) {
                        this.a.setDensity(i17);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i18 = 0; i18 < i14; i18++) {
                    for (int i19 = 0; i19 < i11; i19++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i18];
                        Bitmap a = NativeBitmapFactory.a(i15, i16, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i19] = a;
                        int i20 = this.f;
                        if (i20 > 0) {
                            a.setDensity(i20);
                        }
                        this.a.setBitmap(a);
                        int i21 = i19 * i15;
                        int i22 = i18 * i16;
                        rect.set(i21, i22, i21 + i15, i22 + i16);
                        rect2.set(0, 0, a.getWidth(), a.getHeight());
                        this.a.drawBitmap(this.b, rect, rect2, (Paint) null);
                    }
                }
                this.a.setBitmap(this.b);
                this.c = bitmapArr;
            }
        }
    }

    public final synchronized boolean a(Canvas canvas, float f, float f2, Paint paint) {
        if (this.c != null) {
            for (int i = 0; i < this.c.length; i++) {
                for (int i2 = 0; i2 < this.c[i].length; i2++) {
                    Bitmap bitmap = this.c[i][i2];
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
        } else if (this.b == null) {
            return false;
        } else {
            canvas.drawBitmap(this.b, f, f2, paint);
            return true;
        }
    }
}
