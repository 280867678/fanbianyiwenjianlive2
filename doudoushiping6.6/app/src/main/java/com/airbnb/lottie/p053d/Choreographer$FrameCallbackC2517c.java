package com.airbnb.lottie.p053d;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.AbstractC0243q;
import android.view.Choreographer;
import com.airbnb.lottie.C2535f;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.airbnb.lottie.d.c */
/* loaded from: classes2.dex */
public class Choreographer$FrameCallbackC2517c extends AbstractC2515a implements Choreographer.FrameCallback {
    @AbstractC0209ag

    /* renamed from: i */
    private C2535f f4787i;

    /* renamed from: b */
    private float f4780b = 1.0f;

    /* renamed from: c */
    private boolean f4781c = false;

    /* renamed from: d */
    private long f4782d = 0;

    /* renamed from: e */
    private float f4783e = 0.0f;

    /* renamed from: f */
    private int f4784f = 0;

    /* renamed from: g */
    private float f4785g = -2.14748365E9f;

    /* renamed from: h */
    private float f4786h = 2.14748365E9f;
    @AbstractC0225au

    /* renamed from: a */
    protected boolean f4779a = false;

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m67563d());
    }

    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    /* renamed from: d */
    public float m67563d() {
        C2535f fVar = this.f4787i;
        if (fVar == null) {
            return 0.0f;
        }
        return (this.f4783e - fVar.m67484e()) / (this.f4787i.m67483f() - this.f4787i.m67484e());
    }

    @Override // android.animation.ValueAnimator
    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    public float getAnimatedFraction() {
        float m;
        float n;
        float m2;
        if (this.f4787i == null) {
            return 0.0f;
        }
        if (m67549r()) {
            m = m67553n() - this.f4783e;
            n = m67553n();
            m2 = m67554m();
        } else {
            m = this.f4783e - m67554m();
            n = m67553n();
            m2 = m67554m();
        }
        return m / (n - m2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C2535f fVar = this.f4787i;
        if (fVar == null) {
            return 0L;
        }
        return fVar.m67485d();
    }

    /* renamed from: e */
    public float m67562e() {
        return this.f4783e;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f4779a;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        m67552o();
        if (this.f4787i != null && isRunning()) {
            long nanoTime = System.nanoTime();
            float q = ((float) (nanoTime - this.f4782d)) / m67550q();
            float f = this.f4783e;
            if (m67549r()) {
                q = -q;
            }
            this.f4783e = f + q;
            boolean z = !C2519e.m67534c(this.f4783e, m67554m(), m67553n());
            this.f4783e = C2519e.m67536b(this.f4783e, m67554m(), m67553n());
            this.f4782d = nanoTime;
            m67573c();
            if (z) {
                if (getRepeatCount() == -1 || this.f4784f < getRepeatCount()) {
                    m67577a();
                    this.f4784f++;
                    if (getRepeatMode() == 2) {
                        this.f4781c = !this.f4781c;
                        m67560g();
                    } else {
                        this.f4783e = m67549r() ? m67553n() : m67554m();
                    }
                    this.f4782d = nanoTime;
                } else {
                    this.f4783e = m67553n();
                    m67551p();
                    m67574b(m67549r());
                }
            }
            m67548s();
        }
    }

    /* renamed from: q */
    private float m67550q() {
        C2535f fVar = this.f4787i;
        if (fVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / fVar.m67482g()) / Math.abs(this.f4780b);
    }

    /* renamed from: f */
    public void m67561f() {
        this.f4787i = null;
        this.f4785g = -2.14748365E9f;
        this.f4786h = 2.14748365E9f;
    }

    /* renamed from: a */
    public void m67566a(C2535f fVar) {
        boolean z = this.f4787i == null;
        this.f4787i = fVar;
        if (z) {
            m67567a((int) Math.max(this.f4785g, fVar.m67484e()), (int) Math.min(this.f4786h, fVar.m67483f()));
        } else {
            m67567a((int) fVar.m67484e(), (int) fVar.m67483f());
        }
        m67568a((int) this.f4783e);
        this.f4782d = System.nanoTime();
    }

    /* renamed from: a */
    public void m67568a(int i) {
        float f = i;
        if (this.f4783e != f) {
            this.f4783e = C2519e.m67536b(f, m67554m(), m67553n());
            this.f4782d = System.nanoTime();
            m67573c();
        }
    }

    /* renamed from: b */
    public void m67565b(int i) {
        m67567a(i, (int) this.f4786h);
    }

    /* renamed from: c */
    public void m67564c(int i) {
        m67567a((int) this.f4785g, i);
    }

    /* renamed from: a */
    public void m67567a(int i, int i2) {
        C2535f fVar = this.f4787i;
        float e = fVar == null ? Float.MIN_VALUE : fVar.m67484e();
        C2535f fVar2 = this.f4787i;
        float f = fVar2 == null ? Float.MAX_VALUE : fVar2.m67483f();
        float f2 = i;
        this.f4785g = C2519e.m67536b(f2, e, f);
        float f3 = i2;
        this.f4786h = C2519e.m67536b(f3, e, f);
        m67568a((int) C2519e.m67536b(this.f4783e, f2, f3));
    }

    /* renamed from: g */
    public void m67560g() {
        m67569a(-m67559h());
    }

    /* renamed from: a */
    public void m67569a(float f) {
        this.f4780b = f;
    }

    /* renamed from: h */
    public float m67559h() {
        return this.f4780b;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.f4781c) {
            this.f4781c = false;
            m67560g();
        }
    }

    /* renamed from: i */
    public void m67558i() {
        m67576a(m67549r());
        m67568a((int) (m67549r() ? m67553n() : m67554m()));
        this.f4782d = System.nanoTime();
        this.f4784f = 0;
        m67552o();
    }

    /* renamed from: j */
    public void m67557j() {
        m67551p();
        m67574b(m67549r());
    }

    /* renamed from: k */
    public void m67556k() {
        m67551p();
    }

    /* renamed from: l */
    public void m67555l() {
        m67552o();
        this.f4782d = System.nanoTime();
        if (m67549r() && m67562e() == m67554m()) {
            this.f4783e = m67553n();
        } else if (!m67549r() && m67562e() == m67553n()) {
            this.f4783e = m67554m();
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        m67575b();
        m67551p();
    }

    /* renamed from: r */
    private boolean m67549r() {
        return m67559h() < 0.0f;
    }

    /* renamed from: m */
    public float m67554m() {
        C2535f fVar = this.f4787i;
        if (fVar == null) {
            return 0.0f;
        }
        float f = this.f4785g;
        return f == -2.14748365E9f ? fVar.m67484e() : f;
    }

    /* renamed from: n */
    public float m67553n() {
        C2535f fVar = this.f4787i;
        if (fVar == null) {
            return 0.0f;
        }
        float f = this.f4786h;
        return f == 2.14748365E9f ? fVar.m67483f() : f;
    }

    /* renamed from: o */
    protected void m67552o() {
        m67551p();
        Choreographer.getInstance().postFrameCallback(this);
        this.f4779a = true;
    }

    /* renamed from: p */
    protected void m67551p() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.f4779a = false;
    }

    /* renamed from: s */
    private void m67548s() {
        if (this.f4787i != null) {
            float f = this.f4783e;
            if (f < this.f4785g || f > this.f4786h) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f4785g), Float.valueOf(this.f4786h), Float.valueOf(this.f4783e)));
            }
        }
    }
}
