package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.p.l */
/* loaded from: classes.dex */
public class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* renamed from: d */
    public final SeekBar f16733d;

    /* renamed from: e */
    public Drawable f16734e;

    /* renamed from: f */
    public ColorStateList f16735f = null;

    /* renamed from: g */
    public PorterDuff.Mode f16736g = null;

    /* renamed from: h */
    public boolean f16737h = false;

    /* renamed from: i */
    public boolean f16738i = false;

    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f16733d = seekBar;
    }

    @Override // tencent.p488p.AppCompatProgressBarHelper
    /* renamed from: a */
    public void mo5156a(AttributeSet attributeSet, int i) {
        super.mo5156a(attributeSet, i);
        Context context = this.f16733d.getContext();
        int[] iArr = C2348b.f10447h;
        TintTypedArray r = TintTypedArray.m5157r(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f16733d;
        ViewCompat.m6523p(seekBar, seekBar.getContext(), iArr, attributeSet, r.f16731b, i, 0);
        Drawable h = r.m5167h(0);
        if (h != null) {
            this.f16733d.setThumb(h);
        }
        Drawable g = r.m5168g(1);
        Drawable drawable = this.f16734e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f16734e = g;
        if (g != null) {
            g.setCallback(this.f16733d);
            SeekBar seekBar2 = this.f16733d;
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            g.setLayoutDirection(seekBar2.getLayoutDirection());
            if (g.isStateful()) {
                g.setState(this.f16733d.getDrawableState());
            }
            m5155c();
        }
        this.f16733d.invalidate();
        if (r.m5159p(3)) {
            this.f16736g = DrawableUtils.m5081c(r.m5165j(3, -1), this.f16736g);
            this.f16738i = true;
        }
        if (r.m5159p(2)) {
            this.f16735f = r.m5172c(2);
            this.f16737h = true;
        }
        r.f16731b.recycle();
        m5155c();
    }

    /* renamed from: c */
    public final void m5155c() {
        Drawable drawable = this.f16734e;
        if (drawable == null) {
            return;
        }
        if (this.f16737h || this.f16738i) {
            Drawable mutate = drawable.mutate();
            this.f16734e = mutate;
            if (this.f16737h) {
                mutate.setTintList(this.f16735f);
            }
            if (this.f16738i) {
                this.f16734e.setTintMode(this.f16736g);
            }
            if (this.f16734e.isStateful()) {
                this.f16734e.setState(this.f16733d.getDrawableState());
            }
        }
    }

    /* renamed from: d */
    public void m5154d(Canvas canvas) {
        if (this.f16734e != null) {
            int max = this.f16733d.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f16734e.getIntrinsicWidth();
                int intrinsicHeight = this.f16734e.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f16734e.setBounds(-i2, -i, i2, i);
                float width = ((this.f16733d.getWidth() - this.f16733d.getPaddingLeft()) - this.f16733d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f16733d.getPaddingLeft(), this.f16733d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f16734e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
