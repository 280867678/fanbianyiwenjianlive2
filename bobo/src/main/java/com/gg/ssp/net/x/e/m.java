package com.gg.ssp.net.x.e;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.gg.ssp.net.x.a.b.a;
import com.gg.ssp.net.x.a.b.f;
import java.lang.reflect.Field;

/* compiled from: ImageOptions */
public class m {
    public static final m a = new m();
    private int b = 0;
    private int c = 0;
    private int d = 0;
    private int e = 0;
    private boolean f = false;
    private int g = 0;
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;
    private boolean k = true;
    private Bitmap.Config l = Bitmap.Config.RGB_565;
    private boolean m = true;
    private int n = 0;
    private int o = 0;
    private Drawable p = null;
    private Drawable q = null;
    private boolean r = true;
    private ImageView.ScaleType s = ImageView.ScaleType.CENTER_INSIDE;
    private ImageView.ScaleType t = ImageView.ScaleType.CENTER_CROP;
    private boolean u = false;
    private Animation v = null;
    private boolean w = true;
    private o x;

    protected m() {
    }

    /* access modifiers changed from: package-private */
    public final void a(ImageView imageView) {
        int i2;
        int i3 = this.d;
        if (i3 <= 0 || (i2 = this.e) <= 0) {
            int a2 = a.a();
            int b2 = a.b();
            if (this == a) {
                int i4 = (a2 * 3) / 2;
                this.d = i4;
                this.b = i4;
                int i5 = (b2 * 3) / 2;
                this.e = i5;
                this.c = i5;
                return;
            }
            if (this.d < 0) {
                this.b = (a2 * 3) / 2;
                this.k = false;
            }
            if (this.e < 0) {
                this.c = (b2 * 3) / 2;
                this.k = false;
            }
            if (imageView != null || this.b > 0 || this.c > 0) {
                int i6 = this.b;
                int i7 = this.c;
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams != null) {
                        if (i6 <= 0) {
                            if (layoutParams.width > 0) {
                                i6 = layoutParams.width;
                                if (this.d <= 0) {
                                    this.d = i6;
                                }
                            } else if (layoutParams.width != -2) {
                                i6 = imageView.getWidth();
                            }
                        }
                        if (i7 <= 0) {
                            if (layoutParams.height > 0) {
                                i7 = layoutParams.height;
                                if (this.e <= 0) {
                                    this.e = i7;
                                }
                            } else if (layoutParams.height != -2) {
                                i7 = imageView.getHeight();
                            }
                        }
                    }
                    if (i6 <= 0) {
                        i6 = a(imageView, "mMaxWidth");
                    }
                    if (i7 <= 0) {
                        i7 = a(imageView, "mMaxHeight");
                    }
                }
                if (i6 > 0) {
                    a2 = i6;
                }
                if (i7 > 0) {
                    b2 = i7;
                }
                this.b = a2;
                this.c = b2;
                return;
            }
            this.b = a2;
            this.c = b2;
            return;
        }
        this.b = i3;
        this.c = i2;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public boolean e() {
        return this.f;
    }

    public int f() {
        return this.g;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.i;
    }

    public boolean i() {
        return this.m;
    }

    public boolean j() {
        return this.j;
    }

    public boolean k() {
        return this.k;
    }

    public Bitmap.Config l() {
        return this.l;
    }

    public Drawable b(ImageView imageView) {
        if (this.p == null && this.n > 0 && imageView != null) {
            try {
                this.p = imageView.getResources().getDrawable(this.n);
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
        }
        return this.p;
    }

    public Drawable c(ImageView imageView) {
        if (this.q == null && this.o > 0 && imageView != null) {
            try {
                this.q = imageView.getResources().getDrawable(this.o);
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
            }
        }
        return this.q;
    }

    public boolean m() {
        return this.u;
    }

    public Animation n() {
        return this.v;
    }

    public ImageView.ScaleType o() {
        return this.s;
    }

    public ImageView.ScaleType p() {
        return this.t;
    }

    public boolean q() {
        return this.r;
    }

    public boolean r() {
        return this.w;
    }

    public o s() {
        return this.x;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (this.b == mVar.b && this.c == mVar.c && this.d == mVar.d && this.e == mVar.e && this.f == mVar.f && this.g == mVar.g && this.h == mVar.h && this.i == mVar.i && this.j == mVar.j && this.k == mVar.k && this.l == mVar.l) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i2 = ((((((((((((((((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0)) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        Bitmap.Config config = this.l;
        return i2 + (config != null ? config.hashCode() : 0);
    }

    public String toString() {
        return "_" + this.b + "_" + this.c + "_" + this.d + "_" + this.e + "_" + this.g + "_" + this.l + "_" + (this.f ? 1 : 0) + (this.h ? 1 : 0) + (this.i ? 1 : 0) + (this.j ? 1 : 0) + (this.k ? 1 : 0);
    }

    private static int a(ImageView imageView, String str) {
        try {
            Field declaredField = ImageView.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            int intValue = ((Integer) declaredField.get(imageView)).intValue();
            if (intValue <= 0 || intValue >= Integer.MAX_VALUE) {
                return 0;
            }
            return intValue;
        } catch (Throwable th) {
            f.c(th.getMessage(), th);
            return 0;
        }
    }
}
