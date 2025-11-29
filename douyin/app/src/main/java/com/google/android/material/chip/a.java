package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.AnimatorRes;
import androidx.annotation.AttrRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;
import androidx.core.content.res.f;
import androidx.core.graphics.d;
import androidx.core.graphics.drawable.e;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.a.h;
import com.google.android.material.internal.k;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlinx.coroutines.scheduling.m;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ChipDrawable.java */
/* loaded from: classes.dex */
public class a extends Drawable implements e, Drawable.Callback {
    private static final boolean v1 = false;
    private static final int[] w1 = {16842910};
    private static final String x1 = "http://schemas.android.com/apk/res-auto";
    @Nullable
    private ColorStateList A0;
    private float B0;
    private boolean C0;
    @Nullable
    private Drawable D0;
    @Nullable
    private ColorStateList E0;
    private float F0;
    @Nullable
    private CharSequence G0;
    private boolean H0;
    private boolean I0;
    @Nullable
    private Drawable J0;
    @Nullable
    private h K0;
    @Nullable
    private h L0;
    private float M0;
    private float N0;
    private float O0;
    private float P0;
    private float Q0;
    private float R0;
    private float S0;
    private float T0;
    private final Context U0;
    @ColorInt
    private int b1;
    @ColorInt
    private int c1;
    @ColorInt
    private int d1;
    @ColorInt
    private int e1;
    private boolean f1;
    @ColorInt
    private int g1;
    @Nullable
    private ColorFilter i1;
    @Nullable
    private PorterDuffColorFilter j1;
    @Nullable
    private ColorStateList k1;
    private int[] m1;
    private boolean n1;
    @Nullable
    private ColorStateList o0;
    @Nullable
    private ColorStateList o1;
    private float p0;
    private float q0;
    @Nullable
    private ColorStateList r0;
    private float r1;
    private float s0;
    private TextUtils.TruncateAt s1;
    @Nullable
    private ColorStateList t0;
    private boolean t1;
    private int u1;
    @Nullable
    private CharSequence v0;
    @Nullable
    private com.google.android.material.f.b w0;
    private boolean y0;
    @Nullable
    private Drawable z0;
    private final f.a x0 = new C0234a();
    private final TextPaint V0 = new TextPaint(1);
    private final Paint W0 = new Paint(1);
    private final Paint.FontMetrics Y0 = new Paint.FontMetrics();
    private final RectF Z0 = new RectF();
    private final PointF a1 = new PointF();
    private int h1 = 255;
    @Nullable
    private PorterDuff.Mode l1 = PorterDuff.Mode.SRC_IN;
    private WeakReference<b> p1 = new WeakReference<>(null);
    private boolean q1 = true;
    @Nullable
    private CharSequence u0 = "";
    @Nullable
    private final Paint X0 = null;

