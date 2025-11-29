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
    private final SeekBar f1594a;

    /* renamed from: b */
    private Drawable f1595b;

    /* renamed from: c */
    private ColorStateList f1596c = null;

    /* renamed from: d */
    private PorterDuff.Mode f1597d = null;

    /* renamed from: e */
    private boolean f1598e = false;

    /* renamed from: f */
    private boolean f1599f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f1594a = seekBar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    /* renamed from: a */
    public void mo42574a(AttributeSet attributeSet, int i) {
        super.mo42574a(attributeSet, i);
        TintTypedArray a = TintTypedArray.m42708a(this.f1594a.getContext(), attributeSet, C0060R.styleable.AppCompatSeekBar, i, 0);
        SeekBar seekBar = this.f1594a;
        ViewCompat.m39072a(seekBar, seekBar.getContext(), C0060R.styleable.AppCompatSeekBar, attributeSet, a.m42719a(), i, 0);
        Drawable b = a.m42706b(C0060R.styleable.AppCompatSeekBar_android_thumb);
        if (b != null) {
            this.f1594a.setThumb(b);
        }
        m42575a(a.m42718a(C0060R.styleable.AppCompatSeekBar_tickMark));
        if (a.m42686j(C0060R.styleable.AppCompatSeekBar_tickMarkTintMode)) {
            this.f1597d = DrawableUtils.m42434a(a.m42716a(C0060R.styleable.AppCompatSeekBar_tickMarkTintMode, -1), this.f1597d);
            this.f1599f = true;
        }
        if (a.m42686j(C0060R.styleable.AppCompatSeekBar_tickMarkTint)) {
            this.f1596c = a.m42690g(C0060R.styleable.AppCompatSeekBar_tickMarkTint);
            this.f1598e = true;
        }
        a.m42694f();
        m42568g();
    }

    /* renamed from: a */
    void m42575a(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f1595b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1595b = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1594a);
            DrawableCompat.m39481b(drawable, ViewCompat.m38953p(this.f1594a));
            if (drawable.isStateful()) {
                drawable.setState(this.f1594a.getDrawableState());
            }
            m42568g();
        }
        this.f1594a.invalidate();
    }

    @Nullable
    /* renamed from: b */
    Drawable m42573b() {
        return this.f1595b;
    }

    /* renamed from: a */
    void m42578a(@Nullable ColorStateList colorStateList) {
        this.f1596c = colorStateList;
        this.f1598e = true;
        m42568g();
    }

    @Nullable
    /* renamed from: c */
    ColorStateList m42572c() {
        return this.f1596c;
    }

    /* renamed from: a */
    void m42576a(@Nullable PorterDuff.Mode mode) {
        this.f1597d = mode;
        this.f1599f = true;
        m42568g();
    }

    @Nullable
    /* renamed from: d */
    PorterDuff.Mode m42571d() {
        return this.f1597d;
    }

    /* renamed from: g */
    private void m42568g() {
        if (this.f1595b == null) {
            return;
        }
        if (this.f1598e || this.f1599f) {
            this.f1595b = DrawableCompat.m39476g(this.f1595b.mutate());
            if (this.f1598e) {
                DrawableCompat.m39487a(this.f1595b, this.f1596c);
            }
            if (this.f1599f) {
                DrawableCompat.m39484a(this.f1595b, this.f1597d);
            }
            if (this.f1595b.isStateful()) {
                this.f1595b.setState(this.f1594a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m42570e() {
        Drawable drawable = this.f1595b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m42569f() {
        Drawable drawable = this.f1595b;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1594a.getDrawableState())) {
            this.f1594a.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42577a(Canvas canvas) {
        if (this.f1595b != null) {
            int max = this.f1594a.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f1595b.getIntrinsicWidth();
                int intrinsicHeight = this.f1595b.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f1595b.setBounds(-i2, -i, i2, i);
                float width = ((this.f1594a.getWidth() - this.f1594a.getPaddingLeft()) - this.f1594a.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f1594a.getPaddingLeft(), this.f1594a.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1595b.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
