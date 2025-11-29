package b.b.a.a.r;

import a.h.h.d;
import a.h.j.m;
import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import b.b.a.a.r.m;
import b.b.a.a.u.a;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class c {
    public static final boolean T;
    public Bitmap A;
    public Paint B;
    public float C;
    public float D;
    public int[] E;
    public boolean F;
    public final TextPaint G;
    public final TextPaint H;
    public TimeInterpolator I;
    public TimeInterpolator J;
    public float K;
    public float L;
    public float M;
    public ColorStateList N;
    public StaticLayout O;
    public float P;
    public float Q;
    public float R;
    public CharSequence S;

    /* renamed from: a  reason: collision with root package name */
    public final View f2237a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2238b;

    /* renamed from: c  reason: collision with root package name */
    public float f2239c;
    public ColorStateList k;
    public ColorStateList l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public Typeface s;
    public Typeface t;
    public Typeface u;
    public a v;
    public CharSequence w;
    public CharSequence x;
    public boolean y;
    public boolean z;

    /* renamed from: g  reason: collision with root package name */
    public int f2243g = 16;
    public int h = 16;
    public float i = 15.0f;
    public float j = 15.0f;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f2241e = new Rect();

    /* renamed from: d  reason: collision with root package name */
    public final Rect f2240d = new Rect();

    /* renamed from: f  reason: collision with root package name */
    public final RectF f2242f = new RectF();

    static {
        T = Build.VERSION.SDK_INT < 18;
    }

    public c(View view) {
        this.f2237a = view;
        TextPaint textPaint = new TextPaint(129);
        this.G = textPaint;
        this.H = new TextPaint(textPaint);
    }

    public static int a(int i, int i2, float f2) {
        float f3 = 1.0f - f2;
        return Color.argb((int) ((Color.alpha(i2) * f2) + (Color.alpha(i) * f3)), (int) ((Color.red(i2) * f2) + (Color.red(i) * f3)), (int) ((Color.green(i2) * f2) + (Color.green(i) * f3)), (int) ((Color.blue(i2) * f2) + (Color.blue(i) * f3)));
    }

    public static float i(float f2, float f3, float f4, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f4 = timeInterpolator.getInterpolation(f4);
        }
        TimeInterpolator timeInterpolator2 = b.b.a.a.c.a.f2029a;
        return ((f3 - f2) * f4) + f2;
    }

    public static boolean l(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    public float b() {
        if (this.w == null) {
            return 0.0f;
        }
        TextPaint textPaint = this.H;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        TextPaint textPaint2 = this.H;
        CharSequence charSequence = this.w;
        return textPaint2.measureText(charSequence, 0, charSequence.length());
    }

    public final boolean c(CharSequence charSequence) {
        View view = this.f2237a;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        boolean z = true;
        if (view.getLayoutDirection() != 1) {
            z = false;
        }
        return ((d.c) (z ? d.f881d : d.f880c)).b(charSequence, 0, charSequence.length());
    }

    public final void d(float f2) {
        int i;
        TextPaint textPaint;
        this.f2242f.left = i(this.f2240d.left, this.f2241e.left, f2, this.I);
        this.f2242f.top = i(this.m, this.n, f2, this.I);
        this.f2242f.right = i(this.f2240d.right, this.f2241e.right, f2, this.I);
        this.f2242f.bottom = i(this.f2240d.bottom, this.f2241e.bottom, f2, this.I);
        this.q = i(this.o, this.p, f2, this.I);
        this.r = i(this.m, this.n, f2, this.I);
        p(i(this.i, this.j, f2, this.J));
        TimeInterpolator timeInterpolator = b.b.a.a.c.a.f2030b;
        this.P = 1.0f - i(0.0f, 1.0f, 1.0f - f2, timeInterpolator);
        View view = this.f2237a;
        WeakHashMap<View, String> weakHashMap = m.f910a;
        view.postInvalidateOnAnimation();
        this.Q = i(1.0f, 0.0f, f2, timeInterpolator);
        this.f2237a.postInvalidateOnAnimation();
        ColorStateList colorStateList = this.l;
        ColorStateList colorStateList2 = this.k;
        if (colorStateList != colorStateList2) {
            textPaint = this.G;
            i = a(h(colorStateList2), g(), f2);
        } else {
            textPaint = this.G;
            i = g();
        }
        textPaint.setColor(i);
        this.G.setShadowLayer(i(0.0f, this.K, f2, null), i(0.0f, this.L, f2, null), i(0.0f, this.M, f2, null), a(h(null), h(this.N), f2));
        this.f2237a.postInvalidateOnAnimation();
    }

    public final void e(float f2) {
        float f3;
        boolean z;
        StaticLayout staticLayout;
        if (this.w != null) {
            float width = this.f2241e.width();
            float width2 = this.f2240d.width();
            if (Math.abs(f2 - this.j) < 0.001f) {
                f3 = this.j;
                this.C = 1.0f;
                Typeface typeface = this.u;
                Typeface typeface2 = this.s;
                if (typeface != typeface2) {
                    this.u = typeface2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                float f4 = this.i;
                Typeface typeface3 = this.u;
                Typeface typeface4 = this.t;
                if (typeface3 != typeface4) {
                    this.u = typeface4;
                    z = true;
                } else {
                    z = false;
                }
                if (Math.abs(f2 - f4) < 0.001f) {
                    this.C = 1.0f;
                } else {
                    this.C = f2 / this.i;
                }
                float f5 = this.j / this.i;
                width = width2 * f5 > width ? Math.min(width / f5, width2) : width2;
                f3 = f4;
            }
            if (width > 0.0f) {
                z = this.D != f3 || this.F || z;
                this.D = f3;
                this.F = false;
            }
            if (this.x == null || z) {
                this.G.setTextSize(this.D);
                this.G.setTypeface(this.u);
                this.G.setLinearText(this.C != 1.0f);
                boolean c2 = c(this.w);
                this.y = c2;
                try {
                    m mVar = new m(this.w, this.G, (int) width);
                    mVar.i = TextUtils.TruncateAt.END;
                    mVar.h = c2;
                    mVar.f2283e = Layout.Alignment.ALIGN_NORMAL;
                    mVar.f2285g = false;
                    mVar.f2284f = 1;
                    staticLayout = mVar.a();
                } catch (m.a e2) {
                    Log.e("CollapsingTextHelper", e2.getCause().getMessage(), e2);
                    staticLayout = null;
                }
                staticLayout.getClass();
                this.O = staticLayout;
                this.x = staticLayout.getText();
            }
        }
    }

    public float f() {
        TextPaint textPaint = this.H;
        textPaint.setTextSize(this.j);
        textPaint.setTypeface(this.s);
        return -this.H.ascent();
    }

    public int g() {
        return h(this.l);
    }

    public final int h(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.E;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    public void j() {
        this.f2238b = this.f2241e.width() > 0 && this.f2241e.height() > 0 && this.f2240d.width() > 0 && this.f2240d.height() > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.a.a.r.c.k():void");
    }

    public void m(ColorStateList colorStateList) {
        if (this.l != colorStateList) {
            this.l = colorStateList;
            k();
        }
    }

    public void n(int i) {
        if (this.h != i) {
            this.h = i;
            k();
        }
    }

    public void o(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 != this.f2239c) {
            this.f2239c = f2;
            d(f2);
        }
    }

    public final void p(float f2) {
        e(f2);
        boolean z = T && this.C != 1.0f;
        this.z = z;
        if (z && this.A == null && !this.f2240d.isEmpty() && !TextUtils.isEmpty(this.x)) {
            d(0.0f);
            int width = this.O.getWidth();
            int height = this.O.getHeight();
            if (width > 0 && height > 0) {
                this.A = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.O.draw(new Canvas(this.A));
                if (this.B == null) {
                    this.B = new Paint(3);
                }
            }
        }
        View view = this.f2237a;
        WeakHashMap<View, String> weakHashMap = a.h.j.m.f910a;
        view.postInvalidateOnAnimation();
    }

    public void q(Typeface typeface) {
        boolean z;
        a aVar = this.v;
        boolean z2 = true;
        if (aVar != null) {
            aVar.f2309c = true;
        }
        if (this.s != typeface) {
            this.s = typeface;
            z = true;
        } else {
            z = false;
        }
        if (this.t != typeface) {
            this.t = typeface;
        } else {
            z2 = false;
        }
        if (z || z2) {
            k();
        }
    }
}
