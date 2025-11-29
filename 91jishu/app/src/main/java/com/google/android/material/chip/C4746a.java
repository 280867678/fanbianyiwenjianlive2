package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.AbstractC0486b;
import androidx.core.graphics.drawable.C0485a;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.C4877k;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p029d.C1017a;
import p006b.p028g.p036j.C1058a;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p170o.C2576a;
import p063c.p118i.p119a.p166b.p171p.C2577a;
import p063c.p118i.p119a.p166b.p173r.C2579a;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p177v.C2588d;
import p063c.p118i.p119a.p166b.p178w.C2596b;
import p063c.p118i.p119a.p166b.p180y.C2606h;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class C4746a extends C2606h implements AbstractC0486b, Drawable.Callback, C4877k.AbstractC4879b {

    /* renamed from: y */
    private static final int[] f18405y = {16842910};

    /* renamed from: z */
    private static final ShapeDrawable f18406z = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    private ColorStateList f18407A;

    /* renamed from: A0 */
    private ColorFilter f18408A0;

    /* renamed from: B */
    private ColorStateList f18409B;

    /* renamed from: B0 */
    private PorterDuffColorFilter f18410B0;

    /* renamed from: C */
    private float f18411C;

    /* renamed from: C0 */
    private ColorStateList f18412C0;

    /* renamed from: E0 */
    private int[] f18415E0;

    /* renamed from: F0 */
    private boolean f18416F0;

    /* renamed from: G */
    private ColorStateList f18417G;

    /* renamed from: G0 */
    private ColorStateList f18418G0;

    /* renamed from: H */
    private float f18419H;

    /* renamed from: I */
    private ColorStateList f18421I;

    /* renamed from: I0 */
    private TextUtils.TruncateAt f18422I0;

    /* renamed from: K */
    private boolean f18425K;

    /* renamed from: K0 */
    private int f18426K0;

    /* renamed from: L */
    private Drawable f18427L;

    /* renamed from: L0 */
    private boolean f18428L0;

    /* renamed from: M */
    private ColorStateList f18429M;

    /* renamed from: N */
    private float f18430N;

    /* renamed from: O */
    private boolean f18431O;

    /* renamed from: P */
    private boolean f18432P;

    /* renamed from: Q */
    private Drawable f18433Q;

    /* renamed from: R */
    private Drawable f18434R;

    /* renamed from: S */
    private ColorStateList f18435S;

    /* renamed from: T */
    private float f18436T;

    /* renamed from: U */
    private CharSequence f18437U;

    /* renamed from: V */
    private boolean f18438V;

    /* renamed from: W */
    private boolean f18439W;

    /* renamed from: X */
    private Drawable f18440X;

    /* renamed from: Y */
    private ColorStateList f18441Y;

    /* renamed from: Z */
    private C2567h f18442Z;

    /* renamed from: a0 */
    private C2567h f18443a0;

    /* renamed from: b0 */
    private float f18444b0;

    /* renamed from: c0 */
    private float f18445c0;

    /* renamed from: d0 */
    private float f18446d0;

    /* renamed from: e0 */
    private float f18447e0;

    /* renamed from: f0 */
    private float f18448f0;

    /* renamed from: g0 */
    private float f18449g0;

    /* renamed from: h0 */
    private float f18450h0;

    /* renamed from: i0 */
    private float f18451i0;

    /* renamed from: j0 */
    private final Context f18452j0;

    /* renamed from: q0 */
    private final C4877k f18459q0;

    /* renamed from: r0 */
    private int f18460r0;

    /* renamed from: s0 */
    private int f18461s0;

    /* renamed from: t0 */
    private int f18462t0;

    /* renamed from: u0 */
    private int f18463u0;

    /* renamed from: v0 */
    private int f18464v0;

    /* renamed from: w0 */
    private int f18465w0;

    /* renamed from: x0 */
    private boolean f18466x0;

    /* renamed from: y0 */
    private int f18467y0;

    /* renamed from: D */
    private float f18413D = -1.0f;

    /* renamed from: k0 */
    private final Paint f18453k0 = new Paint(1);

    /* renamed from: m0 */
    private final Paint.FontMetrics f18455m0 = new Paint.FontMetrics();

    /* renamed from: n0 */
    private final RectF f18456n0 = new RectF();

    /* renamed from: o0 */
    private final PointF f18457o0 = new PointF();

    /* renamed from: p0 */
    private final Path f18458p0 = new Path();

    /* renamed from: z0 */
    private int f18468z0 = 255;

    /* renamed from: D0 */
    private PorterDuff.Mode f18414D0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: H0 */
    private WeakReference<AbstractC4747a> f18420H0 = new WeakReference<>(null);

    /* renamed from: J */
    private CharSequence f18423J = "";

    /* renamed from: l0 */
    private final Paint f18454l0 = null;

    /* renamed from: J0 */
    private boolean f18424J0 = true;

    /* renamed from: com.google.android.material.chip.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4747a {
        /* renamed from: a */
        void mo9846a();
    }

    private C4746a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m16596P(context);
        this.f18452j0 = context;
        C4877k c4877k = new C4877k(this);
        this.f18459q0 = c4877k;
        c4877k.m9324e().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f18405y;
        setState(iArr);
        m9871r2(iArr);
        if (C2596b.f11827a) {
            f18406z.setTint(-1);
        }
    }

    /* renamed from: A0 */
    private boolean m9984A0() {
        return this.f18439W && this.f18440X != null && this.f18438V;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9983A1(AttributeSet attributeSet, int i, int i2) {
        TextUtils.TruncateAt truncateAt;
        int i3;
        int i4;
        TypedArray m9304h = C4883n.m9304h(this.f18452j0, attributeSet, C2559l.f11265I0, i, i2, new int[0]);
        this.f18428L0 = m9304h.hasValue(C2559l.f11666u1);
        m9893h2(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11523h1));
        m9950L1(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11385U0));
        m9909Z1(m9304h.getDimension(C2559l.f11468c1, 0.0f));
        int i5 = C2559l.f11395V0;
        if (m9304h.hasValue(i5)) {
            m9944N1(m9304h.getDimension(i5, 0.0f));
        }
        m9901d2(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11501f1));
        m9897f2(m9304h.getDimension(C2559l.f11512g1, 0.0f));
        m9970E2(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11655t1));
        m9955J2(m9304h.getText(C2559l.f11325O0));
        C2588d m16641f = C2587c.m16641f(this.f18452j0, m9304h, C2559l.f11275J0);
        m16641f.f11814n = m9304h.getDimension(C2559l.f11285K0, m16641f.f11814n);
        m9952K2(m16641f);
        int i6 = m9304h.getInt(C2559l.f11305M0, 0);
        if (i6 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else if (i6 != 2) {
            if (i6 == 3) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            m9911Y1(m9304h.getBoolean(C2559l.f11457b1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                m9911Y1(m9304h.getBoolean(C2559l.f11425Y0, false));
            }
            m9932R1(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11415X0));
            i3 = C2559l.f11446a1;
            if (m9304h.hasValue(i3)) {
                m9920V1(C2587c.m16646a(this.f18452j0, m9304h, i3));
            }
            m9926T1(m9304h.getDimension(C2559l.f11435Z0, -1.0f));
            m9862u2(m9304h.getBoolean(C2559l.f11600o1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                m9862u2(m9304h.getBoolean(C2559l.f11545j1, false));
            }
            m9891i2(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11534i1));
            m9868s2(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11589n1));
            m9881n2(m9304h.getDimension(C2559l.f11567l1, 0.0f));
            m9974D1(m9304h.getBoolean(C2559l.f11335P0, false));
            m9953K1(m9304h.getBoolean(C2559l.f11375T0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                m9953K1(m9304h.getBoolean(C2559l.f11355R0, false));
            }
            m9968F1(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11345Q0));
            i4 = C2559l.f11365S0;
            if (m9304h.hasValue(i4)) {
                m9962H1(C2587c.m16646a(this.f18452j0, m9304h, i4));
            }
            m9961H2(C2567h.m16757c(this.f18452j0, m9304h, C2559l.f11677v1));
            m9853x2(C2567h.m16757c(this.f18452j0, m9304h, C2559l.f11622q1));
            m9905b2(m9304h.getDimension(C2559l.f11490e1, 0.0f));
            m9979B2(m9304h.getDimension(C2559l.f11644s1, 0.0f));
            m9847z2(m9304h.getDimension(C2559l.f11633r1, 0.0f));
            m9940O2(m9304h.getDimension(C2559l.f11699x1, 0.0f));
            m9946M2(m9304h.getDimension(C2559l.f11688w1, 0.0f));
            m9877p2(m9304h.getDimension(C2559l.f11578m1, 0.0f));
            m9887k2(m9304h.getDimension(C2559l.f11556k1, 0.0f));
            m9938P1(m9304h.getDimension(C2559l.f11405W0, 0.0f));
            m9973D2(m9304h.getDimensionPixelSize(C2559l.f11315N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
            m9304h.recycle();
        } else {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        m9856w2(truncateAt);
        m9911Y1(m9304h.getBoolean(C2559l.f11457b1, false));
        if (attributeSet != null) {
            m9911Y1(m9304h.getBoolean(C2559l.f11425Y0, false));
        }
        m9932R1(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11415X0));
        i3 = C2559l.f11446a1;
        if (m9304h.hasValue(i3)) {
        }
        m9926T1(m9304h.getDimension(C2559l.f11435Z0, -1.0f));
        m9862u2(m9304h.getBoolean(C2559l.f11600o1, false));
        if (attributeSet != null) {
            m9862u2(m9304h.getBoolean(C2559l.f11545j1, false));
        }
        m9891i2(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11534i1));
        m9868s2(C2587c.m16646a(this.f18452j0, m9304h, C2559l.f11589n1));
        m9881n2(m9304h.getDimension(C2559l.f11567l1, 0.0f));
        m9974D1(m9304h.getBoolean(C2559l.f11335P0, false));
        m9953K1(m9304h.getBoolean(C2559l.f11375T0, false));
        if (attributeSet != null) {
            m9953K1(m9304h.getBoolean(C2559l.f11355R0, false));
        }
        m9968F1(C2587c.m16643d(this.f18452j0, m9304h, C2559l.f11345Q0));
        i4 = C2559l.f11365S0;
        if (m9304h.hasValue(i4)) {
        }
        m9961H2(C2567h.m16757c(this.f18452j0, m9304h, C2559l.f11677v1));
        m9853x2(C2567h.m16757c(this.f18452j0, m9304h, C2559l.f11622q1));
        m9905b2(m9304h.getDimension(C2559l.f11490e1, 0.0f));
        m9979B2(m9304h.getDimension(C2559l.f11644s1, 0.0f));
        m9847z2(m9304h.getDimension(C2559l.f11633r1, 0.0f));
        m9940O2(m9304h.getDimension(C2559l.f11699x1, 0.0f));
        m9946M2(m9304h.getDimension(C2559l.f11688w1, 0.0f));
        m9877p2(m9304h.getDimension(C2559l.f11578m1, 0.0f));
        m9887k2(m9304h.getDimension(C2559l.f11556k1, 0.0f));
        m9938P1(m9304h.getDimension(C2559l.f11405W0, 0.0f));
        m9973D2(m9304h.getDimensionPixelSize(C2559l.f11315N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
        m9304h.recycle();
    }

    /* renamed from: B0 */
    public static C4746a m9981B0(Context context, AttributeSet attributeSet, int i, int i2) {
        C4746a c4746a = new C4746a(context, attributeSet, i, i2);
        c4746a.m9983A1(attributeSet, i, i2);
        return c4746a;
    }

    /* renamed from: C0 */
    private void m9978C0(Canvas canvas, Rect rect) {
        if (m9928S2()) {
            m9873r0(rect, this.f18456n0);
            RectF rectF = this.f18456n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18440X.setBounds(0, 0, (int) this.f18456n0.width(), (int) this.f18456n0.height());
            this.f18440X.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* renamed from: C1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m9977C1(int[] iArr, int[] iArr2) {
        boolean z;
        int colorForState;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f18407A;
        int m16564l = m16564l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f18460r0) : 0);
        boolean z2 = true;
        if (this.f18460r0 != m16564l) {
            this.f18460r0 = m16564l;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.f18409B;
        int m16564l2 = m16564l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f18461s0) : 0);
        if (this.f18461s0 != m16564l2) {
            this.f18461s0 = m16564l2;
            onStateChange = true;
        }
        int m16673f = C2577a.m16673f(m16564l, m16564l2);
        if ((this.f18462t0 != m16673f) | (m16547x() == null)) {
            this.f18462t0 = m16673f;
            m16585a0(ColorStateList.valueOf(m16673f));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f18417G;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f18463u0) : 0;
        if (this.f18463u0 != colorForState2) {
            this.f18463u0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.f18418G0 == null || !C2596b.m16617e(iArr)) ? 0 : this.f18418G0.getColorForState(iArr, this.f18464v0);
        if (this.f18464v0 != colorForState3) {
            this.f18464v0 = colorForState3;
            if (this.f18416F0) {
                onStateChange = true;
            }
        }
        int colorForState4 = (this.f18459q0.m9325d() == null || this.f18459q0.m9325d().f11801a == null) ? 0 : this.f18459q0.m9325d().f11801a.getColorForState(iArr, this.f18465w0);
        if (this.f18465w0 != colorForState4) {
            this.f18465w0 = colorForState4;
            onStateChange = true;
        }
        boolean z3 = m9866t1(getState(), 16842912) && this.f18438V;
        if (this.f18466x0 != z3 && this.f18440X != null) {
            float m9870s0 = m9870s0();
            this.f18466x0 = z3;
            if (m9870s0 != m9870s0()) {
                onStateChange = true;
                z = true;
                ColorStateList colorStateList4 = this.f18412C0;
                colorForState = colorStateList4 == null ? colorStateList4.getColorForState(iArr, this.f18467y0) : 0;
                if (this.f18467y0 == colorForState) {
                    this.f18467y0 = colorForState;
                    this.f18410B0 = C2579a.m16669b(this, this.f18412C0, this.f18414D0);
                } else {
                    z2 = onStateChange;
                }
                if (m9851y1(this.f18427L)) {
                    z2 |= this.f18427L.setState(iArr);
                }
                if (m9851y1(this.f18440X)) {
                    z2 |= this.f18440X.setState(iArr);
                }
                if (m9851y1(this.f18433Q)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z2 |= this.f18433Q.setState(iArr3);
                }
                if (C2596b.f11827a && m9851y1(this.f18434R)) {
                    z2 |= this.f18434R.setState(iArr2);
                }
                if (z2) {
                    invalidateSelf();
                }
                if (z) {
                    m9980B1();
                }
                return z2;
            }
            onStateChange = true;
        }
        z = false;
        ColorStateList colorStateList42 = this.f18412C0;
        if (colorStateList42 == null) {
        }
        if (this.f18467y0 == colorForState) {
        }
        if (m9851y1(this.f18427L)) {
        }
        if (m9851y1(this.f18440X)) {
        }
        if (m9851y1(this.f18433Q)) {
        }
        if (C2596b.f11827a) {
            z2 |= this.f18434R.setState(iArr2);
        }
        if (z2) {
        }
        if (z) {
        }
        return z2;
    }

    /* renamed from: D0 */
    private void m9975D0(Canvas canvas, Rect rect) {
        if (!this.f18428L0) {
            this.f18453k0.setColor(this.f18461s0);
            this.f18453k0.setStyle(Paint.Style.FILL);
            this.f18453k0.setColorFilter(m9872r1());
            this.f18456n0.set(rect);
            canvas.drawRoundRect(this.f18456n0, m9942O0(), m9942O0(), this.f18453k0);
        }
    }

    /* renamed from: E0 */
    private void m9972E0(Canvas canvas, Rect rect) {
        if (m9925T2()) {
            m9873r0(rect, this.f18456n0);
            RectF rectF = this.f18456n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18427L.setBounds(0, 0, (int) this.f18456n0.width(), (int) this.f18456n0.height());
            this.f18427L.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: F0 */
    private void m9969F0(Canvas canvas, Rect rect) {
        if (this.f18419H <= 0.0f || this.f18428L0) {
            return;
        }
        this.f18453k0.setColor(this.f18463u0);
        this.f18453k0.setStyle(Paint.Style.STROKE);
        if (!this.f18428L0) {
            this.f18453k0.setColorFilter(m9872r1());
        }
        RectF rectF = this.f18456n0;
        float f = this.f18419H;
        rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
        float f2 = this.f18413D - (this.f18419H / 2.0f);
        canvas.drawRoundRect(this.f18456n0, f2, f2, this.f18453k0);
    }

    /* renamed from: G0 */
    private void m9966G0(Canvas canvas, Rect rect) {
        if (!this.f18428L0) {
            this.f18453k0.setColor(this.f18460r0);
            this.f18453k0.setStyle(Paint.Style.FILL);
            this.f18456n0.set(rect);
            canvas.drawRoundRect(this.f18456n0, m9942O0(), m9942O0(), this.f18453k0);
        }
    }

    /* renamed from: H0 */
    private void m9963H0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (m9922U2()) {
            m9864u0(rect, this.f18456n0);
            RectF rectF = this.f18456n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18433Q.setBounds(0, 0, (int) this.f18456n0.width(), (int) this.f18456n0.height());
            if (C2596b.f11827a) {
                this.f18434R.setBounds(this.f18433Q.getBounds());
                this.f18434R.jumpToCurrentState();
                drawable = this.f18434R;
            } else {
                drawable = this.f18433Q;
            }
            drawable.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: I0 */
    private void m9960I0(Canvas canvas, Rect rect) {
        this.f18453k0.setColor(this.f18464v0);
        this.f18453k0.setStyle(Paint.Style.FILL);
        this.f18456n0.set(rect);
        if (!this.f18428L0) {
            canvas.drawRoundRect(this.f18456n0, m9942O0(), m9942O0(), this.f18453k0);
            return;
        }
        m16572h(new RectF(rect), this.f18458p0);
        super.m16556p(canvas, this.f18453k0, this.f18458p0, m16550u());
    }

    /* renamed from: J0 */
    private void m9957J0(Canvas canvas, Rect rect) {
        Paint paint = this.f18454l0;
        if (paint != null) {
            paint.setColor(C1017a.m22022e(-16777216, 127));
            canvas.drawRect(rect, this.f18454l0);
            if (m9925T2() || m9928S2()) {
                m9873r0(rect, this.f18456n0);
                canvas.drawRect(this.f18456n0, this.f18454l0);
            }
            if (this.f18423J != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f18454l0);
            }
            if (m9922U2()) {
                m9864u0(rect, this.f18456n0);
                canvas.drawRect(this.f18456n0, this.f18454l0);
            }
            this.f18454l0.setColor(C1017a.m22022e(-65536, 127));
            m9867t0(rect, this.f18456n0);
            canvas.drawRect(this.f18456n0, this.f18454l0);
            this.f18454l0.setColor(C1017a.m22022e(-16711936, 127));
            m9861v0(rect, this.f18456n0);
            canvas.drawRect(this.f18456n0, this.f18454l0);
        }
    }

    /* renamed from: K0 */
    private void m9954K0(Canvas canvas, Rect rect) {
        if (this.f18423J != null) {
            Paint.Align m9849z0 = m9849z0(rect, this.f18457o0);
            m9855x0(rect, this.f18456n0);
            if (this.f18459q0.m9325d() != null) {
                this.f18459q0.m9324e().drawableState = getState();
                this.f18459q0.m9319j(this.f18452j0);
            }
            this.f18459q0.m9324e().setTextAlign(m9849z0);
            int i = 0;
            boolean z = Math.round(this.f18459q0.m9323f(m9882n1().toString())) > Math.round(this.f18456n0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f18456n0);
            }
            CharSequence charSequence = this.f18423J;
            if (z && this.f18422I0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f18459q0.m9324e(), this.f18456n0.width(), this.f18422I0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f18457o0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f18459q0.m9324e());
            if (!z) {
                return;
            }
            canvas.restoreToCount(i);
        }
    }

    /* renamed from: S2 */
    private boolean m9928S2() {
        return this.f18439W && this.f18440X != null && this.f18466x0;
    }

    /* renamed from: T2 */
    private boolean m9925T2() {
        return this.f18425K && this.f18427L != null;
    }

    /* renamed from: U2 */
    private boolean m9922U2() {
        return this.f18432P && this.f18433Q != null;
    }

    /* renamed from: V2 */
    private void m9919V2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: W2 */
    private void m9916W2() {
        this.f18418G0 = this.f18416F0 ? C2596b.m16618d(this.f18421I) : null;
    }

    @TargetApi(21)
    /* renamed from: X2 */
    private void m9913X2() {
        this.f18434R = new RippleDrawable(C2596b.m16618d(m9886l1()), this.f18433Q, f18406z);
    }

    /* renamed from: f1 */
    private float m9898f1() {
        Drawable drawable = this.f18466x0 ? this.f18440X : this.f18427L;
        float f = this.f18430N;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(C4889s.m9292c(this.f18452j0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    /* renamed from: g1 */
    private float m9896g1() {
        Drawable drawable = this.f18466x0 ? this.f18440X : this.f18427L;
        float f = this.f18430N;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* renamed from: h2 */
    private void m9893h2(ColorStateList colorStateList) {
        if (this.f18407A != colorStateList) {
            this.f18407A = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: q0 */
    private void m9876q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C0485a.m24542m(drawable, C0485a.m24549f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f18433Q) {
            if (drawable.isStateful()) {
                drawable.setState(m9904c1());
            }
            C0485a.m24540o(drawable, this.f18435S);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.f18427L;
        if (drawable != drawable2 || !this.f18431O) {
            return;
        }
        C0485a.m24540o(drawable2, this.f18429M);
    }

    /* renamed from: r0 */
    private void m9873r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9925T2() || m9928S2()) {
            float f = this.f18444b0 + this.f18445c0;
            float m9896g1 = m9896g1();
            if (C0485a.m24549f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + m9896g1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - m9896g1;
            }
            float m9898f1 = m9898f1();
            float exactCenterY = rect.exactCenterY() - (m9898f1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + m9898f1;
        }
    }

    /* renamed from: r1 */
    private ColorFilter m9872r1() {
        ColorFilter colorFilter = this.f18408A0;
        return colorFilter != null ? colorFilter : this.f18410B0;
    }

    /* renamed from: t0 */
    private void m9867t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m9922U2()) {
            float f = this.f18451i0 + this.f18450h0 + this.f18436T + this.f18449g0 + this.f18448f0;
            if (C0485a.m24549f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: t1 */
    private static boolean m9866t1(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u0 */
    private void m9864u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9922U2()) {
            float f = this.f18451i0 + this.f18450h0;
            if (C0485a.m24549f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f18436T;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f18436T;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.f18436T;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* renamed from: v0 */
    private void m9861v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9922U2()) {
            float f = this.f18451i0 + this.f18450h0 + this.f18436T + this.f18449g0 + this.f18448f0;
            if (C0485a.m24549f(this) == 0) {
                float f2 = rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x0 */
    private void m9855x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f18423J != null) {
            float m9870s0 = this.f18444b0 + m9870s0() + this.f18447e0;
            float m9858w0 = this.f18451i0 + m9858w0() + this.f18448f0;
            if (C0485a.m24549f(this) == 0) {
                rectF.left = rect.left + m9870s0;
                rectF.right = rect.right - m9858w0;
            } else {
                rectF.left = rect.left + m9858w0;
                rectF.right = rect.right - m9870s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x1 */
    private static boolean m9854x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: y0 */
    private float m9852y0() {
        this.f18459q0.m9324e().getFontMetrics(this.f18455m0);
        Paint.FontMetrics fontMetrics = this.f18455m0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: y1 */
    private static boolean m9851y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: z1 */
    private static boolean m9848z1(C2588d c2588d) {
        ColorStateList colorStateList;
        return (c2588d == null || (colorStateList = c2588d.f11801a) == null || !colorStateList.isStateful()) ? false : true;
    }

    /* renamed from: A2 */
    public void m9982A2(int i) {
        m9847z2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: B1 */
    protected void m9980B1() {
        AbstractC4747a abstractC4747a = this.f18420H0.get();
        if (abstractC4747a != null) {
            abstractC4747a.mo9846a();
        }
    }

    /* renamed from: B2 */
    public void m9979B2(float f) {
        if (this.f18445c0 != f) {
            float m9870s0 = m9870s0();
            this.f18445c0 = f;
            float m9870s02 = m9870s0();
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: C2 */
    public void m9976C2(int i) {
        m9979B2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: D1 */
    public void m9974D1(boolean z) {
        if (this.f18438V != z) {
            this.f18438V = z;
            float m9870s0 = m9870s0();
            if (!z && this.f18466x0) {
                this.f18466x0 = false;
            }
            float m9870s02 = m9870s0();
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: D2 */
    public void m9973D2(int i) {
        this.f18426K0 = i;
    }

    /* renamed from: E1 */
    public void m9971E1(int i) {
        m9974D1(this.f18452j0.getResources().getBoolean(i));
    }

    /* renamed from: E2 */
    public void m9970E2(ColorStateList colorStateList) {
        if (this.f18421I != colorStateList) {
            this.f18421I = colorStateList;
            m9916W2();
            onStateChange(getState());
        }
    }

    /* renamed from: F1 */
    public void m9968F1(Drawable drawable) {
        if (this.f18440X != drawable) {
            float m9870s0 = m9870s0();
            this.f18440X = drawable;
            float m9870s02 = m9870s0();
            m9919V2(this.f18440X);
            m9876q0(this.f18440X);
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: F2 */
    public void m9967F2(int i) {
        m9970E2(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: G1 */
    public void m9965G1(int i) {
        m9968F1(C0873a.m22740d(this.f18452j0, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G2 */
    public void m9964G2(boolean z) {
        this.f18424J0 = z;
    }

    /* renamed from: H1 */
    public void m9962H1(ColorStateList colorStateList) {
        if (this.f18441Y != colorStateList) {
            this.f18441Y = colorStateList;
            if (m9984A0()) {
                C0485a.m24540o(this.f18440X, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: H2 */
    public void m9961H2(C2567h c2567h) {
        this.f18442Z = c2567h;
    }

    /* renamed from: I1 */
    public void m9959I1(int i) {
        m9962H1(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: I2 */
    public void m9958I2(int i) {
        m9961H2(C2567h.m16756d(this.f18452j0, i));
    }

    /* renamed from: J1 */
    public void m9956J1(int i) {
        m9953K1(this.f18452j0.getResources().getBoolean(i));
    }

    /* renamed from: J2 */
    public void m9955J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f18423J, charSequence)) {
            this.f18423J = charSequence;
            this.f18459q0.m9320i(true);
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: K1 */
    public void m9953K1(boolean z) {
        if (this.f18439W != z) {
            boolean m9928S2 = m9928S2();
            this.f18439W = z;
            boolean m9928S22 = m9928S2();
            if (!(m9928S2 != m9928S22)) {
                return;
            }
            if (m9928S22) {
                m9876q0(this.f18440X);
            } else {
                m9919V2(this.f18440X);
            }
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: K2 */
    public void m9952K2(C2588d c2588d) {
        this.f18459q0.m9321h(c2588d, this.f18452j0);
    }

    /* renamed from: L0 */
    public Drawable m9951L0() {
        return this.f18440X;
    }

    /* renamed from: L1 */
    public void m9950L1(ColorStateList colorStateList) {
        if (this.f18409B != colorStateList) {
            this.f18409B = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: L2 */
    public void m9949L2(int i) {
        m9952K2(new C2588d(this.f18452j0, i));
    }

    /* renamed from: M0 */
    public ColorStateList m9948M0() {
        return this.f18441Y;
    }

    /* renamed from: M1 */
    public void m9947M1(int i) {
        m9950L1(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: M2 */
    public void m9946M2(float f) {
        if (this.f18448f0 != f) {
            this.f18448f0 = f;
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: N0 */
    public ColorStateList m9945N0() {
        return this.f18409B;
    }

    @Deprecated
    /* renamed from: N1 */
    public void m9944N1(float f) {
        if (this.f18413D != f) {
            this.f18413D = f;
            setShapeAppearanceModel(m16608D().m16513w(f));
        }
    }

    /* renamed from: N2 */
    public void m9943N2(int i) {
        m9946M2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: O0 */
    public float m9942O0() {
        return this.f18428L0 ? m16603I() : this.f18413D;
    }

    @Deprecated
    /* renamed from: O1 */
    public void m9941O1(int i) {
        m9944N1(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: O2 */
    public void m9940O2(float f) {
        if (this.f18447e0 != f) {
            this.f18447e0 = f;
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: P0 */
    public float m9939P0() {
        return this.f18451i0;
    }

    /* renamed from: P1 */
    public void m9938P1(float f) {
        if (this.f18451i0 != f) {
            this.f18451i0 = f;
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: P2 */
    public void m9937P2(int i) {
        m9940O2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: Q0 */
    public Drawable m9936Q0() {
        Drawable drawable = this.f18427L;
        if (drawable != null) {
            return C0485a.m24538q(drawable);
        }
        return null;
    }

    /* renamed from: Q1 */
    public void m9935Q1(int i) {
        m9938P1(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: Q2 */
    public void m9934Q2(boolean z) {
        if (this.f18416F0 != z) {
            this.f18416F0 = z;
            m9916W2();
            onStateChange(getState());
        }
    }

    /* renamed from: R0 */
    public float m9933R0() {
        return this.f18430N;
    }

    /* renamed from: R1 */
    public void m9932R1(Drawable drawable) {
        Drawable m9936Q0 = m9936Q0();
        if (m9936Q0 != drawable) {
            float m9870s0 = m9870s0();
            this.f18427L = drawable != null ? C0485a.m24537r(drawable).mutate() : null;
            float m9870s02 = m9870s0();
            m9919V2(m9936Q0);
            if (m9925T2()) {
                m9876q0(this.f18427L);
            }
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: R2 */
    public boolean m9931R2() {
        return this.f18424J0;
    }

    /* renamed from: S0 */
    public ColorStateList m9930S0() {
        return this.f18429M;
    }

    /* renamed from: S1 */
    public void m9929S1(int i) {
        m9932R1(C0873a.m22740d(this.f18452j0, i));
    }

    /* renamed from: T0 */
    public float m9927T0() {
        return this.f18411C;
    }

    /* renamed from: T1 */
    public void m9926T1(float f) {
        if (this.f18430N != f) {
            float m9870s0 = m9870s0();
            this.f18430N = f;
            float m9870s02 = m9870s0();
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: U0 */
    public float m9924U0() {
        return this.f18444b0;
    }

    /* renamed from: U1 */
    public void m9923U1(int i) {
        m9926T1(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: V0 */
    public ColorStateList m9921V0() {
        return this.f18417G;
    }

    /* renamed from: V1 */
    public void m9920V1(ColorStateList colorStateList) {
        this.f18431O = true;
        if (this.f18429M != colorStateList) {
            this.f18429M = colorStateList;
            if (m9925T2()) {
                C0485a.m24540o(this.f18427L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: W0 */
    public float m9918W0() {
        return this.f18419H;
    }

    /* renamed from: W1 */
    public void m9917W1(int i) {
        m9920V1(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: X0 */
    public Drawable m9915X0() {
        Drawable drawable = this.f18433Q;
        if (drawable != null) {
            return C0485a.m24538q(drawable);
        }
        return null;
    }

    /* renamed from: X1 */
    public void m9914X1(int i) {
        m9911Y1(this.f18452j0.getResources().getBoolean(i));
    }

    /* renamed from: Y0 */
    public CharSequence m9912Y0() {
        return this.f18437U;
    }

    /* renamed from: Y1 */
    public void m9911Y1(boolean z) {
        if (this.f18425K != z) {
            boolean m9925T2 = m9925T2();
            this.f18425K = z;
            boolean m9925T22 = m9925T2();
            if (!(m9925T2 != m9925T22)) {
                return;
            }
            if (m9925T22) {
                m9876q0(this.f18427L);
            } else {
                m9919V2(this.f18427L);
            }
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: Z0 */
    public float m9910Z0() {
        return this.f18450h0;
    }

    /* renamed from: Z1 */
    public void m9909Z1(float f) {
        if (this.f18411C != f) {
            this.f18411C = f;
            invalidateSelf();
            m9980B1();
        }
    }

    @Override // com.google.android.material.internal.C4877k.AbstractC4879b
    /* renamed from: a */
    public void mo9316a() {
        m9980B1();
        invalidateSelf();
    }

    /* renamed from: a1 */
    public float m9908a1() {
        return this.f18436T;
    }

    /* renamed from: a2 */
    public void m9907a2(int i) {
        m9909Z1(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: b1 */
    public float m9906b1() {
        return this.f18449g0;
    }

    /* renamed from: b2 */
    public void m9905b2(float f) {
        if (this.f18444b0 != f) {
            this.f18444b0 = f;
            invalidateSelf();
            m9980B1();
        }
    }

    /* renamed from: c1 */
    public int[] m9904c1() {
        return this.f18415E0;
    }

    /* renamed from: c2 */
    public void m9903c2(int i) {
        m9905b2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: d1 */
    public ColorStateList m9902d1() {
        return this.f18435S;
    }

    /* renamed from: d2 */
    public void m9901d2(ColorStateList colorStateList) {
        if (this.f18417G != colorStateList) {
            this.f18417G = colorStateList;
            if (this.f18428L0) {
                m16563l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = 0;
        int i2 = this.f18468z0;
        if (i2 < 255) {
            i = C2576a.m16679a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        }
        m9966G0(canvas, bounds);
        m9975D0(canvas, bounds);
        if (this.f18428L0) {
            super.draw(canvas);
        }
        m9969F0(canvas, bounds);
        m9960I0(canvas, bounds);
        m9972E0(canvas, bounds);
        m9978C0(canvas, bounds);
        if (this.f18424J0) {
            m9954K0(canvas, bounds);
        }
        m9963H0(canvas, bounds);
        m9957J0(canvas, bounds);
        if (this.f18468z0 >= 255) {
            return;
        }
        canvas.restoreToCount(i);
    }

    /* renamed from: e1 */
    public void m9900e1(RectF rectF) {
        m9861v0(getBounds(), rectF);
    }

    /* renamed from: e2 */
    public void m9899e2(int i) {
        m9901d2(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: f2 */
    public void m9897f2(float f) {
        if (this.f18419H != f) {
            this.f18419H = f;
            this.f18453k0.setStrokeWidth(f);
            if (this.f18428L0) {
                super.m16561m0(f);
            }
            invalidateSelf();
        }
    }

    /* renamed from: g2 */
    public void m9895g2(int i) {
        m9897f2(this.f18452j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18468z0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f18408A0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f18411C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f18444b0 + m9870s0() + this.f18447e0 + this.f18459q0.m9323f(m9882n1().toString()) + this.f18448f0 + m9858w0() + this.f18451i0), this.f18426K0);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18428L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f18413D);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f18413D);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h1 */
    public TextUtils.TruncateAt m9894h1() {
        return this.f18422I0;
    }

    /* renamed from: i1 */
    public C2567h m9892i1() {
        return this.f18443a0;
    }

    /* renamed from: i2 */
    public void m9891i2(Drawable drawable) {
        Drawable m9915X0 = m9915X0();
        if (m9915X0 != drawable) {
            float m9858w0 = m9858w0();
            this.f18433Q = drawable != null ? C0485a.m24537r(drawable).mutate() : null;
            if (C2596b.f11827a) {
                m9913X2();
            }
            float m9858w02 = m9858w0();
            m9919V2(m9915X0);
            if (m9922U2()) {
                m9876q0(this.f18433Q);
            }
            invalidateSelf();
            if (m9858w0 == m9858w02) {
                return;
            }
            m9980B1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m9854x1(this.f18407A) || m9854x1(this.f18409B) || m9854x1(this.f18417G) || (this.f18416F0 && m9854x1(this.f18418G0)) || m9848z1(this.f18459q0.m9325d()) || m9984A0() || m9851y1(this.f18427L) || m9851y1(this.f18440X) || m9854x1(this.f18412C0);
    }

    /* renamed from: j1 */
    public float m9890j1() {
        return this.f18446d0;
    }

    /* renamed from: j2 */
    public void m9889j2(CharSequence charSequence) {
        if (this.f18437U != charSequence) {
            this.f18437U = C1058a.m21901c().m21896h(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: k1 */
    public float m9888k1() {
        return this.f18445c0;
    }

    /* renamed from: k2 */
    public void m9887k2(float f) {
        if (this.f18450h0 != f) {
            this.f18450h0 = f;
            invalidateSelf();
            if (!m9922U2()) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: l1 */
    public ColorStateList m9886l1() {
        return this.f18421I;
    }

    /* renamed from: l2 */
    public void m9885l2(int i) {
        m9887k2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: m1 */
    public C2567h m9884m1() {
        return this.f18442Z;
    }

    /* renamed from: m2 */
    public void m9883m2(int i) {
        m9891i2(C0873a.m22740d(this.f18452j0, i));
    }

    /* renamed from: n1 */
    public CharSequence m9882n1() {
        return this.f18423J;
    }

    /* renamed from: n2 */
    public void m9881n2(float f) {
        if (this.f18436T != f) {
            this.f18436T = f;
            invalidateSelf();
            if (!m9922U2()) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: o1 */
    public C2588d m9880o1() {
        return this.f18459q0.m9325d();
    }

    /* renamed from: o2 */
    public void m9879o2(int i) {
        m9881n2(this.f18452j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m9925T2()) {
            onLayoutDirectionChanged |= C0485a.m24542m(this.f18427L, i);
        }
        if (m9928S2()) {
            onLayoutDirectionChanged |= C0485a.m24542m(this.f18440X, i);
        }
        if (m9922U2()) {
            onLayoutDirectionChanged |= C0485a.m24542m(this.f18433Q, i);
        }
        if (onLayoutDirectionChanged) {
            invalidateSelf();
            return true;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (m9925T2()) {
            onLevelChange |= this.f18427L.setLevel(i);
        }
        if (m9928S2()) {
            onLevelChange |= this.f18440X.setLevel(i);
        }
        if (m9922U2()) {
            onLevelChange |= this.f18433Q.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4877k.AbstractC4879b
    public boolean onStateChange(int[] iArr) {
        if (this.f18428L0) {
            super.onStateChange(iArr);
        }
        return m9977C1(iArr, m9904c1());
    }

    /* renamed from: p1 */
    public float m9878p1() {
        return this.f18448f0;
    }

    /* renamed from: p2 */
    public void m9877p2(float f) {
        if (this.f18449g0 != f) {
            this.f18449g0 = f;
            invalidateSelf();
            if (!m9922U2()) {
                return;
            }
            m9980B1();
        }
    }

    /* renamed from: q1 */
    public float m9875q1() {
        return this.f18447e0;
    }

    /* renamed from: q2 */
    public void m9874q2(int i) {
        m9877p2(this.f18452j0.getResources().getDimension(i));
    }

    /* renamed from: r2 */
    public boolean m9871r2(int[] iArr) {
        if (!Arrays.equals(this.f18415E0, iArr)) {
            this.f18415E0 = iArr;
            if (!m9922U2()) {
                return false;
            }
            return m9977C1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s0 */
    public float m9870s0() {
        if (m9925T2() || m9928S2()) {
            return this.f18445c0 + m9896g1() + this.f18446d0;
        }
        return 0.0f;
    }

    /* renamed from: s1 */
    public boolean m9869s1() {
        return this.f18416F0;
    }

    /* renamed from: s2 */
    public void m9868s2(ColorStateList colorStateList) {
        if (this.f18435S != colorStateList) {
            this.f18435S = colorStateList;
            if (m9922U2()) {
                C0485a.m24540o(this.f18433Q, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f18468z0 != i) {
            this.f18468z0 = i;
            invalidateSelf();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f18408A0 != colorFilter) {
            this.f18408A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        if (this.f18412C0 != colorStateList) {
            this.f18412C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2606h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f18414D0 != mode) {
            this.f18414D0 = mode;
            this.f18410B0 = C2579a.m16669b(this, this.f18412C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m9925T2()) {
            visible |= this.f18427L.setVisible(z, z2);
        }
        if (m9928S2()) {
            visible |= this.f18440X.setVisible(z, z2);
        }
        if (m9922U2()) {
            visible |= this.f18433Q.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t2 */
    public void m9865t2(int i) {
        m9868s2(C0873a.m22741c(this.f18452j0, i));
    }

    /* renamed from: u1 */
    public boolean m9863u1() {
        return this.f18438V;
    }

    /* renamed from: u2 */
    public void m9862u2(boolean z) {
        if (this.f18432P != z) {
            boolean m9922U2 = m9922U2();
            this.f18432P = z;
            boolean m9922U22 = m9922U2();
            if (!(m9922U2 != m9922U22)) {
                return;
            }
            if (m9922U22) {
                m9876q0(this.f18433Q);
            } else {
                m9919V2(this.f18433Q);
            }
            invalidateSelf();
            m9980B1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v1 */
    public boolean m9860v1() {
        return m9851y1(this.f18433Q);
    }

    /* renamed from: v2 */
    public void m9859v2(AbstractC4747a abstractC4747a) {
        this.f18420H0 = new WeakReference<>(abstractC4747a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public float m9858w0() {
        if (m9922U2()) {
            return this.f18449g0 + this.f18436T + this.f18450h0;
        }
        return 0.0f;
    }

    /* renamed from: w1 */
    public boolean m9857w1() {
        return this.f18432P;
    }

    /* renamed from: w2 */
    public void m9856w2(TextUtils.TruncateAt truncateAt) {
        this.f18422I0 = truncateAt;
    }

    /* renamed from: x2 */
    public void m9853x2(C2567h c2567h) {
        this.f18443a0 = c2567h;
    }

    /* renamed from: y2 */
    public void m9850y2(int i) {
        m9853x2(C2567h.m16756d(this.f18452j0, i));
    }

    /* renamed from: z0 */
    Paint.Align m9849z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f18423J != null) {
            float m9870s0 = this.f18444b0 + m9870s0() + this.f18447e0;
            if (C0485a.m24549f(this) == 0) {
                pointF.x = rect.left + m9870s0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - m9870s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m9852y0();
        }
        return align;
    }

    /* renamed from: z2 */
    public void m9847z2(float f) {
        if (this.f18446d0 != f) {
            float m9870s0 = m9870s0();
            this.f18446d0 = f;
            float m9870s02 = m9870s0();
            invalidateSelf();
            if (m9870s0 == m9870s02) {
                return;
            }
            m9980B1();
        }
    }
}
