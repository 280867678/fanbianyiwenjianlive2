package tencent.p123d8;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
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
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p241h0.ColorUtils;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p342k8.TextDrawableHelper;
import tencent.p466o8.TextAppearance;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p682v7.MotionSpec;

/* renamed from: tencent.d8.b */
/* loaded from: classes.dex */
public class ChipDrawable extends MaterialShapeDrawable implements Drawable.Callback, TextDrawableHelper.AbstractC2868b {

    /* renamed from: R0 */
    public static final int[] f7408R0 = {16842910};

    /* renamed from: S0 */
    public static final ShapeDrawable f7409S0 = new ShapeDrawable(new OvalShape());

    /* renamed from: A */
    public float f7410A;

    /* renamed from: A0 */
    public int f7411A0;

    /* renamed from: B0 */
    public int f7413B0;

    /* renamed from: C */
    public ColorStateList f7414C;

    /* renamed from: C0 */
    public boolean f7415C0;

    /* renamed from: D */
    public float f7416D;

    /* renamed from: D0 */
    public int f7417D0;

    /* renamed from: F0 */
    public ColorFilter f7419F0;

    /* renamed from: G0 */
    public PorterDuffColorFilter f7420G0;

    /* renamed from: H0 */
    public ColorStateList f7421H0;

    /* renamed from: J0 */
    public int[] f7423J0;

    /* renamed from: K0 */
    public boolean f7424K0;

    /* renamed from: L0 */
    public ColorStateList f7425L0;

    /* renamed from: N0 */
    public TextUtils.TruncateAt f7427N0;

    /* renamed from: O */
    public ColorStateList f7428O;

    /* renamed from: P0 */
    public int f7431P0;

    /* renamed from: Q */
    public boolean f7432Q;

    /* renamed from: Q0 */
    public boolean f7433Q0;

    /* renamed from: R */
    public Drawable f7434R;

    /* renamed from: S */
    public ColorStateList f7435S;

    /* renamed from: T */
    public float f7436T;

    /* renamed from: U */
    public boolean f7437U;

    /* renamed from: V */
    public boolean f7438V;

    /* renamed from: W */
    public Drawable f7439W;

    /* renamed from: X */
    public Drawable f7440X;

    /* renamed from: Y */
    public ColorStateList f7441Y;

    /* renamed from: Z */
    public float f7442Z;

    /* renamed from: a0 */
    public CharSequence f7443a0;

    /* renamed from: b0 */
    public boolean f7444b0;

    /* renamed from: c0 */
    public boolean f7445c0;

    /* renamed from: d0 */
    public Drawable f7446d0;

    /* renamed from: e0 */
    public ColorStateList f7447e0;

    /* renamed from: f0 */
    public MotionSpec f7448f0;

    /* renamed from: g0 */
    public MotionSpec f7449g0;

    /* renamed from: h0 */
    public float f7450h0;

    /* renamed from: i0 */
    public float f7451i0;

    /* renamed from: j0 */
    public float f7452j0;

    /* renamed from: k0 */
    public float f7453k0;

    /* renamed from: l0 */
    public float f7454l0;

    /* renamed from: m0 */
    public float f7455m0;

    /* renamed from: n0 */
    public float f7456n0;

    /* renamed from: o0 */
    public float f7457o0;

    /* renamed from: p0 */
    public final Context f7458p0;

    /* renamed from: v0 */
    public final TextDrawableHelper f7464v0;

    /* renamed from: w0 */
    public int f7465w0;

    /* renamed from: x0 */
    public int f7466x0;

    /* renamed from: y */
    public ColorStateList f7467y;

    /* renamed from: y0 */
    public int f7468y0;

    /* renamed from: z */
    public ColorStateList f7469z;

    /* renamed from: z0 */
    public int f7470z0;

    /* renamed from: B */
    public float f7412B = -1.0f;

    /* renamed from: q0 */
    public final Paint f7459q0 = new Paint(1);

    /* renamed from: r0 */
    public final Paint.FontMetrics f7460r0 = new Paint.FontMetrics();

    /* renamed from: s0 */
    public final RectF f7461s0 = new RectF();

    /* renamed from: t0 */
    public final PointF f7462t0 = new PointF();

