package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0474a;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
public class C0244l extends C0242k {

    /* renamed from: d */
    private final SeekBar f1207d;

    /* renamed from: e */
    private Drawable f1208e;

    /* renamed from: f */
    private ColorStateList f1209f = null;

    /* renamed from: g */
    private PorterDuff.Mode f1210g = null;

    /* renamed from: h */
    private boolean f1211h = false;

    /* renamed from: i */
    private boolean f1212i = false;

    public C0244l(SeekBar seekBar) {
        super(seekBar);
        this.f1207d = seekBar;
    }

    /* renamed from: f */
    private void m1286f() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            if (!this.f1211h && !this.f1212i) {
                return;
            }
            Drawable m2578r = C0474a.m2578r(drawable.mutate());
            this.f1208e = m2578r;
            if (this.f1211h) {
                C0474a.m2575o(m2578r, this.f1209f);
            }
            if (this.f1212i) {
                C0474a.m2576p(this.f1208e, this.f1210g);
            }
            if (!this.f1208e.isStateful()) {
                return;
            }
            this.f1208e.setState(this.f1207d.getDrawableState());
        }
    }

    @Override // androidx.appcompat.widget.C0242k
    /* renamed from: c */
    public void mo1779c(AttributeSet attributeSet, int i) {
        super.mo1779c(attributeSet, i);
        Context context = this.f1207d.getContext();
        int[] iArr = C0854j.f4522X;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1207d;
        C1132w.m6315l0(seekBar, seekBar.getContext(), iArr, attributeSet, m1193v.mo1717r(), i, 0);
        Drawable mo1707h = m1193v.mo1707h(C0854j.f4527Y);
        if (mo1707h != null) {
            this.f1207d.setThumb(mo1707h);
        }
        mo1786j(m1193v.mo1706g(C0854j.f4532Z));
        int i2 = C0854j.f4544b0;
        if (m1193v.mo1718s(i2)) {
            this.f1210g = C0257r.m1404e(m1193v.mo1710k(i2, -1), this.f1210g);
            this.f1212i = true;
        }
        int i3 = C0854j.f4538a0;
        if (m1193v.mo1718s(i3)) {
            this.f1209f = m1193v.mo1702c(i3);
            this.f1211h = true;
        }
        m1193v.mo1719w();
        m1286f();
    }

    /* renamed from: g */
    public void mo1783g(Canvas canvas) {
        if (this.f1208e != null) {
            int max = this.f1207d.getMax();
            int i = 1;
            if (max <= 1) {
                return;
            }
            int intrinsicWidth = this.f1208e.getIntrinsicWidth();
            int intrinsicHeight = this.f1208e.getIntrinsicHeight();
            int i2 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
            if (intrinsicHeight >= 0) {
                i = intrinsicHeight / 2;
            }
            this.f1208e.setBounds(-i2, -i, i2, i);
            float width = ((this.f1207d.getWidth() - this.f1207d.getPaddingLeft()) - this.f1207d.getPaddingRight()) / max;
            int save = canvas.save();
            canvas.translate(this.f1207d.getPaddingLeft(), this.f1207d.getHeight() / 2);
            for (int i3 = 0; i3 <= max; i3++) {
                this.f1208e.draw(canvas);
                canvas.translate(width, 0.0f);
            }
            canvas.restoreToCount(save);
        }
    }

    /* renamed from: h */
    public void mo1784h() {
        Drawable drawable = this.f1208e;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(this.f1207d.getDrawableState())) {
            return;
        }
        this.f1207d.invalidateDrawable(drawable);
    }

    /* renamed from: i */
    public void mo1785i() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    void mo1786j(Drawable drawable) {
        Drawable drawable2 = this.f1208e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1208e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1207d);
            C0474a.m2573m(drawable, C1132w.m6249B(this.f1207d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1207d.getDrawableState());
            }
            m1286f();
        }
        this.f1207d.invalidate();
    }
}
