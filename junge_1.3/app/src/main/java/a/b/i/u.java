package a.b.i;

import a.b.b;
import a.h.b.g;
import a.h.j.m;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class u extends q {

    /* renamed from: d  reason: collision with root package name */
    public final SeekBar f457d;

    /* renamed from: e  reason: collision with root package name */
    public Drawable f458e;

    /* renamed from: f  reason: collision with root package name */
    public ColorStateList f459f = null;

    /* renamed from: g  reason: collision with root package name */
    public PorterDuff.Mode f460g = null;
    public boolean h = false;
    public boolean i = false;

    public u(SeekBar seekBar) {
        super(seekBar);
        this.f457d = seekBar;
    }

    @Override // a.b.i.q
    public void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        x0 q = x0.q(this.f457d.getContext(), attributeSet, b.f15g, i, 0);
        Drawable h = q.h(0);
        if (h != null) {
            this.f457d.setThumb(h);
        }
        Drawable g2 = q.g(1);
        Drawable drawable = this.f458e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f458e = g2;
        if (g2 != null) {
            g2.setCallback(this.f457d);
            SeekBar seekBar = this.f457d;
            WeakHashMap<View, String> weakHashMap = m.f910a;
            g.T(g2, seekBar.getLayoutDirection());
            if (g2.isStateful()) {
                g2.setState(this.f457d.getDrawableState());
            }
            c();
        }
        this.f457d.invalidate();
        if (q.o(3)) {
            this.f460g = e0.d(q.j(3, -1), this.f460g);
            this.i = true;
        }
        if (q.o(2)) {
            this.f459f = q.c(2);
            this.h = true;
        }
        q.f490b.recycle();
        c();
    }

    public final void c() {
        Drawable drawable = this.f458e;
        if (drawable == null) {
            return;
        }
        if (this.h || this.i) {
            Drawable f0 = g.f0(drawable.mutate());
            this.f458e = f0;
            if (this.h) {
                g.Z(f0, this.f459f);
            }
            if (this.i) {
                g.a0(this.f458e, this.f460g);
            }
            if (this.f458e.isStateful()) {
                this.f458e.setState(this.f457d.getDrawableState());
            }
        }
    }

    public void d(Canvas canvas) {
        if (this.f458e != null) {
            int max = this.f457d.getMax();
            int i = 1;
            if (max > 1) {
                int intrinsicWidth = this.f458e.getIntrinsicWidth();
                int intrinsicHeight = this.f458e.getIntrinsicHeight();
                int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                if (intrinsicHeight >= 0) {
                    i = intrinsicHeight / 2;
                }
                this.f458e.setBounds(-i2, -i, i2, i);
                float width = ((this.f457d.getWidth() - this.f457d.getPaddingLeft()) - this.f457d.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(this.f457d.getPaddingLeft(), this.f457d.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f458e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
