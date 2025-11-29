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
import androidx.core.graphics.drawable.AbstractC0475b;
import androidx.core.graphics.drawable.C0474a;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.internal.C4853k;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p029d.C0999a;
import p006b.p028g.p036j.C1040a;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p170o.C2558a;
import p063c.p118i.p119a.p166b.p171p.C2559a;
import p063c.p118i.p119a.p166b.p173r.C2561a;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p177v.C2570d;
import p063c.p118i.p119a.p166b.p178w.C2578b;
import p063c.p118i.p119a.p166b.p180y.C2588h;

/* renamed from: com.google.android.material.chip.a */
/* loaded from: classes.dex */
public class C4724a extends C2588h implements AbstractC0475b, Drawable.Callback, C4853k.AbstractC4855b {

    /* renamed from: y */
    private static final int[] f18392y = {16842910};

    /* renamed from: z */
    private static final ShapeDrawable f18393z = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    private ColorStateList f18394A;

    /* renamed from: A0 */
    private ColorFilter f18395A0;

    /* renamed from: B */
    private ColorStateList f18396B;

    /* renamed from: B0 */
    private PorterDuffColorFilter f18397B0;

    /* renamed from: C */
    private float f18398C;

    /* renamed from: C0 */
    private ColorStateList f18399C0;

    /* renamed from: E0 */
    private int[] f18402E0;

    /* renamed from: F0 */
    private boolean f18403F0;

    /* renamed from: G */
    private ColorStateList f18404G;

    /* renamed from: G0 */
    private ColorStateList f18405G0;

    /* renamed from: H */
    private float f18406H;

    /* renamed from: I */
    private ColorStateList f18408I;

    /* renamed from: I0 */
    private TextUtils.TruncateAt f18409I0;

    /* renamed from: K */
    private boolean f18412K;

    /* renamed from: K0 */
    private int f18413K0;

    /* renamed from: L */
    private Drawable f18414L;

    /* renamed from: L0 */
    private boolean f18415L0;

    /* renamed from: M */
    private ColorStateList f18416M;

    /* renamed from: N */
    private float f18417N;

    /* renamed from: O */
    private boolean f18418O;

    /* renamed from: P */
    private boolean f18419P;

    /* renamed from: Q */
    private Drawable f18420Q;

    /* renamed from: R */
    private Drawable f18421R;

    /* renamed from: S */
    private ColorStateList f18422S;

    /* renamed from: T */
    private float f18423T;

    /* renamed from: U */
    private CharSequence f18424U;

    /* renamed from: V */
    private boolean f18425V;

    /* renamed from: W */
    private boolean f18426W;

    /* renamed from: X */
    private Drawable f18427X;

    /* renamed from: Y */
    private ColorStateList f18428Y;

    /* renamed from: Z */
    private C2549h f18429Z;

    /* renamed from: a0 */
    private C2549h f18430a0;

    /* renamed from: b0 */
    private float f18431b0;

    /* renamed from: c0 */
    private float f18432c0;

    /* renamed from: d0 */
    private float f18433d0;

    /* renamed from: e0 */
    private float f18434e0;

    /* renamed from: f0 */
    private float f18435f0;

    /* renamed from: g0 */
    private float f18436g0;

    /* renamed from: h0 */
    private float f18437h0;

    /* renamed from: i0 */
    private float f18438i0;

    /* renamed from: j0 */
    private final Context f18439j0;

    /* renamed from: q0 */
    private final C4853k f18446q0;

    /* renamed from: r0 */
    private int f18447r0;

    /* renamed from: s0 */
    private int f18448s0;

    /* renamed from: t0 */
    private int f18449t0;

    /* renamed from: u0 */
    private int f18450u0;

    /* renamed from: v0 */
    private int f18451v0;

    /* renamed from: w0 */
    private int f18452w0;

    /* renamed from: x0 */
    private boolean f18453x0;

    /* renamed from: y0 */
    private int f18454y0;

    /* renamed from: D */
    private float f18400D = -1.0f;

    /* renamed from: k0 */
    private final Paint f18440k0 = new Paint(1);

    /* renamed from: m0 */
    private final Paint.FontMetrics f18442m0 = new Paint.FontMetrics();

    /* renamed from: n0 */
    private final RectF f18443n0 = new RectF();

    /* renamed from: o0 */
    private final PointF f18444o0 = new PointF();

    /* renamed from: p0 */
    private final Path f18445p0 = new Path();

    /* renamed from: z0 */
    private int f18455z0 = 255;

    /* renamed from: D0 */
    private PorterDuff.Mode f18401D0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: H0 */
    private WeakReference<AbstractC4725a> f18407H0 = new WeakReference<>(null);

    /* renamed from: J */
    private CharSequence f18410J = "";

    /* renamed from: l0 */
    private final Paint f18441l0 = null;

    /* renamed from: J0 */
    private boolean f18411J0 = true;