    /* renamed from: u0 */
    public final Path f7463u0 = new Path();

    /* renamed from: E0 */
    public int f7418E0 = NeuQuant.maxnetpos;

    /* renamed from: I0 */
    public PorterDuff.Mode f7422I0 = PorterDuff.Mode.SRC_IN;

    /* renamed from: M0 */
    public WeakReference<AbstractC1508a> f7426M0 = new WeakReference<>(null);

    /* renamed from: P */
    public CharSequence f7430P = "";

    /* renamed from: O0 */
    public boolean f7429O0 = true;

    /* compiled from: ChipDrawable.java */
    /* renamed from: tencent.d8.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1508a {
        /* renamed from: a */
        void mo9107a();
    }

    public ChipDrawable(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f19615a.f19638b = new ElevationOverlayProvider(context);
        m3878B();
        this.f7458p0 = context;
        TextDrawableHelper iVar = new TextDrawableHelper(this);
        this.f7464v0 = iVar;
        iVar.f12714a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f7408R0;
        setState(iArr);
        m9121i0(iArr);
        int[] iArr2 = RippleUtils.f17140a;
        f7409S0.setTint(-1);
    }

    /* renamed from: L */
    public static boolean m9144L(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: M */
    public static boolean m9143M(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: C */
    public final void m9153C(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            drawable.setLayoutDirection(getLayoutDirection());
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f7439W) {
                if (drawable.isStateful()) {
                    drawable.setState(this.f7423J0);
                }
                drawable.setTintList(this.f7441Y);
                return;
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
            Drawable drawable2 = this.f7434R;
            if (drawable == drawable2 && this.f7437U) {
                drawable2.setTintList(this.f7435S);
            }
        }
    }

    /* renamed from: D */
    public final void m9152D(Rect rect, RectF rectF) {
        float f;
        rectF.setEmpty();
        if (m9110t0() || m9111s0()) {
            float f2 = this.f7450h0 + this.f7451i0;
            float K = m9145K();
            if (getLayoutDirection() == 0) {
                float f3 = rect.left + f2;
                rectF.left = f3;
                rectF.right = f3 + K;
            } else {
                float f4 = rect.right - f2;
                rectF.right = f4;
                rectF.left = f4 - K;
            }
            Drawable drawable = this.f7415C0 ? this.f7446d0 : this.f7434R;
            float f5 = this.f7436T;
            if (f5 <= 0.0f && drawable != null) {
                f5 = (float) Math.ceil(AnimatorSetCompat.m2380A(this.f7458p0, 24));
                if (drawable.getIntrinsicHeight() <= f5) {
                    f = drawable.getIntrinsicHeight();
                    float exactCenterY = rect.exactCenterY() - (f / 2.0f);
                    rectF.top = exactCenterY;
                    rectF.bottom = exactCenterY + f;
                }
            }
            f = f5;
            float exactCenterY2 = rect.exactCenterY() - (f / 2.0f);
            rectF.top = exactCenterY2;
            rectF.bottom = exactCenterY2 + f;
        }
    }

    /* renamed from: E */
    public float m9151E() {
        if (!m9110t0() && !m9111s0()) {
            return 0.0f;
        }
        return m9145K() + this.f7451i0 + this.f7452j0;
    }

    /* renamed from: F */
    public final void m9150F(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9109u0()) {
            float f = this.f7457o0 + this.f7456n0;
            if (getLayoutDirection() == 0) {
                float f2 = rect.right - f;
                rectF.right = f2;
                rectF.left = f2 - this.f7442Z;
            } else {
                float f3 = rect.left + f;
                rectF.left = f3;
                rectF.right = f3 + this.f7442Z;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.f7442Z;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    /* renamed from: G */
    public final void m9149G(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m9109u0()) {
            float f = this.f7457o0 + this.f7456n0 + this.f7442Z + this.f7455m0 + this.f7454l0;
            if (getLayoutDirection() == 0) {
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

    /* renamed from: H */
    public float m9148H() {
        if (m9109u0()) {
            return this.f7455m0 + this.f7442Z + this.f7456n0;
        }
        return 0.0f;
    }

    /* renamed from: I */
    public float m9147I() {
        return this.f7433Q0 ? m3867l() : this.f7412B;
    }

    /* renamed from: J */
    public Drawable m9146J() {
        Drawable drawable = this.f7439W;
        if (drawable != null) {
            return AppOpsManagerCompat.m9009I(drawable);
        }
        return null;
    }

    /* renamed from: K */
    public final float m9145K() {
        Drawable drawable = this.f7415C0 ? this.f7446d0 : this.f7434R;
        float f = this.f7436T;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* renamed from: N */
    public void m9142N() {
        AbstractC1508a aVar = this.f7426M0.get();
        if (aVar != null) {
            aVar.mo9107a();
        }
    }

    /* renamed from: O */
    public final boolean m9141O(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.f7467y;
        int e = m3874e(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f7465w0) : 0);
        boolean z3 = true;
        if (this.f7465w0 != e) {
            this.f7465w0 = e;
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.f7469z;
        int e2 = m3874e(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f7466x0) : 0);
        if (this.f7466x0 != e2) {
            this.f7466x0 = e2;
            onStateChange = true;
        }
        int a = ColorUtils.m8384a(e2, e);
        if ((this.f7468y0 != a) || (this.f19615a.f19640d == null)) {
            this.f7468y0 = a;
            m3862q(ColorStateList.valueOf(a));
            onStateChange = true;
        }
        ColorStateList colorStateList4 = this.f7414C;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f7470z0) : 0;
        if (this.f7470z0 != colorForState) {
            this.f7470z0 = colorForState;
            onStateChange = true;
        }
        int colorForState2 = (this.f7425L0 == null || !RippleUtils.m4938d(iArr)) ? 0 : this.f7425L0.getColorForState(iArr, this.f7411A0);
        if (this.f7411A0 != colorForState2) {
            this.f7411A0 = colorForState2;
            if (this.f7424K0) {
                onStateChange = true;
            }
        }
        TextAppearance bVar = this.f7464v0.f12719f;
        int colorForState3 = (bVar == null || (colorStateList = bVar.f16189a) == null) ? 0 : colorStateList.getColorForState(iArr, this.f7413B0);
        if (this.f7413B0 != colorForState3) {
            this.f7413B0 = colorForState3;
            onStateChange = true;
        }
        int[] state = getState();
        if (state != null) {
            for (int i : state) {
                if (i == 16842912) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        boolean z4 = z && this.f7444b0;
        if (this.f7415C0 == z4 || this.f7446d0 == null) {
            z2 = false;
        } else {
            float E = m9151E();
            this.f7415C0 = z4;
            if (E != m9151E()) {
                onStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                onStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.f7421H0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.f7417D0) : 0;
        if (this.f7417D0 != colorForState4) {
            this.f7417D0 = colorForState4;
            this.f7420G0 = AnimatorSetCompat.m2305y0(this, this.f7421H0, this.f7422I0);
        } else {
            z3 = onStateChange;
        }
        if (m9143M(this.f7434R)) {
            z3 |= this.f7434R.setState(iArr);
        }
        if (m9143M(this.f7446d0)) {
            z3 |= this.f7446d0.setState(iArr);
        }
        if (m9143M(this.f7439W)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z3 |= this.f7439W.setState(iArr3);
        }
        int[] iArr4 = RippleUtils.f17140a;
        if (m9143M(this.f7440X)) {
            z3 |= this.f7440X.setState(iArr2);
        }
        if (z3) {
            invalidateSelf();
        }
        if (z2) {
            m9142N();
        }
        return z3;
    }

    /* renamed from: P */
    public void m9140P(boolean z) {
        if (this.f7444b0 != z) {
            this.f7444b0 = z;
            float E = m9151E();
            if (!z && this.f7415C0) {
                this.f7415C0 = false;
            }
            float E2 = m9151E();
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: Q */
    public void m9139Q(Drawable drawable) {
        if (this.f7446d0 != drawable) {
            float E = m9151E();
            this.f7446d0 = drawable;
            float E2 = m9151E();
            m9108v0(this.f7446d0);
            m9153C(this.f7446d0);
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: R */
    public void m9138R(ColorStateList colorStateList) {
        if (this.f7447e0 != colorStateList) {
            this.f7447e0 = colorStateList;
            if (this.f7445c0 && this.f7446d0 != null && this.f7444b0) {
                this.f7446d0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: S */
    public void m9137S(boolean z) {
        if (this.f7445c0 != z) {
            boolean s0 = m9111s0();
            this.f7445c0 = z;
            boolean s02 = m9111s0();
            if (s0 != s02) {
                if (s02) {
                    m9153C(this.f7446d0);
                } else {
                    m9108v0(this.f7446d0);
                }
                invalidateSelf();
                m9142N();
            }
        }
    }

    /* renamed from: T */
    public void m9136T(ColorStateList colorStateList) {
        if (this.f7469z != colorStateList) {
            this.f7469z = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    /* renamed from: U */
    public void m9135U(float f) {
        if (this.f7412B != f) {
            this.f7412B = f;
            this.f19615a.f19637a = this.f19615a.f19637a.m3845e(f);
            invalidateSelf();
        }
    }

    /* renamed from: V */
    public void m9134V(float f) {
        if (this.f7457o0 != f) {
            this.f7457o0 = f;
            invalidateSelf();
            m9142N();
        }
    }

    /* renamed from: W */
    public void m9133W(Drawable drawable) {
        Drawable drawable2 = this.f7434R;
        Drawable drawable3 = null;
        Drawable I = drawable2 != null ? AppOpsManagerCompat.m9009I(drawable2) : null;
        if (I != drawable) {
            float E = m9151E();
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f7434R = drawable3;
            float E2 = m9151E();
            m9108v0(I);
            if (m9110t0()) {
                m9153C(this.f7434R);
            }
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: X */
    public void m9132X(float f) {
        if (this.f7436T != f) {
            float E = m9151E();
            this.f7436T = f;
            float E2 = m9151E();
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: Y */
    public void m9131Y(ColorStateList colorStateList) {
        this.f7437U = true;
        if (this.f7435S != colorStateList) {
            this.f7435S = colorStateList;
            if (m9110t0()) {
                this.f7434R.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: Z */
    public void m9130Z(boolean z) {
        if (this.f7432Q != z) {
            boolean t0 = m9110t0();
            this.f7432Q = z;
            boolean t02 = m9110t0();
            if (t0 != t02) {
                if (t02) {
                    m9153C(this.f7434R);
                } else {
                    m9108v0(this.f7434R);
                }
                invalidateSelf();
                m9142N();
            }
        }
    }

    @Override // tencent.p342k8.TextDrawableHelper.AbstractC2868b
    /* renamed from: a */
    public void mo112a() {
        m9142N();
        invalidateSelf();
    }

    /* renamed from: a0 */
    public void m9129a0(float f) {
        if (this.f7410A != f) {
            this.f7410A = f;
            invalidateSelf();
            m9142N();
        }
    }

    /* renamed from: b0 */
    public void m9128b0(float f) {
        if (this.f7450h0 != f) {
            this.f7450h0 = f;
            invalidateSelf();
            m9142N();
        }
    }

    /* renamed from: c0 */
    public void m9127c0(ColorStateList colorStateList) {
        if (this.f7414C != colorStateList) {
            this.f7414C = colorStateList;
            if (this.f7433Q0) {
                m3855x(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: d0 */
    public void m9126d0(float f) {
        if (this.f7416D != f) {
            this.f7416D = f;
            this.f7459q0.setStrokeWidth(f);
            if (this.f7433Q0) {
                this.f19615a.f19648l = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i = this.f7418E0) != 0) {
            int saveLayerAlpha = i < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i) : 0;
            if (!this.f7433Q0) {
                this.f7459q0.setColor(this.f7465w0);
                this.f7459q0.setStyle(Paint.Style.FILL);
                this.f7461s0.set(bounds);
                canvas.drawRoundRect(this.f7461s0, m9147I(), m9147I(), this.f7459q0);
            }
            if (!this.f7433Q0) {
                this.f7459q0.setColor(this.f7466x0);
                this.f7459q0.setStyle(Paint.Style.FILL);
                Paint paint = this.f7459q0;
                ColorFilter colorFilter = this.f7419F0;
                if (colorFilter == null) {
                    colorFilter = this.f7420G0;
                }
                paint.setColorFilter(colorFilter);
                this.f7461s0.set(bounds);
                canvas.drawRoundRect(this.f7461s0, m9147I(), m9147I(), this.f7459q0);
            }
            if (this.f7433Q0) {
                super.draw(canvas);
            }
            if (this.f7416D > 0.0f && !this.f7433Q0) {
                this.f7459q0.setColor(this.f7470z0);
                this.f7459q0.setStyle(Paint.Style.STROKE);
                if (!this.f7433Q0) {
                    Paint paint2 = this.f7459q0;
                    ColorFilter colorFilter2 = this.f7419F0;
                    if (colorFilter2 == null) {
                        colorFilter2 = this.f7420G0;
                    }
                    paint2.setColorFilter(colorFilter2);
                }
                RectF rectF = this.f7461s0;
                float f = this.f7416D / 2.0f;
                rectF.set(bounds.left + f, bounds.top + f, bounds.right - f, bounds.bottom - f);
                float f2 = this.f7412B - (this.f7416D / 2.0f);
                canvas.drawRoundRect(this.f7461s0, f2, f2, this.f7459q0);
            }
            this.f7459q0.setColor(this.f7411A0);
            this.f7459q0.setStyle(Paint.Style.FILL);
            this.f7461s0.set(bounds);
            if (!this.f7433Q0) {
                canvas.drawRoundRect(this.f7461s0, m9147I(), m9147I(), this.f7459q0);
            } else {
                m3876c(new RectF(bounds), this.f7463u0);
                m3872g(canvas, this.f7459q0, this.f7463u0, this.f19615a.f19637a, m3871h());
            }
            if (m9110t0()) {
                m9152D(bounds, this.f7461s0);
                RectF rectF2 = this.f7461s0;
                float f3 = rectF2.left;
                float f4 = rectF2.top;
                canvas.translate(f3, f4);
                this.f7434R.setBounds(0, 0, (int) this.f7461s0.width(), (int) this.f7461s0.height());
                this.f7434R.draw(canvas);
                canvas.translate(-f3, -f4);
            }
            if (m9111s0()) {
                m9152D(bounds, this.f7461s0);
                RectF rectF3 = this.f7461s0;
                float f5 = rectF3.left;
                float f6 = rectF3.top;
                canvas.translate(f5, f6);
                this.f7446d0.setBounds(0, 0, (int) this.f7461s0.width(), (int) this.f7461s0.height());
                this.f7446d0.draw(canvas);
                canvas.translate(-f5, -f6);
            }
            if (!this.f7429O0 || this.f7430P == null) {
                i2 = saveLayerAlpha;
                i3 = 0;
                i4 = 255;
            } else {
                PointF pointF = this.f7462t0;
                pointF.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                if (this.f7430P != null) {
                    float E = m9151E() + this.f7450h0 + this.f7453k0;
                    if (getLayoutDirection() == 0) {
                        pointF.x = bounds.left + E;
                        align = Paint.Align.LEFT;
                    } else {
                        pointF.x = bounds.right - E;
                        align = Paint.Align.RIGHT;
                    }
                    this.f7464v0.f12714a.getFontMetrics(this.f7460r0);
                    Paint.FontMetrics fontMetrics = this.f7460r0;
                    pointF.y = bounds.centerY() - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
                }
                RectF rectF4 = this.f7461s0;
                rectF4.setEmpty();
                if (this.f7430P != null) {
                    float E2 = m9151E() + this.f7450h0 + this.f7453k0;
                    float H = m9148H() + this.f7457o0 + this.f7454l0;
                    if (getLayoutDirection() == 0) {
                        rectF4.left = bounds.left + E2;
                        rectF4.right = bounds.right - H;
                    } else {
                        rectF4.left = bounds.left + H;
                        rectF4.right = bounds.right - E2;
                    }
                    rectF4.top = bounds.top;
                    rectF4.bottom = bounds.bottom;
                }
                TextDrawableHelper iVar = this.f7464v0;
                if (iVar.f12719f != null) {
                    iVar.f12714a.drawableState = getState();
                    TextDrawableHelper iVar2 = this.f7464v0;
                    iVar2.f12719f.m5437e(this.f7458p0, iVar2.f12714a, iVar2.f12715b);
                }
                this.f7464v0.f12714a.setTextAlign(align);
                boolean z = Math.round(this.f7464v0.m7407a(this.f7430P.toString())) > Math.round(this.f7461s0.width());
                if (z) {
                    i5 = canvas.save();
                    canvas.clipRect(this.f7461s0);
                } else {
                    i5 = 0;
                }
                CharSequence charSequence = this.f7430P;
                if (z && this.f7427N0 != null) {
                    charSequence = TextUtils.ellipsize(charSequence, this.f7464v0.f12714a, this.f7461s0.width(), this.f7427N0);
                }
                CharSequence charSequence2 = charSequence;
                int length = charSequence2.length();
                PointF pointF2 = this.f7462t0;
                i2 = saveLayerAlpha;
                i3 = 0;
                i4 = 255;
                canvas.drawText(charSequence2, 0, length, pointF2.x, pointF2.y, this.f7464v0.f12714a);
                if (z) {
                    canvas.restoreToCount(i5);
                }
            }
            if (m9109u0()) {
                m9150F(bounds, this.f7461s0);
                RectF rectF5 = this.f7461s0;
                float f7 = rectF5.left;
                float f8 = rectF5.top;
                canvas.translate(f7, f8);
                this.f7439W.setBounds(i3, i3, (int) this.f7461s0.width(), (int) this.f7461s0.height());
                int[] iArr = RippleUtils.f17140a;
                this.f7440X.setBounds(this.f7439W.getBounds());
                this.f7440X.jumpToCurrentState();
                this.f7440X.draw(canvas);
                canvas.translate(-f7, -f8);
            }
            if (this.f7418E0 < i4) {
                canvas.restoreToCount(i2);
            }
        }
    }

    /* renamed from: e0 */
    public void m9125e0(Drawable drawable) {
        Drawable J = m9146J();
        if (J != drawable) {
            float H = m9148H();
            this.f7439W = drawable != null ? drawable.mutate() : null;
            int[] iArr = RippleUtils.f17140a;
            this.f7440X = new RippleDrawable(RippleUtils.m4939c(this.f7428O), this.f7439W, f7409S0);
            float H2 = m9148H();
            m9108v0(J);
            if (m9109u0()) {
                m9153C(this.f7439W);
            }
            invalidateSelf();
            if (H != H2) {
                m9142N();
            }
        }
    }

    /* renamed from: f0 */
    public void m9124f0(float f) {
        if (this.f7456n0 != f) {
            this.f7456n0 = f;
            invalidateSelf();
            if (m9109u0()) {
                m9142N();
            }
        }
    }

    /* renamed from: g0 */
    public void m9123g0(float f) {
        if (this.f7442Z != f) {
            this.f7442Z = f;
            invalidateSelf();
            if (m9109u0()) {
                m9142N();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f7418E0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f7419F0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f7410A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(m9148H() + this.f7464v0.m7407a(this.f7430P.toString()) + m9151E() + this.f7450h0 + this.f7453k0 + this.f7454l0 + this.f7457o0), this.f7431P0);
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f7433Q0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f7412B);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.f7410A, this.f7412B);
        }
        outline.setAlpha(this.f7418E0 / 255.0f);
    }

    /* renamed from: h0 */
    public void m9122h0(float f) {
        if (this.f7455m0 != f) {
            this.f7455m0 = f;
            invalidateSelf();
            if (m9109u0()) {
                m9142N();
            }
        }
    }

    /* renamed from: i0 */
    public boolean m9121i0(int[] iArr) {
        if (Arrays.equals(this.f7423J0, iArr)) {
            return false;
        }
        this.f7423J0 = iArr;
        if (m9109u0()) {
            return m9141O(getState(), iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (!m9144L(this.f7467y) && !m9144L(this.f7469z) && !m9144L(this.f7414C) && (!this.f7424K0 || !m9144L(this.f7425L0))) {
            TextAppearance bVar = this.f7464v0.f12719f;
            if (!((bVar == null || (colorStateList = bVar.f16189a) == null || !colorStateList.isStateful()) ? false : true)) {
                if (!(this.f7445c0 && this.f7446d0 != null && this.f7444b0) && !m9143M(this.f7434R) && !m9143M(this.f7446d0) && !m9144L(this.f7421H0)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: j0 */
    public void m9120j0(ColorStateList colorStateList) {
        if (this.f7441Y != colorStateList) {
            this.f7441Y = colorStateList;
            if (m9109u0()) {
                this.f7439W.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: k0 */
    public void m9119k0(boolean z) {
        if (this.f7438V != z) {
            boolean u0 = m9109u0();
            this.f7438V = z;
            boolean u02 = m9109u0();
            if (u0 != u02) {
                if (u02) {
                    m9153C(this.f7439W);
                } else {
                    m9108v0(this.f7439W);
                }
                invalidateSelf();
                m9142N();
            }
        }
    }

    /* renamed from: l0 */
    public void m9118l0(float f) {
        if (this.f7452j0 != f) {
            float E = m9151E();
            this.f7452j0 = f;
            float E2 = m9151E();
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: m0 */
    public void m9117m0(float f) {
        if (this.f7451i0 != f) {
            float E = m9151E();
            this.f7451i0 = f;
            float E2 = m9151E();
            invalidateSelf();
            if (E != E2) {
                m9142N();
            }
        }
    }

    /* renamed from: n0 */
    public void m9116n0(ColorStateList colorStateList) {
        if (this.f7428O != colorStateList) {
            this.f7428O = colorStateList;
            this.f7425L0 = this.f7424K0 ? RippleUtils.m4939c(colorStateList) : null;
            onStateChange(getState());
        }
    }

    /* renamed from: o0 */
    public void m9115o0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f7430P, charSequence)) {
            this.f7430P = charSequence;
            this.f7464v0.f12717d = true;
            invalidateSelf();
            m9142N();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m9110t0()) {
            onLayoutDirectionChanged |= this.f7434R.setLayoutDirection(i);
        }
        if (m9111s0()) {
            onLayoutDirectionChanged |= this.f7446d0.setLayoutDirection(i);
        }
        if (m9109u0()) {
            onLayoutDirectionChanged |= this.f7439W.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (m9110t0()) {
            onLevelChange |= this.f7434R.setLevel(i);
        }
        if (m9111s0()) {
            onLevelChange |= this.f7446d0.setLevel(i);
        }
        if (m9109u0()) {
            onLevelChange |= this.f7439W.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable, tencent.p342k8.TextDrawableHelper.AbstractC2868b
    public boolean onStateChange(int[] iArr) {
        if (this.f7433Q0) {
            super.onStateChange(iArr);
        }
        return m9141O(iArr, this.f7423J0);
    }

    /* renamed from: p0 */
    public void m9114p0(float f) {
        if (this.f7454l0 != f) {
            this.f7454l0 = f;
            invalidateSelf();
            m9142N();
        }
    }

    /* renamed from: q0 */
    public void m9113q0(float f) {
        if (this.f7453k0 != f) {
            this.f7453k0 = f;
            invalidateSelf();
            m9142N();
        }
    }

    /* renamed from: r0 */
    public void m9112r0(boolean z) {
        if (this.f7424K0 != z) {
            this.f7424K0 = z;
            this.f7425L0 = z ? RippleUtils.m4939c(this.f7428O) : null;
            onStateChange(getState());
        }
    }

    /* renamed from: s0 */
    public final boolean m9111s0() {
        return this.f7445c0 && this.f7446d0 != null && this.f7415C0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f7418E0 != i) {
            this.f7418E0 = i;
            invalidateSelf();
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f7419F0 != colorFilter) {
            this.f7419F0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f7421H0 != colorStateList) {
            this.f7421H0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // tencent.p559r8.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f7422I0 != mode) {
            this.f7422I0 = mode;
            this.f7420G0 = AnimatorSetCompat.m2305y0(this, this.f7421H0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m9110t0()) {
            visible |= this.f7434R.setVisible(z, z2);
        }
        if (m9111s0()) {
            visible |= this.f7446d0.setVisible(z, z2);
        }
        if (m9109u0()) {
            visible |= this.f7439W.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t0 */
    public final boolean m9110t0() {
        return this.f7432Q && this.f7434R != null;
    }

    /* renamed from: u0 */
    public final boolean m9109u0() {
        return this.f7438V && this.f7439W != null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v0 */
    public final void m9108v0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
