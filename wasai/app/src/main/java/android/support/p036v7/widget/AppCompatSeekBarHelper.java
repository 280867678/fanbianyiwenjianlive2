package android.support.p036v7.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* renamed from: android.support.v7.widget.x */
/* loaded from: classes.dex */
class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* renamed from: a */
    private final SeekBar f4312a;

    /* renamed from: b */
    private Drawable f4313b;

    /* renamed from: c */
    private ColorStateList f4314c = null;

    /* renamed from: d */
    private PorterDuff.Mode f4315d = null;

    /* renamed from: e */
    private boolean f4316e = false;

    /* renamed from: f */
    private boolean f4317f = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f4312a = seekBar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.support.p036v7.widget.AppCompatProgressBarHelper
    /* renamed from: a */
    public void mo21727a(AttributeSet attributeSet, int i) {
        super.mo21727a(attributeSet, i);
        TintTypedArray a = TintTypedArray.m22005a(this.f4312a.getContext(), attributeSet, C0512a.C0522j.AppCompatSeekBar, i, 0);
        Drawable b = a.m22004b(C0512a.C0522j.AppCompatSeekBar_android_thumb);
        if (b != null) {
            this.f4312a.setThumb(b);
        }
        m21728a(a.m22012a(C0512a.C0522j.AppCompatSeekBar_tickMark));
        if (a.m21994g(C0512a.C0522j.AppCompatSeekBar_tickMarkTintMode)) {
            this.f4315d = DrawableUtils.m22304a(a.m22010a(C0512a.C0522j.AppCompatSeekBar_tickMarkTintMode, -1), this.f4315d);
            this.f4317f = true;
        }
        if (a.m21994g(C0512a.C0522j.AppCompatSeekBar_tickMarkTint)) {
            this.f4314c = a.m21998e(C0512a.C0522j.AppCompatSeekBar_tickMarkTint);
            this.f4316e = true;
        }
        a.m22013a();
        m21724d();
    }

    /* renamed from: a */
    void m21728a(Drawable drawable) {
        Drawable drawable2 = this.f4313b;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f4313b = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f4312a);
            DrawableCompat.m24193b(drawable, ViewCompat.m23671f(this.f4312a));
            if (drawable.isStateful()) {
                drawable.setState(this.f4312a.getDrawableState());
            }
            m21724d();
        }
        this.f4312a.invalidate();
    }

    /* renamed from: d */
    private void m21724d() {
        if (this.f4313b == null) {
            return;
        }
        if (this.f4316e || this.f4317f) {
            this.f4313b = DrawableCompat.m24188g(this.f4313b.mutate());
            if (this.f4316e) {
                DrawableCompat.m24199a(this.f4313b, this.f4314c);
            }
            if (this.f4317f) {
                DrawableCompat.m24196a(this.f4313b, this.f4315d);
            }
            if (this.f4313b.isStateful()) {
                this.f4313b.setState(this.f4312a.getDrawableState());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21726b() {
        Drawable drawable = this.f4313b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21725c() {
        Drawable drawable = this.f4313b;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f4312a.getDrawableState())) {
            this.f4312a.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21729a(Canvas canvas) {
        if (this.f4313b != null) {
            int max = this.f4312a.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f4313b.getIntrinsicWidth();
                int intrinsicHeight = this.f4313b.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f4313b.setBounds(-i2, -i, i2, i);
                float width = ((this.f4312a.getWidth() - this.f4312a.getPaddingLeft()) - this.f4312a.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f4312a.getPaddingLeft(), this.f4312a.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f4313b.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
