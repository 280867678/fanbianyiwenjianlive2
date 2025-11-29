package com.google.android.material.internal;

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
import com.google.android.material.internal.C4948j;
import p006b.p028g.p032f.C1044a;
import p006b.p028g.p036j.C1074e;
import p006b.p028g.p037k.C1089h;
import p006b.p028g.p038l.C1109e;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.p170m.C2584a;
import p063c.p120j.p121a.p168b.p179v.C2608a;
import p063c.p120j.p121a.p168b.p179v.C2612d;

/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes.dex */
public final class C4922a {

    /* renamed from: a */
    private static final boolean f18992a;

    /* renamed from: b */
    private static final Paint f18993b;

    /* renamed from: A */
    private CharSequence f18994A;

    /* renamed from: B */
    private boolean f18995B;

    /* renamed from: C */
    private boolean f18996C;

    /* renamed from: D */
    private Bitmap f18997D;

    /* renamed from: E */
    private Paint f18998E;

    /* renamed from: F */
    private float f18999F;

    /* renamed from: G */
    private float f19000G;

    /* renamed from: H */
    private int[] f19001H;

    /* renamed from: I */
    private boolean f19002I;

    /* renamed from: J */
    private final TextPaint f19003J;

    /* renamed from: K */
    private final TextPaint f19004K;

    /* renamed from: L */
    private TimeInterpolator f19005L;

    /* renamed from: M */
    private TimeInterpolator f19006M;

    /* renamed from: N */
    private float f19007N;

    /* renamed from: O */
    private float f19008O;

    /* renamed from: P */
    private float f19009P;

    /* renamed from: Q */
    private ColorStateList f19010Q;

    /* renamed from: R */
    private float f19011R;

    /* renamed from: S */
    private float f19012S;

    /* renamed from: T */
    private float f19013T;

    /* renamed from: U */
    private ColorStateList f19014U;

    /* renamed from: V */
    private float f19015V;

    /* renamed from: W */
    private float f19016W;

    /* renamed from: X */
    private StaticLayout f19017X;

    /* renamed from: Y */
    private float f19018Y;

    /* renamed from: Z */
    private float f19019Z;

    /* renamed from: a0 */
    private float f19020a0;

    /* renamed from: b0 */
    private CharSequence f19021b0;

    /* renamed from: c */
    private final View f19022c;

    /* renamed from: d */
    private boolean f19024d;

    /* renamed from: e */
    private float f19025e;

    /* renamed from: m */
    private ColorStateList f19033m;

    /* renamed from: n */
    private ColorStateList f19034n;

    /* renamed from: o */
    private float f19035o;

    /* renamed from: p */
    private float f19036p;

    /* renamed from: q */
    private float f19037q;

    /* renamed from: r */
    private float f19038r;

    /* renamed from: s */
    private float f19039s;

    /* renamed from: t */
    private float f19040t;

    /* renamed from: u */
    private Typeface f19041u;

    /* renamed from: v */
    private Typeface f19042v;

    /* renamed from: w */
    private Typeface f19043w;

    /* renamed from: x */
    private C2608a f19044x;

    /* renamed from: y */
    private C2608a f19045y;

    /* renamed from: z */
    private CharSequence f19046z;

    /* renamed from: i */
    private int f19029i = 16;

    /* renamed from: j */
    private int f19030j = 16;

    /* renamed from: k */
    private float f19031k = 15.0f;

    /* renamed from: l */
    private float f19032l = 15.0f;

    /* renamed from: c0 */
    private int f19023c0 = 1;

    /* renamed from: g */
    private final Rect f19027g = new Rect();

    /* renamed from: f */
    private final Rect f19026f = new Rect();

    /* renamed from: h */
    private final RectF f19028h = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.a$a */
    /* loaded from: classes.dex */
    public class C4923a implements C2608a.AbstractC2609a {
        C4923a() {
        }

