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
import com.google.android.material.internal.C4851j;
import p006b.p028g.p032f.C1018a;
import p006b.p028g.p036j.C1048e;
import p006b.p028g.p037k.C1063h;
import p006b.p028g.p038l.C1083e;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.p168m.C2542a;
import p063c.p118i.p119a.p166b.p177v.C2566a;
import p063c.p118i.p119a.p166b.p177v.C2570d;

/* renamed from: com.google.android.material.internal.a */
/* loaded from: classes.dex */
public final class C4825a {

    /* renamed from: a */
    private static final boolean f18806a;

    /* renamed from: b */
    private static final Paint f18807b;

    /* renamed from: A */
    private CharSequence f18808A;

    /* renamed from: B */
    private boolean f18809B;

    /* renamed from: C */
    private boolean f18810C;

    /* renamed from: D */
    private Bitmap f18811D;

    /* renamed from: E */
    private Paint f18812E;

    /* renamed from: F */
    private float f18813F;

    /* renamed from: G */
    private float f18814G;

    /* renamed from: H */
    private int[] f18815H;

    /* renamed from: I */
    private boolean f18816I;

    /* renamed from: J */
    private final TextPaint f18817J;

    /* renamed from: K */
    private final TextPaint f18818K;

    /* renamed from: L */
    private TimeInterpolator f18819L;

    /* renamed from: M */
    private TimeInterpolator f18820M;

    /* renamed from: N */
    private float f18821N;

    /* renamed from: O */
    private float f18822O;

    /* renamed from: P */
    private float f18823P;

    /* renamed from: Q */
    private ColorStateList f18824Q;

    /* renamed from: R */
    private float f18825R;

    /* renamed from: S */
    private float f18826S;

    /* renamed from: T */
    private float f18827T;

    /* renamed from: U */
    private ColorStateList f18828U;

    /* renamed from: V */
    private float f18829V;

    /* renamed from: W */
    private float f18830W;

    /* renamed from: X */
    private StaticLayout f18831X;

    /* renamed from: Y */
    private float f18832Y;

    /* renamed from: Z */
    private float f18833Z;

    /* renamed from: a0 */
    private float f18834a0;

    /* renamed from: b0 */
    private CharSequence f18835b0;

    /* renamed from: c */
    private final View f18836c;

    /* renamed from: d */
    private boolean f18838d;

    /* renamed from: e */
    private float f18839e;

    /* renamed from: m */
    private ColorStateList f18847m;

    /* renamed from: n */
    private ColorStateList f18848n;

    /* renamed from: o */
    private float f18849o;

    /* renamed from: p */
    private float f18850p;

    /* renamed from: q */
    private float f18851q;

    /* renamed from: r */
    private float f18852r;

    /* renamed from: s */
    private float f18853s;

    /* renamed from: t */
    private float f18854t;

    /* renamed from: u */
    private Typeface f18855u;

    /* renamed from: v */
    private Typeface f18856v;

    /* renamed from: w */
    private Typeface f18857w;

    /* renamed from: x */
    private C2566a f18858x;

    /* renamed from: y */
    private C2566a f18859y;

    /* renamed from: z */
    private CharSequence f18860z;

    /* renamed from: i */
    private int f18843i = 16;

    /* renamed from: j */
    private int f18844j = 16;

    /* renamed from: k */
    private float f18845k = 15.0f;

    /* renamed from: l */
    private float f18846l = 15.0f;

    /* renamed from: c0 */
    private int f18837c0 = 1;

    /* renamed from: g */
    private final Rect f18841g = new Rect();

    /* renamed from: f */
    private final Rect f18840f = new Rect();

