package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* renamed from: d */
    public final SeekBar f996d;

    /* renamed from: e */
    public Drawable f997e;

    /* renamed from: f */
    public ColorStateList f998f = null;

    /* renamed from: g */
    public PorterDuff.Mode f999g = null;

    /* renamed from: h */
    public boolean f1000h = false;

    /* renamed from: i */
    public boolean f1001i = false;

    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f996d = seekBar;
    }

    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    /* renamed from: a */
    public void mo42020a(AttributeSet attributeSet, int i) {
        super.mo42020a(attributeSet, i);
        TintTypedArray a = TintTypedArray.m41679a(this.f996d.getContext(), attributeSet, C0072R.styleable.AppCompatSeekBar, i, 0);
        SeekBar seekBar = this.f996d;
        ViewCompat.m39649a(seekBar, seekBar.getContext(), C0072R.styleable.AppCompatSeekBar, attributeSet, a.m41687a(), i, 0);
        Drawable c = a.m41674c(C0072R.styleable.AppCompatSeekBar_android_thumb);
        if (c != null) {
            this.f996d.setThumb(c);
        }
        m42019b(a.m41677b(C0072R.styleable.AppCompatSeekBar_tickMark));
        if (a.m41666g(C0072R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f999g = DrawableUtils.m41920a(a.m41671d(C0072R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f999g);
            this.f1001i = true;
        }
        if (a.m41666g(C0072R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f998f = a.m41686a(C0072R.styleable.AppCompatSeekBar_tickMarkTint);
            this.f1000h = true;
        }
        a.m41678b();
        m42018c();
    }

    /* renamed from: b */
    public void m42019b(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f997e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f997e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f996d);
            DrawableCompat.m39968a(drawable, ViewCompat.m39591r(this.f996d));
            if (drawable.isStateful()) {
                drawable.setState(this.f996d.getDrawableState());
            }
            m42018c();
        }
        this.f996d.invalidate();
    }

    /* renamed from: c */
    public final void m42018c() {
        if (this.f997e == null) {
            return;
        }
        if (this.f1000h || this.f1001i) {
            this.f997e = DrawableCompat.m39953i(this.f997e.mutate());
            if (this.f1000h) {
                DrawableCompat.m39966a(this.f997e, this.f998f);
            }
            if (this.f1001i) {
                DrawableCompat.m39963a(this.f997e, this.f999g);
            }
            if (this.f997e.isStateful()) {
                this.f997e.setState(this.f996d.getDrawableState());
            }
        }
    }

    /* renamed from: d */
    public void m42017d() {
        Drawable drawable = this.f997e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f996d.getDrawableState())) {
            this.f996d.invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public void m42016e() {
        Drawable drawable = this.f997e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: a */
    public void m42021a(Canvas canvas) {
        if (this.f997e != null) {
            int max = this.f996d.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f997e.getIntrinsicWidth();
                int intrinsicHeight = this.f997e.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f997e.setBounds(-i2, -i, i2, i);
                float width = ((this.f996d.getWidth() - this.f996d.getPaddingLeft()) - this.f996d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f996d.getPaddingLeft(), this.f996d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f997e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
