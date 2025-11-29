package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import com.google.android.material.progressindicator.AbstractC4905b;
import p006b.p059r.p060a.p061a.AbstractC1343b;

/* renamed from: com.google.android.material.progressindicator.j */
/* loaded from: classes.dex */
public final class C4921j<S extends AbstractC4905b> extends AbstractC4915g {

    /* renamed from: p */
    private AbstractC4919h<S> f19050p;

    /* renamed from: q */
    private AbstractC4920i<ObjectAnimator> f19051q;

    C4921j(Context context, AbstractC4905b abstractC4905b, AbstractC4919h<S> abstractC4919h, AbstractC4920i<ObjectAnimator> abstractC4920i) {
        super(context, abstractC4905b);
        m9175x(abstractC4919h);
        m9176w(abstractC4920i);
    }

    /* renamed from: s */
    public static C4921j<C4912e> m9180s(Context context, C4912e c4912e) {
        return new C4921j<>(context, c4912e, new C4906c(c4912e), new C4907d(c4912e));
    }

    /* renamed from: t */
    public static C4921j<C4929n> m9179t(Context context, C4929n c4929n) {
        return new C4921j<>(context, c4929n, new C4922k(c4929n), c4929n.f19075g == 0 ? new C4923l(c4929n) : new C4926m(context, c4929n));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19050p.m9190g(canvas, m9198g());
        this.f19050p.mo9172c(canvas, this.f19041n);
        int i = 0;
        while (true) {
            AbstractC4920i<ObjectAnimator> abstractC4920i = this.f19051q;
            int[] iArr = abstractC4920i.f19049c;
            if (i >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC4919h<S> abstractC4919h = this.f19050p;
            Paint paint = this.f19041n;
            float[] fArr = abstractC4920i.f19048b;
            int i2 = i * 2;
            abstractC4919h.mo9173b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
            i++;
        }
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19050p.mo9171d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19050p.mo9170e();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo9187h() {
        return super.mo9187h();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo9186i() {
        return super.mo9186i();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo9185j() {
        return super.mo9185j();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo9184l(AbstractC1343b abstractC1343b) {
        super.mo9184l(abstractC1343b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo9183p(boolean z, boolean z2, boolean z3) {
        return super.mo9183p(z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: q */
    public boolean mo9182q(boolean z, boolean z2, boolean z3) {
        boolean mo9182q = super.mo9182q(z, z2, z3);
        if (!isRunning()) {
            this.f19051q.mo9155a();
        }
        float m9242a = this.f19031d.m9242a(this.f19029b.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && m9242a > 0.0f))) {
            this.f19051q.mo9151g();
        }
        return mo9182q;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: r */
    public /* bridge */ /* synthetic */ boolean mo9181r(AbstractC1343b abstractC1343b) {
        return super.mo9181r(abstractC1343b);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    /* renamed from: u */
    public AbstractC4920i<ObjectAnimator> m9178u() {
        return this.f19051q;
    }

    /* renamed from: v */
    public AbstractC4919h<S> m9177v() {
        return this.f19050p;
    }

    /* renamed from: w */
    public void m9176w(AbstractC4920i<ObjectAnimator> abstractC4920i) {
        this.f19051q = abstractC4920i;
        abstractC4920i.m9188e(this);
    }

    /* renamed from: x */
    void m9175x(AbstractC4919h<S> abstractC4919h) {
        this.f19050p = abstractC4919h;
        abstractC4919h.m9191f(this);
    }
}
