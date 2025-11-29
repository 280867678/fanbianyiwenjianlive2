package com.google.android.material.tooltip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.C3162R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.MarkerEdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.OffsetEdgeTreatment;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes.dex */
public class TooltipDrawable extends MaterialShapeDrawable implements TextDrawableHelper.TextDrawableDelegate {
    @StyleRes

    /* renamed from: y */
    public static final int f23986y = C3162R.C3169style.Widget_MaterialComponents_Tooltip;
    @AttrRes

    /* renamed from: z */
    public static final int f23987z = C3162R.attr.tooltipStyle;
    @Nullable

    /* renamed from: A */
    public CharSequence f23988A;
    @NonNull

    /* renamed from: B */
    public final Context f23989B;

    /* renamed from: G */
    public int f23994G;

    /* renamed from: H */
    public int f23995H;

    /* renamed from: I */
    public int f23996I;

    /* renamed from: J */
    public int f23997J;

    /* renamed from: K */
    public int f23998K;

    /* renamed from: L */
    public int f23999L;
    @Nullable

    /* renamed from: C */
    public final Paint.FontMetrics f23990C = new Paint.FontMetrics();
    @NonNull

    /* renamed from: D */
    public final TextDrawableHelper f23991D = new TextDrawableHelper(this);
    @NonNull

