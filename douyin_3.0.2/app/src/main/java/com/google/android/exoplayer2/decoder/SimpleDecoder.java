package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.OutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.Exception;
import java.util.ArrayDeque;

/* renamed from: com.google.android.exoplayer2.decoder.f */
/* loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends Exception> implements Decoder<I, O, E> {

    /* renamed from: a */
    private final Thread f13696a;

    /* renamed from: b */
    private final Object f13697b = new Object();

    /* renamed from: c */
    private final ArrayDeque<I> f13698c = new ArrayDeque<>();

    /* renamed from: d */
    private final ArrayDeque<O> f13699d = new ArrayDeque<>();

    /* renamed from: e */
    private final I[] f13700e;

    /* renamed from: f */
    private final O[] f13701f;

    /* renamed from: g */
    private int f13702g;

    /* renamed from: h */
    private int f13703h;

    /* renamed from: i */
    private I f13704i;

    /* renamed from: j */
    private E f13705j;

    /* renamed from: k */
    private boolean f13706k;

    /* renamed from: l */
    private boolean f13707l;

    /* renamed from: m */
    private int f13708m;

    /* renamed from: a */
    protected abstract E mo21322a(I i, O o, boolean z);

    /* renamed from: a */
    protected abstract E mo21318a(Throwable th);

    /* renamed from: h */
    protected abstract I mo21316h();

    /* renamed from: i */
    protected abstract O mo21315i();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo21239a(Object obj) throws Exception {
        m23395a((SimpleDecoder<I, O, E>) ((DecoderInputBuffer) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.f13700e = iArr;
        this.f13702g = iArr.length;
        for (int i = 0; i < this.f13702g; i++) {
            this.f13700e[i] = mo21316h();
        }
        this.f13701f = oArr;
        this.f13703h = oArr.length;
        for (int i2 = 0; i2 < this.f13703h; i2++) {
            this.f13701f[i2] = mo21315i();
        }
        this.f13696a = new Thread() { // from class: com.google.android.exoplayer2.decoder.f.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                SimpleDecoder.this.m23387l();
            }
        };
        this.f13696a.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final void m23396a(int i) {
        Assertions.m20400b(this.f13702g == this.f13700e.length);
        for (I i2 : this.f13700e) {
            i2.m23416e(i);
        }
    }

    /* renamed from: f */
    public final I mo21238b() throws Exception {
        I i;
        I i2;
        synchronized (this.f13697b) {
            m23389j();
            Assertions.m20400b(this.f13704i == null);
            if (this.f13702g == 0) {
                i = null;
            } else {
                I[] iArr = this.f13700e;
                int i3 = this.f13702g - 1;
                this.f13702g = i3;
                i = iArr[i3];
            }
            this.f13704i = i;
            i2 = this.f13704i;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m23395a(I i) throws Exception {
        synchronized (this.f13697b) {
            m23389j();
            Assertions.m20402a(i == this.f13704i);
            this.f13698c.addLast(i);
            m23388k();
            this.f13704i = null;
        }
    }

    /* renamed from: g */
    public final O mo21236c() throws Exception {
        synchronized (this.f13697b) {
            m23389j();
            if (this.f13699d.isEmpty()) {
                return null;
            }
            return this.f13699d.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo21321a(O o) {
        synchronized (this.f13697b) {
            m23392b((SimpleDecoder<I, O, E>) o);
            m23388k();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: d */
    public final void mo21235d() {
        synchronized (this.f13697b) {
            this.f13706k = true;
            this.f13708m = 0;
            if (this.f13704i != null) {
                m23393b((SimpleDecoder<I, O, E>) this.f13704i);
                this.f13704i = null;
            }
            while (!this.f13698c.isEmpty()) {
                m23393b((SimpleDecoder<I, O, E>) this.f13698c.removeFirst());
            }
            while (!this.f13699d.isEmpty()) {
                m23392b((SimpleDecoder<I, O, E>) this.f13699d.removeFirst());
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.Decoder
    /* renamed from: e */
    public void mo21234e() {
        synchronized (this.f13697b) {
            this.f13707l = true;
            this.f13697b.notify();
        }
        try {
            this.f13696a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: j */
    private void m23389j() throws Exception {
        E e = this.f13705j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: k */
    private void m23388k() {
        if (m23385n()) {
            this.f13697b.notify();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m23387l() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m23386m());
    }

    /* renamed from: m */
    private boolean m23386m() throws InterruptedException {
        synchronized (this.f13697b) {
            while (!this.f13707l && !m23385n()) {
                this.f13697b.wait();
            }
            if (this.f13707l) {
                return false;
            }
            I removeFirst = this.f13698c.removeFirst();
            O[] oArr = this.f13701f;
            int i = this.f13703h - 1;
            this.f13703h = i;
            O o = oArr[i];
            boolean z = this.f13706k;
            this.f13706k = false;
            if (removeFirst.m23409c()) {
                o.m23411b(4);
            } else {
                if (removeFirst.m23405k_()) {
                    o.m23411b(Integer.MIN_VALUE);
                }
                try {
                    this.f13705j = mo21322a(removeFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.f13705j = mo21318a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.f13705j = mo21318a((Throwable) e2);
                }
                if (this.f13705j != null) {
                    synchronized (this.f13697b) {
                    }
                    return false;
                }
            }
            synchronized (this.f13697b) {
                if (this.f13706k) {
                    m23392b((SimpleDecoder<I, O, E>) o);
                } else if (o.m23405k_()) {
                    this.f13708m++;
                    m23392b((SimpleDecoder<I, O, E>) o);
                } else {
                    o.f13695b = this.f13708m;
                    this.f13708m = 0;
                    this.f13699d.addLast(o);
                }
                m23393b((SimpleDecoder<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    /* renamed from: n */
    private boolean m23385n() {
        return !this.f13698c.isEmpty() && this.f13703h > 0;
    }

    /* renamed from: b */
    private void m23393b(I i) {
        i.mo21176a();
        I[] iArr = this.f13700e;
        int i2 = this.f13702g;
        this.f13702g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: b */
    private void m23392b(O o) {
        o.mo21176a();
        O[] oArr = this.f13701f;
        int i = this.f13703h;
        this.f13703h = i + 1;
        oArr[i] = o;
    }
}
