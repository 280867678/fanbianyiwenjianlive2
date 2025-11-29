package e.t.a.h.f.k.n.a.a.a.b.a.r;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory;
import java.lang.reflect.Array;

/* compiled from: DrawingCacheHolder.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public Canvas f13437a;

    /* renamed from: b  reason: collision with root package name */
    public Bitmap f13438b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap[][] f13439c;

    /* renamed from: d  reason: collision with root package name */
    public int f13440d;

    /* renamed from: e  reason: collision with root package name */
    public int f13441e;

    /* renamed from: f  reason: collision with root package name */
    public int f13442f;

    public void a(int i2, int i3, int i4, boolean z, int i5) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i2 > this.f13440d || i3 > this.f13441e : !(i2 == this.f13440d && i3 == this.f13441e)) {
            z2 = false;
        }
        if (!z2 || (bitmap = this.f13438b) == null) {
            if (this.f13438b != null) {
                a();
            }
            this.f13440d = i2;
            this.f13441e = i3;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            if (i5 == 32) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.f13438b = NativeBitmapFactory.a(i2, i3, config);
            if (i4 > 0) {
                this.f13442f = i4;
                this.f13438b.setDensity(i4);
            }
            Canvas canvas = this.f13437a;
            if (canvas == null) {
                this.f13437a = new Canvas(this.f13438b);
                this.f13437a.setDensity(i4);
                return;
            }
            canvas.setBitmap(this.f13438b);
            return;
        }
        bitmap.eraseColor(0);
        this.f13437a.setBitmap(this.f13438b);
        b();
    }

    public final void b() {
        Bitmap[][] bitmapArr = this.f13439c;
        this.f13439c = null;
        if (bitmapArr != null) {
            for (int i2 = 0; i2 < bitmapArr.length; i2++) {
                for (int i3 = 0; i3 < bitmapArr[i2].length; i3++) {
                    if (bitmapArr[i2][i3] != null) {
                        bitmapArr[i2][i3].recycle();
                        bitmapArr[i2][i3] = null;
                    }
                }
            }
        }
    }

    public synchronized void a() {
        Bitmap bitmap = this.f13438b;
        this.f13438b = null;
        this.f13441e = 0;
        this.f13440d = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        b();
    }

    @SuppressLint({"NewApi"})
    public void a(int i2, int i3, int i4, int i5) {
        int i6;
        b();
        int i7 = this.f13440d;
        if (i7 > 0 && (i6 = this.f13441e) > 0 && this.f13438b != null) {
            if (i7 > i4 || i6 > i5) {
                int min = Math.min(i4, i2);
                int min2 = Math.min(i5, i3);
                int i8 = this.f13440d;
                int i9 = i8 / min;
                int i10 = i8 % min;
                int i11 = 1;
                int i12 = i9 + (i10 == 0 ? 0 : 1);
                int i13 = this.f13441e;
                int i14 = i13 / min2;
                if (i13 % min2 == 0) {
                    i11 = 0;
                }
                int i15 = i14 + i11;
                int i16 = this.f13440d / i12;
                int i17 = this.f13441e / i15;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, i15, i12);
                if (this.f13437a == null) {
                    this.f13437a = new Canvas();
                    int i18 = this.f13442f;
                    if (i18 > 0) {
                        this.f13437a.setDensity(i18);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i19 = 0; i19 < i15; i19++) {
                    for (int i20 = 0; i20 < i12; i20++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i19];
                        Bitmap a2 = NativeBitmapFactory.a(i16, i17, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i20] = a2;
                        int i21 = this.f13442f;
                        if (i21 > 0) {
                            a2.setDensity(i21);
                        }
                        this.f13437a.setBitmap(a2);
                        int i22 = i20 * i16;
                        int i23 = i19 * i17;
                        rect.set(i22, i23, i22 + i16, i23 + i17);
                        rect2.set(0, 0, a2.getWidth(), a2.getHeight());
                        this.f13437a.drawBitmap(this.f13438b, rect, rect2, (Paint) null);
                    }
                }
                this.f13437a.setBitmap(this.f13438b);
                this.f13439c = bitmapArr;
            }
        }
    }

    public final synchronized boolean a(Canvas canvas, float f2, float f3, Paint paint) {
        if (this.f13439c != null) {
            for (int i2 = 0; i2 < this.f13439c.length; i2++) {
                for (int i3 = 0; i3 < this.f13439c[i2].length; i3++) {
                    Bitmap bitmap = this.f13439c[i2][i3];
                    if (bitmap != null) {
                        float width = (bitmap.getWidth() * i3) + f2;
                        if (width <= canvas.getWidth() && bitmap.getWidth() + width >= 0.0f) {
                            float height = (bitmap.getHeight() * i2) + f3;
                            if (height <= canvas.getHeight() && bitmap.getHeight() + height >= 0.0f) {
                                canvas.drawBitmap(bitmap, width, height, paint);
                            }
                        }
                    }
                }
            }
            return true;
        } else if (this.f13438b == null) {
            return false;
        } else {
            canvas.drawBitmap(this.f13438b, f2, f3, paint);
            return true;
        }
    }
}
