package cd;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* renamed from: cd.̗̖̖̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22680 extends C22681 {

    /* renamed from: ̗̖̗̗̖̗̖  reason: not valid java name and contains not printable characters */
    private final SeekBar f68628;

    /* renamed from: ̗̖̗̗̗̗̗  reason: not valid java name and contains not printable characters */
    private Drawable f68630;

    /* renamed from: ̗̗̖̖̙̖̖  reason: not valid java name and contains not printable characters */
    private ColorStateList f68632 = null;

    /* renamed from: ̗̗̖̖̖̗̗  reason: not valid java name and contains not printable characters */
    private PorterDuff.Mode f68631 = null;

    /* renamed from: ̗̖̗̗̗̗̖  reason: not valid java name and contains not printable characters */
    private boolean f68629 = false;

    /* renamed from: ̗̗̖̙̖̖̖  reason: not valid java name and contains not printable characters */
    private boolean f68633 = false;

    public C22680(SeekBar seekBar) {
        super(seekBar);
        this.f68628 = seekBar;
    }

    @Override // cd.C22681
    /* renamed from: ̗ */
    public void mo69218(AttributeSet attributeSet, int i) {
        super.mo69218(attributeSet, i);
        C22558 r4 = C22558.m69313(this.f68628.getContext(), attributeSet, C22830.AppCompatSeekBar, i, 0);
        Drawable drawable = r4.m72930(C22830.AppCompatSeekBar_android_thumb);
        if (drawable != null) {
            this.f68628.setThumb(drawable);
        }
        setTickMark(r4.getDrawable(C22830.AppCompatSeekBar_tickMark));
        if (r4.hasValue(C22830.AppCompatSeekBar_tickMarkTintMode)) {
            this.f68631 = C22702.m69174(r4.getInt(C22830.AppCompatSeekBar_tickMarkTintMode, -1), this.f68631);
            this.f68633 = true;
        }
        if (r4.hasValue(C22830.AppCompatSeekBar_tickMarkTint)) {
            this.f68632 = r4.getColorStateList(C22830.AppCompatSeekBar_tickMarkTint);
            this.f68629 = true;
        }
        r4.recycle();
        m73021();
    }

    void setTickMark(@AbstractC22926 Drawable drawable) {
        Drawable drawable2 = this.f68630;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f68630 = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f68628);
            DrawableCompat.setLayoutDirection(drawable, ViewCompat.getLayoutDirection(this.f68628));
            if (drawable.isStateful()) {
                drawable.setState(this.f68628.getDrawableState());
            }
            m73021();
        }
        this.f68628.invalidate();
    }

    @AbstractC22926
    Drawable getTickMark() {
        return this.f68630;
    }

    void setTickMarkTintList(@AbstractC22926 ColorStateList colorStateList) {
        this.f68632 = colorStateList;
        this.f68629 = true;
        m73021();
    }

    @AbstractC22926
    ColorStateList getTickMarkTintList() {
        return this.f68632;
    }

    void setTickMarkTintMode(@AbstractC22926 PorterDuff.Mode mode) {
        this.f68631 = mode;
        this.f68633 = true;
        m73021();
    }

    @AbstractC22926
    PorterDuff.Mode getTickMarkTintMode() {
        return this.f68631;
    }

    /* renamed from: ̗̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private void m73021() {
        if (this.f68630 == null) {
            return;
        }
        if (this.f68629 || this.f68633) {
            this.f68630 = DrawableCompat.wrap(this.f68630.mutate());
            if (this.f68629) {
                DrawableCompat.setTintList(this.f68630, this.f68632);
            }
            if (this.f68633) {
                DrawableCompat.setTintMode(this.f68630, this.f68631);
            }
            if (this.f68630.isStateful()) {
                this.f68630.setState(this.f68628.getDrawableState());
            }
        }
    }

    @AbstractC22935(11)
    public void jumpDrawablesToCurrentState() {
        Drawable drawable = this.f68630;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    public void drawableStateChanged() {
        Drawable drawable = this.f68630;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f68628.getDrawableState())) {
            this.f68628.invalidateDrawable(drawable);
        }
    }

    /* renamed from: ̗ */
    public void m69220(Canvas canvas) {
        if (this.f68630 != null) {
            int max = this.f68628.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f68630.getIntrinsicWidth();
                int intrinsicHeight = this.f68630.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f68630.setBounds(-i2, -i, i2, i);
                float width = ((this.f68628.getWidth() - this.f68628.getPaddingLeft()) - this.f68628.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f68628.getPaddingLeft(), this.f68628.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f68630.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
