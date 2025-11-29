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
import com.google.android.material.internal.C4875j;
import p006b.p028g.p032f.C1036a;
import p006b.p028g.p036j.C1066e;
import p006b.p028g.p037k.C1081h;
import p006b.p028g.p038l.C1101e;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.p168m.C2560a;
import p063c.p118i.p119a.p166b.p177v.C2584a;
import p063c.p118i.p119a.p166b.p177v.C2588d;

/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes.dex */
public final class C4849a {

    /* renamed from: a */
    private static final boolean f18819a;

    /* renamed from: b */
    private static final Paint f18820b;

    /* renamed from: A */
    private CharSequence f18821A;

    /* renamed from: B */
    private boolean f18822B;

    /* renamed from: C */
    private boolean f18823C;

    /* renamed from: D */
    private Bitmap f18824D;

    /* renamed from: E */
    private Paint f18825E;

    /* renamed from: F */
    private float f18826F;

    /* renamed from: G */
    private float f18827G;

    /* renamed from: H */
    private int[] f18828H;

    /* renamed from: I */
    private boolean f18829I;

    /* renamed from: J */
    private final TextPaint f18830J;

    /* renamed from: K */
    private final TextPaint f18831K;

    /* renamed from: L */
    private TimeInterpolator f18832L;

    /* renamed from: M */
    private TimeInterpolator f18833M;

    /* renamed from: N */
    private float f18834N;

    /* renamed from: O */
    private float f18835O;

    /* renamed from: P */
    private float f18836P;

    /* renamed from: Q */
    private ColorStateList f18837Q;

    /* renamed from: R */
    private float f18838R;

    /* renamed from: S */
    private float f18839S;

    /* renamed from: T */
    private float f18840T;

    /* renamed from: U */
    private ColorStateList f18841U;

    /* renamed from: V */
    private float f18842V;

    /* renamed from: W */
    private float f18843W;

    /* renamed from: X */
    private StaticLayout f18844X;

    /* renamed from: Y */
    private float f18845Y;

    /* renamed from: Z */
    private float f18846Z;

    /* renamed from: a0 */
    private float f18847a0;

    /* renamed from: b0 */
    private CharSequence f18848b0;

    /* renamed from: c */
    private final View f18849c;

    /* renamed from: d */
    private boolean f18851d;

    /* renamed from: e */
    private float f18852e;

    /* renamed from: m */
    private ColorStateList f18860m;

    /* renamed from: n */
    private ColorStateList f18861n;

    /* renamed from: o */
    private float f18862o;

    /* renamed from: p */
    private float f18863p;

    /* renamed from: q */
    private float f18864q;

    /* renamed from: r */
    private float f18865r;

    /* renamed from: s */
    private float f18866s;

    /* renamed from: t */
    private float f18867t;

    /* renamed from: u */
    private Typeface f18868u;

    /* renamed from: v */
    private Typeface f18869v;

    /* renamed from: w */
    private Typeface f18870w;

    /* renamed from: x */
    private C2584a f18871x;

    /* renamed from: y */
    private C2584a f18872y;

    /* renamed from: z */
    private CharSequence f18873z;

    /* renamed from: i */
    private int f18856i = 16;

    /* renamed from: j */
    private int f18857j = 16;

    /* renamed from: k */
    private float f18858k = 15.0f;

    /* renamed from: l */
    private float f18859l = 15.0f;

    /* renamed from: c0 */
    private int f18850c0 = 1;

    /* renamed from: g */
    private final Rect f18854g = new Rect();

    /* renamed from: f */
    private final Rect f18853f = new Rect();

    /* renamed from: h */
    private final RectF f18855h = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.a$a */
    /* loaded from: classes.dex */
    public class C4850a implements C2584a.AbstractC2585a {
        C4850a() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.C2584a.AbstractC2585a
        /* renamed from: a */
        public void mo9403a(Typeface typeface) {
            C4849a.this.m9449S(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.a$b */
    /* loaded from: classes.dex */
    class C4851b implements C2584a.AbstractC2585a {
        C4851b() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.C2584a.AbstractC2585a
        /* renamed from: a */
        public void mo9403a(Typeface typeface) {
            C4849a.this.m9438b0(typeface);
        }
    }

    static {
        f18819a = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        f18820b = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            paint.setColor(-65281);
        }
    }

    public C4849a(View view) {
        this.f18849c = view;
        TextPaint textPaint = new TextPaint(129);
        this.f18830J = textPaint;
        this.f18831K = new TextPaint(textPaint);
    }

    /* renamed from: C */
    private void m9465C(TextPaint textPaint) {
        textPaint.setTextSize(this.f18859l);
        textPaint.setTypeface(this.f18868u);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f18842V);
        }
    }

