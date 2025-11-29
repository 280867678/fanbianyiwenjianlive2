package com.google.android.exoplayer2.p194c;

import com.google.android.exoplayer2.p194c.AbstractC6035f;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.C6808a;
import java.lang.Exception;
import java.util.ArrayDeque;

/* renamed from: com.google.android.exoplayer2.c.g */
/* loaded from: classes4.dex */
public abstract class AbstractC6036g<I extends C6033e, O extends AbstractC6035f, E extends Exception> implements AbstractC6031c<I, O, E> {

    /* renamed from: a */
    private final Thread f17830a;

    /* renamed from: b */
    private final Object f17831b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f17832c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f17833d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f17834e;

    /* renamed from: f */
    private final O[] f17835f;

    /* renamed from: g */
    private int f17836g;

    /* renamed from: h */
    private int f17837h;

    /* renamed from: i */
    private I f17838i;

    /* renamed from: j */
    private E f17839j;

    /* renamed from: k */
    private boolean f17840k;

    /* renamed from: l */
    private boolean f17841l;

    /* renamed from: m */
    private int f17842m;

    /* renamed from: a */
    protected abstract E mo48637a(I i, O o, boolean z);

    /* renamed from: a */
    protected abstract E mo48633a(Throwable th);

    /* renamed from: h */
    protected abstract I mo48631h();

    /* renamed from: i */
    protected abstract O mo48630i();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo48673a(Object obj) throws Exception {
        m50758a((AbstractC6036g<I, O, E>) ((C6033e) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6036g(I[] iArr, O[] oArr) {
        this.f17834e = iArr;
        this.f17836g = iArr.length;
        for (int i = 0; i < this.f17836g; i++) {
            this.f17834e[i] = mo48631h();
        }
        this.f17835f = oArr;
        this.f17837h = oArr.length;
        for (int i2 = 0; i2 < this.f17837h; i2++) {
            this.f17835f[i2] = mo48630i();
        }
        this.f17830a = new Thread() { // from class: com.google.android.exoplayer2.c.g.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                AbstractC6036g.this.m50750l();
            }
        };
        this.f17830a.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m50759a(int i) {
        C6808a.m47822b(this.f17836g == this.f17834e.length);
        for (I i2 : this.f17834e) {
            i2.m50764e(i);
        }
    }

    /* renamed from: f */
    public final I mo48672b() throws Exception {
        I i;
        I i2;
        synchronized (this.f17831b) {
            m50752j();
            C6808a.m47822b(this.f17838i == null);
            if (this.f17836g == 0) {
                i = null;
            } else {
                I[] iArr = this.f17834e;
                int i3 = this.f17836g - 1;
                this.f17836g = i3;
                i = iArr[i3];
            }
            this.f17838i = i;
            i2 = this.f17838i;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m50758a(I i) throws Exception {
        synchronized (this.f17831b) {
            m50752j();
            C6808a.m47824a(i == this.f17838i);
            this.f17832c.addLast(i);
            m50751k();
            this.f17838i = null;
        }
    }

    /* renamed from: g */
    public final O mo48670c() throws Exception {
        synchronized (this.f17831b) {
            m50752j();
            if (this.f17833d.isEmpty()) {
                return null;
            }
            return this.f17833d.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo48636a(O o) {
        synchronized (this.f17831b) {
            m50755b((AbstractC6036g<I, O, E>) o);
            m50751k();
        }
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: d */
    public final void mo48669d() {
        synchronized (this.f17831b) {
            this.f17840k = true;
            this.f17842m = 0;
            if (this.f17838i != null) {
                m50756b((AbstractC6036g<I, O, E>) this.f17838i);
                this.f17838i = null;
            }
            while (!this.f17832c.isEmpty()) {
                m50756b((AbstractC6036g<I, O, E>) this.f17832c.removeFirst());
            }
            while (!this.f17833d.isEmpty()) {
                m50755b((AbstractC6036g<I, O, E>) this.f17833d.removeFirst());
            }
        }
    }

    @Override // com.google.android.exoplayer2.p194c.AbstractC6031c
    /* renamed from: e */
    public void mo48668e() {
        synchronized (this.f17831b) {
            this.f17841l = true;
            this.f17831b.notify();
        }
        try {
            this.f17830a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: j */
    private void m50752j() throws Exception {
        E e = this.f17839j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: k */
    private void m50751k() {
        if (m50748n()) {
            this.f17831b.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m50750l() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m50749m());
    }

    /* renamed from: m */
    private boolean m50749m() throws InterruptedException {
        synchronized (this.f17831b) {
            while (!this.f17841l && !m50748n()) {
                this.f17831b.wait();
            }
            if (this.f17841l) {
                return false;
            }
            I removeFirst = this.f17832c.removeFirst();
            O[] oArr = this.f17835f;
            int i = this.f17837h - 1;
            this.f17837h = i;
            O o = oArr[i];
            boolean z = this.f17840k;
            this.f17840k = false;
            if (removeFirst.m50779c()) {
                o.m50780b(4);
            } else {
                if (removeFirst.m50774x_()) {
                    o.m50780b(Integer.MIN_VALUE);
                }
                try {
                    this.f17839j = mo48637a(removeFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.f17839j = mo48633a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.f17839j = mo48633a((Throwable) e2);
                }
                if (this.f17839j != null) {
                    synchronized (this.f17831b) {
                    }
                    return false;
                }
            }
            synchronized (this.f17831b) {
                if (this.f17840k) {
                    m50755b((AbstractC6036g<I, O, E>) o);
                } else if (o.m50774x_()) {
                    this.f17842m++;
                    m50755b((AbstractC6036g<I, O, E>) o);
                } else {
                    o.f17829b = this.f17842m;
                    this.f17842m = 0;
                    this.f17833d.addLast(o);
                }
                m50756b((AbstractC6036g<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private boolean m50748n() {
        return !this.f17832c.isEmpty() && this.f17837h > 0;
    }

    /* renamed from: b */
    private void m50756b(I i) {
        i.mo48456a();
        I[] iArr = this.f17834e;
        int i2 = this.f17836g;
        this.f17836g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: b */
    private void m50755b(O o) {
        o.mo48456a();
        O[] oArr = this.f17835f;
        int i = this.f17837h;
        this.f17837h = i + 1;
        oArr[i] = o;
    }
}
