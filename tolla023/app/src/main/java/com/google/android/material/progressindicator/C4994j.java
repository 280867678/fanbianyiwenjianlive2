package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import com.google.android.material.progressindicator.AbstractC4978b;
import p006b.p059r.p060a.p061a.AbstractC1351b;

/* renamed from: com.google.android.material.progressindicator.j */
/* loaded from: classes.dex */
public final class C4994j<S extends AbstractC4978b> extends AbstractC4988g {

    /* renamed from: p */
    private AbstractC4992h<S> f19223p;

    /* renamed from: q */
    private AbstractC4993i<ObjectAnimator> f19224q;

    C4994j(Context context, AbstractC4978b abstractC4978b, AbstractC4992h<S> abstractC4992h, AbstractC4993i<ObjectAnimator> abstractC4993i) {
        super(context, abstractC4978b);
        m10085x(abstractC4992h);
        m10086w(abstractC4993i);
    }

    /* renamed from: s */
    public static C4994j<C4985e> m10090s(Context context, C4985e c4985e) {
        return new C4994j<>(context, c4985e, new C4979c(c4985e), new C4980d(c4985e));
    }

    /* renamed from: t */
    public static C4994j<C5002n> m10089t(Context context, C5002n c5002n) {
        return new C4994j<>(context, c5002n, new C4995k(c5002n), c5002n.f19248g == 0 ? new C4996l(c5002n) : new C4999m(context, c5002n));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19223p.m10100g(canvas, m10108g());
        this.f19223p.mo10082c(canvas, this.f19214n);
        int i = 0;
        while (true) {
            AbstractC4993i<ObjectAnimator> abstractC4993i = this.f19224q;
            int[] iArr = abstractC4993i.f19222c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC4992h<S> abstractC4992h = this.f19223p;
            Paint paint = this.f19214n;
            float[] fArr = abstractC4993i.f19221b;
            int i2 = i * 2;
            abstractC4992h.mo10083b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19223p.mo10081d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19223p.mo10080e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo10097h() {
        return super.mo10097h();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo10096i() {
        return super.mo10096i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo10095j() {
        return super.mo10095j();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo10094l(AbstractC1351b abstractC1351b) {
        super.mo10094l(abstractC1351b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo10093p(boolean z, boolean z2, boolean z3) {
        return super.mo10093p(z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: q */
    public boolean mo10092q(boolean z, boolean z2, boolean z3) {
        boolean mo10092q = super.mo10092q(z, z2, z3);
        if (!isRunning()) {
            this.f19224q.mo10065a();
        }
        float m10152a = this.f19204d.m10152a(this.f19202b.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && m10152a > 0.0f))) {
            this.f19224q.mo10061g();
        }
        return mo10092q;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: r */
    public /* bridge */ /* synthetic */ boolean mo10091r(AbstractC1351b abstractC1351b) {
        return super.mo10091r(abstractC1351b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    /* renamed from: u */
    public AbstractC4993i<ObjectAnimator> m10088u() {
        return this.f19224q;
    }

    /* renamed from: v */
    public AbstractC4992h<S> m10087v() {
        return this.f19223p;
    }

    /* renamed from: w */
    public void m10086w(AbstractC4993i<ObjectAnimator> abstractC4993i) {
        this.f19224q = abstractC4993i;
        abstractC4993i.m10098e(this);
    }

    /* renamed from: x */
    void m10085x(AbstractC4992h<S> abstractC4992h) {
        this.f19223p = abstractC4992h;
        abstractC4992h.m10101f(this);
    }
}