    /* renamed from: D */
    private void m9464D(TextPaint textPaint) {
        textPaint.setTextSize(this.f18858k);
        textPaint.setTypeface(this.f18869v);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f18843W);
        }
    }

    /* renamed from: E */
    private void m9463E(float f) {
        this.f18855h.left = m9459I(this.f18853f.left, this.f18854g.left, f, this.f18832L);
        this.f18855h.top = m9459I(this.f18862o, this.f18863p, f, this.f18832L);
        this.f18855h.right = m9459I(this.f18853f.right, this.f18854g.right, f, this.f18832L);
        this.f18855h.bottom = m9459I(this.f18853f.bottom, this.f18854g.bottom, f, this.f18832L);
    }

    /* renamed from: F */
    private static boolean m9462F(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: G */
    private boolean m9461G() {
        return C1150w.m21599B(this.f18849c) == 1;
    }

    /* renamed from: I */
    private static float m9459I(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C2560a.m16771a(f, f2, f3);
    }

    /* renamed from: L */
    private static boolean m9456L(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* renamed from: P */
    private void m9452P(float f) {
        this.f18845Y = f;
        C1150w.m21549d0(this.f18849c);
    }

    /* renamed from: T */
    private boolean m9448T(Typeface typeface) {
        C2584a c2584a = this.f18872y;
        if (c2584a != null) {
            c2584a.m16652c();
        }
        if (this.f18868u != typeface) {
            this.f18868u = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: X */
    private void m9444X(float f) {
        this.f18846Z = f;
        C1150w.m21549d0(this.f18849c);
    }

    /* renamed from: a */
    private static int m9441a(int i, int i2, float f) {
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
    private void m9439b() {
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
        float f3 = this.f18827G;
        m9429g(this.f18859l);
        CharSequence charSequence = this.f18821A;
        if (charSequence != null && (staticLayout4 = this.f18844X) != null) {
            this.f18848b0 = TextUtils.ellipsize(charSequence, this.f18830J, staticLayout4.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f18848b0;
        float f4 = 0.0f;
        float measureText2 = charSequence2 != null ? this.f18830J.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int m21797b = C1101e.m21797b(this.f18857j, this.f18822B ? 1 : 0);
        int i4 = m21797b & 112;
        if (i4 == 48) {
            f = this.f18854g.top;
        } else if (i4 != 80) {
            this.f18863p = this.f18854g.centerY() - ((this.f18830J.descent() - this.f18830J.ascent()) / 2.0f);
            i = m21797b & 8388615;
            if (i != 1) {
                centerX = this.f18854g.centerX();
                measureText2 /= 2.0f;
            } else if (i != 5) {
                this.f18865r = this.f18854g.left;
                m9429g(this.f18858k);
                float height = this.f18844X != null ? staticLayout.getHeight() : 0.0f;
                CharSequence charSequence3 = this.f18821A;
                measureText = charSequence3 != null ? this.f18830J.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout2 = this.f18844X;
                if (staticLayout2 != null && this.f18850c0 > 1 && !this.f18822B) {
                    measureText = staticLayout2.getWidth();
                }
                staticLayout3 = this.f18844X;
                if (staticLayout3 != null) {
                    f4 = staticLayout3.getLineLeft(0);
                }
                this.f18847a0 = f4;
                int m21797b2 = C1101e.m21797b(this.f18856i, this.f18822B ? 1 : 0);
                i2 = m21797b2 & 112;
                if (i2 != 48) {
                    this.f18862o = i2 != 80 ? this.f18853f.centerY() - (height / 2.0f) : (this.f18853f.bottom - height) + this.f18830J.descent();
                } else {
                    this.f18862o = this.f18853f.top;
                }
                i3 = m21797b2 & 8388615;
                if (i3 == 1) {
                    centerX2 = this.f18853f.centerX();
                    measureText /= 2.0f;
                } else if (i3 != 5) {
                    f2 = this.f18853f.left;
                    this.f18864q = f2;
                    m9427h();
                    m9432e0(f3);
                } else {
                    centerX2 = this.f18853f.right;
                }
                f2 = centerX2 - measureText;
                this.f18864q = f2;
                m9427h();
                m9432e0(f3);
            } else {
                centerX = this.f18854g.right;
            }
            this.f18865r = centerX - measureText2;
            m9429g(this.f18858k);
            if (this.f18844X != null) {
            }
            CharSequence charSequence32 = this.f18821A;
            if (charSequence32 != null) {
            }
            staticLayout2 = this.f18844X;
            if (staticLayout2 != null) {
                measureText = staticLayout2.getWidth();
            }
            staticLayout3 = this.f18844X;
            if (staticLayout3 != null) {
            }
            this.f18847a0 = f4;
            int m21797b22 = C1101e.m21797b(this.f18856i, this.f18822B ? 1 : 0);
            i2 = m21797b22 & 112;
            if (i2 != 48) {
            }
            i3 = m21797b22 & 8388615;
            if (i3 == 1) {
            }
            f2 = centerX2 - measureText;
            this.f18864q = f2;
            m9427h();
            m9432e0(f3);
        } else {
            f = this.f18854g.bottom + this.f18830J.ascent();
        }
        this.f18863p = f;
        i = m21797b & 8388615;
        if (i != 1) {
        }
        this.f18865r = centerX - measureText2;
        m9429g(this.f18858k);
        if (this.f18844X != null) {
        }
        CharSequence charSequence322 = this.f18821A;
        if (charSequence322 != null) {
        }
        staticLayout2 = this.f18844X;
        if (staticLayout2 != null) {
        }
        staticLayout3 = this.f18844X;
        if (staticLayout3 != null) {
        }
        this.f18847a0 = f4;
        int m21797b222 = C1101e.m21797b(this.f18856i, this.f18822B ? 1 : 0);
        i2 = m21797b222 & 112;
        if (i2 != 48) {
        }
        i3 = m21797b222 & 8388615;
        if (i3 == 1) {
        }
        f2 = centerX2 - measureText;
        this.f18864q = f2;
        m9427h();
        m9432e0(f3);
    }

    /* renamed from: c0 */
    private boolean m9436c0(Typeface typeface) {
        C2584a c2584a = this.f18871x;
        if (c2584a != null) {
            c2584a.m16652c();
        }
        if (this.f18869v != typeface) {
            this.f18869v = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private void m9435d() {
        m9431f(this.f18852e);
    }

    /* renamed from: e */
    private boolean m9433e(CharSequence charSequence) {
        return (m9461G() ? C1066e.f5628d : C1066e.f5627c).mo21863a(charSequence, 0, charSequence.length());
    }

    /* renamed from: e0 */
    private void m9432e0(float f) {
        m9429g(f);
        boolean z = f18819a && this.f18826F != 1.0f;
        this.f18823C = z;
        if (z) {
            m9419l();
        }
        C1150w.m21549d0(this.f18849c);
    }

    /* renamed from: f */
    private void m9431f(float f) {
        TextPaint textPaint;
        int m9410t;
        m9463E(f);
        this.f18866s = m9459I(this.f18864q, this.f18865r, f, this.f18832L);
        this.f18867t = m9459I(this.f18862o, this.f18863p, f, this.f18832L);
        m9432e0(m9459I(this.f18858k, this.f18859l, f, this.f18833M));
        TimeInterpolator timeInterpolator = C2560a.f11731b;
        m9452P(1.0f - m9459I(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        m9444X(m9459I(1.0f, 0.0f, f, timeInterpolator));
        if (this.f18861n != this.f18860m) {
            textPaint = this.f18830J;
            m9410t = m9441a(m9408v(), m9410t(), f);
        } else {
            textPaint = this.f18830J;
            m9410t = m9410t();
        }
        textPaint.setColor(m9410t);
        if (Build.VERSION.SDK_INT >= 21) {
            float f2 = this.f18842V;
            float f3 = this.f18843W;
            if (f2 != f3) {
                this.f18830J.setLetterSpacing(m9459I(f3, f2, f, timeInterpolator));
            } else {
                this.f18830J.setLetterSpacing(f2);
            }
        }
        this.f18830J.setShadowLayer(m9459I(this.f18838R, this.f18834N, f, null), m9459I(this.f18839S, this.f18835O, f, null), m9459I(this.f18840T, this.f18836P, f, null), m9441a(m9409u(this.f18841U), m9409u(this.f18837Q), f));
        C1150w.m21549d0(this.f18849c);
    }

    /* renamed from: g */
    private void m9429g(float f) {
        boolean z;
        float f2;
        boolean z2;
        if (this.f18873z == null) {
            return;
        }
        float width = this.f18854g.width();
        float width2 = this.f18853f.width();
        boolean z3 = false;
        int i = 1;
        if (m9462F(f, this.f18859l)) {
            f2 = this.f18859l;
            this.f18826F = 1.0f;
            Typeface typeface = this.f18870w;
            Typeface typeface2 = this.f18868u;
            if (typeface != typeface2) {
                this.f18870w = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f3 = this.f18858k;
            Typeface typeface3 = this.f18870w;
            Typeface typeface4 = this.f18869v;
            if (typeface3 != typeface4) {
                this.f18870w = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (m9462F(f, f3)) {
                this.f18826F = 1.0f;
            } else {
                this.f18826F = f / this.f18858k;
            }
            float f4 = this.f18859l / this.f18858k;
            width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            f2 = f3;
            z2 = z;
        }
        if (width > 0.0f) {
            z2 = this.f18827G != f2 || this.f18829I || z2;
            this.f18827G = f2;
            this.f18829I = false;
        }
        if (this.f18821A != null && !z2) {
            return;
        }
        this.f18830J.setTextSize(this.f18827G);
        this.f18830J.setTypeface(this.f18870w);
        TextPaint textPaint = this.f18830J;
        if (this.f18826F != 1.0f) {
            z3 = true;
        }
        textPaint.setLinearText(z3);
        this.f18822B = m9433e(this.f18873z);
        if (m9418l0()) {
            i = this.f18850c0;
        }
        StaticLayout m9425i = m9425i(i, width, this.f18822B);
        this.f18844X = m9425i;
        this.f18821A = m9425i.getText();
    }

    /* renamed from: h */
    private void m9427h() {
        Bitmap bitmap = this.f18824D;
        if (bitmap != null) {
            bitmap.recycle();
            this.f18824D = null;
        }
    }

    /* renamed from: i */
    private StaticLayout m9425i(int i, float f, boolean z) {
        StaticLayout staticLayout;
        try {
            staticLayout = C4875j.m9334c(this.f18873z, this.f18830J, (int) f).m9332e(TextUtils.TruncateAt.END).m9330g(z).m9333d(Layout.Alignment.ALIGN_NORMAL).m9331f(false).m9329h(i).m9336a();
        } catch (C4875j.C4876a e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayout = null;
        }
        return (StaticLayout) C1081h.m21851c(staticLayout);
    }

    /* renamed from: k */
    private void m9421k(Canvas canvas, float f, float f2) {
        int alpha = this.f18830J.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.f18830J.setAlpha((int) (this.f18846Z * f3));
        this.f18844X.draw(canvas);
        this.f18830J.setAlpha((int) (this.f18845Y * f3));
        int lineBaseline = this.f18844X.getLineBaseline(0);
        CharSequence charSequence = this.f18848b0;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.f18830J);
        String trim = this.f18848b0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.f18830J.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f18844X.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.f18830J);
    }

    /* renamed from: l */
    private void m9419l() {
        if (this.f18824D != null || this.f18853f.isEmpty() || TextUtils.isEmpty(this.f18821A)) {
            return;
        }
        m9431f(0.0f);
        int width = this.f18844X.getWidth();
        int height = this.f18844X.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f18824D = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f18844X.draw(new Canvas(this.f18824D));
        if (this.f18825E != null) {
            return;
        }
        this.f18825E = new Paint(3);
    }

    /* renamed from: l0 */
    private boolean m9418l0() {
        return this.f18850c0 > 1 && !this.f18822B && !this.f18823C;
    }

    /* renamed from: q */
    private float m9413q(int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) - (m9437c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18822B ? this.f18854g.left : this.f18854g.right - m9437c() : this.f18822B ? this.f18854g.right - m9437c() : this.f18854g.left;
    }

    /* renamed from: r */
    private float m9412r(RectF rectF, int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) + (m9437c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18822B ? rectF.left + m9437c() : this.f18854g.right : this.f18822B ? this.f18854g.right : rectF.left + m9437c();
    }

    /* renamed from: u */
    private int m9409u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f18828H;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: v */
    private int m9408v() {
        return m9409u(this.f18860m);
    }

    /* renamed from: A */
    public int m9467A() {
        return this.f18850c0;
    }

    /* renamed from: B */
    public CharSequence m9466B() {
        return this.f18873z;
    }

    /* renamed from: H */
    public final boolean m9460H() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f18861n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f18860m) != null && colorStateList.isStateful());
    }

    /* renamed from: J */
    void m9458J() {
        this.f18851d = this.f18854g.width() > 0 && this.f18854g.height() > 0 && this.f18853f.width() > 0 && this.f18853f.height() > 0;
    }

    /* renamed from: K */
    public void m9457K() {
        if (this.f18849c.getHeight() <= 0 || this.f18849c.getWidth() <= 0) {
            return;
        }
        m9439b();
        m9435d();
    }

    /* renamed from: M */
    public void m9455M(int i, int i2, int i3, int i4) {
        if (!m9456L(this.f18854g, i, i2, i3, i4)) {
            this.f18854g.set(i, i2, i3, i4);
            this.f18829I = true;
            m9458J();
        }
    }

    /* renamed from: N */
    public void m9454N(Rect rect) {
        m9455M(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: O */
    public void m9453O(int i) {
        C2588d c2588d = new C2588d(this.f18849c.getContext(), i);
        ColorStateList colorStateList = c2588d.f11801a;
        if (colorStateList != null) {
            this.f18861n = colorStateList;
        }
        float f = c2588d.f11814n;
        if (f != 0.0f) {
            this.f18859l = f;
        }
        ColorStateList colorStateList2 = c2588d.f11804d;
        if (colorStateList2 != null) {
            this.f18837Q = colorStateList2;
        }
        this.f18835O = c2588d.f11809i;
        this.f18836P = c2588d.f11810j;
        this.f18834N = c2588d.f11811k;
        this.f18842V = c2588d.f11813m;
        C2584a c2584a = this.f18872y;
        if (c2584a != null) {
            c2584a.m16652c();
        }
        this.f18872y = new C2584a(new C4850a(), c2588d.m16634e());
        c2588d.m16631h(this.f18849c.getContext(), this.f18872y);
        m9457K();
    }

    /* renamed from: Q */
    public void m9451Q(ColorStateList colorStateList) {
        if (this.f18861n != colorStateList) {
            this.f18861n = colorStateList;
            m9457K();
        }
    }

    /* renamed from: R */
    public void m9450R(int i) {
        if (this.f18857j != i) {
            this.f18857j = i;
            m9457K();
        }
    }

    /* renamed from: S */
    public void m9449S(Typeface typeface) {
        if (m9448T(typeface)) {
            m9457K();
        }
    }

    /* renamed from: U */
    public void m9447U(int i, int i2, int i3, int i4) {
        if (!m9456L(this.f18853f, i, i2, i3, i4)) {
            this.f18853f.set(i, i2, i3, i4);
            this.f18829I = true;
            m9458J();
        }
    }

    /* renamed from: V */
    public void m9446V(Rect rect) {
        m9447U(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: W */
    public void m9445W(int i) {
        C2588d c2588d = new C2588d(this.f18849c.getContext(), i);
        ColorStateList colorStateList = c2588d.f11801a;
        if (colorStateList != null) {
            this.f18860m = colorStateList;
        }
        float f = c2588d.f11814n;
        if (f != 0.0f) {
            this.f18858k = f;
        }
        ColorStateList colorStateList2 = c2588d.f11804d;
        if (colorStateList2 != null) {
            this.f18841U = colorStateList2;
        }
        this.f18839S = c2588d.f11809i;
        this.f18840T = c2588d.f11810j;
        this.f18838R = c2588d.f11811k;
        this.f18843W = c2588d.f11813m;
        C2584a c2584a = this.f18871x;
        if (c2584a != null) {
            c2584a.m16652c();
        }
        this.f18871x = new C2584a(new C4851b(), c2588d.m16634e());
        c2588d.m16631h(this.f18849c.getContext(), this.f18871x);
        m9457K();
    }

    /* renamed from: Y */
    public void m9443Y(ColorStateList colorStateList) {
        if (this.f18860m != colorStateList) {
            this.f18860m = colorStateList;
            m9457K();
        }
    }

    /* renamed from: Z */
    public void m9442Z(int i) {
        if (this.f18856i != i) {
            this.f18856i = i;
            m9457K();
        }
    }

    /* renamed from: a0 */
    public void m9440a0(float f) {
        if (this.f18858k != f) {
            this.f18858k = f;
            m9457K();
        }
    }

    /* renamed from: b0 */
    public void m9438b0(Typeface typeface) {
        if (m9436c0(typeface)) {
            m9457K();
        }
    }

    /* renamed from: c */
    public float m9437c() {
        if (this.f18873z == null) {
            return 0.0f;
        }
        m9465C(this.f18831K);
        TextPaint textPaint = this.f18831K;
        CharSequence charSequence = this.f18873z;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d0 */
    public void m9434d0(float f) {
        float m21948a = C1036a.m21948a(f, 0.0f, 1.0f);
        if (m21948a != this.f18852e) {
            this.f18852e = m21948a;
            m9435d();
        }
    }

    /* renamed from: f0 */
    public void m9430f0(int i) {
        if (i != this.f18850c0) {
            this.f18850c0 = i;
            m9427h();
            m9457K();
        }
    }

    /* renamed from: g0 */
    public void m9428g0(TimeInterpolator timeInterpolator) {
        this.f18832L = timeInterpolator;
        m9457K();
    }

    /* renamed from: h0 */
    public final boolean m9426h0(int[] iArr) {
        this.f18828H = iArr;
        if (m9460H()) {
            m9457K();
            return true;
        }
        return false;
    }

    /* renamed from: i0 */
    public void m9424i0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f18873z, charSequence)) {
            this.f18873z = charSequence;
            this.f18821A = null;
            m9427h();
            m9457K();
        }
    }

    /* renamed from: j */
    public void m9423j(Canvas canvas) {
        int save = canvas.save();
        if (this.f18821A == null || !this.f18851d) {
            return;
        }
        boolean z = false;
        float lineLeft = (this.f18866s + this.f18844X.getLineLeft(0)) - (this.f18847a0 * 2.0f);
        this.f18830J.setTextSize(this.f18827G);
        float f = this.f18866s;
        float f2 = this.f18867t;
        if (this.f18823C && this.f18824D != null) {
            z = true;
        }
        float f3 = this.f18826F;
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.f18824D, f, f2, this.f18825E);
            canvas.restoreToCount(save);
            return;
        }
        if (m9418l0()) {
            m9421k(canvas, lineLeft, f2);
        } else {
            canvas.translate(f, f2);
            this.f18844X.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: j0 */
    public void m9422j0(TimeInterpolator timeInterpolator) {
        this.f18833M = timeInterpolator;
        m9457K();
    }

    /* renamed from: k0 */
    public void m9420k0(Typeface typeface) {
        boolean m9448T = m9448T(typeface);
        boolean m9436c0 = m9436c0(typeface);
        if (m9448T || m9436c0) {
            m9457K();
        }
    }

    /* renamed from: m */
    public void m9417m(RectF rectF, int i, int i2) {
        this.f18822B = m9433e(this.f18873z);
        rectF.left = m9413q(i, i2);
        rectF.top = this.f18854g.top;
        rectF.right = m9412r(rectF, i, i2);
        rectF.bottom = this.f18854g.top + m9414p();
    }

    /* renamed from: n */
    public ColorStateList m9416n() {
        return this.f18861n;
    }

    /* renamed from: o */
    public int m9415o() {
        return this.f18857j;
    }

    /* renamed from: p */
    public float m9414p() {
        m9465C(this.f18831K);
        return -this.f18831K.ascent();
    }

    /* renamed from: s */
    public Typeface m9411s() {
        Typeface typeface = this.f18868u;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: t */
    public int m9410t() {
        return m9409u(this.f18861n);
    }

    /* renamed from: w */
    public int m9407w() {
        return this.f18856i;
    }

    /* renamed from: x */
    public float m9406x() {
        m9464D(this.f18831K);
        return -this.f18831K.ascent();
    }

    /* renamed from: y */
    public Typeface m9405y() {
        Typeface typeface = this.f18869v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: z */
    public float m9404z() {
        return this.f18852e;
    }
}
