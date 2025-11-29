package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import com.google.android.material.progressindicator.AbstractC4881b;
import p006b.p045j.p046a.AbstractC1195c;
import p006b.p045j.p046a.C1196d;
import p006b.p045j.p046a.C1197e;
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p118i.p119a.p166b.p171p.C2559a;

/* renamed from: com.google.android.material.progressindicator.f */
/* loaded from: classes.dex */
public final class C4889f<S extends AbstractC4881b> extends AbstractC4891g {

    /* renamed from: p */
    private static final AbstractC1195c<C4889f> f19009p = new C4890a("indicatorLevel");

    /* renamed from: q */
    private AbstractC4895h<S> f19010q;

    /* renamed from: r */
    private final C1197e f19011r;

    /* renamed from: s */
    private final C1196d f19012s;

    /* renamed from: t */
    private float f19013t;

    /* renamed from: u */
    private boolean f19014u = false;

    /* renamed from: com.google.android.material.progressindicator.f$a */
    /* loaded from: classes.dex */
    static class C4890a extends AbstractC1195c<C4889f> {
        C4890a(String str) {
            super(str);
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: c */
        public float mo6214a(C4889f c4889f) {
            return c4889f.m21828x() * 10000.0f;
        }

        @Override // p006b.p045j.p046a.AbstractC1195c
        /* renamed from: d */
        public void mo6215b(C4889f c4889f, float f) {
            c4889f.m21829z(f / 10000.0f);
        }
    }

    C4889f(Context context, AbstractC4881b abstractC4881b, AbstractC4895h<S> abstractC4895h) {
        super(context, abstractC4881b);
        mo17731y(abstractC4895h);
        C1197e c1197e = new C1197e();
        this.f19011r = c1197e;
        c1197e.mo6251d(1.0f);
        c1197e.mo6253f(50.0f);
        C1196d c1196d = new C1196d(this, f19009p);
        this.f19012s = c1196d;
        c1196d.mo6248p(c1197e);
        mo17735m(1.0f);
    }

    /* renamed from: u */
    public static C4889f<C4888e> m21826u(Context context, C4888e c4888e) {
        return new C4889f<>(context, c4888e, new C4882c(c4888e));
    }

    /* renamed from: v */
    public static C4889f<C4905n> m21827v(Context context, C4905n c4905n) {
        return new C4889f<>(context, c4905n, new C4898k(c4905n));
    }

    /* renamed from: x */
    public float m21828x() {
        return this.f19013t;
    }

    /* renamed from: z */
    public void m21829z(float f) {
        this.f19013t = f;
        invalidateSelf();
    }

    /* renamed from: A */
    public void mo17709A(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19010q.mo17743g(canvas, mo17734g());
        this.f19010q.mo17688c(canvas, this.f19028n);
        this.f19010q.mo17687b(canvas, this.f19028n, 0.0f, m21828x(), C2559a.m12738a(this.f19017c.f18983c[0], getAlpha()));
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19010q.mo17689d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19010q.mo17690e();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f19012s.mo6207b();
        m21829z(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo17720l(AbstractC1325b abstractC1325b) {
        super.mo17720l(abstractC1325b);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f19014u) {
            this.f19012s.mo6207b();
            m21829z(i / 10000.0f);
            return true;
        }
        this.f19012s.mo6211i(m21828x() * 10000.0f);
        this.f19012s.mo6246m(i);
        return true;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo17722p(boolean z, boolean z2, boolean z3) {
        return super.mo17722p(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4891g
    /* renamed from: q */
    public boolean mo17723q(boolean z, boolean z2, boolean z3) {
        boolean mo17723q = super.mo17723q(z, z2, z3);
        float mo17682a = this.f19018d.mo17682a(this.f19016b.getContentResolver());
        if (mo17682a == 0.0f) {
            this.f19014u = true;
        } else {
            this.f19014u = false;
            this.f19011r.mo6253f(50.0f / mo17682a);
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

    /* renamed from: w */
    public AbstractC4895h<S> mo17730w() {
        return this.f19010q;
    }

    /* renamed from: y */
    void mo17731y(AbstractC4895h<S> abstractC4895h) {
        this.f19010q = abstractC4895h;
        abstractC4895h.mo17742f(this);
    }
}
