package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0485a;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1150w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.l */
/* loaded from: classes.dex */
public class C0255l extends C0253k {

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

    public C0255l(SeekBar seekBar) {
        super(seekBar);
        this.f1207d = seekBar;
    }

    /* renamed from: f */
    private void m25653f() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            if (!this.f1211h && !this.f1212i) {
                return;
            }
            Drawable m24537r = C0485a.m24537r(drawable.mutate());
            this.f1208e = m24537r;
            if (this.f1211h) {
                C0485a.m24540o(m24537r, this.f1209f);
            }
            if (this.f1212i) {
                C0485a.m24539p(this.f1208e, this.f1210g);
            }
            if (!this.f1208e.isStateful()) {
                return;
            }
            this.f1208e.setState(this.f1207d.getDrawableState());
        }
    }

    @Override // androidx.appcompat.widget.C0253k
    /* renamed from: c */
    public void mo25654c(AttributeSet attributeSet, int i) {
        super.mo25654c(attributeSet, i);
        Context context = this.f1207d.getContext();
        int[] iArr = C0872j.f4528X;
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1207d;
        C1150w.m21533l0(seekBar, seekBar.getContext(), iArr, attributeSet, m25700v.m25704r(), i, 0);
        Drawable m25714h = m25700v.m25714h(C0872j.f4533Y);
        if (m25714h != null) {
            this.f1207d.setThumb(m25714h);
        }
        m25649j(m25700v.m25715g(C0872j.f4538Z));
        int i2 = C0872j.f4550b0;
        if (m25700v.m25703s(i2)) {
            this.f1210g = C0268r.m25541e(m25700v.m25711k(i2, -1), this.f1210g);
            this.f1212i = true;
        }
        int i3 = C0872j.f4544a0;
        if (m25700v.m25703s(i3)) {
            this.f1209f = m25700v.m25719c(i3);
            this.f1211h = true;
        }
        m25700v.m25699w();
        m25653f();
    }

    /* renamed from: g */
    public void m25652g(Canvas canvas) {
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
    public void m25651h() {
        Drawable drawable = this.f1208e;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(this.f1207d.getDrawableState())) {
            return;
        }
        this.f1207d.invalidateDrawable(drawable);
    }

    /* renamed from: i */
    public void m25650i() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    void m25649j(Drawable drawable) {
        Drawable drawable2 = this.f1208e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1208e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1207d);
            C0485a.m24542m(drawable, C1150w.m21599B(this.f1207d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1207d.getDrawableState());
            }
            m25653f();
        }
        this.f1207d.invalidate();
    }
}
