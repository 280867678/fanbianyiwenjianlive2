package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.a;
import androidx.core.view.ViewCompat;

/* compiled from: AppCompatSeekBarHelper.java */
/* loaded from: classes.dex */
class j extends i {

    /* renamed from: d  reason: collision with root package name */
    private final SeekBar f263d;
    private Drawable e;
    private ColorStateList f = null;
    private PorterDuff.Mode g = null;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(SeekBar seekBar) {
        super(seekBar);
        this.f263d = seekBar;
    }

    private void g() {
        if (this.e == null) {
            return;
        }
        if (this.h || this.i) {
            this.e = a.i(this.e.mutate());
            if (this.h) {
                a.a(this.e, this.f);
            }
            if (this.i) {
                a.a(this.e, this.g);
            }
            if (this.e.isStateful()) {
                this.e.setState(this.f263d.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.i
    public void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        f0 a2 = f0.a(this.f263d.getContext(), attributeSet, R.styleable.AppCompatSeekBar, i, 0);
        SeekBar seekBar = this.f263d;
        ViewCompat.a(seekBar, seekBar.getContext(), R.styleable.AppCompatSeekBar, attributeSet, a2.e(), i, 0);
        Drawable c2 = a2.c(R.styleable.AppCompatSeekBar_android_thumb);
        if (c2 != null) {
            this.f263d.setThumb(c2);
        }
        a(a2.b(R.styleable.AppCompatSeekBar_tickMark));
        if (a2.j(R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.g = p.a(a2.d(R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.g);
            this.i = true;
        }
        if (a2.j(R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f = a2.a(R.styleable.AppCompatSeekBar_tickMarkTint);
            this.h = true;
        }
        a2.g();
        g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        Drawable drawable = this.e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f263d.getDrawableState())) {
            this.f263d.invalidateDrawable(drawable);
        }
    }

    @Nullable
    Drawable c() {
        return this.e;
    }

    @Nullable
    ColorStateList d() {
        return this.f;
    }

    @Nullable
    PorterDuff.Mode e() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void a(@Nullable Drawable drawable) {
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f263d);
            a.a(drawable, ViewCompat.y(this.f263d));
            if (drawable.isStateful()) {
                drawable.setState(this.f263d.getDrawableState());
            }
            g();
        }
        this.f263d.invalidate();
    }

    void a(@Nullable ColorStateList colorStateList) {
        this.f = colorStateList;
        this.h = true;
        g();
    }

    void a(@Nullable PorterDuff.Mode mode) {
        this.g = mode;
        this.i = true;
        g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Canvas canvas) {
        if (this.e != null) {
            int max = this.f263d.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.e.setBounds(-i2, -i, i2, i);
                float width = ((this.f263d.getWidth() - this.f263d.getPaddingLeft()) - this.f263d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f263d.getPaddingLeft(), this.f263d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
