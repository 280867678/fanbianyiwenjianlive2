package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.graphics.drawable.C0485a;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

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
    private void m26688f() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            if (!this.f1211h && !this.f1212i) {
                return;
            }
            Drawable m25572r = C0485a.m25572r(drawable.mutate());
            this.f1208e = m25572r;
            if (this.f1211h) {
                C0485a.m25575o(m25572r, this.f1209f);
            }
            if (this.f1212i) {
                C0485a.m25574p(this.f1208e, this.f1210g);
            }
            if (!this.f1208e.isStateful()) {
                return;
            }
            this.f1208e.setState(this.f1207d.getDrawableState());
        }
    }

    @Override // androidx.appcompat.widget.C0253k
    /* renamed from: c */
    public void mo26689c(AttributeSet attributeSet, int i) {
        super.mo26689c(attributeSet, i);
        Context context = this.f1207d.getContext();
        int[] iArr = C0880j.f4513X;
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1207d;
        C1158w.m22578l0(seekBar, seekBar.getContext(), iArr, attributeSet, m26735v.m26739r(), i, 0);
        Drawable m26749h = m26735v.m26749h(C0880j.f4518Y);
        if (m26749h != null) {
            this.f1207d.setThumb(m26749h);
        }
        m26684j(m26735v.m26750g(C0880j.f4523Z));
        int i2 = C0880j.f4535b0;
        if (m26735v.m26738s(i2)) {
            this.f1210g = C0268r.m26576e(m26735v.m26746k(i2, -1), this.f1210g);
            this.f1212i = true;
        }
        int i3 = C0880j.f4529a0;
        if (m26735v.m26738s(i3)) {
            this.f1209f = m26735v.m26754c(i3);
            this.f1211h = true;
        }
        m26735v.m26734w();
        m26688f();
    }

    /* renamed from: g */
    public void m26687g(Canvas canvas) {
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
    public void m26686h() {
        Drawable drawable = this.f1208e;
        if (drawable == null || !drawable.isStateful() || !drawable.setState(this.f1207d.getDrawableState())) {
            return;
        }
        this.f1207d.invalidateDrawable(drawable);
    }

    /* renamed from: i */
    public void m26685i() {
        Drawable drawable = this.f1208e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    void m26684j(Drawable drawable) {
        Drawable drawable2 = this.f1208e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1208e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1207d);
            C0485a.m25577m(drawable, C1158w.m22644B(this.f1207d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1207d.getDrawableState());
            }
            m26688f();
        }
        this.f1207d.invalidate();
    }
}