    /* renamed from: E */
    public final View.OnLayoutChangeListener f23992E = new View.OnLayoutChangeListener() { // from class: com.google.android.material.tooltip.TooltipDrawable.1
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            TooltipDrawable.this.m19401c(view);
        }
    };
    @NonNull

    /* renamed from: F */
    public final Rect f23993F = new Rect();

    /* renamed from: M */
    public float f24000M = 1.0f;

    /* renamed from: N */
    public float f24001N = 1.0f;

    /* renamed from: O */
    public final float f24002O = 0.5f;

    /* renamed from: P */
    public float f24003P = 0.5f;

    /* renamed from: Q */
    public float f24004Q = 1.0f;

    public TooltipDrawable(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        this.f23989B = context;
        this.f23991D.m20506b().density = context.getResources().getDisplayMetrics().density;
        this.f23991D.m20506b().setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: E */
    public final float m19414E() {
        int i;
        if (((this.f23993F.right - getBounds().right) - this.f23999L) - this.f23997J < 0) {
            i = ((this.f23993F.right - getBounds().right) - this.f23999L) - this.f23997J;
        } else if (((this.f23993F.left - getBounds().left) - this.f23999L) + this.f23997J <= 0) {
            return 0.0f;
        } else {
            i = ((this.f23993F.left - getBounds().left) - this.f23999L) + this.f23997J;
        }
        return i;
    }

    /* renamed from: F */
    public final float m19413F() {
        this.f23991D.m20506b().getFontMetrics(this.f23990C);
        Paint.FontMetrics fontMetrics = this.f23990C;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: G */
    public final EdgeTreatment m19412G() {
        float width = ((float) (getBounds().width() - (this.f23998K * Math.sqrt(2.0d)))) / 2.0f;
        return new OffsetEdgeTreatment(new MarkerEdgeTreatment(this.f23998K), Math.min(Math.max(-m19414E(), -width), width));
    }

    /* renamed from: H */
    public final float m19411H() {
        CharSequence charSequence = this.f23988A;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f23991D.m20508a(charSequence.toString());
    }

    /* renamed from: b */
    public void m19402b(@Nullable View view) {
        if (view != null) {
            m19401c(view);
            view.addOnLayoutChangeListener(this.f23992E);
        }
    }

    /* renamed from: c */
    public final void m19401c(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f23999L = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f23993F);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.scale(this.f24000M, this.f24001N, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f24003P));
        canvas.translate(m19414E(), (float) (-((this.f23998K * Math.sqrt(2.0d)) - this.f23998K)));
        super.draw(canvas);
        m19399f(canvas);
        canvas.restore();
    }

    /* renamed from: f */
    public void m19400f(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f24003P = 1.2f;
        this.f24000M = f;
        this.f24001N = f;
        this.f24004Q = AnimationUtils.m21829a(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f23991D.m20506b().getTextSize(), this.f23996I);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f23994G * 2) + m19411H(), this.f23995H);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(getShapeAppearanceModel().m20112n().m20105a(m19412G()).m20111a());
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @NonNull
    /* renamed from: a */
    public static TooltipDrawable m19409a(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TooltipDrawable tooltipDrawable = new TooltipDrawable(context, attributeSet, i, i2);
        tooltipDrawable.m19407a(attributeSet, i, i2);
        return tooltipDrawable;
    }

    /* renamed from: a */
    public final void m19407a(@Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        TypedArray c = ThemeEnforcement.m20497c(this.f23989B, attributeSet, C3162R.styleable.Tooltip, i, i2, new int[0]);
        this.f23998K = this.f23989B.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(getShapeAppearanceModel().m20112n().m20105a(m19412G()).m20111a());
        m19403a(c.getText(C3162R.styleable.Tooltip_android_text));
        m19405a(MaterialResources.m20250c(this.f23989B, c, C3162R.styleable.Tooltip_android_textAppearance));
        m20200a(ColorStateList.valueOf(c.getColor(C3162R.styleable.Tooltip_backgroundTint, MaterialColors.m21053b(ColorUtils.m40046c(MaterialColors.m21057a(this.f23989B, 16842801, TooltipDrawable.class.getCanonicalName()), TbsListener.ErrorCode.INSTALL_FROM_UNZIP), ColorUtils.m40046c(MaterialColors.m21057a(this.f23989B, C3162R.attr.colorOnBackground, TooltipDrawable.class.getCanonicalName()), 153)))));
        m20183b(ColorStateList.valueOf(MaterialColors.m21057a(this.f23989B, C3162R.attr.colorSurface, TooltipDrawable.class.getCanonicalName())));
        this.f23994G = c.getDimensionPixelSize(C3162R.styleable.Tooltip_android_padding, 0);
        this.f23995H = c.getDimensionPixelSize(C3162R.styleable.Tooltip_android_minWidth, 0);
        this.f23996I = c.getDimensionPixelSize(C3162R.styleable.Tooltip_android_minHeight, 0);
        this.f23997J = c.getDimensionPixelSize(C3162R.styleable.Tooltip_android_layout_margin, 0);
        c.recycle();
    }

    /* renamed from: f */
    public final void m19399f(@NonNull Canvas canvas) {
        if (this.f23988A != null) {
            Rect bounds = getBounds();
            int a = (int) m19408a(bounds);
            if (this.f23991D.m20515a() != null) {
                this.f23991D.m20506b().drawableState = getState();
                this.f23991D.m20514a(this.f23989B);
                this.f23991D.m20506b().setAlpha((int) (this.f24004Q * 255.0f));
            }
            CharSequence charSequence = this.f23988A;
            canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), a, this.f23991D.m20506b());
        }
    }

    /* renamed from: a */
    public void m19403a(@Nullable CharSequence charSequence) {
        if (!TextUtils.equals(this.f23988A, charSequence)) {
            this.f23988A = charSequence;
            this.f23991D.m20507a(true);
            invalidateSelf();
        }
    }

    /* renamed from: a */
    public void m19405a(@Nullable TextAppearance textAppearance) {
        this.f23991D.m20510a(textAppearance, this.f23989B);
    }

    /* renamed from: a */
    public void m19406a(@Nullable View view) {
        if (view != null) {
            view.removeOnLayoutChangeListener(this.f23992E);
        }
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    /* renamed from: a */
    public void mo19410a() {
        invalidateSelf();
    }

    /* renamed from: a */
    public final float m19408a(@NonNull Rect rect) {
        return rect.centerY() - m19413F();
    }
}