    /* renamed from: h */
    private final RectF f18842h = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.internal.a$a */
    /* loaded from: classes.dex */
    public class C4826a implements C2566a.AbstractC2567a {
        C4826a() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.C2566a.AbstractC2567a
        /* renamed from: a */
        public void mo9247a(Typeface typeface) {
            C4825a.this.mo17486S(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.a$b */
    /* loaded from: classes.dex */
    class C4827b implements C2566a.AbstractC2567a {
        C4827b() {
        }

        @Override // p063c.p118i.p119a.p166b.p177v.C2566a.AbstractC2567a
        /* renamed from: a */
        public void mo9247a(Typeface typeface) {
            C4825a.this.mo17493b0(typeface);
        }
    }

    static {
        f18806a = Build.VERSION.SDK_INT < 18;
        Paint paint = null;
        f18807b = null;
        if (0 != 0) {
            paint.setAntiAlias(true);
            paint.setColor(-65281);
        }
    }

    public C4825a(View view) {
        this.f18836c = view;
        TextPaint textPaint = new TextPaint(129);
        this.f18817J = textPaint;
        this.f18818K = new TextPaint(textPaint);
    }

    /* renamed from: C */
    private void m21552C(TextPaint textPaint) {
        textPaint.setTextSize(this.f18846l);
        textPaint.setTypeface(this.f18855u);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f18829V);
        }
    }

