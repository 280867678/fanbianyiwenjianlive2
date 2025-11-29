package p063c.p120j.p121a.p122a.p126e2;

import java.util.ArrayDeque;
import p063c.p120j.p121a.p122a.p126e2.AbstractC1793h;
import p063c.p120j.p121a.p122a.p126e2.C1789e;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.e2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1795i<I extends C1790f, O extends AbstractC1793h, E extends C1789e> implements AbstractC1787c<I, O, E> {

    /* renamed from: a */
    private final Thread f7772a;

    /* renamed from: b */
    private final Object f7773b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f7774c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f7775d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f7776e;

    /* renamed from: f */
    private final O[] f7777f;

    /* renamed from: g */
    private int f7778g;

    /* renamed from: h */
    private int f7779h;

    /* renamed from: i */
    private I f7780i;

    /* renamed from: j */
    private E f7781j;

    /* renamed from: k */
    private boolean f7782k;

    /* renamed from: l */
    private boolean f7783l;

    /* renamed from: m */
    private int f7784m;

    /* renamed from: c.j.a.a.e2.i$a */
    /* loaded from: classes.dex */
    class C1796a extends Thread {
        C1796a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC1795i.this.m20821t();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1795i(I[] iArr, O[] oArr) {
        this.f7776e = iArr;
        this.f7778g = iArr.length;
        for (int i = 0; i < this.f7778g; i++) {
            this.f7776e[i] = mo19130g();
        }
        this.f7777f = oArr;
        this.f7779h = oArr.length;
        for (int i2 = 0; i2 < this.f7779h; i2++) {
            this.f7777f[i2] = mo19129h();
        }
        C1796a c1796a = new C1796a("ExoPlayer:SimpleDecoder");
        this.f7772a = c1796a;
        c1796a.start();
    }

    /* renamed from: f */
    private boolean m20831f() {
        return !this.f7774c.isEmpty() && this.f7779h > 0;
    }

    /* renamed from: k */
    private boolean m20830k() {
        E mo19128i;
        synchronized (this.f7773b) {
            while (!this.f7783l && !m20831f()) {
                this.f7773b.wait();
            }
            if (this.f7783l) {
                return false;
            }
            I removeFirst = this.f7774c.removeFirst();
            O[] oArr = this.f7777f;
            int i = this.f7779h - 1;
            this.f7779h = i;
            O o = oArr[i];
            boolean z = this.f7782k;
            this.f7782k = false;
            if (removeFirst.m20850k()) {
                o.m20855e(4);
            } else {
                if (removeFirst.m20851j()) {
                    o.m20855e(Integer.MIN_VALUE);
                }
                try {
                    mo19128i = mo19127j(removeFirst, o, z);
                } catch (OutOfMemoryError | RuntimeException e) {
                    mo19128i = mo19128i(e);
                }
                if (mo19128i != null) {
                    synchronized (this.f7773b) {
                        this.f7781j = mo19128i;
                    }
                    return false;
                }
            }
            synchronized (this.f7773b) {
                if (!this.f7782k) {
                    if (o.m20851j()) {
                        this.f7784m++;
                    } else {
                        o.f7771c = this.f7784m;
                        this.f7784m = 0;
                        this.f7775d.addLast(o);
                        m20824q(removeFirst);
                    }
                }
                o.mo11733n();
                m20824q(removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private void m20827n() {
        if (m20831f()) {
            this.f7773b.notify();
        }
    }

    /* renamed from: o */
    private void m20826o() {
        E e = this.f7781j;
        if (e == null) {
            return;
        }
        throw e;
    }

    /* renamed from: q */
    private void m20824q(I i) {
        i.mo19120f();
        I[] iArr = this.f7776e;
        int i2 = this.f7778g;
        this.f7778g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: s */
    private void m20822s(O o) {
        o.mo19120f();
        O[] oArr = this.f7777f;
        int i = this.f7779h;
        this.f7779h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m20821t() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m20830k());
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public final void flush() {
        synchronized (this.f7773b) {
            this.f7782k = true;
            this.f7784m = 0;
            I i = this.f7780i;
            if (i != null) {
                m20824q(i);
                this.f7780i = null;
            }
            while (!this.f7774c.isEmpty()) {
                m20824q(this.f7774c.removeFirst());
            }
            while (!this.f7775d.isEmpty()) {
                this.f7775d.removeFirst().mo11733n();
            }
        }
    }

    /* renamed from: g */
    protected abstract I mo19130g();

    /* renamed from: h */
    protected abstract O mo19129h();

    /* renamed from: i */
    protected abstract E mo19128i(Throwable th);

    /* renamed from: j */
    protected abstract E mo19127j(I i, O o, boolean z);

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: l */
    public final I mo19026c() {
        I i;
        synchronized (this.f7773b) {
            m20826o();
            C2469f.m18566f(this.f7780i == null);
            int i2 = this.f7778g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.f7776e;
                int i3 = i2 - 1;
                this.f7778g = i3;
                i = iArr[i3];
            }
            this.f7780i = i;
        }
        return i;
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: m */
    public final O mo19027b() {
        synchronized (this.f7773b) {
            m20826o();
            if (this.f7775d.isEmpty()) {
                return null;
            }
            return this.f7775d.removeFirst();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: p */
    public final void mo19025d(I i) {
        synchronized (this.f7773b) {
            m20826o();
            C2469f.m18571a(i == this.f7780i);
            this.f7774c.addLast(i);
            m20827n();
            this.f7780i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void m20823r(O o) {
        synchronized (this.f7773b) {
            m20822s(o);
            m20827n();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void release() {
        synchronized (this.f7773b) {
            this.f7783l = true;
            this.f7773b.notify();
        }
        try {
            this.f7772a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final void m20820u(int i) {
        C2469f.m18566f(this.f7778g == this.f7776e.length);
        for (I i2 : this.f7776e) {
            i2.m20838o(i);
        }
    }
}
