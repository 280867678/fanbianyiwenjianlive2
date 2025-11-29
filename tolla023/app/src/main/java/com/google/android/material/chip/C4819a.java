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
import com.google.android.material.internal.C4950k;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p029d.C1025a;
import p006b.p028g.p036j.C1066a;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p172o.C2600a;
import p063c.p120j.p121a.p168b.p173p.C2601a;
import p063c.p120j.p121a.p168b.p175r.C2603a;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p179v.C2612d;
import p063c.p120j.p121a.p168b.p180w.C2620b;
import p063c.p120j.p121a.p168b.p182y.C2630h;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class C4819a extends C2630h implements AbstractC0486b, Drawable.Callback, C4950k.AbstractC4952b {

    /* renamed from: y */
    private static final int[] f18578y = {16842910};

    /* renamed from: z */
    private static final ShapeDrawable f18579z = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    private ColorStateList f18580A;

    /* renamed from: A0 */
    private ColorFilter f18581A0;

    /* renamed from: B */
    private ColorStateList f18582B;

    /* renamed from: B0 */
    private PorterDuffColorFilter f18583B0;

    /* renamed from: C */
    private float f18584C;

    /* renamed from: C0 */
    private ColorStateList f18585C0;

    /* renamed from: E0 */
    private int[] f18588E0;

    /* renamed from: F0 */
    private boolean f18589F0;

    /* renamed from: G */
    private ColorStateList f18590G;

    /* renamed from: G0 */
    private ColorStateList f18591G0;

    /* renamed from: H */
    private float f18592H;

    /* renamed from: I */
    private ColorStateList f18594I;

    /* renamed from: I0 */
    private TextUtils.TruncateAt f18595I0;

    /* renamed from: K */
    private boolean f18598K;

    /* renamed from: K0 */
    private int f18599K0;

    /* renamed from: L */
    private Drawable f18600L;

    /* renamed from: L0 */
    private boolean f18601L0;

    /* renamed from: M */
    private ColorStateList f18602M;

    /* renamed from: N */
    private float f18603N;

    /* renamed from: O */
    private boolean f18604O;

    /* renamed from: P */
    private boolean f18605P;

    /* renamed from: Q */
    private Drawable f18606Q;

    /* renamed from: R */
    private Drawable f18607R;

    /* renamed from: S */
    private ColorStateList f18608S;

    /* renamed from: T */
    private float f18609T;

    /* renamed from: U */
    private CharSequence f18610U;

    /* renamed from: V */
    private boolean f18611V;

    /* renamed from: W */
    private boolean f18612W;

    /* renamed from: X */
    private Drawable f18613X;

    /* renamed from: Y */
    private ColorStateList f18614Y;

    /* renamed from: Z */
    private C2591h f18615Z;

    /* renamed from: a0 */
    private C2591h f18616a0;

    /* renamed from: b0 */
    private float f18617b0;

    /* renamed from: c0 */
    private float f18618c0;

    /* renamed from: d0 */
    private float f18619d0;

    /* renamed from: e0 */
    private float f18620e0;

    /* renamed from: f0 */
    private float f18621f0;

    /* renamed from: g0 */
    private float f18622g0;

    /* renamed from: h0 */
    private float f18623h0;

    /* renamed from: i0 */
    private float f18624i0;

    /* renamed from: j0 */
    private final Context f18625j0;

    /* renamed from: q0 */
    private final C4950k f18632q0;

    /* renamed from: r0 */
    private int f18633r0;

    /* renamed from: s0 */
    private int f18634s0;

    /* renamed from: t0 */
    private int f18635t0;

    /* renamed from: u0 */
    private int f18636u0;

    /* renamed from: v0 */
    private int f18637v0;

    /* renamed from: w0 */
    private int f18638w0;

    /* renamed from: x0 */
    private boolean f18639x0;

    /* renamed from: y0 */
    private int f18640y0;

    /* renamed from: D */
    private float f18586D = -1.0f;

    /* renamed from: k0 */
    private final Paint f18626k0 = new Paint(1);

    /* renamed from: m0 */
    private final Paint.FontMetrics f18628m0 = new Paint.FontMetrics();

    /* renamed from: n0 */
    private final RectF f18629n0 = new RectF();

    /* renamed from: o0 */
    private final PointF f18630o0 = new PointF();

    /* renamed from: p0 */
    private final Path f18631p0 = new Path();

    /* renamed from: z0 */
    private int f18641z0 = 255;

    /* renamed from: D0 */
    private PorterDuff.Mode f18587D0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: H0 */
    private WeakReference<AbstractC4820a> f18593H0 = new WeakReference<>(null);

    /* renamed from: J */
    private CharSequence f18596J = "";

    /* renamed from: l0 */
    private final Paint f18627l0 = null;

    /* renamed from: J0 */
    private boolean f18597J0 = true;

    /* renamed from: com.google.android.material.chip.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4820a {
        /* renamed from: a */
        void mo10756a();
    }

    private C4819a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m17603P(context);
        this.f18625j0 = context;
        C4950k c4950k = new C4950k(this);
        this.f18632q0 = c4950k;
        c4950k.m10234e().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f18578y;
        setState(iArr);
        m10781r2(iArr);
        if (C2620b.f11855a) {
            f18579z.setTint(-1);
        }
    }

    /* renamed from: A0 */
    private boolean m10894A0() {
        return this.f18612W && this.f18613X != null && this.f18611V;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m10893A1(AttributeSet attributeSet, int i, int i2) {
        TextUtils.TruncateAt truncateAt;
        int i3;
        int i4;
        TypedArray m10214h = C4956n.m10214h(this.f18625j0, attributeSet, C2583l.f11293I0, i, i2, new int[0]);
        this.f18601L0 = m10214h.hasValue(C2583l.f11694u1);
        m10803h2(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11551h1));
        m10860L1(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11413U0));
        m10819Z1(m10214h.getDimension(C2583l.f11496c1, 0.0f));
        int i5 = C2583l.f11423V0;
        if (m10214h.hasValue(i5)) {
            m10854N1(m10214h.getDimension(i5, 0.0f));
        }
        m10811d2(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11529f1));
        m10807f2(m10214h.getDimension(C2583l.f11540g1, 0.0f));
        m10880E2(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11683t1));
        m10865J2(m10214h.getText(C2583l.f11353O0));
        C2612d m17648f = C2611c.m17648f(this.f18625j0, m10214h, C2583l.f11303J0);
        m17648f.f11842n = m10214h.getDimension(C2583l.f11313K0, m17648f.f11842n);
        m10862K2(m17648f);
        int i6 = m10214h.getInt(C2583l.f11333M0, 0);
        if (i6 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else if (i6 != 2) {
            if (i6 == 3) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            m10821Y1(m10214h.getBoolean(C2583l.f11485b1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                m10821Y1(m10214h.getBoolean(C2583l.f11453Y0, false));
            }
            m10842R1(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11443X0));
            i3 = C2583l.f11474a1;
            if (m10214h.hasValue(i3)) {
                m10830V1(C2611c.m17653a(this.f18625j0, m10214h, i3));
            }
            m10836T1(m10214h.getDimension(C2583l.f11463Z0, -1.0f));
            m10772u2(m10214h.getBoolean(C2583l.f11628o1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                m10772u2(m10214h.getBoolean(C2583l.f11573j1, false));
            }
            m10801i2(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11562i1));
            m10778s2(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11617n1));
            m10791n2(m10214h.getDimension(C2583l.f11595l1, 0.0f));
            m10884D1(m10214h.getBoolean(C2583l.f11363P0, false));
            m10863K1(m10214h.getBoolean(C2583l.f11403T0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                m10863K1(m10214h.getBoolean(C2583l.f11383R0, false));
            }
            m10878F1(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11373Q0));
            i4 = C2583l.f11393S0;
            if (m10214h.hasValue(i4)) {
                m10872H1(C2611c.m17653a(this.f18625j0, m10214h, i4));
            }
            m10871H2(C2591h.m17764c(this.f18625j0, m10214h, C2583l.f11705v1));
            m10763x2(C2591h.m17764c(this.f18625j0, m10214h, C2583l.f11650q1));
            m10815b2(m10214h.getDimension(C2583l.f11518e1, 0.0f));
            m10889B2(m10214h.getDimension(C2583l.f11672s1, 0.0f));
            m10757z2(m10214h.getDimension(C2583l.f11661r1, 0.0f));
            m10850O2(m10214h.getDimension(C2583l.f11727x1, 0.0f));
            m10856M2(m10214h.getDimension(C2583l.f11716w1, 0.0f));
            m10787p2(m10214h.getDimension(C2583l.f11606m1, 0.0f));
            m10797k2(m10214h.getDimension(C2583l.f11584k1, 0.0f));
            m10848P1(m10214h.getDimension(C2583l.f11433W0, 0.0f));
            m10883D2(m10214h.getDimensionPixelSize(C2583l.f11343N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
            m10214h.recycle();
        } else {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        m10766w2(truncateAt);
        m10821Y1(m10214h.getBoolean(C2583l.f11485b1, false));
        if (attributeSet != null) {
            m10821Y1(m10214h.getBoolean(C2583l.f11453Y0, false));
        }
        m10842R1(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11443X0));
        i3 = C2583l.f11474a1;
        if (m10214h.hasValue(i3)) {
        }
        m10836T1(m10214h.getDimension(C2583l.f11463Z0, -1.0f));
        m10772u2(m10214h.getBoolean(C2583l.f11628o1, false));
        if (attributeSet != null) {
            m10772u2(m10214h.getBoolean(C2583l.f11573j1, false));
        }
        m10801i2(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11562i1));
        m10778s2(C2611c.m17653a(this.f18625j0, m10214h, C2583l.f11617n1));
        m10791n2(m10214h.getDimension(C2583l.f11595l1, 0.0f));
        m10884D1(m10214h.getBoolean(C2583l.f11363P0, false));
        m10863K1(m10214h.getBoolean(C2583l.f11403T0, false));
        if (attributeSet != null) {
            m10863K1(m10214h.getBoolean(C2583l.f11383R0, false));
        }
        m10878F1(C2611c.m17650d(this.f18625j0, m10214h, C2583l.f11373Q0));
        i4 = C2583l.f11393S0;
        if (m10214h.hasValue(i4)) {
        }
        m10871H2(C2591h.m17764c(this.f18625j0, m10214h, C2583l.f11705v1));
        m10763x2(C2591h.m17764c(this.f18625j0, m10214h, C2583l.f11650q1));
        m10815b2(m10214h.getDimension(C2583l.f11518e1, 0.0f));
        m10889B2(m10214h.getDimension(C2583l.f11672s1, 0.0f));
        m10757z2(m10214h.getDimension(C2583l.f11661r1, 0.0f));
        m10850O2(m10214h.getDimension(C2583l.f11727x1, 0.0f));
        m10856M2(m10214h.getDimension(C2583l.f11716w1, 0.0f));
        m10787p2(m10214h.getDimension(C2583l.f11606m1, 0.0f));
        m10797k2(m10214h.getDimension(C2583l.f11584k1, 0.0f));
        m10848P1(m10214h.getDimension(C2583l.f11433W0, 0.0f));
        m10883D2(m10214h.getDimensionPixelSize(C2583l.f11343N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
        m10214h.recycle();
    }

    /* renamed from: B0 */
    public static C4819a m10891B0(Context context, AttributeSet attributeSet, int i, int i2) {
        C4819a c4819a = new C4819a(context, attributeSet, i, i2);
        c4819a.m10893A1(attributeSet, i, i2);
        return c4819a;
    }

    /* renamed from: C0 */
    private void m10888C0(Canvas canvas, Rect rect) {
        if (m10838S2()) {
            m10783r0(rect, this.f18629n0);
            RectF rectF = this.f18629n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18613X.setBounds(0, 0, (int) this.f18629n0.width(), (int) this.f18629n0.height());
            this.f18613X.draw(canvas);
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
    private boolean m10887C1(int[] iArr, int[] iArr2) {
        boolean z;
        int colorForState;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f18580A;
        int m17571l = m17571l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f18633r0) : 0);
        boolean z2 = true;
        if (this.f18633r0 != m17571l) {
            this.f18633r0 = m17571l;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.f18582B;
        int m17571l2 = m17571l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f18634s0) : 0);
        if (this.f18634s0 != m17571l2) {
            this.f18634s0 = m17571l2;
            onStateChange = true;
        }
        int m17680f = C2601a.m17680f(m17571l, m17571l2);
        if ((this.f18635t0 != m17680f) | (m17554x() == null)) {
            this.f18635t0 = m17680f;
            m17592a0(ColorStateList.valueOf(m17680f));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f18590G;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f18636u0) : 0;
        if (this.f18636u0 != colorForState2) {
            this.f18636u0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.f18591G0 == null || !C2620b.m17624e(iArr)) ? 0 : this.f18591G0.getColorForState(iArr, this.f18637v0);
        if (this.f18637v0 != colorForState3) {
            this.f18637v0 = colorForState3;
            if (this.f18589F0) {
                onStateChange = true;
            }
        }
        int colorForState4 = (this.f18632q0.m10235d() == null || this.f18632q0.m10235d().f11829a == null) ? 0 : this.f18632q0.m10235d().f11829a.getColorForState(iArr, this.f18638w0);
        if (this.f18638w0 != colorForState4) {
            this.f18638w0 = colorForState4;
            onStateChange = true;
        }
        boolean z3 = m10776t1(getState(), 16842912) && this.f18611V;
        if (this.f18639x0 != z3 && this.f18613X != null) {
            float m10780s0 = m10780s0();
            this.f18639x0 = z3;
            if (m10780s0 != m10780s0()) {
                onStateChange = true;
                z = true;
                ColorStateList colorStateList4 = this.f18585C0;
                colorForState = colorStateList4 == null ? colorStateList4.getColorForState(iArr, this.f18640y0) : 0;
                if (this.f18640y0 == colorForState) {
                    this.f18640y0 = colorForState;
                    this.f18583B0 = C2603a.m17676b(this, this.f18585C0, this.f18587D0);
                } else {
                    z2 = onStateChange;
                }
                if (m10761y1(this.f18600L)) {
                    z2 |= this.f18600L.setState(iArr);
                }
                if (m10761y1(this.f18613X)) {
                    z2 |= this.f18613X.setState(iArr);
                }
                if (m10761y1(this.f18606Q)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z2 |= this.f18606Q.setState(iArr3);
                }
                if (C2620b.f11855a && m10761y1(this.f18607R)) {
                    z2 |= this.f18607R.setState(iArr2);
                }
                if (z2) {
                    invalidateSelf();
                }
                if (z) {
                    m10890B1();
                }
                return z2;
            }
            onStateChange = true;
        }
        z = false;
        ColorStateList colorStateList42 = this.f18585C0;
        if (colorStateList42 == null) {
        }
        if (this.f18640y0 == colorForState) {
        }
        if (m10761y1(this.f18600L)) {
        }
        if (m10761y1(this.f18613X)) {
        }
        if (m10761y1(this.f18606Q)) {
        }
        if (C2620b.f11855a) {
            z2 |= this.f18607R.setState(iArr2);
        }
        if (z2) {
        }
        if (z) {
        }
        return z2;
    }

    /* renamed from: D0 */
    private void m10885D0(Canvas canvas, Rect rect) {
        if (!this.f18601L0) {
            this.f18626k0.setColor(this.f18634s0);
            this.f18626k0.setStyle(Paint.Style.FILL);
            this.f18626k0.setColorFilter(m10782r1());
            this.f18629n0.set(rect);
            canvas.drawRoundRect(this.f18629n0, m10852O0(), m10852O0(), this.f18626k0);
        }
    }

    /* renamed from: E0 */
    private void m10882E0(Canvas canvas, Rect rect) {
        if (m10835T2()) {
            m10783r0(rect, this.f18629n0);
            RectF rectF = this.f18629n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18600L.setBounds(0, 0, (int) this.f18629n0.width(), (int) this.f18629n0.height());
            this.f18600L.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: F0 */
    private void m10879F0(Canvas canvas, Rect rect) {
        if (this.f18592H <= 0.0f || this.f18601L0) {
            return;
        }
        this.f18626k0.setColor(this.f18636u0);
        this.f18626k0.setStyle(Paint.Style.STROKE);
        if (!this.f18601L0) {
            this.f18626k0.setColorFilter(m10782r1());
        }
        RectF rectF = this.f18629n0;
        float f = this.f18592H;
        rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
        float f2 = this.f18586D - (this.f18592H / 2.0f);
        canvas.drawRoundRect(this.f18629n0, f2, f2, this.f18626k0);
    }

    /* renamed from: G0 */
    private void m10876G0(Canvas canvas, Rect rect) {
        if (!this.f18601L0) {
            this.f18626k0.setColor(this.f18633r0);
            this.f18626k0.setStyle(Paint.Style.FILL);
            this.f18629n0.set(rect);
            canvas.drawRoundRect(this.f18629n0, m10852O0(), m10852O0(), this.f18626k0);
        }
    }

    /* renamed from: H0 */
    private void m10873H0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (m10832U2()) {
            m10774u0(rect, this.f18629n0);
            RectF rectF = this.f18629n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18606Q.setBounds(0, 0, (int) this.f18629n0.width(), (int) this.f18629n0.height());
            if (C2620b.f11855a) {
                this.f18607R.setBounds(this.f18606Q.getBounds());
                this.f18607R.jumpToCurrentState();
                drawable = this.f18607R;
            } else {
                drawable = this.f18606Q;
            }
            drawable.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: I0 */
    private void m10870I0(Canvas canvas, Rect rect) {
        this.f18626k0.setColor(this.f18637v0);
        this.f18626k0.setStyle(Paint.Style.FILL);
        this.f18629n0.set(rect);
        if (!this.f18601L0) {
            canvas.drawRoundRect(this.f18629n0, m10852O0(), m10852O0(), this.f18626k0);
            return;
        }
        m17579h(new RectF(rect), this.f18631p0);
        super.m17563p(canvas, this.f18626k0, this.f18631p0, m17557u());
    }

    /* renamed from: J0 */
    private void m10867J0(Canvas canvas, Rect rect) {
        Paint paint = this.f18627l0;
        if (paint != null) {
            paint.setColor(C1025a.m23067e(-16777216, 127));
            canvas.drawRect(rect, this.f18627l0);
            if (m10835T2() || m10838S2()) {
                m10783r0(rect, this.f18629n0);
                canvas.drawRect(this.f18629n0, this.f18627l0);
            }
            if (this.f18596J != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f18627l0);
            }
            if (m10832U2()) {
                m10774u0(rect, this.f18629n0);
                canvas.drawRect(this.f18629n0, this.f18627l0);
            }
            this.f18627l0.setColor(C1025a.m23067e(-65536, 127));
            m10777t0(rect, this.f18629n0);
            canvas.drawRect(this.f18629n0, this.f18627l0);
            this.f18627l0.setColor(C1025a.m23067e(-16711936, 127));
            m10771v0(rect, this.f18629n0);
            canvas.drawRect(this.f18629n0, this.f18627l0);
        }
    }

    /* renamed from: K0 */
    private void m10864K0(Canvas canvas, Rect rect) {
        if (this.f18596J != null) {
            Paint.Align m10759z0 = m10759z0(rect, this.f18630o0);
            m10765x0(rect, this.f18629n0);
            if (this.f18632q0.m10235d() != null) {
                this.f18632q0.m10234e().drawableState = getState();
                this.f18632q0.m10229j(this.f18625j0);
            }
            this.f18632q0.m10234e().setTextAlign(m10759z0);
            int i = 0;
            boolean z = Math.round(this.f18632q0.m10233f(m10792n1().toString())) > Math.round(this.f18629n0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f18629n0);
            }
            CharSequence charSequence = this.f18596J;
            if (z && this.f18595I0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f18632q0.m10234e(), this.f18629n0.width(), this.f18595I0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f18630o0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f18632q0.m10234e());
            if (!z) {
                return;
            }
            canvas.restoreToCount(i);
        }
    }

    /* renamed from: S2 */
    private boolean m10838S2() {
        return this.f18612W && this.f18613X != null && this.f18639x0;
    }

    /* renamed from: T2 */
    private boolean m10835T2() {
        return this.f18598K && this.f18600L != null;
    }

    /* renamed from: U2 */
    private boolean m10832U2() {
        return this.f18605P && this.f18606Q != null;
    }

    /* renamed from: V2 */
    private void m10829V2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: W2 */
    private void m10826W2() {
        this.f18591G0 = this.f18589F0 ? C2620b.m17625d(this.f18594I) : null;
    }

    @TargetApi(21)
    /* renamed from: X2 */
    private void m10823X2() {
        this.f18607R = new RippleDrawable(C2620b.m17625d(m10796l1()), this.f18606Q, f18579z);
    }

    /* renamed from: f1 */
    private float m10808f1() {
        Drawable drawable = this.f18639x0 ? this.f18613X : this.f18600L;
        float f = this.f18603N;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(C4962s.m10202c(this.f18625j0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    /* renamed from: g1 */
    private float m10806g1() {
        Drawable drawable = this.f18639x0 ? this.f18613X : this.f18600L;
        float f = this.f18603N;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* renamed from: h2 */
    private void m10803h2(ColorStateList colorStateList) {
        if (this.f18580A != colorStateList) {
            this.f18580A = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: q0 */
    private void m10786q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C0485a.m25577m(drawable, C0485a.m25584f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f18606Q) {
            if (drawable.isStateful()) {
                drawable.setState(m10814c1());
            }
            C0485a.m25575o(drawable, this.f18608S);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.f18600L;
        if (drawable != drawable2 || !this.f18604O) {
            return;
        }
        C0485a.m25575o(drawable2, this.f18602M);
    }

    /* renamed from: r0 */
    private void m10783r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m10835T2() || m10838S2()) {
            float f = this.f18617b0 + this.f18618c0;
            float m10806g1 = m10806g1();
            if (C0485a.m25584f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + m10806g1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - m10806g1;
            }
            float m10808f1 = m10808f1();
            float exactCenterY = rect.exactCenterY() - (m10808f1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + m10808f1;
        }
    }

    /* renamed from: r1 */
    private ColorFilter m10782r1() {
        ColorFilter colorFilter = this.f18581A0;
        return colorFilter != null ? colorFilter : this.f18583B0;
    }

    /* renamed from: t0 */
    private void m10777t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m10832U2()) {
            float f = this.f18624i0 + this.f18623h0 + this.f18609T + this.f18622g0 + this.f18621f0;
            if (C0485a.m25584f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: t1 */
    private static boolean m10776t1(int[] iArr, int i) {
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
    private void m10774u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m10832U2()) {
            float f = this.f18624i0 + this.f18623h0;
            if (C0485a.m25584f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f18609T;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f18609T;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.f18609T;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* renamed from: v0 */
    private void m10771v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m10832U2()) {
            float f = this.f18624i0 + this.f18623h0 + this.f18609T + this.f18622g0 + this.f18621f0;
            if (C0485a.m25584f(this) == 0) {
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
    private void m10765x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f18596J != null) {
            float m10780s0 = this.f18617b0 + m10780s0() + this.f18620e0;
            float m10768w0 = this.f18624i0 + m10768w0() + this.f18621f0;
            if (C0485a.m25584f(this) == 0) {
                rectF.left = rect.left + m10780s0;
                rectF.right = rect.right - m10768w0;
            } else {
                rectF.left = rect.left + m10768w0;
                rectF.right = rect.right - m10780s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x1 */
    private static boolean m10764x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: y0 */
    private float m10762y0() {
        this.f18632q0.m10234e().getFontMetrics(this.f18628m0);
        Paint.FontMetrics fontMetrics = this.f18628m0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: y1 */
    private static boolean m10761y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: z1 */
    private static boolean m10758z1(C2612d c2612d) {
        ColorStateList colorStateList;
        return (c2612d == null || (colorStateList = c2612d.f11829a) == null || !colorStateList.isStateful()) ? false : true;
    }

    /* renamed from: A2 */
    public void m10892A2(int i) {
        m10757z2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: B1 */
    protected void m10890B1() {
        AbstractC4820a abstractC4820a = this.f18593H0.get();
        if (abstractC4820a != null) {
            abstractC4820a.mo10756a();
        }
    }

    /* renamed from: B2 */
    public void m10889B2(float f) {
        if (this.f18618c0 != f) {
            float m10780s0 = m10780s0();
            this.f18618c0 = f;
            float m10780s02 = m10780s0();
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: C2 */
    public void m10886C2(int i) {
        m10889B2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: D1 */
    public void m10884D1(boolean z) {
        if (this.f18611V != z) {
            this.f18611V = z;
            float m10780s0 = m10780s0();
            if (!z && this.f18639x0) {
                this.f18639x0 = false;
            }
            float m10780s02 = m10780s0();
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: D2 */
    public void m10883D2(int i) {
        this.f18599K0 = i;
    }

    /* renamed from: E1 */
    public void m10881E1(int i) {
        m10884D1(this.f18625j0.getResources().getBoolean(i));
    }

    /* renamed from: E2 */
    public void m10880E2(ColorStateList colorStateList) {
        if (this.f18594I != colorStateList) {
            this.f18594I = colorStateList;
            m10826W2();
            onStateChange(getState());
        }
    }

    /* renamed from: F1 */
    public void m10878F1(Drawable drawable) {
        if (this.f18613X != drawable) {
            float m10780s0 = m10780s0();
            this.f18613X = drawable;
            float m10780s02 = m10780s0();
            m10829V2(this.f18613X);
            m10786q0(this.f18613X);
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: F2 */
    public void m10877F2(int i) {
        m10880E2(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: G1 */
    public void m10875G1(int i) {
        m10878F1(C0881a.m23785d(this.f18625j0, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G2 */
    public void m10874G2(boolean z) {
        this.f18597J0 = z;
    }

    /* renamed from: H1 */
    public void m10872H1(ColorStateList colorStateList) {
        if (this.f18614Y != colorStateList) {
            this.f18614Y = colorStateList;
            if (m10894A0()) {
                C0485a.m25575o(this.f18613X, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: H2 */
    public void m10871H2(C2591h c2591h) {
        this.f18615Z = c2591h;
    }

    /* renamed from: I1 */
    public void m10869I1(int i) {
        m10872H1(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: I2 */
    public void m10868I2(int i) {
        m10871H2(C2591h.m17763d(this.f18625j0, i));
    }

    /* renamed from: J1 */
    public void m10866J1(int i) {
        m10863K1(this.f18625j0.getResources().getBoolean(i));
    }

    /* renamed from: J2 */
    public void m10865J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f18596J, charSequence)) {
            this.f18596J = charSequence;
            this.f18632q0.m10230i(true);
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: K1 */
    public void m10863K1(boolean z) {
        if (this.f18612W != z) {
            boolean m10838S2 = m10838S2();
            this.f18612W = z;
            boolean m10838S22 = m10838S2();
            if (!(m10838S2 != m10838S22)) {
                return;
            }
            if (m10838S22) {
                m10786q0(this.f18613X);
            } else {
                m10829V2(this.f18613X);
            }
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: K2 */
    public void m10862K2(C2612d c2612d) {
        this.f18632q0.m10231h(c2612d, this.f18625j0);
    }

    /* renamed from: L0 */
    public Drawable m10861L0() {
        return this.f18613X;
    }

    /* renamed from: L1 */
    public void m10860L1(ColorStateList colorStateList) {
        if (this.f18582B != colorStateList) {
            this.f18582B = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: L2 */
    public void m10859L2(int i) {
        m10862K2(new C2612d(this.f18625j0, i));
    }

    /* renamed from: M0 */
    public ColorStateList m10858M0() {
        return this.f18614Y;
    }

    /* renamed from: M1 */
    public void m10857M1(int i) {
        m10860L1(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: M2 */
    public void m10856M2(float f) {
        if (this.f18621f0 != f) {
            this.f18621f0 = f;
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: N0 */
    public ColorStateList m10855N0() {
        return this.f18582B;
    }

    @Deprecated
    /* renamed from: N1 */
    public void m10854N1(float f) {
        if (this.f18586D != f) {
            this.f18586D = f;
            setShapeAppearanceModel(m17615D().m17520w(f));
        }
    }

    /* renamed from: N2 */
    public void m10853N2(int i) {
        m10856M2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: O0 */
    public float m10852O0() {
        return this.f18601L0 ? m17610I() : this.f18586D;
    }

    @Deprecated
    /* renamed from: O1 */
    public void m10851O1(int i) {
        m10854N1(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: O2 */
    public void m10850O2(float f) {
        if (this.f18620e0 != f) {
            this.f18620e0 = f;
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: P0 */
    public float m10849P0() {
        return this.f18624i0;
    }

    /* renamed from: P1 */
    public void m10848P1(float f) {
        if (this.f18624i0 != f) {
            this.f18624i0 = f;
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: P2 */
    public void m10847P2(int i) {
        m10850O2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: Q0 */
    public Drawable m10846Q0() {
        Drawable drawable = this.f18600L;
        if (drawable != null) {
            return C0485a.m25573q(drawable);
        }
        return null;
    }

    /* renamed from: Q1 */
    public void m10845Q1(int i) {
        m10848P1(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: Q2 */
    public void m10844Q2(boolean z) {
        if (this.f18589F0 != z) {
            this.f18589F0 = z;
            m10826W2();
            onStateChange(getState());
        }
    }

    /* renamed from: R0 */
    public float m10843R0() {
        return this.f18603N;
    }

    /* renamed from: R1 */
    public void m10842R1(Drawable drawable) {
        Drawable m10846Q0 = m10846Q0();
        if (m10846Q0 != drawable) {
            float m10780s0 = m10780s0();
            this.f18600L = drawable != null ? C0485a.m25572r(drawable).mutate() : null;
            float m10780s02 = m10780s0();
            m10829V2(m10846Q0);
            if (m10835T2()) {
                m10786q0(this.f18600L);
            }
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: R2 */
    public boolean m10841R2() {
        return this.f18597J0;
    }

    /* renamed from: S0 */
    public ColorStateList m10840S0() {
        return this.f18602M;
    }

    /* renamed from: S1 */
    public void m10839S1(int i) {
        m10842R1(C0881a.m23785d(this.f18625j0, i));
    }

    /* renamed from: T0 */
    public float m10837T0() {
        return this.f18584C;
    }

    /* renamed from: T1 */
    public void m10836T1(float f) {
        if (this.f18603N != f) {
            float m10780s0 = m10780s0();
            this.f18603N = f;
            float m10780s02 = m10780s0();
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: U0 */
    public float m10834U0() {
        return this.f18617b0;
    }

    /* renamed from: U1 */
    public void m10833U1(int i) {
        m10836T1(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: V0 */
    public ColorStateList m10831V0() {
        return this.f18590G;
    }

    /* renamed from: V1 */
    public void m10830V1(ColorStateList colorStateList) {
        this.f18604O = true;
        if (this.f18602M != colorStateList) {
            this.f18602M = colorStateList;
            if (m10835T2()) {
                C0485a.m25575o(this.f18600L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: W0 */
    public float m10828W0() {
        return this.f18592H;
    }

    /* renamed from: W1 */
    public void m10827W1(int i) {
        m10830V1(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: X0 */
    public Drawable m10825X0() {
        Drawable drawable = this.f18606Q;
        if (drawable != null) {
            return C0485a.m25573q(drawable);
        }
        return null;
    }

    /* renamed from: X1 */
    public void m10824X1(int i) {
        m10821Y1(this.f18625j0.getResources().getBoolean(i));
    }

    /* renamed from: Y0 */
    public CharSequence m10822Y0() {
        return this.f18610U;
    }

    /* renamed from: Y1 */
    public void m10821Y1(boolean z) {
        if (this.f18598K != z) {
            boolean m10835T2 = m10835T2();
            this.f18598K = z;
            boolean m10835T22 = m10835T2();
            if (!(m10835T2 != m10835T22)) {
                return;
            }
            if (m10835T22) {
                m10786q0(this.f18600L);
            } else {
                m10829V2(this.f18600L);
            }
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: Z0 */
    public float m10820Z0() {
        return this.f18623h0;
    }

    /* renamed from: Z1 */
    public void m10819Z1(float f) {
        if (this.f18584C != f) {
            this.f18584C = f;
            invalidateSelf();
            m10890B1();
        }
    }

    @Override // com.google.android.material.internal.C4950k.AbstractC4952b
    /* renamed from: a */
    public void mo10226a() {
        m10890B1();
        invalidateSelf();
    }

    /* renamed from: a1 */
    public float m10818a1() {
        return this.f18609T;
    }

    /* renamed from: a2 */
    public void m10817a2(int i) {
        m10819Z1(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: b1 */
    public float m10816b1() {
        return this.f18622g0;
    }

    /* renamed from: b2 */
    public void m10815b2(float f) {
        if (this.f18617b0 != f) {
            this.f18617b0 = f;
            invalidateSelf();
            m10890B1();
        }
    }

    /* renamed from: c1 */
    public int[] m10814c1() {
        return this.f18588E0;
    }

    /* renamed from: c2 */
    public void m10813c2(int i) {
        m10815b2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: d1 */
    public ColorStateList m10812d1() {
        return this.f18608S;
    }

    /* renamed from: d2 */
    public void m10811d2(ColorStateList colorStateList) {
        if (this.f18590G != colorStateList) {
            this.f18590G = colorStateList;
            if (this.f18601L0) {
                m17570l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = 0;
        int i2 = this.f18641z0;
        if (i2 < 255) {
            i = C2600a.m17686a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        }
        m10876G0(canvas, bounds);
        m10885D0(canvas, bounds);
        if (this.f18601L0) {
            super.draw(canvas);
        }
        m10879F0(canvas, bounds);
        m10870I0(canvas, bounds);
        m10882E0(canvas, bounds);
        m10888C0(canvas, bounds);
        if (this.f18597J0) {
            m10864K0(canvas, bounds);
        }
        m10873H0(canvas, bounds);
        m10867J0(canvas, bounds);
        if (this.f18641z0 >= 255) {
            return;
        }
        canvas.restoreToCount(i);
    }

    /* renamed from: e1 */
    public void m10810e1(RectF rectF) {
        m10771v0(getBounds(), rectF);
    }

    /* renamed from: e2 */
    public void m10809e2(int i) {
        m10811d2(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: f2 */
    public void m10807f2(float f) {
        if (this.f18592H != f) {
            this.f18592H = f;
            this.f18626k0.setStrokeWidth(f);
            if (this.f18601L0) {
                super.m17568m0(f);
            }
            invalidateSelf();
        }
    }

    /* renamed from: g2 */
    public void m10805g2(int i) {
        m10807f2(this.f18625j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18641z0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f18581A0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f18584C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f18617b0 + m10780s0() + this.f18620e0 + this.f18632q0.m10233f(m10792n1().toString()) + this.f18621f0 + m10768w0() + this.f18624i0), this.f18599K0);
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18601L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f18586D);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f18586D);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h1 */
    public TextUtils.TruncateAt m10804h1() {
        return this.f18595I0;
    }

    /* renamed from: i1 */
    public C2591h m10802i1() {
        return this.f18616a0;
    }

    /* renamed from: i2 */
    public void m10801i2(Drawable drawable) {
        Drawable m10825X0 = m10825X0();
        if (m10825X0 != drawable) {
            float m10768w0 = m10768w0();
            this.f18606Q = drawable != null ? C0485a.m25572r(drawable).mutate() : null;
            if (C2620b.f11855a) {
                m10823X2();
            }
            float m10768w02 = m10768w0();
            m10829V2(m10825X0);
            if (m10832U2()) {
                m10786q0(this.f18606Q);
            }
            invalidateSelf();
            if (m10768w0 == m10768w02) {
                return;
            }
            m10890B1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m10764x1(this.f18580A) || m10764x1(this.f18582B) || m10764x1(this.f18590G) || (this.f18589F0 && m10764x1(this.f18591G0)) || m10758z1(this.f18632q0.m10235d()) || m10894A0() || m10761y1(this.f18600L) || m10761y1(this.f18613X) || m10764x1(this.f18585C0);
    }

    /* renamed from: j1 */
    public float m10800j1() {
        return this.f18619d0;
    }

    /* renamed from: j2 */
    public void m10799j2(CharSequence charSequence) {
        if (this.f18610U != charSequence) {
            this.f18610U = C1066a.m22946c().m22941h(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: k1 */
    public float m10798k1() {
        return this.f18618c0;
    }

    /* renamed from: k2 */
    public void m10797k2(float f) {
        if (this.f18623h0 != f) {
            this.f18623h0 = f;
            invalidateSelf();
            if (!m10832U2()) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: l1 */
    public ColorStateList m10796l1() {
        return this.f18594I;
    }

    /* renamed from: l2 */
    public void m10795l2(int i) {
        m10797k2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: m1 */
    public C2591h m10794m1() {
        return this.f18615Z;
    }

    /* renamed from: m2 */
    public void m10793m2(int i) {
        m10801i2(C0881a.m23785d(this.f18625j0, i));
    }

    /* renamed from: n1 */
    public CharSequence m10792n1() {
        return this.f18596J;
    }

    /* renamed from: n2 */
    public void m10791n2(float f) {
        if (this.f18609T != f) {
            this.f18609T = f;
            invalidateSelf();
            if (!m10832U2()) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: o1 */
    public C2612d m10790o1() {
        return this.f18632q0.m10235d();
    }

    /* renamed from: o2 */
    public void m10789o2(int i) {
        m10791n2(this.f18625j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m10835T2()) {
            onLayoutDirectionChanged |= C0485a.m25577m(this.f18600L, i);
        }
        if (m10838S2()) {
            onLayoutDirectionChanged |= C0485a.m25577m(this.f18613X, i);
        }
        if (m10832U2()) {
            onLayoutDirectionChanged |= C0485a.m25577m(this.f18606Q, i);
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
        if (m10835T2()) {
            onLevelChange |= this.f18600L.setLevel(i);
        }
        if (m10838S2()) {
            onLevelChange |= this.f18613X.setLevel(i);
        }
        if (m10832U2()) {
            onLevelChange |= this.f18606Q.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4950k.AbstractC4952b
    public boolean onStateChange(int[] iArr) {
        if (this.f18601L0) {
            super.onStateChange(iArr);
        }
        return m10887C1(iArr, m10814c1());
    }

    /* renamed from: p1 */
    public float m10788p1() {
        return this.f18621f0;
    }

    /* renamed from: p2 */
    public void m10787p2(float f) {
        if (this.f18622g0 != f) {
            this.f18622g0 = f;
            invalidateSelf();
            if (!m10832U2()) {
                return;
            }
            m10890B1();
        }
    }

    /* renamed from: q1 */
    public float m10785q1() {
        return this.f18620e0;
    }

    /* renamed from: q2 */
    public void m10784q2(int i) {
        m10787p2(this.f18625j0.getResources().getDimension(i));
    }

    /* renamed from: r2 */
    public boolean m10781r2(int[] iArr) {
        if (!Arrays.equals(this.f18588E0, iArr)) {
            this.f18588E0 = iArr;
            if (!m10832U2()) {
                return false;
            }
            return m10887C1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s0 */
    public float m10780s0() {
        if (m10835T2() || m10838S2()) {
            return this.f18618c0 + m10806g1() + this.f18619d0;
        }
        return 0.0f;
    }

    /* renamed from: s1 */
    public boolean m10779s1() {
        return this.f18589F0;
    }

    /* renamed from: s2 */
    public void m10778s2(ColorStateList colorStateList) {
        if (this.f18608S != colorStateList) {
            this.f18608S = colorStateList;
            if (m10832U2()) {
                C0485a.m25575o(this.f18606Q, colorStateList);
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

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f18641z0 != i) {
            this.f18641z0 = i;
            invalidateSelf();
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f18581A0 != colorFilter) {
            this.f18581A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintList(ColorStateList colorStateList) {
        if (this.f18585C0 != colorStateList) {
            this.f18585C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p063c.p120j.p121a.p168b.p182y.C2630h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0486b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f18587D0 != mode) {
            this.f18587D0 = mode;
            this.f18583B0 = C2603a.m17676b(this, this.f18585C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m10835T2()) {
            visible |= this.f18600L.setVisible(z, z2);
        }
        if (m10838S2()) {
            visible |= this.f18613X.setVisible(z, z2);
        }
        if (m10832U2()) {
            visible |= this.f18606Q.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t2 */
    public void m10775t2(int i) {
        m10778s2(C0881a.m23786c(this.f18625j0, i));
    }

    /* renamed from: u1 */
    public boolean m10773u1() {
        return this.f18611V;
    }

    /* renamed from: u2 */
    public void m10772u2(boolean z) {
        if (this.f18605P != z) {
            boolean m10832U2 = m10832U2();
            this.f18605P = z;
            boolean m10832U22 = m10832U2();
            if (!(m10832U2 != m10832U22)) {
                return;
            }
            if (m10832U22) {
                m10786q0(this.f18606Q);
            } else {
                m10829V2(this.f18606Q);
            }
            invalidateSelf();
            m10890B1();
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
    public boolean m10770v1() {
        return m10761y1(this.f18606Q);
    }

    /* renamed from: v2 */
    public void m10769v2(AbstractC4820a abstractC4820a) {
        this.f18593H0 = new WeakReference<>(abstractC4820a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public float m10768w0() {
        if (m10832U2()) {
            return this.f18622g0 + this.f18609T + this.f18623h0;
        }
        return 0.0f;
    }

    /* renamed from: w1 */
    public boolean m10767w1() {
        return this.f18605P;
    }

    /* renamed from: w2 */
    public void m10766w2(TextUtils.TruncateAt truncateAt) {
        this.f18595I0 = truncateAt;
    }

    /* renamed from: x2 */
    public void m10763x2(C2591h c2591h) {
        this.f18616a0 = c2591h;
    }

    /* renamed from: y2 */
    public void m10760y2(int i) {
        m10763x2(C2591h.m17763d(this.f18625j0, i));
    }

    /* renamed from: z0 */
    Paint.Align m10759z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f18596J != null) {
            float m10780s0 = this.f18617b0 + m10780s0() + this.f18620e0;
            if (C0485a.m25584f(this) == 0) {
                pointF.x = rect.left + m10780s0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - m10780s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m10762y0();
        }
        return align;
    }

    /* renamed from: z2 */
    public void m10757z2(float f) {
        if (this.f18619d0 != f) {
            float m10780s0 = m10780s0();
            this.f18619d0 = f;
            float m10780s02 = m10780s0();
            invalidateSelf();
            if (m10780s0 == m10780s02) {
                return;
            }
            m10890B1();
        }
    }
}
