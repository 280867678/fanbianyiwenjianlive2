package p063c.p118i.p119a.p120a.p124e2;

import java.util.ArrayDeque;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1769h;
import p063c.p118i.p119a.p120a.p124e2.C1765e;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.e2.i */
/* loaded from: classes.dex */
public abstract class AbstractC1771i<I extends C1766f, O extends AbstractC1769h, E extends C1765e> implements AbstractC1763c<I, O, E> {

    /* renamed from: a */
    private final Thread f7744a;

    /* renamed from: b */
    private final Object f7745b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f7746c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f7747d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f7748e;

    /* renamed from: f */
    private final O[] f7749f;

    /* renamed from: g */
    private int f7750g;

    /* renamed from: h */
    private int f7751h;

    /* renamed from: i */
    private I f7752i;

    /* renamed from: j */
    private E f7753j;

    /* renamed from: k */
    private boolean f7754k;

    /* renamed from: l */
    private boolean f7755l;

    /* renamed from: m */
    private int f7756m;

    /* renamed from: c.i.a.a.e2.i$a */
    /* loaded from: classes.dex */
    class C1772a extends Thread {
        C1772a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC1771i.this.m19814t();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC1771i(I[] iArr, O[] oArr) {
        this.f7748e = iArr;
        this.f7750g = iArr.length;
        for (int i = 0; i < this.f7750g; i++) {
            this.f7748e[i] = mo18123g();
        }
        this.f7749f = oArr;
        this.f7751h = oArr.length;
        for (int i2 = 0; i2 < this.f7751h; i2++) {
            this.f7749f[i2] = mo18122h();
        }
        C1772a c1772a = new C1772a("ExoPlayer:SimpleDecoder");
        this.f7744a = c1772a;
        c1772a.start();
    }

    /* renamed from: f */
    private boolean m19824f() {
        return !this.f7746c.isEmpty() && this.f7751h > 0;
    }

    /* renamed from: k */
    private boolean m19823k() {
        E mo18121i;
        synchronized (this.f7745b) {
            while (!this.f7755l && !m19824f()) {
                this.f7745b.wait();
            }
            if (this.f7755l) {
                return false;
            }
            I removeFirst = this.f7746c.removeFirst();
            O[] oArr = this.f7749f;
            int i = this.f7751h - 1;
            this.f7751h = i;
            O o = oArr[i];
            boolean z = this.f7754k;
            this.f7754k = false;
            if (removeFirst.m19843k()) {
                o.m19848e(4);
            } else {
                if (removeFirst.m19844j()) {
                    o.m19848e(Integer.MIN_VALUE);
                }
                try {
                    mo18121i = mo18120j(removeFirst, o, z);
                } catch (OutOfMemoryError | RuntimeException e) {
                    mo18121i = mo18121i(e);
                }
                if (mo18121i != null) {
                    synchronized (this.f7745b) {
                        this.f7753j = mo18121i;
                    }
                    return false;
                }
            }
            synchronized (this.f7745b) {
                if (!this.f7754k) {
                    if (o.m19844j()) {
                        this.f7756m++;
                    } else {
                        o.f7743c = this.f7756m;
                        this.f7756m = 0;
                        this.f7747d.addLast(o);
                        m19817q(removeFirst);
                    }
                }
                o.mo10823n();
                m19817q(removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private void m19820n() {
        if (m19824f()) {
            this.f7745b.notify();
        }
    }

    /* renamed from: o */
    private void m19819o() {
        E e = this.f7753j;
        if (e == null) {
            return;
        }
        throw e;
    }

    /* renamed from: q */
    private void m19817q(I i) {
        i.mo18113f();
        I[] iArr = this.f7748e;
        int i2 = this.f7750g;
        this.f7750g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: s */
    private void m19815s(O o) {
        o.mo18113f();
        O[] oArr = this.f7749f;
        int i = this.f7751h;
        this.f7751h = i + 1;
        oArr[i] = o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m19814t() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m19823k());
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public final void flush() {
        synchronized (this.f7745b) {
            this.f7754k = true;
            this.f7756m = 0;
            I i = this.f7752i;
            if (i != null) {
                m19817q(i);
                this.f7752i = null;
            }
            while (!this.f7746c.isEmpty()) {
                m19817q(this.f7746c.removeFirst());
            }
            while (!this.f7747d.isEmpty()) {
                this.f7747d.removeFirst().mo10823n();
            }
        }
    }

    /* renamed from: g */
    protected abstract I mo18123g();

    /* renamed from: h */
    protected abstract O mo18122h();

    /* renamed from: i */
    protected abstract E mo18121i(Throwable th);

    /* renamed from: j */
    protected abstract E mo18120j(I i, O o, boolean z);

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: l */
    public final I mo18019c() {
        I i;
        synchronized (this.f7745b) {
            m19819o();
            C2445f.m17559f(this.f7752i == null);
            int i2 = this.f7750g;
            if (i2 == 0) {
                i = null;
            } else {
                I[] iArr = this.f7748e;
                int i3 = i2 - 1;
                this.f7750g = i3;
                i = iArr[i3];
            }
            this.f7752i = i;
        }
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: m */
    public final O mo18020b() {
        synchronized (this.f7745b) {
            m19819o();
            if (this.f7747d.isEmpty()) {
                return null;
            }
            return this.f7747d.removeFirst();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: p */
    public final void mo18018d(I i) {
        synchronized (this.f7745b) {
            m19819o();
            C2445f.m17564a(i == this.f7752i);
            this.f7746c.addLast(i);
            m19820n();
            this.f7752i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: r */
    public void m19816r(O o) {
        synchronized (this.f7745b) {
            m19815s(o);
            m19820n();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void release() {
        synchronized (this.f7745b) {
            this.f7755l = true;
            this.f7745b.notify();
        }
        try {
            this.f7744a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public final void m19813u(int i) {
        C2445f.m17559f(this.f7750g == this.f7748e.length);
        for (I i2 : this.f7748e) {
            i2.m19831o(i);
        }
    }
}
