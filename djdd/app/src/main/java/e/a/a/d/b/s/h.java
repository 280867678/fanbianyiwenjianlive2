package e.a.a.d.b.s;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Array;
import tv.cjump.jni.NativeBitmapFactory;

/* compiled from: DrawingCacheHolder.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public Canvas f11317a;

    /* renamed from: b  reason: collision with root package name */
    public Bitmap f11318b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap[][] f11319c;

    /* renamed from: d  reason: collision with root package name */
    public Object f11320d;

    /* renamed from: e  reason: collision with root package name */
    public int f11321e;

    /* renamed from: f  reason: collision with root package name */
    public int f11322f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f11323g;

    /* renamed from: h  reason: collision with root package name */
    private int f11324h;

    private void c() {
        if (this.f11319c != null) {
            for (int i2 = 0; i2 < this.f11319c.length; i2++) {
                int i3 = 0;
                while (true) {
                    Bitmap[][] bitmapArr = this.f11319c;
                    if (i3 < bitmapArr[i2].length) {
                        a(bitmapArr[i2][i3]);
                        i3++;
                    }
                }
            }
        }
    }

    private void d() {
        Bitmap[][] bitmapArr = this.f11319c;
        this.f11319c = null;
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

    public void a(int i2, int i3, int i4, boolean z, int i5) {
        Bitmap bitmap;
        boolean z2 = true;
        if (!z ? i2 > this.f11321e || i3 > this.f11322f : !(i2 == this.f11321e && i3 == this.f11322f)) {
            z2 = false;
        }
        if (!z2 || (bitmap = this.f11318b) == null) {
            if (this.f11318b != null) {
                b();
            }
            this.f11321e = i2;
            this.f11322f = i3;
            Bitmap.Config config = Bitmap.Config.ARGB_4444;
            if (i5 == 32) {
                config = Bitmap.Config.ARGB_8888;
            }
            this.f11318b = NativeBitmapFactory.a(i2, i3, config);
            if (i4 > 0) {
                this.f11324h = i4;
                this.f11318b.setDensity(i4);
            }
            Canvas canvas = this.f11317a;
            if (canvas == null) {
                this.f11317a = new Canvas(this.f11318b);
                this.f11317a.setDensity(i4);
                return;
            }
            canvas.setBitmap(this.f11318b);
            return;
        }
        bitmap.eraseColor(0);
        this.f11317a.setBitmap(this.f11318b);
        d();
    }

    public synchronized void b() {
        Bitmap bitmap = this.f11318b;
        this.f11318b = null;
        this.f11322f = 0;
        this.f11321e = 0;
        if (bitmap != null) {
            bitmap.recycle();
        }
        d();
        this.f11320d = null;
    }

    public void a() {
        a(this.f11318b);
        c();
    }

    @SuppressLint({"NewApi"})
    public void a(int i2, int i3, int i4, int i5) {
        int i6;
        d();
        int i7 = this.f11321e;
        if (i7 > 0 && (i6 = this.f11322f) > 0 && this.f11318b != null) {
            if (i7 > i4 || i6 > i5) {
                int min = Math.min(i4, i2);
                int min2 = Math.min(i5, i3);
                int i8 = this.f11321e;
                int i9 = i8 / min;
                int i10 = i8 % min;
                int i11 = 1;
                int i12 = i9 + (i10 == 0 ? 0 : 1);
                int i13 = this.f11322f;
                int i14 = i13 / min2;
                if (i13 % min2 == 0) {
                    i11 = 0;
                }
                int i15 = i14 + i11;
                int i16 = this.f11321e / i12;
                int i17 = this.f11322f / i15;
                Bitmap[][] bitmapArr = (Bitmap[][]) Array.newInstance(Bitmap.class, i15, i12);
                if (this.f11317a == null) {
                    this.f11317a = new Canvas();
                    int i18 = this.f11324h;
                    if (i18 > 0) {
                        this.f11317a.setDensity(i18);
                    }
                }
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                for (int i19 = 0; i19 < i15; i19++) {
                    for (int i20 = 0; i20 < i12; i20++) {
                        Bitmap[] bitmapArr2 = bitmapArr[i19];
                        Bitmap a2 = NativeBitmapFactory.a(i16, i17, Bitmap.Config.ARGB_8888);
                        bitmapArr2[i20] = a2;
                        int i21 = this.f11324h;
                        if (i21 > 0) {
                            a2.setDensity(i21);
                        }
                        this.f11317a.setBitmap(a2);
                        int i22 = i20 * i16;
                        int i23 = i19 * i17;
                        rect.set(i22, i23, i22 + i16, i23 + i17);
                        rect2.set(0, 0, a2.getWidth(), a2.getHeight());
                        this.f11317a.drawBitmap(this.f11318b, rect, rect2, (Paint) null);
                    }
                }
                this.f11317a.setBitmap(this.f11318b);
                this.f11319c = bitmapArr;
            }
        }
    }

    private void a(Bitmap bitmap) {
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
    }

    public final synchronized boolean a(Canvas canvas, float f2, float f3, Paint paint) {
        if (this.f11319c != null) {
            for (int i2 = 0; i2 < this.f11319c.length; i2++) {
                for (int i3 = 0; i3 < this.f11319c[i2].length; i3++) {
                    Bitmap bitmap = this.f11319c[i2][i3];
                    if (bitmap != null) {
                        float width = (bitmap.getWidth() * i3) + f2;
                        if (width <= canvas.getWidth() && bitmap.getWidth() + width >= CropImageView.DEFAULT_ASPECT_RATIO) {
                            float height = (bitmap.getHeight() * i2) + f3;
                            if (height <= canvas.getHeight() && bitmap.getHeight() + height >= CropImageView.DEFAULT_ASPECT_RATIO) {
                                canvas.drawBitmap(bitmap, width, height, paint);
                            }
                        }
                    }
                }
            }
            return true;
        } else if (this.f11318b == null) {
            return false;
        } else {
            canvas.drawBitmap(this.f11318b, f2, f3, paint);
            return true;
        }
    }
}
