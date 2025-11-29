package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* renamed from: androidx.appcompat.widget.j */
/* loaded from: classes.dex */
class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* renamed from: a */
    private final SeekBar f1600a;

    /* renamed from: b */
    private Drawable f1601b;

    /* renamed from: c */
    private ColorStateList f1602c = null;

    /* renamed from: d */
    private PorterDuff.Mode f1603d = null;

    /* renamed from: e */
    private boolean f1604e = false;

    /* renamed from: f */
    private boolean f1605f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f1600a = seekBar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    /* renamed from: a */
    public void mo37653a(AttributeSet attributeSet, int i) {
        super.mo37653a(attributeSet, i);
        TintTypedArray a = TintTypedArray.m37787a(this.f1600a.getContext(), attributeSet, C0060R.styleable.AppCompatSeekBar, i, 0);
        Drawable b = a.m37785b(C0060R.styleable.AppCompatSeekBar_android_thumb);
        if (b != null) {
            this.f1600a.setThumb(b);
        }
        m37654a(a.m37797a(C0060R.styleable.AppCompatSeekBar_tickMark));
        if (a.m37766j(C0060R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f1603d = DrawableUtils.m37514a(a.m37795a(C0060R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f1603d);
            this.f1605f = true;
        }
        if (a.m37766j(C0060R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f1602c = a.m37770g(C0060R.styleable.AppCompatSeekBar_tickMarkTint);
            this.f1604e = true;
        }
        a.m37776e();
        m37647g();
    }

    /* renamed from: a */
    void m37654a(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1601b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1601b = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1600a);
            DrawableCompat.m35682b(drawable, ViewCompat.m35191p(this.f1600a));
            if (drawable.isStateful()) {
                drawable.setState(this.f1600a.getDrawableState());
            }
            m37647g();
        }
        this.f1600a.invalidate();
    }

    @Nullable
    /* renamed from: b */
    Drawable m37652b() {
        return this.f1601b;
    }

    /* renamed from: a */
    void m37657a(@Nullable ColorStateList colorStateList) {
        this.f1602c = colorStateList;
        this.f1604e = true;
        m37647g();
    }

    @Nullable
    /* renamed from: c */
    ColorStateList m37651c() {
        return this.f1602c;
    }

    /* renamed from: a */
    void m37655a(@Nullable PorterDuff.Mode mode) {
        this.f1603d = mode;
        this.f1605f = true;
        m37647g();
    }

    @Nullable
    /* renamed from: d */
    PorterDuff.Mode m37650d() {
        return this.f1603d;
    }

    /* renamed from: g */
    private void m37647g() {
        if (this.f1601b == null) {
            return;
        }
        if (this.f1604e || this.f1605f) {
            this.f1601b = DrawableCompat.m35677g(this.f1601b.mutate());
            if (this.f1604e) {
                DrawableCompat.m35688a(this.f1601b, this.f1602c);
            }
            if (this.f1605f) {
                DrawableCompat.m35685a(this.f1601b, this.f1603d);
            }
            if (this.f1601b.isStateful()) {
                this.f1601b.setState(this.f1600a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m37649e() {
        Drawable drawable = this.f1601b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m37648f() {
        Drawable drawable = this.f1601b;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1600a.getDrawableState())) {
            this.f1600a.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37656a(Canvas canvas) {
        if (this.f1601b != null) {
            int max = this.f1600a.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1601b.getIntrinsicWidth();
                int intrinsicHeight = this.f1601b.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f1601b.setBounds(-i2, -i, i2, i);
                float width = ((this.f1600a.getWidth() - this.f1600a.getPaddingLeft()) - this.f1600a.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1600a.getPaddingLeft(), this.f1600a.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1601b.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
