package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import com.google.android.material.progressindicator.AbstractC4978b;
import p006b.p045j.p046a.AbstractC1221c;
import p006b.p045j.p046a.C1222d;
import p006b.p045j.p046a.C1223e;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p120j.p121a.p168b.p173p.C2601a;

/* renamed from: com.google.android.material.progressindicator.f */
/* loaded from: classes.dex */
public final class C4986f<S extends AbstractC4978b> extends AbstractC4988g {

    /* renamed from: p */
    private static final AbstractC1221c<C4986f> f19195p = new C4987a("indicatorLevel");

    /* renamed from: q */
    private AbstractC4992h<S> f19196q;

    /* renamed from: r */
    private final C1223e f19197r;

    /* renamed from: s */
    private final C1222d f19198s;

    /* renamed from: t */
    private float f19199t;

    /* renamed from: u */
    private boolean f19200u = false;

    /* renamed from: com.google.android.material.progressindicator.f$a */
    /* loaded from: classes.dex */
    static class C4987a extends AbstractC1221c<C4986f> {
        C4987a(String str) {
            super(str);
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: c */
        public float mo10118a(C4986f c4986f) {
            return c4986f.m10121x() * 10000.0f;
        }

        @Override // p006b.p045j.p046a.AbstractC1221c
        /* renamed from: d */
        public void mo10117b(C4986f c4986f, float f) {
            c4986f.m10119z(f / 10000.0f);
        }
    }

    C4986f(Context context, AbstractC4978b abstractC4978b, AbstractC4992h<S> abstractC4992h) {
        super(context, abstractC4978b);
        m10120y(abstractC4992h);
        C1223e c1223e = new C1223e();
        this.f19197r = c1223e;
        c1223e.m22330d(1.0f);
        c1223e.m22328f(50.0f);
        C1222d c1222d = new C1222d(this, f19195p);
        this.f19198s = c1222d;
        c1222d.m22334p(c1223e);
        m10106m(1.0f);
    }

    /* renamed from: u */
    public static C4986f<C4985e> m10124u(Context context, C4985e c4985e) {
        return new C4986f<>(context, c4985e, new C4979c(c4985e));
    }

    /* renamed from: v */
    public static C4986f<C5002n> m10123v(Context context, C5002n c5002n) {
        return new C4986f<>(context, c5002n, new C4995k(c5002n));
    }

    /* renamed from: x */
    public float m10121x() {
        return this.f19199t;
    }

    /* renamed from: z */
    public void m10119z(float f) {
        this.f19199t = f;
        invalidateSelf();
    }

    /* renamed from: A */
    public void m10127A(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f19196q.m10100g(canvas, m10108g());
        this.f19196q.mo10082c(canvas, this.f19214n);
        this.f19196q.mo10083b(canvas, this.f19214n, 0.0f, m10121x(), C2601a.m17685a(this.f19203c.f19169c[0], getAlpha()));
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19196q.mo10081d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19196q.mo10080e();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f19198s.m22378b();
        m10119z(getLevel() / 10000.0f);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo10094l(AbstractC1351b abstractC1351b) {
        super.mo10094l(abstractC1351b);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        if (this.f19200u) {
            this.f19198s.m22378b();
            m10119z(i / 10000.0f);
            return true;
        }
        this.f19198s.m22371i(m10121x() * 10000.0f);
        this.f19198s.m22337m(i);
        return true;
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: p */
    public /* bridge */ /* synthetic */ boolean mo10093p(boolean z, boolean z2, boolean z3) {
        return super.mo10093p(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.AbstractC4988g
    /* renamed from: q */
    public boolean mo10092q(boolean z, boolean z2, boolean z3) {
        boolean mo10092q = super.mo10092q(z, z2, z3);
        float m10152a = this.f19204d.m10152a(this.f19202b.getContentResolver());
        if (m10152a == 0.0f) {
            this.f19200u = true;
        } else {
            this.f19200u = false;
            this.f19197r.m22328f(50.0f / m10152a);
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

    /* renamed from: w */
    public AbstractC4992h<S> m10122w() {
        return this.f19196q;
    }

    /* renamed from: y */
    void m10120y(AbstractC4992h<S> abstractC4992h) {
        this.f19196q = abstractC4992h;
        abstractC4992h.m10101f(this);
    }
}
