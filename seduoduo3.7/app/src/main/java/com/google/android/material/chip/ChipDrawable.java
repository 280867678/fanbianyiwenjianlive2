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
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AnimatorRes;
import androidx.annotation.AttrRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.text.BidiFormatter;
import com.google.android.material.C3162R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.tencent.smtt.sdk.WebView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ChipDrawable extends MaterialShapeDrawable implements TintAwareDrawable, Drawable.Callback, TextDrawableHelper.TextDrawableDelegate {

    /* renamed from: y */
    public static final int[] f22549y = {16842910};

    /* renamed from: z */
    public static final ShapeDrawable f22550z = new ShapeDrawable(new OvalShape());
    @Nullable

    /* renamed from: A */
    public ColorStateList f22551A;
    @Nullable

    /* renamed from: Aa */
    public ColorStateList f22552Aa;
    @Nullable

    /* renamed from: B */
    public ColorStateList f22553B;

    /* renamed from: C */
    public float f22555C;

    /* renamed from: Ca */
    public int[] f22556Ca;

    /* renamed from: Da */
    public boolean f22558Da;
    @Nullable

    /* renamed from: E */
    public ColorStateList f22559E;
    @Nullable

    /* renamed from: Ea */
    public ColorStateList f22560Ea;

    /* renamed from: F */
    public float f22561F;
    @Nullable

    /* renamed from: G */
    public ColorStateList f22563G;

    /* renamed from: Ga */
    public TextUtils.TruncateAt f22564Ga;

    /* renamed from: Ha */
    public boolean f22566Ha;

    /* renamed from: I */
    public boolean f22567I;

    /* renamed from: Ia */
    public int f22568Ia;
    @Nullable

    /* renamed from: J */
    public Drawable f22569J;

    /* renamed from: Ja */
    public boolean f22570Ja;
    @Nullable

    /* renamed from: K */
    public ColorStateList f22571K;

    /* renamed from: L */
    public float f22572L;

    /* renamed from: M */
    public boolean f22573M;

    /* renamed from: N */
    public boolean f22574N;
    @Nullable

    /* renamed from: O */
    public Drawable f22575O;
    @Nullable

    /* renamed from: P */
    public Drawable f22576P;
    @Nullable

    /* renamed from: Q */
    public ColorStateList f22577Q;

    /* renamed from: R */
    public float f22578R;
    @Nullable

    /* renamed from: S */
    public CharSequence f22579S;

    /* renamed from: T */
    public boolean f22580T;

    /* renamed from: U */
    public boolean f22581U;
    @Nullable

    /* renamed from: V */
    public Drawable f22582V;
    @Nullable

    /* renamed from: W */
    public ColorStateList f22583W;
    @Nullable

    /* renamed from: X */
    public MotionSpec f22584X;
    @Nullable

    /* renamed from: Y */
    public MotionSpec f22585Y;

    /* renamed from: Z */
    public float f22586Z;

    /* renamed from: aa */
    public float f22587aa;

    /* renamed from: ba */
    public float f22588ba;

    /* renamed from: ca */
    public float f22589ca;

    /* renamed from: da */
    public float f22590da;

    /* renamed from: ea */
    public float f22591ea;

    /* renamed from: fa */
    public float f22592fa;

    /* renamed from: ga */
    public float f22593ga;
    @NonNull

    /* renamed from: ha */
    public final Context f22594ha;
    @ColorInt

    /* renamed from: pa */
    public int f22602pa;
    @ColorInt

    /* renamed from: qa */
    public int f22603qa;
    @ColorInt

    /* renamed from: ra */
    public int f22604ra;
    @ColorInt

    /* renamed from: sa */
    public int f22605sa;
    @ColorInt

    /* renamed from: ta */
    public int f22606ta;
    @ColorInt

    /* renamed from: ua */
    public int f22607ua;

    /* renamed from: va */
    public boolean f22608va;
    @ColorInt

    /* renamed from: wa */
    public int f22609wa;
    @Nullable

    /* renamed from: ya */
    public ColorFilter f22611ya;
    @Nullable

    /* renamed from: za */
    public PorterDuffColorFilter f22612za;

    /* renamed from: D */
    public float f22557D = -1.0f;

    /* renamed from: ia */
    public final Paint f22595ia = new Paint(1);

    /* renamed from: ka */
    public final Paint.FontMetrics f22597ka = new Paint.FontMetrics();

    /* renamed from: la */
    public final RectF f22598la = new RectF();

    /* renamed from: ma */
    public final PointF f22599ma = new PointF();

    /* renamed from: na */
    public final Path f22600na = new Path();

    /* renamed from: xa */
    public int f22610xa = 255;
    @Nullable

    /* renamed from: Ba */
    public PorterDuff.Mode f22554Ba = PorterDuff.Mode.SRC_IN;
    @NonNull

    /* renamed from: Fa */
    public WeakReference<Delegate> f22562Fa = new WeakReference<>(null);
    @NonNull

    /* renamed from: oa */
    public final TextDrawableHelper f22601oa = new TextDrawableHelper(this);
    @Nullable

    /* renamed from: H */
    public CharSequence f22565H = "";
    @Nullable

    /* renamed from: ja */
    public final Paint f22596ja = null;

    /* loaded from: classes.dex */
    public interface Delegate {
        /* renamed from: a */
        void mo21108a();
    }

    public ChipDrawable(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        m20202a(context);
        this.f22594ha = context;
        this.f22601oa.m20506b().density = context.getResources().getDisplayMetrics().density;
        Paint paint = this.f22596ja;
        if (paint != null) {
            paint.setStyle(Paint.Style.STROKE);
        }
        setState(f22549y);
        m21194b(f22549y);
        this.f22566Ha = true;
        if (RippleUtils.f23320a) {
            f22550z.setTint(-1);
        }
    }

    @NonNull
    /* renamed from: a */
    public static ChipDrawable m21216a(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        ChipDrawable chipDrawable = new ChipDrawable(context, attributeSet, i, i2);
        chipDrawable.m21209a(attributeSet, i, i2);
        return chipDrawable;
    }

    /* renamed from: A */
    public void m21246A(@DimenRes int i) {
        m21135o(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: B */
    public void m21245B(@DimenRes int i) {
        m21132p(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: C */
    public void m21244C(@AbstractC0070Px int i) {
        this.f22568Ia = i;
    }

    /* renamed from: D */
    public void m21243D(@ColorRes int i) {
        m21149j(AppCompatResources.m42476b(this.f22594ha, i));
    }

    /* renamed from: E */
    public float m21242E() {
        if (m21116va() || m21118ua()) {
            return this.f22587aa + m21187ca() + this.f22588ba;
        }
        return 0.0f;
    }

    /* renamed from: F */
    public float m21240F() {
        if (m21114wa()) {
            return this.f22591ea + this.f22578R + this.f22592fa;
        }
        return 0.0f;
    }

    /* renamed from: G */
    public final float m21238G() {
        this.f22601oa.m20506b().getFontMetrics(this.f22597ka);
        Paint.FontMetrics fontMetrics = this.f22597ka;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: H */
    public final boolean m21236H() {
        return this.f22581U && this.f22582V != null && this.f22580T;
    }

    @Nullable
    /* renamed from: I */
    public Drawable m21234I() {
        return this.f22582V;
    }

    @Nullable
    /* renamed from: J */
    public ColorStateList m21233J() {
        return this.f22583W;
    }

    @Nullable
    /* renamed from: K */
    public ColorStateList m21232K() {
        return this.f22553B;
    }

    /* renamed from: L */
    public float m21231L() {
        return this.f22570Ja ? m20154r() : this.f22557D;
    }

    /* renamed from: M */
    public float m21230M() {
        return this.f22593ga;
    }

    @Nullable
    /* renamed from: N */
    public Drawable m21229N() {
        Drawable drawable = this.f22569J;
        if (drawable != null) {
            return DrawableCompat.m39954h(drawable);
        }
        return null;
    }

    /* renamed from: O */
    public float m21228O() {
        return this.f22572L;
    }

    @Nullable
    /* renamed from: P */
    public ColorStateList m21227P() {
        return this.f22571K;
    }

    /* renamed from: Q */
    public float m21226Q() {
        return this.f22555C;
    }

    /* renamed from: R */
    public float m21225R() {
        return this.f22586Z;
    }

    @Nullable
    /* renamed from: S */
    public ColorStateList m21224S() {
        return this.f22559E;
    }

    /* renamed from: T */
    public float m21223T() {
        return this.f22561F;
    }

    @Nullable
    /* renamed from: U */
    public Drawable m21222U() {
        Drawable drawable = this.f22575O;
        if (drawable != null) {
            return DrawableCompat.m39954h(drawable);
        }
        return null;
    }

    @Nullable
    /* renamed from: V */
    public CharSequence m21221V() {
        return this.f22579S;
    }

    /* renamed from: W */
    public float m21220W() {
        return this.f22592fa;
    }

    /* renamed from: X */
    public float m21219X() {
        return this.f22578R;
    }

    /* renamed from: Y */
    public float m21218Y() {
        return this.f22591ea;
    }

    @NonNull
    /* renamed from: Z */
    public int[] m21217Z() {
        return this.f22556Ca;
    }

    @Nullable
    /* renamed from: aa */
    public ColorStateList m21202aa() {
        return this.f22577Q;
    }

    /* renamed from: b */
    public final void m21201b(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (!this.f22570Ja) {
            this.f22595ia.setColor(this.f22603qa);
            this.f22595ia.setStyle(Paint.Style.FILL);
            this.f22595ia.setColorFilter(m21136na());
            this.f22598la.set(rect);
            canvas.drawRoundRect(this.f22598la, m21231L(), m21231L(), this.f22595ia);
        }
    }

    /* renamed from: ba */
    public final float m21193ba() {
        Drawable drawable = this.f22608va ? this.f22582V : this.f22569J;
        if (this.f22572L > 0.0f || drawable == null) {
            return this.f22572L;
        }
        float ceil = (float) Math.ceil(ViewUtils.m20481a(this.f22594ha, 24));
        return ((float) drawable.getIntrinsicHeight()) <= ceil ? drawable.getIntrinsicHeight() : ceil;
    }

    /* renamed from: c */
    public final void m21191c(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m21116va()) {
            m21213a(rect, this.f22598la);
            RectF rectF = this.f22598la;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f22569J.setBounds(0, 0, (int) this.f22598la.width(), (int) this.f22598la.height());
            this.f22569J.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: ca */
    public final float m21187ca() {
        Drawable drawable = this.f22608va ? this.f22582V : this.f22569J;
        if (this.f22572L > 0.0f || drawable == null) {
            return this.f22572L;
        }
        return drawable.getIntrinsicWidth();
    }

    /* renamed from: d */
    public final void m21185d(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f22561F > 0.0f && !this.f22570Ja) {
            this.f22595ia.setColor(this.f22605sa);
            this.f22595ia.setStyle(Paint.Style.STROKE);
            if (!this.f22570Ja) {
                this.f22595ia.setColorFilter(m21136na());
            }
            RectF rectF = this.f22598la;
            float f = this.f22561F;
            rectF.set(rect.left + (f / 2.0f), rect.top + (f / 2.0f), rect.right - (f / 2.0f), rect.bottom - (f / 2.0f));
            float f2 = this.f22557D - (this.f22561F / 2.0f);
            canvas.drawRoundRect(this.f22598la, f2, f2, this.f22595ia);
        }
    }

    /* renamed from: da */
    public TextUtils.TruncateAt m21181da() {
        return this.f22564Ga;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i = 0;
            int i2 = this.f22610xa;
            if (i2 < 255) {
                i = CanvasCompat.m21339a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i2);
            }
            m21179e(canvas, bounds);
            m21201b(canvas, bounds);
            if (this.f22570Ja) {
                super.draw(canvas);
            }
            m21185d(canvas, bounds);
            m21164g(canvas, bounds);
            m21191c(canvas, bounds);
            m21215a(canvas, bounds);
            if (this.f22566Ha) {
                m21153i(canvas, bounds);
            }
            m21171f(canvas, bounds);
            m21158h(canvas, bounds);
            if (this.f22610xa < 255) {
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: e */
    public final void m21179e(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (!this.f22570Ja) {
            this.f22595ia.setColor(this.f22602pa);
            this.f22595ia.setStyle(Paint.Style.FILL);
            this.f22598la.set(rect);
            canvas.drawRoundRect(this.f22598la, m21231L(), m21231L(), this.f22595ia);
        }
    }

    @Nullable
    /* renamed from: ea */
    public MotionSpec m21175ea() {
        return this.f22585Y;
    }

    /* renamed from: f */
    public final void m21171f(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m21114wa()) {
            m21190c(rect, this.f22598la);
            RectF rectF = this.f22598la;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f22575O.setBounds(0, 0, (int) this.f22598la.width(), (int) this.f22598la.height());
            if (RippleUtils.f23320a) {
                this.f22576P.setBounds(this.f22575O.getBounds());
                this.f22576P.jumpToCurrentState();
                this.f22576P.draw(canvas);
            } else {
                this.f22575O.draw(canvas);
            }
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: fa */
    public float m21168fa() {
        return this.f22588ba;
    }

    /* renamed from: g */
    public void m21163g(boolean z) {
        if (this.f22558Da != z) {
            this.f22558Da = z;
            m21112xa();
            onStateChange(getState());
        }
    }

    /* renamed from: ga */
    public float m21162ga() {
        return this.f22587aa;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f22610xa;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public ColorFilter getColorFilter() {
        return this.f22611ya;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f22555C;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f22586Z + m21242E() + this.f22589ca + this.f22601oa.m20508a(m21148ja().toString()) + this.f22590da + m21240F() + this.f22593ga), this.f22568Ia);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f22570Ja) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.f22557D);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f22557D);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    /* renamed from: h */
    public final void m21158h(@NonNull Canvas canvas, @NonNull Rect rect) {
        Paint paint = this.f22596ja;
        if (paint != null) {
            paint.setColor(ColorUtils.m40046c(WebView.NIGHT_MODE_COLOR, 127));
            canvas.drawRect(rect, this.f22596ja);
            if (m21116va() || m21118ua()) {
                m21213a(rect, this.f22598la);
                canvas.drawRect(this.f22598la, this.f22596ja);
            }
            if (this.f22565H != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f22596ja);
            }
            if (m21114wa()) {
                m21190c(rect, this.f22598la);
                canvas.drawRect(this.f22598la, this.f22596ja);
            }
            this.f22596ja.setColor(ColorUtils.m40046c(-65536, 127));
            m21200b(rect, this.f22598la);
            canvas.drawRect(this.f22598la, this.f22596ja);
            this.f22596ja.setColor(ColorUtils.m40046c(-16711936, 127));
            m21184d(rect, this.f22598la);
            canvas.drawRect(this.f22598la, this.f22596ja);
        }
    }

    @Nullable
    /* renamed from: ha */
    public ColorStateList m21157ha() {
        return this.f22563G;
    }

    /* renamed from: i */
    public final void m21153i(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f22565H != null) {
            Paint.Align a = m21214a(rect, this.f22599ma);
            m21178e(rect, this.f22598la);
            if (this.f22601oa.m20515a() != null) {
                this.f22601oa.m20506b().drawableState = getState();
                this.f22601oa.m20514a(this.f22594ha);
            }
            this.f22601oa.m20506b().setTextAlign(a);
            int i = 0;
            boolean z = Math.round(this.f22601oa.m20508a(m21148ja().toString())) > Math.round(this.f22598la.width());
            if (z) {
                i = canvas.save();
                canvas.clipRect(this.f22598la);
            }
            CharSequence charSequence = this.f22565H;
            if (z && this.f22564Ga != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.f22601oa.m20506b(), this.f22598la.width(), this.f22564Ga);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.f22599ma;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.f22601oa.m20506b());
            if (z) {
                canvas.restoreToCount(i);
            }
        }
    }

    @Nullable
    /* renamed from: ia */
    public MotionSpec m21152ia() {
        return this.f22584X;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m21192c(this.f22551A) || m21192c(this.f22553B) || m21192c(this.f22559E) || (this.f22558Da && m21192c(this.f22560Ea)) || m21206a(this.f22601oa.m20515a()) || m21236H() || m21199b(this.f22569J) || m21199b(this.f22582V) || m21192c(this.f22552Aa);
    }

    /* renamed from: j */
    public void m21150j(@ColorRes int i) {
        m21180e(AppCompatResources.m42476b(this.f22594ha, i));
    }

    @Nullable
    /* renamed from: ja */
    public CharSequence m21148ja() {
        return this.f22565H;
    }

    @Deprecated
    /* renamed from: k */
    public void m21146k(@DimenRes int i) {
        m21174f(this.f22594ha.getResources().getDimension(i));
    }

    @Nullable
    /* renamed from: ka */
    public TextAppearance m21145ka() {
        return this.f22601oa.m20515a();
    }

    /* renamed from: l */
    public void m21144l(float f) {
        if (this.f22592fa != f) {
            this.f22592fa = f;
            invalidateSelf();
            if (m21114wa()) {
                m21122sa();
            }
        }
    }

    /* renamed from: la */
    public float m21142la() {
        return this.f22590da;
    }

    /* renamed from: m */
    public void m21140m(@DrawableRes int i) {
        m21183d(AppCompatResources.m42475c(this.f22594ha, i));
    }

    /* renamed from: ma */
    public float m21139ma() {
        return this.f22589ca;
    }

    /* renamed from: n */
    public void m21137n(@DimenRes int i) {
        m21161h(this.f22594ha.getResources().getDimension(i));
    }

    @Nullable
    /* renamed from: na */
    public final ColorFilter m21136na() {
        ColorFilter colorFilter = this.f22611ya;
        return colorFilter != null ? colorFilter : this.f22612za;
    }

    /* renamed from: o */
    public void m21134o(@ColorRes int i) {
        m21172f(AppCompatResources.m42476b(this.f22594ha, i));
    }

    /* renamed from: oa */
    public boolean m21133oa() {
        return this.f22558Da;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (m21116va()) {
            onLayoutDirectionChanged |= DrawableCompat.m39968a(this.f22569J, i);
        }
        if (m21118ua()) {
            onLayoutDirectionChanged |= DrawableCompat.m39968a(this.f22582V, i);
        }
        if (m21114wa()) {
            onLayoutDirectionChanged |= DrawableCompat.m39968a(this.f22575O, i);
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
        if (m21116va()) {
            onLevelChange |= this.f22569J.setLevel(i);
        }
        if (m21118ua()) {
            onLevelChange |= this.f22582V.setLevel(i);
        }
        if (m21114wa()) {
            onLevelChange |= this.f22575O.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(@NonNull int[] iArr) {
        if (this.f22570Ja) {
            super.onStateChange(iArr);
        }
        return m21203a(iArr, m21217Z());
    }

    /* renamed from: p */
    public void m21131p(@BoolRes int i) {
        m21182d(this.f22594ha.getResources().getBoolean(i));
    }

    /* renamed from: pa */
    public boolean m21130pa() {
        return this.f22580T;
    }

    /* renamed from: q */
    public void m21128q(@DimenRes int i) {
        m21156i(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: qa */
    public boolean m21127qa() {
        return m21199b(this.f22575O);
    }

    /* renamed from: r */
    public void m21125r(@DimenRes int i) {
        m21151j(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: ra */
    public boolean m21124ra() {
        return this.f22574N;
    }

    /* renamed from: s */
    public void m21123s(@ColorRes int i) {
        m21165g(AppCompatResources.m42476b(this.f22594ha, i));
    }

    /* renamed from: sa */
    public void m21122sa() {
        Delegate delegate = this.f22562Fa.get();
        if (delegate != null) {
            delegate.mo21108a();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f22610xa != i) {
            this.f22610xa = i;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.f22611ya != colorFilter) {
            this.f22611ya = colorFilter;
            invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.f22552Aa != colorStateList) {
            this.f22552Aa = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f22554Ba != mode) {
            this.f22554Ba = mode;
            this.f22612za = DrawableUtils.m20867a(this, this.f22552Aa, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (m21116va()) {
            visible |= this.f22569J.setVisible(z, z2);
        }
        if (m21118ua()) {
            visible |= this.f22582V.setVisible(z, z2);
        }
        if (m21114wa()) {
            visible |= this.f22575O.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* renamed from: t */
    public void m21121t(@DimenRes int i) {
        m21147k(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: ta */
    public boolean m21120ta() {
        return this.f22566Ha;
    }

    /* renamed from: u */
    public void m21119u(@DimenRes int i) {
        m21144l(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: ua */
    public final boolean m21118ua() {
        return this.f22581U && this.f22582V != null && this.f22608va;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: v */
    public void m21117v(@DrawableRes int i) {
        m21177e(AppCompatResources.m42475c(this.f22594ha, i));
    }

    /* renamed from: va */
    public final boolean m21116va() {
        return this.f22567I && this.f22569J != null;
    }

    /* renamed from: w */
    public void m21115w(@DimenRes int i) {
        m21141m(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: wa */
    public final boolean m21114wa() {
        return this.f22574N && this.f22575O != null;
    }

    /* renamed from: x */
    public void m21113x(@DimenRes int i) {
        m21138n(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: xa */
    public final void m21112xa() {
        this.f22560Ea = this.f22558Da ? RippleUtils.m20228b(this.f22563G) : null;
    }

    /* renamed from: y */
    public void m21111y(@ColorRes int i) {
        m21154i(AppCompatResources.m42476b(this.f22594ha, i));
    }

    @TargetApi(21)
    /* renamed from: ya */
    public final void m21110ya() {
        this.f22576P = new RippleDrawable(RippleUtils.m20228b(m21157ha()), this.f22575O, f22550z);
    }

    /* renamed from: z */
    public void m21109z(@AnimatorRes int i) {
        m21208a(MotionSpec.m21817a(this.f22594ha, i));
    }

    /* renamed from: H */
    public void m21235H(@DimenRes int i) {
        m21126r(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: j */
    public void m21149j(@Nullable ColorStateList colorStateList) {
        if (this.f22563G != colorStateList) {
            this.f22563G = colorStateList;
            m21112xa();
            onStateChange(getState());
        }
    }

    /* renamed from: k */
    public void m21147k(float f) {
        if (this.f22561F != f) {
            this.f22561F = f;
            this.f22595ia.setStrokeWidth(f);
            if (this.f22570Ja) {
                super.m20169e(f);
            }
            invalidateSelf();
        }
    }

    /* renamed from: m */
    public void m21141m(float f) {
        if (this.f22578R != f) {
            this.f22578R = f;
            invalidateSelf();
            if (m21114wa()) {
                m21122sa();
            }
        }
    }

    /* renamed from: n */
    public void m21138n(float f) {
        if (this.f22591ea != f) {
            this.f22591ea = f;
            invalidateSelf();
            if (m21114wa()) {
                m21122sa();
            }
        }
    }

    /* renamed from: o */
    public void m21135o(float f) {
        if (this.f22588ba != f) {
            float E = m21242E();
            this.f22588ba = f;
            float E2 = m21242E();
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: p */
    public void m21132p(float f) {
        if (this.f22587aa != f) {
            float E = m21242E();
            this.f22587aa = f;
            float E2 = m21242E();
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: q */
    public void m21129q(float f) {
        if (this.f22590da != f) {
            this.f22590da = f;
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: r */
    public void m21126r(float f) {
        if (this.f22589ca != f) {
            this.f22589ca = f;
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: E */
    public void m21241E(@AnimatorRes int i) {
        m21198b(MotionSpec.m21817a(this.f22594ha, i));
    }

    /* renamed from: F */
    public void m21239F(@StyleRes int i) {
        m21197b(new TextAppearance(this.f22594ha, i));
    }

    /* renamed from: G */
    public void m21237G(@DimenRes int i) {
        m21129q(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: a */
    public final void m21209a(@Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray c = ThemeEnforcement.m20497c(this.f22594ha, attributeSet, C3162R.styleable.Chip, i, i2, new int[0]);
        this.f22570Ja = c.hasValue(C3162R.styleable.Chip_shapeAppearance);
        m21159h(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_chipSurfaceColor));
        m21180e(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_chipBackgroundColor));
        m21156i(c.getDimension(C3162R.styleable.Chip_chipMinHeight, 0.0f));
        if (c.hasValue(C3162R.styleable.Chip_chipCornerRadius)) {
            m21174f(c.getDimension(C3162R.styleable.Chip_chipCornerRadius, 0.0f));
        }
        m21165g(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_chipStrokeColor));
        m21147k(c.getDimension(C3162R.styleable.Chip_chipStrokeWidth, 0.0f));
        m21149j(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_rippleColor));
        m21196b(c.getText(C3162R.styleable.Chip_android_text));
        TextAppearance c2 = MaterialResources.m20250c(this.f22594ha, c, C3162R.styleable.Chip_android_textAppearance);
        c2.f23309n = c.getDimension(C3162R.styleable.Chip_android_textSize, c2.f23309n);
        m21197b(c2);
        int i3 = c.getInt(C3162R.styleable.Chip_android_ellipsize, 0);
        if (i3 == 1) {
            m21210a(TextUtils.TruncateAt.START);
        } else if (i3 == 2) {
            m21210a(TextUtils.TruncateAt.MIDDLE);
        } else if (i3 == 3) {
            m21210a(TextUtils.TruncateAt.END);
        }
        m21182d(c.getBoolean(C3162R.styleable.Chip_chipIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") != null)) {
            m21182d(c.getBoolean(C3162R.styleable.Chip_chipIconEnabled, false));
        }
        m21183d(MaterialResources.m20251b(this.f22594ha, c, C3162R.styleable.Chip_chipIcon));
        if (c.hasValue(C3162R.styleable.Chip_chipIconTint)) {
            m21172f(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_chipIconTint));
        }
        m21161h(c.getDimension(C3162R.styleable.Chip_chipIconSize, -1.0f));
        m21176e(c.getBoolean(C3162R.styleable.Chip_closeIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") != null)) {
            m21176e(c.getBoolean(C3162R.styleable.Chip_closeIconEnabled, false));
        }
        m21177e(MaterialResources.m20251b(this.f22594ha, c, C3162R.styleable.Chip_closeIcon));
        m21154i(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_closeIconTint));
        m21141m(c.getDimension(C3162R.styleable.Chip_closeIconSize, 0.0f));
        m21195b(c.getBoolean(C3162R.styleable.Chip_android_checkable, false));
        m21188c(c.getBoolean(C3162R.styleable.Chip_checkedIconVisible, false));
        if (!(attributeSet == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") == null || attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") != null)) {
            m21188c(c.getBoolean(C3162R.styleable.Chip_checkedIconEnabled, false));
        }
        m21189c(MaterialResources.m20251b(this.f22594ha, c, C3162R.styleable.Chip_checkedIcon));
        if (c.hasValue(C3162R.styleable.Chip_checkedIconTint)) {
            m21186d(MaterialResources.m20256a(this.f22594ha, c, C3162R.styleable.Chip_checkedIconTint));
        }
        m21198b(MotionSpec.m21816a(this.f22594ha, c, C3162R.styleable.Chip_showMotionSpec));
        m21208a(MotionSpec.m21816a(this.f22594ha, c, C3162R.styleable.Chip_hideMotionSpec));
        m21151j(c.getDimension(C3162R.styleable.Chip_chipStartPadding, 0.0f));
        m21132p(c.getDimension(C3162R.styleable.Chip_iconStartPadding, 0.0f));
        m21135o(c.getDimension(C3162R.styleable.Chip_iconEndPadding, 0.0f));
        m21126r(c.getDimension(C3162R.styleable.Chip_textStartPadding, 0.0f));
        m21129q(c.getDimension(C3162R.styleable.Chip_textEndPadding, 0.0f));
        m21138n(c.getDimension(C3162R.styleable.Chip_closeIconStartPadding, 0.0f));
        m21144l(c.getDimension(C3162R.styleable.Chip_closeIconEndPadding, 0.0f));
        m21167g(c.getDimension(C3162R.styleable.Chip_chipEndPadding, 0.0f));
        m21244C(c.getDimensionPixelSize(C3162R.styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        c.recycle();
    }

    /* renamed from: g */
    public final void m21164g(@NonNull Canvas canvas, @NonNull Rect rect) {
        this.f22595ia.setColor(this.f22606ta);
        this.f22595ia.setStyle(Paint.Style.FILL);
        this.f22598la.set(rect);
        if (!this.f22570Ja) {
            canvas.drawRoundRect(this.f22598la, m21231L(), m21231L(), this.f22595ia);
            return;
        }
        m20181b(new RectF(rect), this.f22600na);
        super.m20196a(canvas, this.f22595ia, this.f22600na, m20170e());
    }

    /* renamed from: e */
    public final void m21178e(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.f22565H != null) {
            float E = this.f22586Z + m21242E() + this.f22589ca;
            float F = this.f22593ga + m21240F() + this.f22590da;
            if (DrawableCompat.m39957e(this) == 0) {
                rectF.left = rect.left + E;
                rectF.right = rect.right - F;
            } else {
                rectF.left = rect.left + F;
                rectF.right = rect.right - E;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* renamed from: j */
    public void m21151j(float f) {
        if (this.f22586Z != f) {
            this.f22586Z = f;
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: l */
    public void m21143l(@DimenRes int i) {
        m21167g(this.f22594ha.getResources().getDimension(i));
    }

    /* renamed from: b */
    public final void m21200b(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (m21114wa()) {
            float f = this.f22593ga + this.f22592fa + this.f22578R + this.f22591ea + this.f22590da;
            if (DrawableCompat.m39957e(this) == 0) {
                rectF.right = rect.right - f;
            } else {
                rectF.left = rect.left + f;
            }
        }
    }

    /* renamed from: c */
    public final void m21190c(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m21114wa()) {
            float f = this.f22593ga + this.f22592fa;
            if (DrawableCompat.m39957e(this) == 0) {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - this.f22578R;
            } else {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + this.f22578R;
            }
            float exactCenterY = rect.exactCenterY();
            float f2 = this.f22578R;
            rectF.top = exactCenterY - (f2 / 2.0f);
            rectF.bottom = rectF.top + f2;
        }
    }

    /* renamed from: d */
    public final void m21184d(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m21114wa()) {
            float f = this.f22593ga + this.f22592fa + this.f22578R + this.f22591ea + this.f22590da;
            if (DrawableCompat.m39957e(this) == 0) {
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

    /* renamed from: g */
    public void m21165g(@Nullable ColorStateList colorStateList) {
        if (this.f22559E != colorStateList) {
            this.f22559E = colorStateList;
            if (this.f22570Ja) {
                m20183b(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: b */
    public boolean m21194b(@NonNull int[] iArr) {
        if (Arrays.equals(this.f22556Ca, iArr)) {
            return false;
        }
        this.f22556Ca = iArr;
        if (m21114wa()) {
            return m21203a(getState(), iArr);
        }
        return false;
    }

    /* renamed from: f */
    public final void m21170f(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    @Deprecated
    /* renamed from: f */
    public void m21174f(float f) {
        if (this.f22557D != f) {
            this.f22557D = f;
            setShapeAppearanceModel(getShapeAppearanceModel().m20135a(f));
        }
    }

    /* renamed from: b */
    public static boolean m21199b(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* renamed from: e */
    public void m21180e(@Nullable ColorStateList colorStateList) {
        if (this.f22553B != colorStateList) {
            this.f22553B = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: f */
    public void m21172f(@Nullable ColorStateList colorStateList) {
        this.f22573M = true;
        if (this.f22571K != colorStateList) {
            this.f22571K = colorStateList;
            if (m21116va()) {
                DrawableCompat.m39966a(this.f22569J, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: g */
    public void m21166g(@DrawableRes int i) {
        m21189c(AppCompatResources.m42475c(this.f22594ha, i));
    }

    /* renamed from: b */
    public void m21196b(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.f22565H, charSequence)) {
            this.f22565H = charSequence;
            this.f22601oa.m20507a(true);
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: g */
    public void m21167g(float f) {
        if (this.f22593ga != f) {
            this.f22593ga = f;
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: c */
    public static boolean m21192c(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* renamed from: d */
    public void m21182d(boolean z) {
        if (this.f22567I != z) {
            boolean va = m21116va();
            this.f22567I = z;
            boolean va2 = m21116va();
            if (va != va2) {
                if (va2) {
                    m21211a(this.f22569J);
                } else {
                    m21170f(this.f22569J);
                }
                invalidateSelf();
                m21122sa();
            }
        }
    }

    /* renamed from: c */
    public void m21188c(boolean z) {
        if (this.f22581U != z) {
            boolean ua = m21118ua();
            this.f22581U = z;
            boolean ua2 = m21118ua();
            if (ua != ua2) {
                if (ua2) {
                    m21211a(this.f22582V);
                } else {
                    m21170f(this.f22582V);
                }
                invalidateSelf();
                m21122sa();
            }
        }
    }

    /* renamed from: e */
    public void m21176e(boolean z) {
        if (this.f22574N != z) {
            boolean wa = m21114wa();
            this.f22574N = z;
            boolean wa2 = m21114wa();
            if (wa != wa2) {
                if (wa2) {
                    m21211a(this.f22575O);
                } else {
                    m21170f(this.f22575O);
                }
                invalidateSelf();
                m21122sa();
            }
        }
    }

    /* renamed from: h */
    public final void m21159h(@Nullable ColorStateList colorStateList) {
        if (this.f22551A != colorStateList) {
            this.f22551A = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: i */
    public void m21156i(float f) {
        if (this.f22555C != f) {
            this.f22555C = f;
            invalidateSelf();
            m21122sa();
        }
    }

    /* renamed from: b */
    public void m21197b(@Nullable TextAppearance textAppearance) {
        this.f22601oa.m20510a(textAppearance, this.f22594ha);
    }

    /* renamed from: f */
    public void m21173f(@BoolRes int i) {
        m21195b(this.f22594ha.getResources().getBoolean(i));
    }

    /* renamed from: h */
    public void m21161h(float f) {
        if (this.f22572L != f) {
            float E = m21242E();
            this.f22572L = f;
            float E2 = m21242E();
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: b */
    public void m21195b(boolean z) {
        if (this.f22580T != z) {
            this.f22580T = z;
            float E = m21242E();
            if (!z && this.f22608va) {
                this.f22608va = false;
            }
            float E2 = m21242E();
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: f */
    public void m21169f(boolean z) {
        this.f22566Ha = z;
    }

    /* renamed from: i */
    public void m21154i(@Nullable ColorStateList colorStateList) {
        if (this.f22577Q != colorStateList) {
            this.f22577Q = colorStateList;
            if (m21114wa()) {
                DrawableCompat.m39966a(this.f22575O, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: d */
    public void m21183d(@Nullable Drawable drawable) {
        Drawable N = m21229N();
        if (N != drawable) {
            float E = m21242E();
            this.f22569J = drawable != null ? DrawableCompat.m39953i(drawable).mutate() : null;
            float E2 = m21242E();
            m21170f(N);
            if (m21116va()) {
                m21211a(this.f22569J);
            }
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: c */
    public void m21189c(@Nullable Drawable drawable) {
        if (this.f22582V != drawable) {
            float E = m21242E();
            this.f22582V = drawable;
            float E2 = m21242E();
            m21170f(this.f22582V);
            m21211a(this.f22582V);
            invalidateSelf();
            if (E != E2) {
                m21122sa();
            }
        }
    }

    /* renamed from: e */
    public void m21177e(@Nullable Drawable drawable) {
        Drawable U = m21222U();
        if (U != drawable) {
            float F = m21240F();
            this.f22575O = drawable != null ? DrawableCompat.m39953i(drawable).mutate() : null;
            if (RippleUtils.f23320a) {
                m21110ya();
            }
            float F2 = m21240F();
            m21170f(U);
            if (m21114wa()) {
                m21211a(this.f22575O);
            }
            invalidateSelf();
            if (F != F2) {
                m21122sa();
            }
        }
    }

    /* renamed from: h */
    public void m21160h(@ColorRes int i) {
        m21186d(AppCompatResources.m42476b(this.f22594ha, i));
    }

    /* renamed from: i */
    public void m21155i(@BoolRes int i) {
        m21188c(this.f22594ha.getResources().getBoolean(i));
    }

    /* renamed from: b */
    public void m21198b(@Nullable MotionSpec motionSpec) {
        this.f22584X = motionSpec;
    }

    /* renamed from: d */
    public void m21186d(@Nullable ColorStateList colorStateList) {
        if (this.f22583W != colorStateList) {
            this.f22583W = colorStateList;
            if (m21236H()) {
                DrawableCompat.m39966a(this.f22582V, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* renamed from: a */
    public void m21207a(@Nullable Delegate delegate) {
        this.f22562Fa = new WeakReference<>(delegate);
    }

    /* renamed from: a */
    public void m21212a(@NonNull RectF rectF) {
        m21184d(getBounds(), rectF);
    }

    /* renamed from: a */
    public final void m21215a(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m21118ua()) {
            m21213a(rect, this.f22598la);
            RectF rectF = this.f22598la;
            float f = rectF.left;
            float f2 = rectF.top;
            canvas.translate(f, f2);
            this.f22582V.setBounds(0, 0, (int) this.f22598la.width(), (int) this.f22598la.height());
            this.f22582V.draw(canvas);
            canvas.translate(-f, -f2);
        }
    }

    /* renamed from: a */
    public final void m21213a(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m21116va() || m21118ua()) {
            float f = this.f22586Z + this.f22587aa;
            float ca = m21187ca();
            if (DrawableCompat.m39957e(this) == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + ca;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - ca;
            }
            float ba = m21193ba();
            rectF.top = rect.exactCenterY() - (ba / 2.0f);
            rectF.bottom = rectF.top + ba;
        }
    }

    @NonNull
    /* renamed from: a */
    public Paint.Align m21214a(@NonNull Rect rect, @NonNull PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f22565H != null) {
            float E = this.f22586Z + m21242E() + this.f22589ca;
            if (DrawableCompat.m39957e(this) == 0) {
                pointF.x = rect.left + E;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - E;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m21238G();
        }
        return align;
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* renamed from: a */
    public void mo19410a() {
        m21122sa();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0153  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m21203a(@androidx.annotation.NonNull int[] r7, @androidx.annotation.NonNull int[] r8) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.ChipDrawable.m21203a(int[], int[]):boolean");
    }

    /* renamed from: a */
    public static boolean m21206a(@Nullable TextAppearance textAppearance) {
        ColorStateList colorStateList;
        return (textAppearance == null || (colorStateList = textAppearance.f23296a) == null || !colorStateList.isStateful()) ? false : true;
    }

    /* renamed from: a */
    public final void m21211a(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            DrawableCompat.m39968a(drawable, DrawableCompat.m39957e(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f22575O) {
                if (drawable.isStateful()) {
                    drawable.setState(m21217Z());
                }
                DrawableCompat.m39966a(drawable, this.f22577Q);
                return;
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
            Drawable drawable2 = this.f22569J;
            if (drawable == drawable2 && this.f22573M) {
                DrawableCompat.m39966a(drawable2, this.f22571K);
            }
        }
    }

    /* renamed from: a */
    public static boolean m21204a(@Nullable int[] iArr, @AttrRes int i) {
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

    /* renamed from: a */
    public void m21210a(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f22564Ga = truncateAt;
    }

    /* renamed from: a */
    public void m21205a(@Nullable CharSequence charSequence) {
        if (this.f22579S != charSequence) {
            this.f22579S = BidiFormatter.m39840a().m39830c(charSequence);
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m21208a(@Nullable MotionSpec motionSpec) {
        this.f22585Y = motionSpec;
    }
}
