package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import com.google.android.material.progressindicator.AbstractC4905b;
import p006b.p045j.p046a.AbstractC1213c;
import p006b.p045j.p046a.C1214d;
import p006b.p045j.p046a.C1215e;
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p118i.p119a.p166b.p171p.C2577a;

/* renamed from: com.google.android.material.progressindicator.f */
/* loaded from: classes.dex */
public final class C4913f<S extends AbstractC4905b> extends AbstractC4915g {

    /* renamed from: p */
    private static final AbstractC1213c<C4913f> f19022p = new C4914a("indicatorLevel");

    /* renamed from: q */
    private AbstractC4919h<S> f19023q;

    /* renamed from: r */
    private final C1215e f19024r;

    /* renamed from: s */
    private final C1214d f19025s;

    /* renamed from: t */
    private float f19026t;

    /* renamed from: u */
    private boolean f19027u = false;

    /* renamed from: com.google.android.material.progressindicator.f$a */
    /* loaded from: classes.dex */
    static class C4914a extends AbstractC1213c<C4913f> {
        C4914a(String str) {
            super(str);
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: c */
        public float mo9208a(C4913f c4913f) {
            return c4913f.m9211x() * 10000.0f;
        }

        @Override // p006b.p045j.p046a.AbstractC1213c
        /* renamed from: d */
        public void mo9207b(C4913f c4913f, float f) {
            c4913f.m9209z(f / 10000.0f);
        }
    }

    C4913f(Context context, AbstractC4905b abstractC4905b, AbstractC4919h<S> abstractC4919h) {
        super(context, abstractC4905b);
        m9210y(abstractC4919h);
        C1215e c1215e = new C1215e();
        this.f19024r = c1215e;
        c1215e.m21285d(1.0f);
        c1215e.m21283f(50.0f);
        C1214d c1214d = new C1214d(this, f19022p);
        this.f19025s = c1214d;
        c1214d.m21289p(c1215e);
        m9196m(1.0f);
    }

    /* renamed from: u */
    public static C4913f<C4912e> m9214u(Context context, C4912e c4912e) {
        return new C4913f<>(context, c4912e, new C4906c(c4912e));
    }

    /* renamed from: v */
    public static C4913f<C4929n> m9213v(Context context, C4929n c4929n) {
        return new C4913f<>(context, c4929n, new C4922k(c4929n));
    }

    /* renamed from: x */
    public float m9211x() {
        return this.f19026t;
    }

    /* renamed from: z */
    public void m9209z(float f) {
        this.f19026t = f;
        invalidateSelf();
    }

    /* renamed from: A */
    public void m9217A(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19023q.m9190g(canvas, m9198g());
        this.f19023q.mo9172c(canvas, this.f19041n);
        this.f19023q.mo9173b(canvas, this.f19041n, 0.0f, m9211x(), C2577a.m16678a(this.f19030c.f18996c[0], getAlpha()));
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19023q.mo9171d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19023q.mo9170e();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f19025s.m21333b();
        m9209z(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo9184l(AbstractC1343b abstractC1343b) {
        super.mo9184l(abstractC1343b);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f19027u) {
            this.f19025s.m21333b();
            m9209z(i / 10000.0f);
            return true;
        }
        this.f19025s.m21326i(m9211x() * 10000.0f);
        this.f19025s.m21292m(i);
        return true;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo9183p(boolean z, boolean z2, boolean z3) {
        return super.mo9183p(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4915g
    /* renamed from: q */
    public boolean mo9182q(boolean z, boolean z2, boolean z3) {
        boolean mo9182q = super.mo9182q(z, z2, z3);
        float m9242a = this.f19031d.m9242a(this.f19029b.getContentResolver());
        if (m9242a == 0.0f) {
            this.f19027u = true;
        } else {
            this.f19027u = false;
            this.f19024r.m21283f(50.0f / m9242a);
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

    /* renamed from: w */
    public AbstractC4919h<S> m9212w() {
        return this.f19023q;
    }

    /* renamed from: y */
    void m9210y(AbstractC4919h<S> abstractC4919h) {
        this.f19023q = abstractC4919h;
        abstractC4919h.m9191f(this);
    }
}