        @Override // p063c.p120j.p121a.p168b.p179v.C2608a.AbstractC2609a
        /* renamed from: a */
        public void mo10313a(Typeface typeface) {
            C4922a.this.m10359S(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.a$b */
    /* loaded from: classes.dex */
    class C4924b implements C2608a.AbstractC2609a {
        C4924b() {
        }

        @Override // p063c.p120j.p121a.p168b.p179v.C2608a.AbstractC2609a
        /* renamed from: a */
        public void mo10313a(Typeface typeface) {
            C4922a.this.m10348b0(typeface);
        }
    }

    static {
        f18992a = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        f18993b = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            paint.setColor(-65281);
        }
    }

    public C4922a(View view) {
        this.f19022c = view;
        TextPaint textPaint = new TextPaint(129);
        this.f19003J = textPaint;
        this.f19004K = new TextPaint(textPaint);
    }

    /* renamed from: C */
    private void m10375C(TextPaint textPaint) {
        textPaint.setTextSize(this.f19032l);
        textPaint.setTypeface(this.f19041u);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f19015V);
        }
    }

    /* renamed from: D */
    private void m10374D(TextPaint textPaint) {
        textPaint.setTextSize(this.f19031k);
        textPaint.setTypeface(this.f19042v);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f19016W);
        }
    }

    /* renamed from: E */
    private void m10373E(float f) {
        this.f19028h.left = m10369I(this.f19026f.left, this.f19027g.left, f, this.f19005L);
        this.f19028h.top = m10369I(this.f19035o, this.f19036p, f, this.f19005L);
        this.f19028h.right = m10369I(this.f19026f.right, this.f19027g.right, f, this.f19005L);
        this.f19028h.bottom = m10369I(this.f19026f.bottom, this.f19027g.bottom, f, this.f19005L);
    }

    /* renamed from: F */
    private static boolean m10372F(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: G */
    private boolean m10371G() {
        return C1158w.m22644B(this.f19022c) == 1;
    }

    /* renamed from: I */
    private static float m10369I(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C2584a.m17778a(f, f2, f3);
    }

    /* renamed from: L */
    private static boolean m10366L(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* renamed from: P */
    private void m10362P(float f) {
        this.f19018Y = f;
        C1158w.m22594d0(this.f19022c);
    }

    /* renamed from: T */
    private boolean m10358T(Typeface typeface) {
        C2608a c2608a = this.f19045y;
        if (c2608a != null) {
            c2608a.m17659c();
        }
        if (this.f19041u != typeface) {
            this.f19041u = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: X */
    private void m10354X(float f) {
        this.f19019Z = f;
        C1158w.m22594d0(this.f19022c);
    }

    /* renamed from: a */
    private static int m10351a(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10349b() {
        float f;
        int i;
        float centerX;
        StaticLayout staticLayout;
        float measureText;
        StaticLayout staticLayout2;
        StaticLayout staticLayout3;
        int i2;
        int i3;
        float centerX2;
        float f2;
        StaticLayout staticLayout4;
        float f3 = this.f19000G;
        m10339g(this.f19032l);
        CharSequence charSequence = this.f18994A;
        if (charSequence != null && (staticLayout4 = this.f19017X) != null) {
            this.f19021b0 = TextUtils.ellipsize(charSequence, this.f19003J, staticLayout4.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f19021b0;
        float f4 = 0.0f;
        float measureText2 = charSequence2 != null ? this.f19003J.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int m22842b = C1109e.m22842b(this.f19030j, this.f18995B ? 1 : 0);
        int i4 = m22842b & 112;
        if (i4 == 48) {
            f = this.f19027g.top;
        } else if (i4 != 80) {
            this.f19036p = this.f19027g.centerY() - ((this.f19003J.descent() - this.f19003J.ascent()) / 2.0f);
            i = m22842b & 8388615;
            if (i != 1) {
                centerX = this.f19027g.centerX();
                measureText2 /= 2.0f;
            } else if (i != 5) {
                this.f19038r = this.f19027g.left;
                m10339g(this.f19031k);
                float height = this.f19017X != null ? staticLayout.getHeight() : 0.0f;
                CharSequence charSequence3 = this.f18994A;
                measureText = charSequence3 != null ? this.f19003J.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout2 = this.f19017X;
                if (staticLayout2 != null && this.f19023c0 > 1 && !this.f18995B) {
                    measureText = staticLayout2.getWidth();
                }
                staticLayout3 = this.f19017X;
                if (staticLayout3 != null) {
                    f4 = staticLayout3.getLineLeft(0);
                }
                this.f19020a0 = f4;
                int m22842b2 = C1109e.m22842b(this.f19029i, this.f18995B ? 1 : 0);
                i2 = m22842b2 & 112;
                if (i2 != 48) {
                    this.f19035o = i2 != 80 ? this.f19026f.centerY() - (height / 2.0f) : (this.f19026f.bottom - height) + this.f19003J.descent();
                } else {
                    this.f19035o = this.f19026f.top;
                }
                i3 = m22842b2 & 8388615;
                if (i3 == 1) {
                    centerX2 = this.f19026f.centerX();
                    measureText /= 2.0f;
                } else if (i3 != 5) {
                    f2 = this.f19026f.left;
                    this.f19037q = f2;
                    m10337h();
                    m10342e0(f3);
                } else {
                    centerX2 = this.f19026f.right;
                }
                f2 = centerX2 - measureText;
                this.f19037q = f2;
                m10337h();
                m10342e0(f3);
            } else {
                centerX = this.f19027g.right;
            }
            this.f19038r = centerX - measureText2;
            m10339g(this.f19031k);
            if (this.f19017X != null) {
            }
            CharSequence charSequence32 = this.f18994A;
            if (charSequence32 != null) {
            }
            staticLayout2 = this.f19017X;
            if (staticLayout2 != null) {
                measureText = staticLayout2.getWidth();
            }
            staticLayout3 = this.f19017X;
            if (staticLayout3 != null) {
            }
            this.f19020a0 = f4;
            int m22842b22 = C1109e.m22842b(this.f19029i, this.f18995B ? 1 : 0);
            i2 = m22842b22 & 112;
            if (i2 != 48) {
            }
            i3 = m22842b22 & 8388615;
            if (i3 == 1) {
            }
            f2 = centerX2 - measureText;
            this.f19037q = f2;
            m10337h();
            m10342e0(f3);
        } else {
            f = this.f19027g.bottom + this.f19003J.ascent();
        }
        this.f19036p = f;
        i = m22842b & 8388615;
        if (i != 1) {
        }
        this.f19038r = centerX - measureText2;
        m10339g(this.f19031k);
        if (this.f19017X != null) {
        }
        CharSequence charSequence322 = this.f18994A;
        if (charSequence322 != null) {
        }
        staticLayout2 = this.f19017X;
        if (staticLayout2 != null) {
        }
        staticLayout3 = this.f19017X;
        if (staticLayout3 != null) {
        }
        this.f19020a0 = f4;
        int m22842b222 = C1109e.m22842b(this.f19029i, this.f18995B ? 1 : 0);
        i2 = m22842b222 & 112;
        if (i2 != 48) {
        }
        i3 = m22842b222 & 8388615;
        if (i3 == 1) {
        }
        f2 = centerX2 - measureText;
        this.f19037q = f2;
        m10337h();
        m10342e0(f3);
    }

    /* renamed from: c0 */
    private boolean m10346c0(Typeface typeface) {
        C2608a c2608a = this.f19044x;
        if (c2608a != null) {
            c2608a.m17659c();
        }
        if (this.f19042v != typeface) {
            this.f19042v = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private void m10345d() {
        m10341f(this.f19025e);
    }

    /* renamed from: e */
    private boolean m10343e(CharSequence charSequence) {
        return (m10371G() ? C1074e.f5613d : C1074e.f5612c).mo22908a(charSequence, 0, charSequence.length());
    }

    /* renamed from: e0 */
    private void m10342e0(float f) {
        m10339g(f);
        boolean z = f18992a && this.f18999F != 1.0f;
        this.f18996C = z;
        if (z) {
            m10329l();
        }
        C1158w.m22594d0(this.f19022c);
    }

    /* renamed from: f */
    private void m10341f(float f) {
        TextPaint textPaint;
        int m10320t;
        m10373E(f);
        this.f19039s = m10369I(this.f19037q, this.f19038r, f, this.f19005L);
        this.f19040t = m10369I(this.f19035o, this.f19036p, f, this.f19005L);
        m10342e0(m10369I(this.f19031k, this.f19032l, f, this.f19006M));
        TimeInterpolator timeInterpolator = C2584a.f11759b;
        m10362P(1.0f - m10369I(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        m10354X(m10369I(1.0f, 0.0f, f, timeInterpolator));
        if (this.f19034n != this.f19033m) {
            textPaint = this.f19003J;
            m10320t = m10351a(m10318v(), m10320t(), f);
        } else {
            textPaint = this.f19003J;
            m10320t = m10320t();
        }
        textPaint.setColor(m10320t);
        if (Build.VERSION.SDK_INT >= 21) {
            float f2 = this.f19015V;
            float f3 = this.f19016W;
            if (f2 != f3) {
                this.f19003J.setLetterSpacing(m10369I(f3, f2, f, timeInterpolator));
            } else {
                this.f19003J.setLetterSpacing(f2);
            }
        }
        this.f19003J.setShadowLayer(m10369I(this.f19011R, this.f19007N, f, null), m10369I(this.f19012S, this.f19008O, f, null), m10369I(this.f19013T, this.f19009P, f, null), m10351a(m10319u(this.f19014U), m10319u(this.f19010Q), f));
        C1158w.m22594d0(this.f19022c);
    }

    /* renamed from: g */
    private void m10339g(float f) {
        boolean z;
        float f2;
        boolean z2;
        if (this.f19046z == null) {
            return;
        }
        float width = this.f19027g.width();
        float width2 = this.f19026f.width();
        boolean z3 = false;
        int i = 1;
        if (m10372F(f, this.f19032l)) {
            f2 = this.f19032l;
            this.f18999F = 1.0f;
            Typeface typeface = this.f19043w;
            Typeface typeface2 = this.f19041u;
            if (typeface != typeface2) {
                this.f19043w = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f3 = this.f19031k;
            Typeface typeface3 = this.f19043w;
            Typeface typeface4 = this.f19042v;
            if (typeface3 != typeface4) {
                this.f19043w = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (m10372F(f, f3)) {
                this.f18999F = 1.0f;
            } else {
                this.f18999F = f / this.f19031k;
            }
            float f4 = this.f19032l / this.f19031k;
            width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            f2 = f3;
            z2 = z;
        }
        if (width > 0.0f) {
            z2 = this.f19000G != f2 || this.f19002I || z2;
            this.f19000G = f2;
            this.f19002I = false;
        }
        if (this.f18994A != null && !z2) {
            return;
        }
        this.f19003J.setTextSize(this.f19000G);
        this.f19003J.setTypeface(this.f19043w);
        TextPaint textPaint = this.f19003J;
        if (this.f18999F != 1.0f) {
            z3 = true;
        }
        textPaint.setLinearText(z3);
        this.f18995B = m10343e(this.f19046z);
        if (m10328l0()) {
            i = this.f19023c0;
        }
        StaticLayout m10335i = m10335i(i, width, this.f18995B);
        this.f19017X = m10335i;
        this.f18994A = m10335i.getText();
    }

    /* renamed from: h */
    private void m10337h() {
        Bitmap bitmap = this.f18997D;
        if (bitmap != null) {
            bitmap.recycle();
            this.f18997D = null;
        }
    }

    /* renamed from: i */
    private StaticLayout m10335i(int i, float f, boolean z) {
        StaticLayout staticLayout;
        try {
            staticLayout = C4948j.m10244c(this.f19046z, this.f19003J, (int) f).m10242e(TextUtils.TruncateAt.END).m10240g(z).m10243d(Layout.Alignment.ALIGN_NORMAL).m10241f(false).m10239h(i).m10246a();
        } catch (C4948j.C4949a e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayout = null;
        }
        return (StaticLayout) C1089h.m22896c(staticLayout);
    }

    /* renamed from: k */
    private void m10331k(Canvas canvas, float f, float f2) {
        int alpha = this.f19003J.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.f19003J.setAlpha((int) (this.f19019Z * f3));
        this.f19017X.draw(canvas);
        this.f19003J.setAlpha((int) (this.f19018Y * f3));
        int lineBaseline = this.f19017X.getLineBaseline(0);
        CharSequence charSequence = this.f19021b0;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.f19003J);
        String trim = this.f19021b0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.f19003J.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f19017X.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.f19003J);
    }

    /* renamed from: l */
    private void m10329l() {
        if (this.f18997D != null || this.f19026f.isEmpty() || TextUtils.isEmpty(this.f18994A)) {
            return;
        }
        m10341f(0.0f);
        int width = this.f19017X.getWidth();
        int height = this.f19017X.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f18997D = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f19017X.draw(new Canvas(this.f18997D));
        if (this.f18998E != null) {
            return;
        }
        this.f18998E = new Paint(3);
    }

    /* renamed from: l0 */
    private boolean m10328l0() {
        return this.f19023c0 > 1 && !this.f18995B && !this.f18996C;
    }

    /* renamed from: q */
    private float m10323q(int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) - (m10347c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18995B ? this.f19027g.left : this.f19027g.right - m10347c() : this.f18995B ? this.f19027g.right - m10347c() : this.f19027g.left;
    }

    /* renamed from: r */
    private float m10322r(RectF rectF, int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) + (m10347c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18995B ? rectF.left + m10347c() : this.f19027g.right : this.f18995B ? this.f19027g.right : rectF.left + m10347c();
    }

    /* renamed from: u */
    private int m10319u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f19001H;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: v */
    private int m10318v() {
        return m10319u(this.f19033m);
    }

    /* renamed from: A */
    public int m10377A() {
        return this.f19023c0;
    }

    /* renamed from: B */
    public CharSequence m10376B() {
        return this.f19046z;
    }

    /* renamed from: H */
    public final boolean m10370H() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f19034n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f19033m) != null && colorStateList.isStateful());
    }

    /* renamed from: J */
    void m10368J() {
        this.f19024d = this.f19027g.width() > 0 && this.f19027g.height() > 0 && this.f19026f.width() > 0 && this.f19026f.height() > 0;
    }

    /* renamed from: K */
    public void m10367K() {
        if (this.f19022c.getHeight() <= 0 || this.f19022c.getWidth() <= 0) {
            return;
        }
        m10349b();
        m10345d();
    }

    /* renamed from: M */
    public void m10365M(int i, int i2, int i3, int i4) {
        if (!m10366L(this.f19027g, i, i2, i3, i4)) {
            this.f19027g.set(i, i2, i3, i4);
            this.f19002I = true;
            m10368J();
        }
    }

    /* renamed from: N */
    public void m10364N(Rect rect) {
        m10365M(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: O */
    public void m10363O(int i) {
        C2612d c2612d = new C2612d(this.f19022c.getContext(), i);
        ColorStateList colorStateList = c2612d.f11829a;
        if (colorStateList != null) {
            this.f19034n = colorStateList;
        }
        float f = c2612d.f11842n;
        if (f != 0.0f) {
            this.f19032l = f;
        }
        ColorStateList colorStateList2 = c2612d.f11832d;
        if (colorStateList2 != null) {
            this.f19010Q = colorStateList2;
        }
        this.f19008O = c2612d.f11837i;
        this.f19009P = c2612d.f11838j;
        this.f19007N = c2612d.f11839k;
        this.f19015V = c2612d.f11841m;
        C2608a c2608a = this.f19045y;
        if (c2608a != null) {
            c2608a.m17659c();
        }
        this.f19045y = new C2608a(new C4923a(), c2612d.m17641e());
        c2612d.m17638h(this.f19022c.getContext(), this.f19045y);
        m10367K();
    }

    /* renamed from: Q */
    public void m10361Q(ColorStateList colorStateList) {
        if (this.f19034n != colorStateList) {
            this.f19034n = colorStateList;
            m10367K();
        }
    }

    /* renamed from: R */
    public void m10360R(int i) {
        if (this.f19030j != i) {
            this.f19030j = i;
            m10367K();
        }
    }

    /* renamed from: S */
    public void m10359S(Typeface typeface) {
        if (m10358T(typeface)) {
            m10367K();
        }
    }

    /* renamed from: U */
    public void m10357U(int i, int i2, int i3, int i4) {
        if (!m10366L(this.f19026f, i, i2, i3, i4)) {
            this.f19026f.set(i, i2, i3, i4);
            this.f19002I = true;
            m10368J();
        }
    }

    /* renamed from: V */
    public void m10356V(Rect rect) {
        m10357U(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: W */
    public void m10355W(int i) {
        C2612d c2612d = new C2612d(this.f19022c.getContext(), i);
        ColorStateList colorStateList = c2612d.f11829a;
        if (colorStateList != null) {
            this.f19033m = colorStateList;
        }
        float f = c2612d.f11842n;
        if (f != 0.0f) {
            this.f19031k = f;
        }
        ColorStateList colorStateList2 = c2612d.f11832d;
        if (colorStateList2 != null) {
            this.f19014U = colorStateList2;
        }
        this.f19012S = c2612d.f11837i;
        this.f19013T = c2612d.f11838j;
        this.f19011R = c2612d.f11839k;
        this.f19016W = c2612d.f11841m;
        C2608a c2608a = this.f19044x;
        if (c2608a != null) {
            c2608a.m17659c();
        }
        this.f19044x = new C2608a(new C4924b(), c2612d.m17641e());
        c2612d.m17638h(this.f19022c.getContext(), this.f19044x);
        m10367K();
    }

    /* renamed from: Y */
    public void m10353Y(ColorStateList colorStateList) {
        if (this.f19033m != colorStateList) {
            this.f19033m = colorStateList;
            m10367K();
        }
    }

    /* renamed from: Z */
    public void m10352Z(int i) {
        if (this.f19029i != i) {
            this.f19029i = i;
            m10367K();
        }
    }

    /* renamed from: a0 */
    public void m10350a0(float f) {
        if (this.f19031k != f) {
            this.f19031k = f;
            m10367K();
        }
    }

    /* renamed from: b0 */
    public void m10348b0(Typeface typeface) {
        if (m10346c0(typeface)) {
            m10367K();
        }
    }

    /* renamed from: c */
    public float m10347c() {
        if (this.f19046z == null) {
            return 0.0f;
        }
        m10375C(this.f19004K);
        TextPaint textPaint = this.f19004K;
        CharSequence charSequence = this.f19046z;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d0 */
    public void m10344d0(float f) {
        float m22993a = C1044a.m22993a(f, 0.0f, 1.0f);
        if (m22993a != this.f19025e) {
            this.f19025e = m22993a;
            m10345d();
        }
    }

    /* renamed from: f0 */
    public void m10340f0(int i) {
        if (i != this.f19023c0) {
            this.f19023c0 = i;
            m10337h();
            m10367K();
        }
    }

    /* renamed from: g0 */
    public void m10338g0(TimeInterpolator timeInterpolator) {
        this.f19005L = timeInterpolator;
        m10367K();
    }

    /* renamed from: h0 */
    public final boolean m10336h0(int[] iArr) {
        this.f19001H = iArr;
        if (m10370H()) {
            m10367K();
            return true;
        }
        return false;
    }

    /* renamed from: i0 */
    public void m10334i0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f19046z, charSequence)) {
            this.f19046z = charSequence;
            this.f18994A = null;
            m10337h();
            m10367K();
        }
    }

    /* renamed from: j */
    public void m10333j(Canvas canvas) {
        int save = canvas.save();
        if (this.f18994A == null || !this.f19024d) {
            return;
        }
        boolean z = false;
        float lineLeft = (this.f19039s + this.f19017X.getLineLeft(0)) - (this.f19020a0 * 2.0f);
        this.f19003J.setTextSize(this.f19000G);
        float f = this.f19039s;
        float f2 = this.f19040t;
        if (this.f18996C && this.f18997D != null) {
            z = true;
        }
        float f3 = this.f18999F;
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.f18997D, f, f2, this.f18998E);
            canvas.restoreToCount(save);
            return;
        }
        if (m10328l0()) {
            m10331k(canvas, lineLeft, f2);
        } else {
            canvas.translate(f, f2);
            this.f19017X.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: j0 */
    public void m10332j0(TimeInterpolator timeInterpolator) {
        this.f19006M = timeInterpolator;
        m10367K();
    }

    /* renamed from: k0 */
    public void m10330k0(Typeface typeface) {
        boolean m10358T = m10358T(typeface);
        boolean m10346c0 = m10346c0(typeface);
        if (m10358T || m10346c0) {
            m10367K();
        }
    }

    /* renamed from: m */
    public void m10327m(RectF rectF, int i, int i2) {
        this.f18995B = m10343e(this.f19046z);
        rectF.left = m10323q(i, i2);
        rectF.top = this.f19027g.top;
        rectF.right = m10322r(rectF, i, i2);
        rectF.bottom = this.f19027g.top + m10324p();
    }

    /* renamed from: n */
    public ColorStateList m10326n() {
        return this.f19034n;
    }

    /* renamed from: o */
    public int m10325o() {
        return this.f19030j;
    }

    /* renamed from: p */
    public float m10324p() {
        m10375C(this.f19004K);
        return -this.f19004K.ascent();
    }

    /* renamed from: s */
    public Typeface m10321s() {
        Typeface typeface = this.f19041u;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: t */
    public int m10320t() {
        return m10319u(this.f19034n);
    }

    /* renamed from: w */
    public int m10317w() {
        return this.f19029i;
    }

    /* renamed from: x */
    public float m10316x() {
        m10374D(this.f19004K);
        return -this.f19004K.ascent();
    }

    /* renamed from: y */
    public Typeface m10315y() {
        Typeface typeface = this.f19042v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: z */
    public float m10314z() {
        return this.f19025e;
    }
}