    /* renamed from: com.google.android.material.chip.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4725a {
        /* renamed from: a */
        void mo16698a();
    }

    private C4724a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        mo9296P(context);
        this.f18439j0 = context;
        C4853k c4853k = new C4853k(this);
        this.f18446q0 = c4853k;
        c4853k.mo17571e().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f18392y;
        setState(iArr);
        mo16973r2(iArr);
        if (C2578b.f11821a) {
            f18393z.setTint(-1);
        }
    }

    /* renamed from: A0 */
    private boolean m20948A0() {
        return this.f18426W && this.f18427X != null && this.f18425V;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* renamed from: A1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m20949A1(AttributeSet attributeSet, int i, int i2) {
        TextUtils.TruncateAt truncateAt;
        int i3;
        int i4;
        TypedArray m21717h = C4859n.m21717h(this.f18439j0, attributeSet, C2541l.f11259I0, i, i2, new int[0]);
        this.f18415L0 = m21717h.hasValue(C2541l.f11660u1);
        m20969h2(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11517h1));
        mo16899L1(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11379U0));
        mo16934Z1(m21717h.getDimension(C2541l.f11462c1, 0.0f));
        int i5 = C2541l.f11389V0;
        if (m21717h.hasValue(i5)) {
            mo16905N1(m21717h.getDimension(i5, 0.0f));
        }
        mo16942d2(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11495f1));
        mo16945f2(m21717h.getDimension(C2541l.f11506g1, 0.0f));
        mo16885E2(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11649t1));
        mo16895J2(m21717h.getText(C2541l.f11319O0));
        C2570d m12778f = C2569c.m12778f(this.f18439j0, m21717h, C2541l.f11269J0);
        m12778f.f11808n = m21717h.getDimension(C2541l.f11279K0, m12778f.f11808n);
        mo16897K2(m12778f);
        int i6 = m21717h.getInt(C2541l.f11299M0, 0);
        if (i6 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else if (i6 != 2) {
            if (i6 == 3) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            mo16932Y1(m21717h.getBoolean(C2541l.f11451b1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                mo16932Y1(m21717h.getBoolean(C2541l.f11419Y0, false));
            }
            mo16917R1(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11409X0));
            i3 = C2541l.f11440a1;
            if (m21717h.hasValue(i3)) {
                mo16926V1(C2569c.m12773a(this.f18439j0, m21717h, i3));
            }
            mo16922T1(m21717h.getDimension(C2541l.f11429Z0, -1.0f));
            mo16981u2(m21717h.getBoolean(C2541l.f11594o1, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                mo16981u2(m21717h.getBoolean(C2541l.f11539j1, false));
            }
            mo16953i2(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11528i1));
            mo16976s2(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11583n1));
            mo16964n2(m21717h.getDimension(C2541l.f11561l1, 0.0f));
            mo16882D1(m21717h.getBoolean(C2541l.f11329P0, false));
            mo16896K1(m21717h.getBoolean(C2541l.f11369T0, false));
            if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                mo16896K1(m21717h.getBoolean(C2541l.f11349R0, false));
            }
            mo16886F1(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11339Q0));
            i4 = C2541l.f11359S0;
            if (m21717h.hasValue(i4)) {
                mo16890H1(C2569c.m12773a(this.f18439j0, m21717h, i4));
            }
            mo16891H2(C2549h.m12656c(this.f18439j0, m21717h, C2541l.f11671v1));
            mo16988x2(C2549h.m12656c(this.f18439j0, m21717h, C2541l.f11616q1));
            mo16938b2(m21717h.getDimension(C2541l.f11484e1, 0.0f));
            mo16880B2(m21717h.getDimension(C2541l.f11638s1, 0.0f));
            mo16991z2(m21717h.getDimension(C2541l.f11627r1, 0.0f));
            mo16909O2(m21717h.getDimension(C2541l.f11693x1, 0.0f));
            mo16903M2(m21717h.getDimension(C2541l.f11682w1, 0.0f));
            mo16970p2(m21717h.getDimension(C2541l.f11572m1, 0.0f));
            mo16958k2(m21717h.getDimension(C2541l.f11550k1, 0.0f));
            mo16911P1(m21717h.getDimension(C2541l.f11399W0, 0.0f));
            mo16883D2(m21717h.getDimensionPixelSize(C2541l.f11309N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
            m21717h.recycle();
        } else {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        mo16987w2(truncateAt);
        mo16932Y1(m21717h.getBoolean(C2541l.f11451b1, false));
        if (attributeSet != null) {
            mo16932Y1(m21717h.getBoolean(C2541l.f11419Y0, false));
        }
        mo16917R1(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11409X0));
        i3 = C2541l.f11440a1;
        if (m21717h.hasValue(i3)) {
        }
        mo16922T1(m21717h.getDimension(C2541l.f11429Z0, -1.0f));
        mo16981u2(m21717h.getBoolean(C2541l.f11594o1, false));
        if (attributeSet != null) {
            mo16981u2(m21717h.getBoolean(C2541l.f11539j1, false));
        }
        mo16953i2(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11528i1));
        mo16976s2(C2569c.m12773a(this.f18439j0, m21717h, C2541l.f11583n1));
        mo16964n2(m21717h.getDimension(C2541l.f11561l1, 0.0f));
        mo16882D1(m21717h.getBoolean(C2541l.f11329P0, false));
        mo16896K1(m21717h.getBoolean(C2541l.f11369T0, false));
        if (attributeSet != null) {
            mo16896K1(m21717h.getBoolean(C2541l.f11349R0, false));
        }
        mo16886F1(C2569c.m12776d(this.f18439j0, m21717h, C2541l.f11339Q0));
        i4 = C2541l.f11359S0;
        if (m21717h.hasValue(i4)) {
        }
        mo16891H2(C2549h.m12656c(this.f18439j0, m21717h, C2541l.f11671v1));
        mo16988x2(C2549h.m12656c(this.f18439j0, m21717h, C2541l.f11616q1));
        mo16938b2(m21717h.getDimension(C2541l.f11484e1, 0.0f));
        mo16880B2(m21717h.getDimension(C2541l.f11638s1, 0.0f));
        mo16991z2(m21717h.getDimension(C2541l.f11627r1, 0.0f));
        mo16909O2(m21717h.getDimension(C2541l.f11693x1, 0.0f));
        mo16903M2(m21717h.getDimension(C2541l.f11682w1, 0.0f));
        mo16970p2(m21717h.getDimension(C2541l.f11572m1, 0.0f));
        mo16958k2(m21717h.getDimension(C2541l.f11550k1, 0.0f));
        mo16911P1(m21717h.getDimension(C2541l.f11399W0, 0.0f));
        mo16883D2(m21717h.getDimensionPixelSize(C2541l.f11309N0, SubsamplingScaleImageView.TILE_SIZE_AUTO));
        m21717h.recycle();
    }

    /* renamed from: B0 */
    public static C4724a m20950B0(Context context, AttributeSet attributeSet, int i, int i2) {
        C4724a c4724a = new C4724a(context, attributeSet, i, i2);
        c4724a.m20949A1(attributeSet, i, i2);
        return c4724a;
    }

    /* renamed from: C0 */
    private void m20951C0(Canvas canvas, Rect rect) {
        if (m20961S2()) {
            m20971r0(rect, this.f18443n0);
            RectF rectF = this.f18443n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18427X.setBounds(0, 0, (int) this.f18443n0.width(), (int) this.f18443n0.height());
            this.f18427X.draw(canvas);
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
    private boolean m20952C1(int[] iArr, int[] iArr2) {
        boolean z;
        int colorForState;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f18394A;
        int mo9322l = mo9322l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f18447r0) : 0);
        boolean z2 = true;
        if (this.f18447r0 != mo9322l) {
            this.f18447r0 = mo9322l;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.f18396B;
        int mo9322l2 = mo9322l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f18448s0) : 0);
        if (this.f18448s0 != mo9322l2) {
            this.f18448s0 = mo9322l2;
            onStateChange = true;
        }
        int m12743f = C2559a.m12743f(mo9322l, mo9322l2);
        if ((this.f18449t0 != m12743f) | (mo9333x() == null)) {
            this.f18449t0 = m12743f;
            mo9303a0(ColorStateList.valueOf(m12743f));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f18404G;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f18450u0) : 0;
        if (this.f18450u0 != colorForState2) {
            this.f18450u0 = colorForState2;
            onStateChange = true;
        }
        int colorForState3 = (this.f18405G0 == null || !C2578b.m12806e(iArr)) ? 0 : this.f18405G0.getColorForState(iArr, this.f18451v0);
        if (this.f18451v0 != colorForState3) {
            this.f18451v0 = colorForState3;
            if (this.f18403F0) {
                onStateChange = true;
            }
        }
        int colorForState4 = (this.f18446q0.mo17570d() == null || this.f18446q0.mo17570d().f11795a == null) ? 0 : this.f18446q0.mo17570d().f11795a.getColorForState(iArr, this.f18452w0);
        if (this.f18452w0 != colorForState4) {
            this.f18452w0 = colorForState4;
            onStateChange = true;
        }
        boolean z3 = m20974t1(getState(), 16842912) && this.f18425V;
        if (this.f18453x0 != z3 && this.f18427X != null) {
            float mo16974s0 = mo16974s0();
            this.f18453x0 = z3;
            if (mo16974s0 != mo16974s0()) {
                onStateChange = true;
                z = true;
                ColorStateList colorStateList4 = this.f18399C0;
                colorForState = colorStateList4 == null ? colorStateList4.getColorForState(iArr, this.f18454y0) : 0;
                if (this.f18454y0 == colorForState) {
                    this.f18454y0 = colorForState;
                    this.f18397B0 = C2561a.m12747b(this, this.f18399C0, this.f18401D0);
                } else {
                    z2 = onStateChange;
                }
                if (m20980y1(this.f18414L)) {
                    z2 |= this.f18414L.setState(iArr);
                }
                if (m20980y1(this.f18427X)) {
                    z2 |= this.f18427X.setState(iArr);
                }
                if (m20980y1(this.f18420Q)) {
                    int[] iArr3 = new int[iArr.length + iArr2.length];
                    System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                    System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
                    z2 |= this.f18420Q.setState(iArr3);
                }
                if (C2578b.f11821a && m20980y1(this.f18421R)) {
                    z2 |= this.f18421R.setState(iArr2);
                }
                if (z2) {
                    invalidateSelf();
                }
                if (z) {
                    mo16879B1();
                }
                return z2;
            }
            onStateChange = true;
        }
        z = false;
        ColorStateList colorStateList42 = this.f18399C0;
        if (colorStateList42 == null) {
        }
        if (this.f18454y0 == colorForState) {
        }
        if (m20980y1(this.f18414L)) {
        }
        if (m20980y1(this.f18427X)) {
        }
        if (m20980y1(this.f18420Q)) {
        }
        if (C2578b.f11821a) {
            z2 |= this.f18421R.setState(iArr2);
        }
        if (z2) {
        }
        if (z) {
        }
        return z2;
    }

    /* renamed from: D0 */
    private void m20953D0(Canvas canvas, Rect rect) {
        if (!this.f18415L0) {
            this.f18440k0.setColor(this.f18448s0);
            this.f18440k0.setStyle(Paint.Style.FILL);
            this.f18440k0.setColorFilter(m20972r1());
            this.f18443n0.set(rect);
            canvas.drawRoundRect(this.f18443n0, mo16907O0(), mo16907O0(), this.f18440k0);
        }
    }

    /* renamed from: E0 */
    private void m20954E0(Canvas canvas, Rect rect) {
        if (m20962T2()) {
            m20971r0(rect, this.f18443n0);
            RectF rectF = this.f18443n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18414L.setBounds(0, 0, (int) this.f18443n0.width(), (int) this.f18443n0.height());
            this.f18414L.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: F0 */
    private void m20955F0(Canvas canvas, Rect rect) {
        if (this.f18406H <= 0.0f || this.f18415L0) {
            return;
        }
        this.f18440k0.setColor(this.f18450u0);
        this.f18440k0.setStyle(Paint.Style.STROKE);
        if (!this.f18415L0) {
            this.f18440k0.setColorFilter(m20972r1());
        }
        RectF rectF = this.f18443n0;
        float f = this.f18406H;
        rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
        float f2 = this.f18400D - (this.f18406H / 2.0f);
        canvas.drawRoundRect(this.f18443n0, f2, f2, this.f18440k0);
    }

    /* renamed from: G0 */
    private void m20956G0(Canvas canvas, Rect rect) {
        if (!this.f18415L0) {
            this.f18440k0.setColor(this.f18447r0);
            this.f18440k0.setStyle(Paint.Style.FILL);
            this.f18443n0.set(rect);
            canvas.drawRoundRect(this.f18443n0, mo16907O0(), mo16907O0(), this.f18440k0);
        }
    }

    /* renamed from: H0 */
    private void m20957H0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (m20963U2()) {
            m20975u0(rect, this.f18443n0);
            RectF rectF = this.f18443n0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f18420Q.setBounds(0, 0, (int) this.f18443n0.width(), (int) this.f18443n0.height());
            if (C2578b.f11821a) {
                this.f18421R.setBounds(this.f18420Q.getBounds());
                this.f18421R.jumpToCurrentState();
                drawable = this.f18421R;
            } else {
                drawable = this.f18420Q;
            }
            drawable.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: I0 */
    private void m20958I0(Canvas canvas, Rect rect) {
        this.f18440k0.setColor(this.f18451v0);
        this.f18440k0.setStyle(Paint.Style.FILL);
        this.f18443n0.set(rect);
        if (!this.f18415L0) {
            canvas.drawRoundRect(this.f18443n0, mo16907O0(), mo16907O0(), this.f18440k0);
            return;
        }
        mo9315h(new RectF(rect), this.f18445p0);
        super.mo9326p(canvas, this.f18440k0, this.f18445p0, mo9331u());
    }

    /* renamed from: J0 */
    private void m20959J0(Canvas canvas, Rect rect) {
        Paint paint = this.f18441l0;
        if (paint != null) {
            paint.setColor(C0999a.m5763e(-16777216, 127));
            canvas.drawRect(rect, this.f18441l0);
            if (m20962T2() || m20961S2()) {
                m20971r0(rect, this.f18443n0);
                canvas.drawRect(this.f18443n0, this.f18441l0);
            }
            if (this.f18410J != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f18441l0);
            }
            if (m20963U2()) {
                m20975u0(rect, this.f18443n0);
                canvas.drawRect(this.f18443n0, this.f18441l0);
            }
            this.f18441l0.setColor(C0999a.m5763e(-65536, 127));
            m20973t0(rect, this.f18443n0);
            canvas.drawRect(this.f18443n0, this.f18441l0);
            this.f18441l0.setColor(C0999a.m5763e(-16711936, 127));
            m20976v0(rect, this.f18443n0);
            canvas.drawRect(this.f18443n0, this.f18441l0);
        }
    }

    /* renamed from: K0 */
    private void m20960K0(Canvas canvas, Rect rect) {
        if (this.f18410J != null) {
            Paint.Align mo16990z0 = mo16990z0(rect, this.f18444o0);
            m20977x0(rect, this.f18443n0);
            if (this.f18446q0.mo17570d() != null) {
                this.f18446q0.mo17571e().drawableState = getState();
                this.f18446q0.mo17576j(this.f18439j0);
            }
            this.f18446q0.mo17571e().setTextAlign(mo16990z0);
            int i = 0;
            boolean z = Math.round(this.f18446q0.mo17572f(mo16963n1().toString())) > Math.round(this.f18443n0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f18443n0);
            }
            CharSequence charSequence = this.f18410J;
            if (z && this.f18409I0 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f18446q0.mo17571e(), this.f18443n0.width(), this.f18409I0);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f18444o0;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f18446q0.mo17571e());
            if (!z) {
                return;
            }
            canvas.restoreToCount(i);
        }
    }

    /* renamed from: S2 */
    private boolean m20961S2() {
        return this.f18426W && this.f18427X != null && this.f18453x0;
    }

    /* renamed from: T2 */
    private boolean m20962T2() {
        return this.f18412K && this.f18414L != null;
    }

    /* renamed from: U2 */
    private boolean m20963U2() {
        return this.f18419P && this.f18420Q != null;
    }

    /* renamed from: V2 */
    private void m20964V2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* renamed from: W2 */
    private void m20965W2() {
        this.f18405G0 = this.f18403F0 ? C2578b.m12805d(this.f18408I) : null;
    }

    @TargetApi(21)
    /* renamed from: X2 */
    private void m20966X2() {
        this.f18421R = new RippleDrawable(C2578b.m12805d(mo16959l1()), this.f18420Q, f18393z);
    }

    /* renamed from: f1 */
    private float m20967f1() {
        Drawable drawable = this.f18453x0 ? this.f18427X : this.f18414L;
        float f = this.f18417N;
        if (f <= 0.0f && drawable != null) {
            f = (float) Math.ceil(C4865s.m21733c(this.f18439j0, 24));
            if (drawable.getIntrinsicHeight() <= f) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f;
    }

    /* renamed from: g1 */
    private float m20968g1() {
        Drawable drawable = this.f18453x0 ? this.f18427X : this.f18414L;
        float f = this.f18417N;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* renamed from: h2 */
    private void m20969h2(ColorStateList colorStateList) {
        if (this.f18394A != colorStateList) {
            this.f18394A = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: q0 */
    private void m20970q0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C0474a.m2573m(drawable, C0474a.m2566f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f18420Q) {
            if (drawable.isStateful()) {
                drawable.setState(mo16939c1());
            }
            C0474a.m2575o(drawable, this.f18422S);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.f18414L;
        if (drawable != drawable2 || !this.f18418O) {
            return;
        }
        C0474a.m2575o(drawable2, this.f18416M);
    }

    /* renamed from: r0 */
    private void m20971r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m20962T2() || m20961S2()) {
            float f = this.f18431b0 + this.f18432c0;
            float m20968g1 = m20968g1();
            if (C0474a.m2566f(this) == 0) {
                float f2 = rect.left + f;
                rectF.left = f2;
                rectF.right = f2 + m20968g1;
            } else {
                float f3 = rect.right - f;
                rectF.right = f3;
                rectF.left = f3 - m20968g1;
            }
            float m20967f1 = m20967f1();
            float exactCenterY = rect.exactCenterY() - (m20967f1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + m20967f1;
        }
    }

    /* renamed from: r1 */
    private ColorFilter m20972r1() {
        ColorFilter colorFilter = this.f18395A0;
        return colorFilter != null ? colorFilter : this.f18397B0;
    }

    /* renamed from: t0 */
    private void m20973t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m20963U2()) {
            float f = this.f18438i0 + this.f18437h0 + this.f18423T + this.f18436g0 + this.f18435f0;
            if (C0474a.m2566f(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: t1 */
    private static boolean m20974t1(int[] iArr, int i) {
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
    private void m20975u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m20963U2()) {
            float f = this.f18438i0 + this.f18437h0;
            if (C0474a.m2566f(this) == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f18423T;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f18423T;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.f18423T;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* renamed from: v0 */
    private void m20976v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m20963U2()) {
            float f = this.f18438i0 + this.f18437h0 + this.f18423T + this.f18436g0 + this.f18435f0;
            if (C0474a.m2566f(this) == 0) {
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
    private void m20977x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f18410J != null) {
            float mo16974s0 = this.f18431b0 + mo16974s0() + this.f18434e0;
            float mo16985w0 = this.f18438i0 + mo16985w0() + this.f18435f0;
            if (C0474a.m2566f(this) == 0) {
                rectF.left = rect.left + mo16974s0;
                rectF.right = rect.right - mo16985w0;
            } else {
                rectF.left = rect.left + mo16985w0;
                rectF.right = rect.right - mo16974s0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: x1 */
    private static boolean m20978x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: y0 */
    private float m20979y0() {
        this.f18446q0.mo17571e().getFontMetrics(this.f18442m0);
        Paint.FontMetrics fontMetrics = this.f18442m0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: y1 */
    private static boolean m20980y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: z1 */
    private static boolean m20981z1(C2570d c2570d) {
        ColorStateList colorStateList;
        return (c2570d == null || (colorStateList = c2570d.f11795a) == null || !colorStateList.isStateful()) ? false : true;
    }

    /* renamed from: A2 */
    public void mo16878A2(int i) {
        mo16991z2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: B1 */
    protected void mo16879B1() {
        AbstractC4725a abstractC4725a = this.f18407H0.get();
        if (abstractC4725a != null) {
            abstractC4725a.mo16698a();
        }
    }

    /* renamed from: B2 */
    public void mo16880B2(float f) {
        if (this.f18432c0 != f) {
            float mo16974s0 = mo16974s0();
            this.f18432c0 = f;
            float mo16974s02 = mo16974s0();
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: C2 */
    public void mo16881C2(int i) {
        mo16880B2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: D1 */
    public void mo16882D1(boolean z) {
        if (this.f18425V != z) {
            this.f18425V = z;
            float mo16974s0 = mo16974s0();
            if (!z && this.f18453x0) {
                this.f18453x0 = false;
            }
            float mo16974s02 = mo16974s0();
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: D2 */
    public void mo16883D2(int i) {
        this.f18413K0 = i;
    }

    /* renamed from: E1 */
    public void mo16884E1(int i) {
        mo16882D1(this.f18439j0.getResources().getBoolean(i));
    }

    /* renamed from: E2 */
    public void mo16885E2(ColorStateList colorStateList) {
        if (this.f18408I != colorStateList) {
            this.f18408I = colorStateList;
            m20965W2();
            onStateChange(getState());
        }
    }

    /* renamed from: F1 */
    public void mo16886F1(Drawable drawable) {
        if (this.f18427X != drawable) {
            float mo16974s0 = mo16974s0();
            this.f18427X = drawable;
            float mo16974s02 = mo16974s0();
            m20964V2(this.f18427X);
            m20970q0(this.f18427X);
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: F2 */
    public void mo16887F2(int i) {
        mo16885E2(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: G1 */
    public void mo16888G1(int i) {
        mo16886F1(C0855a.m4860d(this.f18439j0, i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: G2 */
    public void mo16889G2(boolean z) {
        this.f18411J0 = z;
    }

    /* renamed from: H1 */
    public void mo16890H1(ColorStateList colorStateList) {
        if (this.f18428Y != colorStateList) {
            this.f18428Y = colorStateList;
            if (m20948A0()) {
                C0474a.m2575o(this.f18427X, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: H2 */
    public void mo16891H2(C2549h c2549h) {
        this.f18429Z = c2549h;
    }

    /* renamed from: I1 */
    public void mo16892I1(int i) {
        mo16890H1(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: I2 */
    public void mo16893I2(int i) {
        mo16891H2(C2549h.m12657d(this.f18439j0, i));
    }

    /* renamed from: J1 */
    public void mo16894J1(int i) {
        mo16896K1(this.f18439j0.getResources().getBoolean(i));
    }

    /* renamed from: J2 */
    public void mo16895J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f18410J, charSequence)) {
            this.f18410J = charSequence;
            this.f18446q0.mo17575i(true);
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: K1 */
    public void mo16896K1(boolean z) {
        if (this.f18426W != z) {
            boolean m20961S2 = m20961S2();
            this.f18426W = z;
            boolean m20961S22 = m20961S2();
            if (!(m20961S2 != m20961S22)) {
                return;
            }
            if (m20961S22) {
                m20970q0(this.f18427X);
            } else {
                m20964V2(this.f18427X);
            }
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: K2 */
    public void mo16897K2(C2570d c2570d) {
        this.f18446q0.mo17574h(c2570d, this.f18439j0);
    }

    /* renamed from: L0 */
    public Drawable mo16898L0() {
        return this.f18427X;
    }

    /* renamed from: L1 */
    public void mo16899L1(ColorStateList colorStateList) {
        if (this.f18396B != colorStateList) {
            this.f18396B = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: L2 */
    public void mo16900L2(int i) {
        mo16897K2(new C2570d(this.f18439j0, i));
    }

    /* renamed from: M0 */
    public ColorStateList mo16901M0() {
        return this.f18428Y;
    }

    /* renamed from: M1 */
    public void mo16902M1(int i) {
        mo16899L1(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: M2 */
    public void mo16903M2(float f) {
        if (this.f18435f0 != f) {
            this.f18435f0 = f;
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: N0 */
    public ColorStateList mo16904N0() {
        return this.f18396B;
    }

    @Deprecated
    /* renamed from: N1 */
    public void mo16905N1(float f) {
        if (this.f18400D != f) {
            this.f18400D = f;
            setShapeAppearanceModel(mo9288D().mo9357w(f));
        }
    }

    /* renamed from: N2 */
    public void mo16906N2(int i) {
        mo16903M2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: O0 */
    public float mo16907O0() {
        return this.f18415L0 ? mo9292I() : this.f18400D;
    }

    @Deprecated
    /* renamed from: O1 */
    public void mo16908O1(int i) {
        mo16905N1(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: O2 */
    public void mo16909O2(float f) {
        if (this.f18434e0 != f) {
            this.f18434e0 = f;
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: P0 */
    public float mo16910P0() {
        return this.f18438i0;
    }

    /* renamed from: P1 */
    public void mo16911P1(float f) {
        if (this.f18438i0 != f) {
            this.f18438i0 = f;
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: P2 */
    public void mo16912P2(int i) {
        mo16909O2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: Q0 */
    public Drawable mo16913Q0() {
        Drawable drawable = this.f18414L;
        if (drawable != null) {
            return C0474a.m2577q(drawable);
        }
        return null;
    }

    /* renamed from: Q1 */
    public void mo16914Q1(int i) {
        mo16911P1(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: Q2 */
    public void mo16915Q2(boolean z) {
        if (this.f18403F0 != z) {
            this.f18403F0 = z;
            m20965W2();
            onStateChange(getState());
        }
    }

    /* renamed from: R0 */
    public float mo16916R0() {
        return this.f18417N;
    }

    /* renamed from: R1 */
    public void mo16917R1(Drawable drawable) {
        Drawable mo16913Q0 = mo16913Q0();
        if (mo16913Q0 != drawable) {
            float mo16974s0 = mo16974s0();
            this.f18414L = drawable != null ? C0474a.m2578r(drawable).mutate() : null;
            float mo16974s02 = mo16974s0();
            m20964V2(mo16913Q0);
            if (m20962T2()) {
                m20970q0(this.f18414L);
            }
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: R2 */
    public boolean mo16918R2() {
        return this.f18411J0;
    }

    /* renamed from: S0 */
    public ColorStateList mo16919S0() {
        return this.f18416M;
    }

    /* renamed from: S1 */
    public void mo16920S1(int i) {
        mo16917R1(C0855a.m4860d(this.f18439j0, i));
    }

    /* renamed from: T0 */
    public float mo16921T0() {
        return this.f18398C;
    }

    /* renamed from: T1 */
    public void mo16922T1(float f) {
        if (this.f18417N != f) {
            float mo16974s0 = mo16974s0();
            this.f18417N = f;
            float mo16974s02 = mo16974s0();
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: U0 */
    public float mo16923U0() {
        return this.f18431b0;
    }

    /* renamed from: U1 */
    public void mo16924U1(int i) {
        mo16922T1(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: V0 */
    public ColorStateList mo16925V0() {
        return this.f18404G;
    }

    /* renamed from: V1 */
    public void mo16926V1(ColorStateList colorStateList) {
        this.f18418O = true;
        if (this.f18416M != colorStateList) {
            this.f18416M = colorStateList;
            if (m20962T2()) {
                C0474a.m2575o(this.f18414L, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: W0 */
    public float mo16927W0() {
        return this.f18406H;
    }

    /* renamed from: W1 */
    public void mo16928W1(int i) {
        mo16926V1(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: X0 */
    public Drawable mo16929X0() {
        Drawable drawable = this.f18420Q;
        if (drawable != null) {
            return C0474a.m2577q(drawable);
        }
        return null;
    }

    /* renamed from: X1 */
    public void mo16930X1(int i) {
        mo16932Y1(this.f18439j0.getResources().getBoolean(i));
    }

    /* renamed from: Y0 */
    public CharSequence mo16931Y0() {
        return this.f18424U;
    }

    /* renamed from: Y1 */
    public void mo16932Y1(boolean z) {
        if (this.f18412K != z) {
            boolean m20962T2 = m20962T2();
            this.f18412K = z;
            boolean m20962T22 = m20962T2();
            if (!(m20962T2 != m20962T22)) {
                return;
            }
            if (m20962T22) {
                m20970q0(this.f18414L);
            } else {
                m20964V2(this.f18414L);
            }
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: Z0 */
    public float mo16933Z0() {
        return this.f18437h0;
    }

    /* renamed from: Z1 */
    public void mo16934Z1(float f) {
        if (this.f18398C != f) {
            this.f18398C = f;
            invalidateSelf();
            mo16879B1();
        }
    }

    @Override // com.google.android.material.internal.C4853k.AbstractC4855b
    /* renamed from: a */
    public void mo9158a() {
        mo16879B1();
        invalidateSelf();
    }

    /* renamed from: a1 */
    public float mo16935a1() {
        return this.f18423T;
    }

    /* renamed from: a2 */
    public void mo16936a2(int i) {
        mo16934Z1(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: b1 */
    public float mo16937b1() {
        return this.f18436g0;
    }

    /* renamed from: b2 */
    public void mo16938b2(float f) {
        if (this.f18431b0 != f) {
            this.f18431b0 = f;
            invalidateSelf();
            mo16879B1();
        }
    }

    /* renamed from: c1 */
    public int[] mo16939c1() {
        return this.f18402E0;
    }

    /* renamed from: c2 */
    public void mo16940c2(int i) {
        mo16938b2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: d1 */
    public ColorStateList mo16941d1() {
        return this.f18422S;
    }

    /* renamed from: d2 */
    public void mo16942d2(ColorStateList colorStateList) {
        if (this.f18404G != colorStateList) {
            this.f18404G = colorStateList;
            if (this.f18415L0) {
                mo9323l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i = 0;
        int i2 = this.f18455z0;
        if (i2 < 255) {
            i = C2558a.m12737a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
        }
        m20956G0(canvas, bounds);
        m20953D0(canvas, bounds);
        if (this.f18415L0) {
            super.draw(canvas);
        }
        m20955F0(canvas, bounds);
        m20958I0(canvas, bounds);
        m20954E0(canvas, bounds);
        m20951C0(canvas, bounds);
        if (this.f18411J0) {
            m20960K0(canvas, bounds);
        }
        m20957H0(canvas, bounds);
        m20959J0(canvas, bounds);
        if (this.f18455z0 >= 255) {
            return;
        }
        canvas.restoreToCount(i);
    }

    /* renamed from: e1 */
    public void mo16943e1(RectF rectF) {
        m20976v0(getBounds(), rectF);
    }

    /* renamed from: e2 */
    public void mo16944e2(int i) {
        mo16942d2(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: f2 */
    public void mo16945f2(float f) {
        if (this.f18406H != f) {
            this.f18406H = f;
            this.f18440k0.setStrokeWidth(f);
            if (this.f18415L0) {
                super.mo9324m0(f);
            }
            invalidateSelf();
        }
    }

    /* renamed from: g2 */
    public void mo16946g2(int i) {
        mo16945f2(this.f18439j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18455z0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f18395A0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f18398C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f18431b0 + mo16974s0() + this.f18434e0 + this.f18446q0.mo17572f(mo16963n1().toString()) + this.f18435f0 + mo16985w0() + this.f18438i0), this.f18413K0);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f18415L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f18400D);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f18400D);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h1 */
    public TextUtils.TruncateAt mo16951h1() {
        return this.f18409I0;
    }

    /* renamed from: i1 */
    public C2549h mo16952i1() {
        return this.f18430a0;
    }

    /* renamed from: i2 */
    public void mo16953i2(Drawable drawable) {
        Drawable mo16929X0 = mo16929X0();
        if (mo16929X0 != drawable) {
            float mo16985w0 = mo16985w0();
            this.f18420Q = drawable != null ? C0474a.m2578r(drawable).mutate() : null;
            if (C2578b.f11821a) {
                m20966X2();
            }
            float mo16985w02 = mo16985w0();
            m20964V2(mo16929X0);
            if (m20963U2()) {
                m20970q0(this.f18420Q);
            }
            invalidateSelf();
            if (mo16985w0 == mo16985w02) {
                return;
            }
            mo16879B1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m20978x1(this.f18394A) || m20978x1(this.f18396B) || m20978x1(this.f18404G) || (this.f18403F0 && m20978x1(this.f18405G0)) || m20981z1(this.f18446q0.mo17570d()) || m20948A0() || m20980y1(this.f18414L) || m20980y1(this.f18427X) || m20978x1(this.f18399C0);
    }

    /* renamed from: j1 */
    public float mo16955j1() {
        return this.f18433d0;
    }

    /* renamed from: j2 */
    public void mo16956j2(CharSequence charSequence) {
        if (this.f18424U != charSequence) {
            this.f18424U = C1040a.m5904c().mo5871h(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: k1 */
    public float mo16957k1() {
        return this.f18432c0;
    }

    /* renamed from: k2 */
    public void mo16958k2(float f) {
        if (this.f18437h0 != f) {
            this.f18437h0 = f;
            invalidateSelf();
            if (!m20963U2()) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: l1 */
    public ColorStateList mo16959l1() {
        return this.f18408I;
    }

    /* renamed from: l2 */
    public void mo16960l2(int i) {
        mo16958k2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: m1 */
    public C2549h mo16961m1() {
        return this.f18429Z;
    }

    /* renamed from: m2 */
    public void mo16962m2(int i) {
        mo16953i2(C0855a.m4860d(this.f18439j0, i));
    }

    /* renamed from: n1 */
    public CharSequence mo16963n1() {
        return this.f18410J;
    }

    /* renamed from: n2 */
    public void mo16964n2(float f) {
        if (this.f18423T != f) {
            this.f18423T = f;
            invalidateSelf();
            if (!m20963U2()) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: o1 */
    public C2570d mo16965o1() {
        return this.f18446q0.mo17570d();
    }

    /* renamed from: o2 */
    public void mo16966o2(int i) {
        mo16964n2(this.f18439j0.getResources().getDimension(i));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m20962T2()) {
            onLayoutDirectionChanged |= C0474a.m2573m(this.f18414L, i);
        }
        if (m20961S2()) {
            onLayoutDirectionChanged |= C0474a.m2573m(this.f18427X, i);
        }
        if (m20963U2()) {
            onLayoutDirectionChanged |= C0474a.m2573m(this.f18420Q, i);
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
        if (m20962T2()) {
            onLevelChange |= this.f18414L.setLevel(i);
        }
        if (m20961S2()) {
            onLevelChange |= this.f18427X.setLevel(i);
        }
        if (m20963U2()) {
            onLevelChange |= this.f18420Q.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable, com.google.android.material.internal.C4853k.AbstractC4855b
    public boolean onStateChange(int[] iArr) {
        if (this.f18415L0) {
            super.onStateChange(iArr);
        }
        return m20952C1(iArr, mo16939c1());
    }

    /* renamed from: p1 */
    public float mo16969p1() {
        return this.f18435f0;
    }

    /* renamed from: p2 */
    public void mo16970p2(float f) {
        if (this.f18436g0 != f) {
            this.f18436g0 = f;
            invalidateSelf();
            if (!m20963U2()) {
                return;
            }
            mo16879B1();
        }
    }

    /* renamed from: q1 */
    public float mo16971q1() {
        return this.f18434e0;
    }

    /* renamed from: q2 */
    public void mo16972q2(int i) {
        mo16970p2(this.f18439j0.getResources().getDimension(i));
    }

    /* renamed from: r2 */
    public boolean mo16973r2(int[] iArr) {
        if (!Arrays.equals(this.f18402E0, iArr)) {
            this.f18402E0 = iArr;
            if (!m20963U2()) {
                return false;
            }
            return m20952C1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s0 */
    public float mo16974s0() {
        if (m20962T2() || m20961S2()) {
            return this.f18432c0 + m20968g1() + this.f18433d0;
        }
        return 0.0f;
    }

    /* renamed from: s1 */
    public boolean mo16975s1() {
        return this.f18403F0;
    }

    /* renamed from: s2 */
    public void mo16976s2(ColorStateList colorStateList) {
        if (this.f18422S != colorStateList) {
            this.f18422S = colorStateList;
            if (m20963U2()) {
                C0474a.m2575o(this.f18420Q, colorStateList);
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

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f18455z0 != i) {
            this.f18455z0 = i;
            invalidateSelf();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f18395A0 != colorFilter) {
            this.f18395A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintList(ColorStateList colorStateList) {
        if (this.f18399C0 != colorStateList) {
            this.f18399C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p063c.p118i.p119a.p166b.p180y.C2588h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.AbstractC0475b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f18401D0 != mode) {
            this.f18401D0 = mode;
            this.f18397B0 = C2561a.m12747b(this, this.f18399C0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m20962T2()) {
            visible |= this.f18414L.setVisible(z, z2);
        }
        if (m20961S2()) {
            visible |= this.f18427X.setVisible(z, z2);
        }
        if (m20963U2()) {
            visible |= this.f18420Q.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t2 */
    public void mo16979t2(int i) {
        mo16976s2(C0855a.m4859c(this.f18439j0, i));
    }

    /* renamed from: u1 */
    public boolean mo16980u1() {
        return this.f18425V;
    }

    /* renamed from: u2 */
    public void mo16981u2(boolean z) {
        if (this.f18419P != z) {
            boolean m20963U2 = m20963U2();
            this.f18419P = z;
            boolean m20963U22 = m20963U2();
            if (!(m20963U2 != m20963U22)) {
                return;
            }
            if (m20963U22) {
                m20970q0(this.f18420Q);
            } else {
                m20964V2(this.f18420Q);
            }
            invalidateSelf();
            mo16879B1();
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
    public boolean mo16983v1() {
        return m20980y1(this.f18420Q);
    }

    /* renamed from: v2 */
    public void mo16984v2(AbstractC4725a abstractC4725a) {
        this.f18407H0 = new WeakReference<>(abstractC4725a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: w0 */
    public float mo16985w0() {
        if (m20963U2()) {
            return this.f18436g0 + this.f18423T + this.f18437h0;
        }
        return 0.0f;
    }

    /* renamed from: w1 */
    public boolean mo16986w1() {
        return this.f18419P;
    }

    /* renamed from: w2 */
    public void mo16987w2(TextUtils.TruncateAt truncateAt) {
        this.f18409I0 = truncateAt;
    }

    /* renamed from: x2 */
    public void mo16988x2(C2549h c2549h) {
        this.f18430a0 = c2549h;
    }

    /* renamed from: y2 */
    public void mo16989y2(int i) {
        mo16988x2(C2549h.m12657d(this.f18439j0, i));
    }

    /* renamed from: z0 */
    Paint.Align mo16990z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f18410J != null) {
            float mo16974s0 = this.f18431b0 + mo16974s0() + this.f18434e0;
            if (C0474a.m2566f(this) == 0) {
                pointF.x = rect.left + mo16974s0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - mo16974s0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m20979y0();
        }
        return align;
    }

    /* renamed from: z2 */
    public void mo16991z2(float f) {
        if (this.f18433d0 != f) {
            float mo16974s0 = mo16974s0();
            this.f18433d0 = f;
            float mo16974s02 = mo16974s0();
            invalidateSelf();
            if (mo16974s0 == mo16974s02) {
                return;
            }
            mo16879B1();
        }
    }
}
