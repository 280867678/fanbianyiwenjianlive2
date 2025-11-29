package p063c.p118i.p119a.p120a.p124e2;

import java.util.ArrayDeque;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1751h;
import p063c.p118i.p119a.p120a.p124e2.C1747e;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.e2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1753i<I extends C1748f, O extends AbstractC1751h, E extends C1747e> implements AbstractC1745c<I, O, E> {

    /* renamed from: a */
    private final Thread f7738a;

    /* renamed from: b */
    private final Object f7739b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f7740c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f7741d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f7742e;

    /* renamed from: f */
    private final O[] f7743f;

    /* renamed from: g */
    private int f7744g;

    /* renamed from: h */
    private int f7745h;

    /* renamed from: i */
    private I f7746i;

    /* renamed from: j */
    private E f7747j;

    /* renamed from: k */
    private boolean f7748k;

    /* renamed from: l */
    private boolean f7749l;

    /* renamed from: m */
    private int f7750m;

    /* renamed from: c.i.a.a.e2.i$a */
    /* loaded from: classes.dex */
    class C1754a extends Thread {
        C1754a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC1753i.this.m8482t();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1753i(I[] iArr, O[] oArr) {
        this.f7742e = iArr;
        this.f7744g = iArr.length;
        for (int i = 0; i < this.f7744g; i++) {
            this.f7742e[i] = mo7404g();
        }
        this.f7743f = oArr;
        this.f7745h = oArr.length;
        for (int i2 = 0; i2 < this.f7745h; i2++) {
            this.f7743f[i2] = mo7405h();
        }
        C1754a c1754a = new C1754a("ExoPlayer:SimpleDecoder");
        this.f7738a = c1754a;
        c1754a.start();
    }

    /* renamed from: f */
    private boolean m8476f() {
        return !this.f7740c.isEmpty() && this.f7745h > 0;
    }

    /* renamed from: k */
    private boolean m8477k() {
        E mo7406i;
        synchronized (this.f7739b) {
            while (!this.f7749l && !m8476f()) {
                this.f7739b.wait();
            }
            if (this.f7749l) {
                return false;
            }
            I removeFirst = this.f7740c.removeFirst();
            O[] oArr = this.f7743f;
            int i = this.f7745h - 1;
            this.f7745h = i;
            O o = oArr[i];
            boolean z = this.f7748k;
            this.f7748k = false;
            if (removeFirst.mo7382k()) {
                o.mo7376e(4);
            } else {
                if (removeFirst.mo7381j()) {
                    o.mo7376e(Integer.MIN_VALUE);
                }
                try {
                    mo7406i = mo7407j(removeFirst, o, z);
                } catch (OutOfMemoryError | RuntimeException e) {
                    mo7406i = mo7406i(e);
                }
                if (mo7406i != null) {
                    synchronized (this.f7739b) {
                        this.f7747j = mo7406i;
                    }
                    return false;
                }
            }
            synchronized (this.f7739b) {
                if (!this.f7748k) {
                    if (o.mo7381j()) {
                        this.f7750m++;
                    } else {
                        o.f7737c = this.f7750m;
                        this.f7750m = 0;
                        this.f7741d.addLast(o);
                        m8480q(removeFirst);
                    }
                }
                o.mo7402n();
                m8480q(removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private void m8478n() {
        if (m8476f()) {
            this.f7739b.notify();
        }
    }

    /* renamed from: o */
    private void m8479o() {
        E e = this.f7747j;
        if (e == null) {
            return;
        }
        throw e;
    }

    /* renamed from: q */
    private void m8480q(I i) {
        i.mo7377f();
        I[] iArr = this.f7742e;
        int i2 = this.f7744g;
        this.f7744g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: s */
    private void m8481s(O o) {
        o.mo7377f();
        O[] oArr = this.f7743f;
        int i = this.f7745h;
        this.f7745h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m8482t() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m8477k());
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public final void flush() {
        synchronized (this.f7739b) {
            this.f7748k = true;
            this.f7750m = 0;
            I i = this.f7746i;
            if (i != null) {
                m8480q(i);
                this.f7746i = null;
            }
            while (!this.f7740c.isEmpty()) {
                m8480q(this.f7740c.removeFirst());
            }
            while (!this.f7741d.isEmpty()) {
                this.f7741d.removeFirst().mo7402n();
            }
        }
    }

    /* renamed from: g */
    protected abstract I mo7404g();

    /* renamed from: h */
    protected abstract O mo7405h();

    /* renamed from: i */
    protected abstract E mo7406i(Throwable th);

    /* renamed from: j */
    protected abstract E mo7407j(I i, O o, boolean z);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: l */
    public final I mo7389c() {
        I i;
        synchronized (this.f7739b) {
            m8479o();
            C2427f.m11767f(this.f7746i == null);
            int i2 = this.f7744g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.f7742e;
                int i3 = i2 - 1;
                this.f7744g = i3;
                i = iArr[i3];
            }
            this.f7746i = i;
        }
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: m */
    public final O mo7388b() {
        synchronized (this.f7739b) {
            m8479o();
            if (this.f7741d.isEmpty()) {
                return null;
            }
            return this.f7741d.removeFirst();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: p */
    public final void mo7390d(I i) {
        synchronized (this.f7739b) {
            m8479o();
            C2427f.m11762a(i == this.f7746i);
            this.f7740c.addLast(i);
            m8478n();
            this.f7746i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void mo7411r(O o) {
        synchronized (this.f7739b) {
            m8481s(o);
            m8478n();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void release() {
        synchronized (this.f7739b) {
            this.f7749l = true;
            this.f7739b.notify();
        }
        try {
            this.f7738a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final void mo7412u(int i) {
        C2427f.m11767f(this.f7744g == this.f7742e.length);
        for (I i2 : this.f7742e) {
            i2.mo7395o(i);
        }
    }
}
