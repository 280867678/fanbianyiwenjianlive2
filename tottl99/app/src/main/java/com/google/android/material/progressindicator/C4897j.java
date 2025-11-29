package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import com.google.android.material.progressindicator.AbstractC4881b;
import p006b.p059r.p060a.p061a.AbstractC1325b;

/* renamed from: com.google.android.material.progressindicator.j */
/* loaded from: classes.dex */
public final class C4897j<S extends AbstractC4881b> extends AbstractC4891g {

    /* renamed from: p */
    private AbstractC4895h<S> f19037p;

    /* renamed from: q */
    private AbstractC4896i<ObjectAnimator> f19038q;

    C4897j(Context context, AbstractC4881b abstractC4881b, AbstractC4895h<S> abstractC4895h, AbstractC4896i<ObjectAnimator> abstractC4896i) {
        super(context, abstractC4881b);
        mo17752x(abstractC4895h);
        mo17751w(abstractC4896i);
    }

    /* renamed from: s */
    public static C4897j<C4888e> m21879s(Context context, C4888e c4888e) {
        return new C4897j<>(context, c4888e, new C4882c(c4888e), new C4883d(c4888e));
    }

    /* renamed from: t */
    public static C4897j<C4905n> m21880t(Context context, C4905n c4905n) {
        return new C4897j<>(context, c4905n, new C4898k(c4905n), c4905n.f19062g == 0 ? new C4899l(c4905n) : new C4902m(context, c4905n));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19037p.mo17743g(canvas, mo17734g());
        this.f19037p.mo17688c(canvas, this.f19028n);
        int i = 0;
        while (true) {
            AbstractC4896i<ObjectAnimator> abstractC4896i = this.f19038q;
            int[] iArr = abstractC4896i.f19036c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC4895h<S> abstractC4895h = this.f19037p;
            Paint paint = this.f19028n;
            float[] fArr = abstractC4896i.f19035b;
            int i2 = i * 2;
            abstractC4895h.mo17687b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19037p.mo17689d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19037p.mo17690e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo17715h() {
        return super.mo17715h();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo17716i() {
        return super.mo17716i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo17718j() {
        return super.mo17718j();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo17720l(AbstractC1325b abstractC1325b) {
        super.mo17720l(abstractC1325b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo17722p(boolean z, boolean z2, boolean z3) {
        return super.mo17722p(z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: q */
    public boolean mo17723q(boolean z, boolean z2, boolean z3) {
        boolean mo17723q = super.mo17723q(z, z2, z3);
        if (!isRunning()) {
            this.f19038q.mo17691a();
        }
        float mo17682a = this.f19018d.mo17682a(this.f19016b.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && mo17682a > 0.0f))) {
            this.f19038q.mo17695g();
        }
        return mo17723q;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: r */
    public /* bridge */ /* synthetic */ boolean mo17724r(AbstractC1325b abstractC1325b) {
        return super.mo17724r(abstractC1325b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    /* renamed from: u */
    public AbstractC4896i<ObjectAnimator> mo17749u() {
        return this.f19038q;
    }

    /* renamed from: v */
    public AbstractC4895h<S> mo17750v() {
        return this.f19037p;
    }

    /* renamed from: w */
    public void mo17751w(AbstractC4896i<ObjectAnimator> abstractC4896i) {
        this.f19038q = abstractC4896i;
        abstractC4896i.mo17745e(this);
    }

    /* renamed from: x */
    void mo17752x(AbstractC4895h<S> abstractC4895h) {
        this.f19037p = abstractC4895h;
        abstractC4895h.mo17742f(this);
    }
}