    /* renamed from: D */
    private void m21553D(TextPaint textPaint) {
        textPaint.setTextSize(this.f18845k);
        textPaint.setTypeface(this.f18856v);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f18830W);
        }
    }

    /* renamed from: E */
    private void m21554E(float f) {
        this.f18842h.left = m21557I(this.f18840f.left, this.f18841g.left, f, this.f18819L);
        this.f18842h.top = m21557I(this.f18849o, this.f18850p, f, this.f18819L);
        this.f18842h.right = m21557I(this.f18840f.right, this.f18841g.right, f, this.f18819L);
        this.f18842h.bottom = m21557I(this.f18840f.bottom, this.f18841g.bottom, f, this.f18819L);
    }

    /* renamed from: F */
    private static boolean m21555F(float f, float f2) {
        return Math.abs(f - f2) < 0.001f;
    }

    /* renamed from: G */
    private boolean m21556G() {
        return C1132w.m6249B(this.f18836c) == 1;
    }

    /* renamed from: I */
    private static float m21557I(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return C2542a.m12641a(f, f2, f3);
    }

    /* renamed from: L */
    private static boolean m21558L(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* renamed from: P */
    private void m21559P(float f) {
        this.f18832Y = f;
        C1132w.m6299d0(this.f18836c);
    }

    /* renamed from: T */
    private boolean m21560T(Typeface typeface) {
        C2566a c2566a = this.f18859y;
        if (c2566a != null) {
            c2566a.mo9246c();
        }
        if (this.f18855u != typeface) {
            this.f18855u = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: X */
    private void m21561X(float f) {
        this.f18833Z = f;
        C1132w.m6299d0(this.f18836c);
    }

    /* renamed from: a */
    private static int m21562a(int i, int i2, float f) {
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
    private void m21563b() {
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
        float f3 = this.f18814G;
        m21569g(this.f18846l);
        CharSequence charSequence = this.f18808A;
        if (charSequence != null && (staticLayout4 = this.f18831X) != null) {
            this.f18835b0 = TextUtils.ellipsize(charSequence, this.f18817J, staticLayout4.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f18835b0;
        float f4 = 0.0f;
        float measureText2 = charSequence2 != null ? this.f18817J.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int m6030b = C1083e.m6030b(this.f18844j, this.f18809B ? 1 : 0);
        int i4 = m6030b & 112;
        if (i4 == 48) {
            f = this.f18841g.top;
        } else if (i4 != 80) {
            this.f18850p = this.f18841g.centerY() - ((this.f18817J.descent() - this.f18817J.ascent()) / 2.0f);
            i = m6030b & 8388615;
            if (i != 1) {
                centerX = this.f18841g.centerX();
                measureText2 /= 2.0f;
            } else if (i != 5) {
                this.f18852r = this.f18841g.left;
                m21569g(this.f18845k);
                float height = this.f18831X != null ? staticLayout.getHeight() : 0.0f;
                CharSequence charSequence3 = this.f18808A;
                measureText = charSequence3 != null ? this.f18817J.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                staticLayout2 = this.f18831X;
                if (staticLayout2 != null && this.f18837c0 > 1 && !this.f18809B) {
                    measureText = staticLayout2.getWidth();
                }
                staticLayout3 = this.f18831X;
                if (staticLayout3 != null) {
                    f4 = staticLayout3.getLineLeft(0);
                }
                this.f18834a0 = f4;
                int m6030b2 = C1083e.m6030b(this.f18843i, this.f18809B ? 1 : 0);
                i2 = m6030b2 & 112;
                if (i2 != 48) {
                    this.f18849o = i2 != 80 ? this.f18840f.centerY() - (height / 2.0f) : (this.f18840f.bottom - height) + this.f18817J.descent();
                } else {
                    this.f18849o = this.f18840f.top;
                }
                i3 = m6030b2 & 8388615;
                if (i3 == 1) {
                    centerX2 = this.f18840f.centerX();
                    measureText /= 2.0f;
                } else if (i3 != 5) {
                    f2 = this.f18840f.left;
                    this.f18851q = f2;
                    m21570h();
                    m21567e0(f3);
                } else {
                    centerX2 = this.f18840f.right;
                }
                f2 = centerX2 - measureText;
                this.f18851q = f2;
                m21570h();
                m21567e0(f3);
            } else {
                centerX = this.f18841g.right;
            }
            this.f18852r = centerX - measureText2;
            m21569g(this.f18845k);
            if (this.f18831X != null) {
            }
            CharSequence charSequence32 = this.f18808A;
            if (charSequence32 != null) {
            }
            staticLayout2 = this.f18831X;
            if (staticLayout2 != null) {
                measureText = staticLayout2.getWidth();
            }
            staticLayout3 = this.f18831X;
            if (staticLayout3 != null) {
            }
            this.f18834a0 = f4;
            int m6030b22 = C1083e.m6030b(this.f18843i, this.f18809B ? 1 : 0);
            i2 = m6030b22 & 112;
            if (i2 != 48) {
            }
            i3 = m6030b22 & 8388615;
            if (i3 == 1) {
            }
            f2 = centerX2 - measureText;
            this.f18851q = f2;
            m21570h();
            m21567e0(f3);
        } else {
            f = this.f18841g.bottom + this.f18817J.ascent();
        }
        this.f18850p = f;
        i = m6030b & 8388615;
        if (i != 1) {
        }
        this.f18852r = centerX - measureText2;
        m21569g(this.f18845k);
        if (this.f18831X != null) {
        }
        CharSequence charSequence322 = this.f18808A;
        if (charSequence322 != null) {
        }
        staticLayout2 = this.f18831X;
        if (staticLayout2 != null) {
        }
        staticLayout3 = this.f18831X;
        if (staticLayout3 != null) {
        }
        this.f18834a0 = f4;
        int m6030b222 = C1083e.m6030b(this.f18843i, this.f18809B ? 1 : 0);
        i2 = m6030b222 & 112;
        if (i2 != 48) {
        }
        i3 = m6030b222 & 8388615;
        if (i3 == 1) {
        }
        f2 = centerX2 - measureText;
        this.f18851q = f2;
        m21570h();
        m21567e0(f3);
    }

    /* renamed from: c0 */
    private boolean m21564c0(Typeface typeface) {
        C2566a c2566a = this.f18858x;
        if (c2566a != null) {
            c2566a.mo9246c();
        }
        if (this.f18856v != typeface) {
            this.f18856v = typeface;
            return true;
        }
        return false;
    }

    /* renamed from: d */
    private void m21565d() {
        m21568f(this.f18839e);
    }

    /* renamed from: e */
    private boolean m21566e(CharSequence charSequence) {
        return (m21556G() ? C1048e.f5622d : C1048e.f5621c).mo5905a(charSequence, 0, charSequence.length());
    }

    /* renamed from: e0 */
    private void m21567e0(float f) {
        m21569g(f);
        boolean z = f18806a && this.f18813F != 1.0f;
        this.f18810C = z;
        if (z) {
            m21573l();
        }
        C1132w.m6299d0(this.f18836c);
    }

    /* renamed from: f */
    private void m21568f(float f) {
        TextPaint textPaint;
        int mo17508t;
        m21554E(f);
        this.f18853s = m21557I(this.f18851q, this.f18852r, f, this.f18819L);
        this.f18854t = m21557I(this.f18849o, this.f18850p, f, this.f18819L);
        m21567e0(m21557I(this.f18845k, this.f18846l, f, this.f18820M));
        TimeInterpolator timeInterpolator = C2542a.f11725b;
        m21559P(1.0f - m21557I(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        m21561X(m21557I(1.0f, 0.0f, f, timeInterpolator));
        if (this.f18848n != this.f18847m) {
            textPaint = this.f18817J;
            mo17508t = m21562a(m21578v(), mo17508t(), f);
        } else {
            textPaint = this.f18817J;
            mo17508t = mo17508t();
        }
        textPaint.setColor(mo17508t);
        if (Build.VERSION.SDK_INT >= 21) {
            float f2 = this.f18829V;
            float f3 = this.f18830W;
            if (f2 != f3) {
                this.f18817J.setLetterSpacing(m21557I(f3, f2, f, timeInterpolator));
            } else {
                this.f18817J.setLetterSpacing(f2);
            }
        }
        this.f18817J.setShadowLayer(m21557I(this.f18825R, this.f18821N, f, null), m21557I(this.f18826S, this.f18822O, f, null), m21557I(this.f18827T, this.f18823P, f, null), m21562a(m21577u(this.f18828U), m21577u(this.f18824Q), f));
        C1132w.m6299d0(this.f18836c);
    }

    /* renamed from: g */
    private void m21569g(float f) {
        boolean z;
        float f2;
        boolean z2;
        if (this.f18860z == null) {
            return;
        }
        float width = this.f18841g.width();
        float width2 = this.f18840f.width();
        boolean z3 = false;
        int i = 1;
        if (m21555F(f, this.f18846l)) {
            f2 = this.f18846l;
            this.f18813F = 1.0f;
            Typeface typeface = this.f18857w;
            Typeface typeface2 = this.f18855u;
            if (typeface != typeface2) {
                this.f18857w = typeface2;
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            float f3 = this.f18845k;
            Typeface typeface3 = this.f18857w;
            Typeface typeface4 = this.f18856v;
            if (typeface3 != typeface4) {
                this.f18857w = typeface4;
                z = true;
            } else {
                z = false;
            }
            if (m21555F(f, f3)) {
                this.f18813F = 1.0f;
            } else {
                this.f18813F = f / this.f18845k;
            }
            float f4 = this.f18846l / this.f18845k;
            width = width2 * f4 > width ? Math.min(width / f4, width2) : width2;
            f2 = f3;
            z2 = z;
        }
        if (width > 0.0f) {
            z2 = this.f18814G != f2 || this.f18816I || z2;
            this.f18814G = f2;
            this.f18816I = false;
        }
        if (this.f18808A != null && !z2) {
            return;
        }
        this.f18817J.setTextSize(this.f18814G);
        this.f18817J.setTypeface(this.f18857w);
        TextPaint textPaint = this.f18817J;
        if (this.f18813F != 1.0f) {
            z3 = true;
        }
        textPaint.setLinearText(z3);
        this.f18809B = m21566e(this.f18860z);
        if (m21574l0()) {
            i = this.f18837c0;
        }
        StaticLayout m21571i = m21571i(i, width, this.f18809B);
        this.f18831X = m21571i;
        this.f18808A = m21571i.getText();
    }

    /* renamed from: h */
    private void m21570h() {
        Bitmap bitmap = this.f18811D;
        if (bitmap != null) {
            bitmap.recycle();
            this.f18811D = null;
        }
    }

    /* renamed from: i */
    private StaticLayout m21571i(int i, float f, boolean z) {
        StaticLayout staticLayout;
        try {
            staticLayout = C4851j.m21686c(this.f18860z, this.f18817J, (int) f).mo17566e(TextUtils.TruncateAt.END).mo17568g(z).mo17565d(Layout.Alignment.ALIGN_NORMAL).mo17567f(false).mo17569h(i).mo17564a();
        } catch (C4851j.C4852a e) {
            Log.e("CollapsingTextHelper", e.getCause().getMessage(), e);
            staticLayout = null;
        }
        return (StaticLayout) C1063h.m5965c(staticLayout);
    }

    /* renamed from: k */
    private void m21572k(Canvas canvas, float f, float f2) {
        int alpha = this.f18817J.getAlpha();
        canvas.translate(f, f2);
        float f3 = alpha;
        this.f18817J.setAlpha((int) (this.f18833Z * f3));
        this.f18831X.draw(canvas);
        this.f18817J.setAlpha((int) (this.f18832Y * f3));
        int lineBaseline = this.f18831X.getLineBaseline(0);
        CharSequence charSequence = this.f18835b0;
        float f4 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f4, this.f18817J);
        String trim = this.f18835b0.toString().trim();
        if (trim.endsWith("…")) {
            trim = trim.substring(0, trim.length() - 1);
        }
        String str = trim;
        this.f18817J.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f18831X.getLineEnd(0), str.length()), 0.0f, f4, (Paint) this.f18817J);
    }

    /* renamed from: l */
    private void m21573l() {
        if (this.f18811D != null || this.f18840f.isEmpty() || TextUtils.isEmpty(this.f18808A)) {
            return;
        }
        m21568f(0.0f);
        int width = this.f18831X.getWidth();
        int height = this.f18831X.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f18811D = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f18831X.draw(new Canvas(this.f18811D));
        if (this.f18812E != null) {
            return;
        }
        this.f18812E = new Paint(3);
    }

    /* renamed from: l0 */
    private boolean m21574l0() {
        return this.f18837c0 > 1 && !this.f18809B && !this.f18810C;
    }

    /* renamed from: q */
    private float m21575q(int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) - (mo17494c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18809B ? this.f18841g.left : this.f18841g.right - mo17494c() : this.f18809B ? this.f18841g.right - mo17494c() : this.f18841g.left;
    }

    /* renamed from: r */
    private float m21576r(RectF rectF, int i, int i2) {
        return (i2 == 17 || (i2 & 7) == 1) ? (i / 2.0f) + (mo17494c() / 2.0f) : ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) ? this.f18809B ? rectF.left + mo17494c() : this.f18841g.right : this.f18809B ? this.f18841g.right : rectF.left + mo17494c();
    }

    /* renamed from: u */
    private int m21577u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f18815H;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: v */
    private int m21578v() {
        return m21577u(this.f18847m);
    }

    /* renamed from: A */
    public int mo17476A() {
        return this.f18837c0;
    }

    /* renamed from: B */
    public CharSequence mo17477B() {
        return this.f18860z;
    }

    /* renamed from: H */
    public final boolean mo17478H() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f18848n;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f18847m) != null && colorStateList.isStateful());
    }

    /* renamed from: J */
    void mo17479J() {
        this.f18838d = this.f18841g.width() > 0 && this.f18841g.height() > 0 && this.f18840f.width() > 0 && this.f18840f.height() > 0;
    }

    /* renamed from: K */
    public void mo17480K() {
        if (this.f18836c.getHeight() <= 0 || this.f18836c.getWidth() <= 0) {
            return;
        }
        m21563b();
        m21565d();
    }

    /* renamed from: M */
    public void mo17481M(int i, int i2, int i3, int i4) {
        if (!m21558L(this.f18841g, i, i2, i3, i4)) {
            this.f18841g.set(i, i2, i3, i4);
            this.f18816I = true;
            mo17479J();
        }
    }

    /* renamed from: N */
    public void mo17482N(Rect rect) {
        mo17481M(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: O */
    public void mo17483O(int i) {
        C2570d c2570d = new C2570d(this.f18836c.getContext(), i);
        ColorStateList colorStateList = c2570d.f11795a;
        if (colorStateList != null) {
            this.f18848n = colorStateList;
        }
        float f = c2570d.f11808n;
        if (f != 0.0f) {
            this.f18846l = f;
        }
        ColorStateList colorStateList2 = c2570d.f11798d;
        if (colorStateList2 != null) {
            this.f18824Q = colorStateList2;
        }
        this.f18822O = c2570d.f11803i;
        this.f18823P = c2570d.f11804j;
        this.f18821N = c2570d.f11805k;
        this.f18829V = c2570d.f11807m;
        C2566a c2566a = this.f18859y;
        if (c2566a != null) {
            c2566a.mo9246c();
        }
        this.f18859y = new C2566a(new C4826a(), c2570d.mo9248e());
        c2570d.mo9251h(this.f18836c.getContext(), this.f18859y);
        mo17480K();
    }

    /* renamed from: Q */
    public void mo17484Q(ColorStateList colorStateList) {
        if (this.f18848n != colorStateList) {
            this.f18848n = colorStateList;
            mo17480K();
        }
    }

    /* renamed from: R */
    public void mo17485R(int i) {
        if (this.f18844j != i) {
            this.f18844j = i;
            mo17480K();
        }
    }

    /* renamed from: S */
    public void mo17486S(Typeface typeface) {
        if (m21560T(typeface)) {
            mo17480K();
        }
    }

    /* renamed from: U */
    public void mo17487U(int i, int i2, int i3, int i4) {
        if (!m21558L(this.f18840f, i, i2, i3, i4)) {
            this.f18840f.set(i, i2, i3, i4);
            this.f18816I = true;
            mo17479J();
        }
    }

    /* renamed from: V */
    public void mo17488V(Rect rect) {
        mo17487U(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: W */
    public void mo17489W(int i) {
        C2570d c2570d = new C2570d(this.f18836c.getContext(), i);
        ColorStateList colorStateList = c2570d.f11795a;
        if (colorStateList != null) {
            this.f18847m = colorStateList;
        }
        float f = c2570d.f11808n;
        if (f != 0.0f) {
            this.f18845k = f;
        }
        ColorStateList colorStateList2 = c2570d.f11798d;
        if (colorStateList2 != null) {
            this.f18828U = colorStateList2;
        }
        this.f18826S = c2570d.f11803i;
        this.f18827T = c2570d.f11804j;
        this.f18825R = c2570d.f11805k;
        this.f18830W = c2570d.f11807m;
        C2566a c2566a = this.f18858x;
        if (c2566a != null) {
            c2566a.mo9246c();
        }
        this.f18858x = new C2566a(new C4827b(), c2570d.mo9248e());
        c2570d.mo9251h(this.f18836c.getContext(), this.f18858x);
        mo17480K();
    }

    /* renamed from: Y */
    public void mo17490Y(ColorStateList colorStateList) {
        if (this.f18847m != colorStateList) {
            this.f18847m = colorStateList;
            mo17480K();
        }
    }

    /* renamed from: Z */
    public void mo17491Z(int i) {
        if (this.f18843i != i) {
            this.f18843i = i;
            mo17480K();
        }
    }

    /* renamed from: a0 */
    public void mo17492a0(float f) {
        if (this.f18845k != f) {
            this.f18845k = f;
            mo17480K();
        }
    }

    /* renamed from: b0 */
    public void mo17493b0(Typeface typeface) {
        if (m21564c0(typeface)) {
            mo17480K();
        }
    }

    /* renamed from: c */
    public float mo17494c() {
        if (this.f18860z == null) {
            return 0.0f;
        }
        m21552C(this.f18818K);
        TextPaint textPaint = this.f18818K;
        CharSequence charSequence = this.f18860z;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: d0 */
    public void mo17495d0(float f) {
        float m5855a = C1018a.m5855a(f, 0.0f, 1.0f);
        if (m5855a != this.f18839e) {
            this.f18839e = m5855a;
            m21565d();
        }
    }

    /* renamed from: f0 */
    public void mo17496f0(int i) {
        if (i != this.f18837c0) {
            this.f18837c0 = i;
            m21570h();
            mo17480K();
        }
    }

    /* renamed from: g0 */
    public void mo17497g0(TimeInterpolator timeInterpolator) {
        this.f18819L = timeInterpolator;
        mo17480K();
    }

    /* renamed from: h0 */
    public final boolean mo17498h0(int[] iArr) {
        this.f18815H = iArr;
        if (mo17478H()) {
            mo17480K();
            return true;
        }
        return false;
    }

    /* renamed from: i0 */
    public void mo17499i0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f18860z, charSequence)) {
            this.f18860z = charSequence;
            this.f18808A = null;
            m21570h();
            mo17480K();
        }
    }

    /* renamed from: j */
    public void mo17500j(Canvas canvas) {
        int save = canvas.save();
        if (this.f18808A == null || !this.f18838d) {
            return;
        }
        boolean z = false;
        float lineLeft = (this.f18853s + this.f18831X.getLineLeft(0)) - (this.f18834a0 * 2.0f);
        this.f18817J.setTextSize(this.f18814G);
        float f = this.f18853s;
        float f2 = this.f18854t;
        if (this.f18810C && this.f18811D != null) {
            z = true;
        }
        float f3 = this.f18813F;
        if (f3 != 1.0f) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.f18811D, f, f2, this.f18812E);
            canvas.restoreToCount(save);
            return;
        }
        if (m21574l0()) {
            m21572k(canvas, lineLeft, f2);
        } else {
            canvas.translate(f, f2);
            this.f18831X.draw(canvas);
        }
        canvas.restoreToCount(save);
    }

    /* renamed from: j0 */
    public void mo17501j0(TimeInterpolator timeInterpolator) {
        this.f18820M = timeInterpolator;
        mo17480K();
    }

    /* renamed from: k0 */
    public void mo17502k0(Typeface typeface) {
        boolean m21560T = m21560T(typeface);
        boolean m21564c0 = m21564c0(typeface);
        if (m21560T || m21564c0) {
            mo17480K();
        }
    }

    /* renamed from: m */
    public void mo17503m(RectF rectF, int i, int i2) {
        this.f18809B = m21566e(this.f18860z);
        rectF.left = m21575q(i, i2);
        rectF.top = this.f18841g.top;
        rectF.right = m21576r(rectF, i, i2);
        rectF.bottom = this.f18841g.top + mo17506p();
    }

    /* renamed from: n */
    public ColorStateList mo17504n() {
        return this.f18848n;
    }

    /* renamed from: o */
    public int mo17505o() {
        return this.f18844j;
    }

    /* renamed from: p */
    public float mo17506p() {
        m21552C(this.f18818K);
        return -this.f18818K.ascent();
    }

    /* renamed from: s */
    public Typeface mo17507s() {
        Typeface typeface = this.f18855u;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: t */
    public int mo17508t() {
        return m21577u(this.f18848n);
    }

    /* renamed from: w */
    public int mo17509w() {
        return this.f18843i;
    }

    /* renamed from: x */
    public float mo17510x() {
        m21553D(this.f18818K);
        return -this.f18818K.ascent();
    }

    /* renamed from: y */
    public Typeface mo17511y() {
        Typeface typeface = this.f18856v;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: z */
    public float mo17512z() {
        return this.f18839e;
    }
}