    /* compiled from: ChipDrawable.java */
    /* renamed from: com.google.android.material.chip.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0234a extends f.a {
        C0234a() {
        }

        @Override // androidx.core.content.res.f.a
        public void a(int i) {
        }

        @Override // androidx.core.content.res.f.a
        public void a(@NonNull Typeface typeface) {
            a.this.q1 = true;
            a.this.N();
            a.this.invalidateSelf();
        }
    }

    /* compiled from: ChipDrawable.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    private a(Context context) {
        this.U0 = context;
        this.V0.density = context.getResources().getDisplayMetrics().density;
        Paint paint = this.X0;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        setState(w1);
        a(w1);
        this.t1 = true;
    }

    private float P() {
        if (W()) {
            return this.R0 + this.F0 + this.S0;
        }
        return 0.0f;
    }

    private float Q() {
        this.V0.getFontMetrics(this.Y0);
        Paint.FontMetrics fontMetrics = this.Y0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private boolean R() {
        return this.I0 && this.J0 != null && this.H0;
    }

    private float S() {
        if (!this.q1) {
            return this.r1;
        }
        this.r1 = c(this.v0);
        this.q1 = false;
        return this.r1;
    }

    @Nullable
    private ColorFilter T() {
        ColorFilter colorFilter = this.i1;
        return colorFilter != null ? colorFilter : this.j1;
    }

    private boolean U() {
        return this.I0 && this.J0 != null && this.f1;
    }

    private boolean V() {
        return this.y0 && this.z0 != null;
    }

    private boolean W() {
        return this.C0 && this.D0 != null;
    }

    private void X() {
        this.o1 = this.n1 ? com.google.android.material.g.a.a(this.t0) : null;
    }

    private float c(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.V0.measureText(charSequence, 0, charSequence.length());
    }

    private void d(@NonNull Canvas canvas, Rect rect) {
        if (this.s0 > 0.0f) {
            this.W0.setColor(this.c1);
            this.W0.setStyle(Paint.Style.STROKE);
            this.W0.setColorFilter(T());
            RectF rectF = this.Z0;
            float f = this.s0;
            rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
            float f2 = this.q0 - (this.s0 / 2.0f);
            canvas.drawRoundRect(this.Z0, f2, f2, this.W0);
        }
    }

    private void e(@NonNull Canvas canvas, Rect rect) {
        if (W()) {
            c(rect, this.Z0);
            RectF rectF = this.Z0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.D0.setBounds(0, 0, (int) this.Z0.width(), (int) this.Z0.height());
            this.D0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void f(@NonNull Canvas canvas, Rect rect) {
        this.W0.setColor(this.d1);
        this.W0.setStyle(Paint.Style.FILL);
        this.Z0.set(rect);
        RectF rectF = this.Z0;
        float f = this.q0;
        canvas.drawRoundRect(rectF, f, f, this.W0);
    }

    private void g(@NonNull Canvas canvas, Rect rect) {
        Paint paint = this.X0;
        if (paint != null) {
            paint.setColor(d.d(ViewCompat.t, m.f10251c));
            canvas.drawRect(rect, this.X0);
            if (V() || U()) {
                a(rect, this.Z0);
                canvas.drawRect(this.Z0, this.X0);
            }
            if (this.v0 != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.X0);
            }
            if (W()) {
                c(rect, this.Z0);
                canvas.drawRect(this.Z0, this.X0);
            }
            this.X0.setColor(d.d(androidx.core.d.b.a.f878c, m.f10251c));
            b(rect, this.Z0);
            canvas.drawRect(this.Z0, this.X0);
            this.X0.setColor(d.d(-16711936, m.f10251c));
            d(rect, this.Z0);
            canvas.drawRect(this.Z0, this.X0);
        }
    }

    private void h(@NonNull Canvas canvas, Rect rect) {
        if (this.v0 != null) {
            Paint.Align a2 = a(rect, this.a1);
            e(rect, this.Z0);
            if (this.w0 != null) {
                this.V0.drawableState = getState();
                this.w0.b(this.U0, this.V0, this.x0);
            }
            this.V0.setTextAlign(a2);
            int i = 0;
            boolean z = Math.round(S()) > Math.round(this.Z0.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.Z0);
            }
            CharSequence charSequence = this.v0;
            if (z && this.s1 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.V0, this.Z0.width(), this.s1);
            }
            int length = charSequence.length();
            PointF pointF = this.a1;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.V0);
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    @NonNull
    public CharSequence A() {
        return this.u0;
    }

    public void B(@ColorRes int i) {
        e(androidx.appcompat.a.a.a.b(this.U0, i));
    }

    public void C(@AnimatorRes int i) {
        b(h.a(this.U0, i));
    }

    public void D(@StyleRes int i) {
        a(new com.google.android.material.f.b(this.U0, i));
    }

    public boolean E() {
        return this.n1;
    }

    public void F(@StringRes int i) {
        b(this.U0.getResources().getString(i));
    }

    @Deprecated
    public boolean G() {
        return H();
    }

    public boolean H() {
        return this.I0;
    }

    @Deprecated
    public boolean I() {
        return J();
    }

    public boolean J() {
        return this.y0;
    }

    @Deprecated
    public boolean K() {
        return M();
    }

    public boolean L() {
        return e(this.D0);
    }

    public boolean M() {
        return this.C0;
    }

    protected void N() {
        b bVar = this.p1.get();
        if (bVar != null) {
            bVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean O() {
        return this.t1;
    }

    public void b(RectF rectF) {
        d(getBounds(), rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i = 0;
            int i2 = this.h1;
            if (i2 < 255) {
                i = com.google.android.material.b.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
            }
            b(canvas, bounds);
            d(canvas, bounds);
            f(canvas, bounds);
            c(canvas, bounds);
            a(canvas, bounds);
            if (this.t1) {
                h(canvas, bounds);
            }
            e(canvas, bounds);
            g(canvas, bounds);
            if (this.h1 < 255) {
                canvas.restoreToCount(i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.h1;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.i1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.p0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.M0 + a() + this.P0 + S() + this.Q0 + P() + this.T0), this.u1);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.q0);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.q0);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public void i(boolean z) {
        if (this.n1 != z) {
            this.n1 = z;
            X();
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return f(this.o0) || f(this.r0) || (this.n1 && f(this.o1)) || b(this.w0) || R() || e(this.z0) || e(this.J0) || f(this.k1);
    }

    public void j(@DimenRes int i) {
        c(this.U0.getResources().getDimension(i));
    }

    @Nullable
    public ColorStateList k() {
        return this.r0;
    }

    public float l() {
        return this.s0;
    }

    public void m(@DimenRes int i) {
        d(this.U0.getResources().getDimension(i));
    }

    @Nullable
    public CharSequence n() {
        return this.G0;
    }

    public void o(@ColorRes int i) {
        c(androidx.appcompat.a.a.a.b(this.U0, i));
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(23)
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (V()) {
            onLayoutDirectionChanged |= this.z0.setLayoutDirection(i);
        }
        if (U()) {
            onLayoutDirectionChanged |= this.J0.setLayoutDirection(i);
        }
        if (W()) {
            onLayoutDirectionChanged |= this.D0.setLayoutDirection(i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (V()) {
            onLevelChange |= this.z0.setLevel(i);
        }
        if (U()) {
            onLevelChange |= this.J0.setLevel(i);
        }
        if (W()) {
            onLevelChange |= this.D0.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        return a(iArr, r());
    }

    public void p(@DimenRes int i) {
        f(this.U0.getResources().getDimension(i));
    }

    @Deprecated
    public void q(@BoolRes int i) {
        w(i);
    }

    @NonNull
    public int[] r() {
        return this.m1;
    }

    public void s(@DrawableRes int i) {
        c(androidx.appcompat.a.a.a.c(this.U0, i));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.h1 != i) {
            this.h1 = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.i1 != colorFilter) {
            this.i1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.k1 != colorStateList) {
            this.k1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.e
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.l1 != mode) {
            this.l1 = mode;
            this.j1 = com.google.android.material.c.a.a(this, this.k1, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (V()) {
            visible |= this.z0.setVisible(z, z2);
        }
        if (U()) {
            visible |= this.J0.setVisible(z, z2);
        }
        if (W()) {
            visible |= this.D0.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public TextUtils.TruncateAt t() {
        return this.s1;
    }

    @Nullable
    public h u() {
        return this.L0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v(@ColorRes int i) {
        d(androidx.appcompat.a.a.a.b(this.U0, i));
    }

    public void w(@BoolRes int i) {
        g(this.U0.getResources().getBoolean(i));
    }

    public void x(@AnimatorRes int i) {
        a(h.a(this.U0, i));
    }

    @Nullable
    public ColorStateList y() {
        return this.t0;
    }

    @Nullable
    public h z() {
        return this.K0;
    }

    public static a a(Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        a aVar = new a(context);
        aVar.a(attributeSet, i, i2);
        return aVar;
    }

    private void b(@NonNull Canvas canvas, Rect rect) {
        this.W0.setColor(this.b1);
        this.W0.setStyle(Paint.Style.FILL);
        this.W0.setColorFilter(T());
        this.Z0.set(rect);
        RectF rectF = this.Z0;
        float f = this.q0;
        canvas.drawRoundRect(rectF, f, f, this.W0);
    }

    private void c(@NonNull Canvas canvas, Rect rect) {
        if (V()) {
            a(rect, this.Z0);
            RectF rectF = this.Z0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.z0.setBounds(0, 0, (int) this.Z0.width(), (int) this.Z0.height());
            this.z0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    public void A(@Px int i) {
        this.u1 = i;
    }

    @Nullable
    public com.google.android.material.f.b B() {
        return this.w0;
    }

    public float C() {
        return this.Q0;
    }

    public float D() {
        return this.P0;
    }

    public void E(@DimenRes int i) {
        l(this.U0.getResources().getDimension(i));
    }

    public boolean F() {
        return this.H0;
    }

    public void G(@DimenRes int i) {
        m(this.U0.getResources().getDimension(i));
    }

    public float j() {
        return this.M0;
    }

    public void k(@ColorRes int i) {
        b(androidx.appcompat.a.a.a.b(this.U0, i));
    }

    public void l(@BoolRes int i) {
        e(this.U0.getResources().getBoolean(i));
    }

    @Nullable
    public Drawable m() {
        Drawable drawable = this.D0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return null;
    }

    public void n(@DimenRes int i) {
        e(this.U0.getResources().getDimension(i));
    }

    public float o() {
        return this.S0;
    }

    public float p() {
        return this.F0;
    }

    public float q() {
        return this.R0;
    }

    public void r(@DimenRes int i) {
        g(this.U0.getResources().getDimension(i));
    }

    @Nullable
    public ColorStateList s() {
        return this.E0;
    }

    public void t(@DimenRes int i) {
        h(this.U0.getResources().getDimension(i));
    }

    public void u(@DimenRes int i) {
        i(this.U0.getResources().getDimension(i));
    }

    public float v() {
        return this.O0;
    }

    public float w() {
        return this.N0;
    }

    @Px
    public int x() {
        return this.u1;
    }

    public void y(@DimenRes int i) {
        j(this.U0.getResources().getDimension(i));
    }

    public void z(@DimenRes int i) {
        k(this.U0.getResources().getDimension(i));
    }

    public void j(float f) {
        if (this.O0 != f) {
            float a2 = a();
            this.O0 = f;
            float a3 = a();
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void k(float f) {
        if (this.N0 != f) {
            float a2 = a();
            this.N0 = f;
            float a3 = a();
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void l(float f) {
        if (this.Q0 != f) {
            this.Q0 = f;
            invalidateSelf();
            N();
        }
    }

    public void m(float f) {
        if (this.P0 != f) {
            this.P0 = f;
            invalidateSelf();
            N();
        }
    }

    public static a a(Context context, @XmlRes int i) {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            } else if (TextUtils.equals(xml.getName(), "chip")) {
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                int styleAttribute = asAttributeSet.getStyleAttribute();
                if (styleAttribute == 0) {
                    styleAttribute = R.style.Widget_MaterialComponents_Chip_Entry;
                }
                return a(context, asAttributeSet, R.attr.chipStandaloneStyle, styleAttribute);
            } else {
                throw new XmlPullParserException("Must have a <chip> start tag");
            }
        } catch (IOException | XmlPullParserException e) {
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load chip resource ID #0x" + Integer.toHexString(i));
            notFoundException.initCause(e);
            throw notFoundException;
        }
    }

    private static boolean f(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public float i() {
        return this.p0;
    }

    private void f(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void i(@DrawableRes int i) {
        b(androidx.appcompat.a.a.a.c(this.U0, i));
    }

    private void b(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (W()) {
            float f = this.T0 + this.S0 + this.F0 + this.R0 + this.Q0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    public void f(@DimenRes int i) {
        a(this.U0.getResources().getDimension(i));
    }

    public void i(float f) {
        if (this.R0 != f) {
            this.R0 = f;
            invalidateSelf();
            if (W()) {
                N();
            }
        }
    }

    private void d(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (W()) {
            float f = this.T0 + this.S0 + this.F0 + this.R0 + this.Q0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                rectF.right = rect.right;
                rectF.left = rectF.right - f;
            } else {
                int i = rect.left;
                rectF.left = i;
                rectF.right = i + f;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    public void f(float f) {
        if (this.s0 != f) {
            this.s0 = f;
            this.W0.setStrokeWidth(f);
            invalidateSelf();
        }
    }

    private void e(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.v0 != null) {
            float a2 = this.M0 + a() + this.P0;
            float P = this.T0 + P() + this.Q0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                rectF.left = rect.left + a2;
                rectF.right = rect.right - P;
            } else {
                rectF.left = rect.left + P;
                rectF.right = rect.right - a2;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void c(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (W()) {
            float f = this.T0 + this.S0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.F0;
            } else {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.F0;
            }
            float exactCenterY = rect.exactCenterY();
            float f2 = this.F0;
            rectF.top = exactCenterY - (f2 / 2.0f);
            rectF.bottom = rectF.top + f2;
        }
    }

    @Nullable
    public Drawable f() {
        Drawable drawable = this.z0;
        if (drawable != null) {
            return androidx.core.graphics.drawable.a.h(drawable);
        }
        return null;
    }

    private static boolean b(@Nullable com.google.android.material.f.b bVar) {
        ColorStateList colorStateList;
        return (bVar == null || (colorStateList = bVar.f6850b) == null || !colorStateList.isStateful()) ? false : true;
    }

    @Deprecated
    public void f(boolean z) {
        g(z);
    }

    public void b(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (this.u0 != charSequence) {
            this.u0 = charSequence;
            this.v0 = androidx.core.h.a.c().b(charSequence);
            this.q1 = true;
            invalidateSelf();
            N();
        }
    }

    @Deprecated
    public void h(@BoolRes int i) {
        l(i);
    }

    private void a(AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray c2 = k.c(this.U0, attributeSet, R.styleable.Chip, i, i2, new int[0]);
        a(com.google.android.material.f.a.a(this.U0, c2, R.styleable.Chip_chipBackgroundColor));
        d(c2.getDimension(R.styleable.Chip_chipMinHeight, 0.0f));
        a(c2.getDimension(R.styleable.Chip_chipCornerRadius, 0.0f));
        c(com.google.android.material.f.a.a(this.U0, c2, R.styleable.Chip_chipStrokeColor));
        f(c2.getDimension(R.styleable.Chip_chipStrokeWidth, 0.0f));
        e(com.google.android.material.f.a.a(this.U0, c2, R.styleable.Chip_rippleColor));
        b(c2.getText(R.styleable.Chip_android_text));
        a(com.google.android.material.f.a.c(this.U0, c2, R.styleable.Chip_android_textAppearance));
        int i3 = c2.getInt(R.styleable.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            a(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            a(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            a(TextUtils.TruncateAt.END);
        }
        e(c2.getBoolean(R.styleable.Chip_chipIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(x1, "chipIconEnabled") == null || attributeSet.getAttributeValue(x1, "chipIconVisible") != null)) {
            e(c2.getBoolean(R.styleable.Chip_chipIconEnabled, false));
        }
        b(com.google.android.material.f.a.b(this.U0, c2, R.styleable.Chip_chipIcon));
        b(com.google.android.material.f.a.a(this.U0, c2, R.styleable.Chip_chipIconTint));
        c(c2.getDimension(R.styleable.Chip_chipIconSize, 0.0f));
        g(c2.getBoolean(R.styleable.Chip_closeIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(x1, "closeIconEnabled") == null || attributeSet.getAttributeValue(x1, "closeIconVisible") != null)) {
            g(c2.getBoolean(R.styleable.Chip_closeIconEnabled, false));
        }
        c(com.google.android.material.f.a.b(this.U0, c2, R.styleable.Chip_closeIcon));
        d(com.google.android.material.f.a.a(this.U0, c2, R.styleable.Chip_closeIconTint));
        h(c2.getDimension(R.styleable.Chip_closeIconSize, 0.0f));
        a(c2.getBoolean(R.styleable.Chip_android_checkable, false));
        c(c2.getBoolean(R.styleable.Chip_checkedIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue(x1, "checkedIconEnabled") == null || attributeSet.getAttributeValue(x1, "checkedIconVisible") != null)) {
            c(c2.getBoolean(R.styleable.Chip_checkedIconEnabled, false));
        }
        a(com.google.android.material.f.a.b(this.U0, c2, R.styleable.Chip_checkedIcon));
        b(h.a(this.U0, c2, R.styleable.Chip_showMotionSpec));
        a(h.a(this.U0, c2, R.styleable.Chip_hideMotionSpec));
        e(c2.getDimension(R.styleable.Chip_chipStartPadding, 0.0f));
        k(c2.getDimension(R.styleable.Chip_iconStartPadding, 0.0f));
        j(c2.getDimension(R.styleable.Chip_iconEndPadding, 0.0f));
        m(c2.getDimension(R.styleable.Chip_textStartPadding, 0.0f));
        l(c2.getDimension(R.styleable.Chip_textEndPadding, 0.0f));
        i(c2.getDimension(R.styleable.Chip_closeIconStartPadding, 0.0f));
        g(c2.getDimension(R.styleable.Chip_closeIconEndPadding, 0.0f));
        b(c2.getDimension(R.styleable.Chip_chipEndPadding, 0.0f));
        A(c2.getDimensionPixelSize(R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        c2.recycle();
    }

    @Nullable
    public ColorStateList h() {
        return this.A0;
    }

    private void d(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            androidx.core.graphics.drawable.a.a(drawable, androidx.core.graphics.drawable.a.e(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.D0) {
                if (drawable.isStateful()) {
                    drawable.setState(r());
                }
                androidx.core.graphics.drawable.a.a(drawable, this.E0);
            } else if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    public void h(float f) {
        if (this.F0 != f) {
            this.F0 = f;
            invalidateSelf();
            if (W()) {
                N();
            }
        }
    }

    private static boolean e(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    @Nullable
    public ColorStateList c() {
        return this.o0;
    }

    public float g() {
        return this.B0;
    }

    public void b(@Nullable Drawable drawable) {
        Drawable f = f();
        if (f != drawable) {
            float a2 = a();
            this.z0 = drawable != null ? androidx.core.graphics.drawable.a.i(drawable).mutate() : null;
            float a3 = a();
            f(f);
            if (V()) {
                d(this.z0);
            }
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void c(@Nullable ColorStateList colorStateList) {
        if (this.r0 != colorStateList) {
            this.r0 = colorStateList;
            onStateChange(getState());
        }
    }

    public void e(@ColorRes int i) {
        a(androidx.appcompat.a.a.a.b(this.U0, i));
    }

    public void g(boolean z) {
        if (this.C0 != z) {
            boolean W = W();
            this.C0 = z;
            boolean W2 = W();
            if (W != W2) {
                if (W2) {
                    d(this.D0);
                } else {
                    f(this.D0);
                }
                invalidateSelf();
                N();
            }
        }
    }

    public void e(@Nullable ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            this.t0 = colorStateList;
            X();
            onStateChange(getState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(boolean z) {
        this.t1 = z;
    }

    public void c(float f) {
        if (this.B0 != f) {
            float a2 = a();
            this.B0 = f;
            float a3 = a();
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void e(boolean z) {
        if (this.y0 != z) {
            boolean V = V();
            this.y0 = z;
            boolean V2 = V();
            if (V != V2) {
                if (V2) {
                    d(this.z0);
                } else {
                    f(this.z0);
                }
                invalidateSelf();
                N();
            }
        }
    }

    public void d(float f) {
        if (this.p0 != f) {
            this.p0 = f;
            invalidateSelf();
            N();
        }
    }

    public void g(float f) {
        if (this.S0 != f) {
            this.S0 = f;
            invalidateSelf();
            if (W()) {
                N();
            }
        }
    }

    public void b(@Nullable ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            if (V()) {
                androidx.core.graphics.drawable.a.a(this.z0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void c(@Nullable Drawable drawable) {
        Drawable m = m();
        if (m != drawable) {
            float P = P();
            this.D0 = drawable != null ? androidx.core.graphics.drawable.a.i(drawable).mutate() : null;
            float P2 = P();
            f(m);
            if (W()) {
                d(this.D0);
            }
            invalidateSelf();
            if (P != P2) {
                N();
            }
        }
    }

    public float d() {
        return this.q0;
    }

    @Deprecated
    public void d(boolean z) {
        e(z);
    }

    public void d(@Nullable ColorStateList colorStateList) {
        if (this.E0 != colorStateList) {
            this.E0 = colorStateList;
            if (W()) {
                androidx.core.graphics.drawable.a.a(this.D0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void e(float f) {
        if (this.M0 != f) {
            this.M0 = f;
            invalidateSelf();
            N();
        }
    }

    public void g(@DimenRes int i) {
        b(this.U0.getResources().getDimension(i));
    }

    @Deprecated
    public void b(@BoolRes int i) {
        c(this.U0.getResources().getBoolean(i));
    }

    @Deprecated
    public void b(boolean z) {
        c(z);
    }

    @Nullable
    public Drawable b() {
        return this.J0;
    }

    public void b(@Nullable h hVar) {
        this.K0 = hVar;
    }

    public float e() {
        return this.T0;
    }

    public void b(float f) {
        if (this.T0 != f) {
            this.T0 = f;
            invalidateSelf();
            N();
        }
    }

    public void c(boolean z) {
        if (this.I0 != z) {
            boolean U = U();
            this.I0 = z;
            boolean U2 = U();
            if (U != U2) {
                if (U2) {
                    d(this.J0);
                } else {
                    f(this.J0);
                }
                invalidateSelf();
                N();
            }
        }
    }

    public void d(@BoolRes int i) {
        c(this.U0.getResources().getBoolean(i));
    }

    public void c(@DrawableRes int i) {
        a(androidx.appcompat.a.a.a.c(this.U0, i));
    }

    public void a(@Nullable b bVar) {
        this.p1 = new WeakReference<>(bVar);
    }

    public void a(RectF rectF) {
        b(getBounds(), rectF);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a() {
        if (V() || U()) {
            return this.N0 + this.B0 + this.O0;
        }
        return 0.0f;
    }

    private void a(@NonNull Canvas canvas, Rect rect) {
        if (U()) {
            a(rect, this.Z0);
            RectF rectF = this.Z0;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.J0.setBounds(0, 0, (int) this.Z0.width(), (int) this.Z0.height());
            this.J0.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    private void a(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (V() || U()) {
            float f = this.M0 + this.N0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.B0;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.B0;
            }
            float exactCenterY = rect.exactCenterY();
            float f2 = this.B0;
            rectF.top = exactCenterY - (f2 / 2.0f);
            rectF.bottom = rectF.top + f2;
        }
    }

    Paint.Align a(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.v0 != null) {
            float a2 = this.M0 + a() + this.P0;
            if (androidx.core.graphics.drawable.a.e(this) == 0) {
                pointF.x = rect.left + a2;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - a2;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - Q();
        }
        return align;
    }

    public boolean a(@NonNull int[] iArr) {
        if (Arrays.equals(this.m1, iArr)) {
            return false;
        }
        this.m1 = iArr;
        if (W()) {
            return a(getState(), iArr);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(int[] r6, int[] r7) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.a(int[], int[]):boolean");
    }

    private static boolean a(@Nullable int[] iArr, @AttrRes int i) {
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

    public void a(@Nullable ColorStateList colorStateList) {
        if (this.o0 != colorStateList) {
            this.o0 = colorStateList;
            onStateChange(getState());
        }
    }

    public void a(float f) {
        if (this.q0 != f) {
            this.q0 = f;
            invalidateSelf();
        }
    }

    public void a(@Nullable com.google.android.material.f.b bVar) {
        if (this.w0 != bVar) {
            this.w0 = bVar;
            if (bVar != null) {
                bVar.c(this.U0, this.V0, this.x0);
                this.q1 = true;
            }
            onStateChange(getState());
            N();
        }
    }

    public void a(@Nullable TextUtils.TruncateAt truncateAt) {
        this.s1 = truncateAt;
    }

    public void a(@Nullable CharSequence charSequence) {
        if (this.G0 != charSequence) {
            this.G0 = androidx.core.h.a.c().b(charSequence);
            invalidateSelf();
        }
    }

    public void a(@BoolRes int i) {
        a(this.U0.getResources().getBoolean(i));
    }

    public void a(boolean z) {
        if (this.H0 != z) {
            this.H0 = z;
            float a2 = a();
            if (!z && this.f1) {
                this.f1 = false;
            }
            float a3 = a();
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void a(@Nullable Drawable drawable) {
        if (this.J0 != drawable) {
            float a2 = a();
            this.J0 = drawable;
            float a3 = a();
            f(this.J0);
            d(this.J0);
            invalidateSelf();
            if (a2 != a3) {
                N();
            }
        }
    }

    public void a(@Nullable h hVar) {
        this.L0 = hVar;
    }
}
