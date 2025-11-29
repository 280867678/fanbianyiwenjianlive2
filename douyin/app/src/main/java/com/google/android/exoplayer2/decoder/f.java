package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.e;
import java.lang.Exception;
import java.util.ArrayDeque;

/* compiled from: SimpleDecoder.java */
/* loaded from: classes.dex */
public abstract class f<I extends DecoderInputBuffer, O extends e, E extends Exception> implements c<I, O, E> {

    /* renamed from: a  reason: collision with root package name */
    private final Thread f4565a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f4566b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayDeque<I> f4567c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    private final ArrayDeque<O> f4568d = new ArrayDeque<>();
    private final I[] e;
    private final O[] f;
    private int g;
    private int h;
    private I i;
    private E j;
    private boolean k;
    private boolean l;
    private int m;

    /* compiled from: SimpleDecoder.java */
    /* loaded from: classes.dex */
    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            f.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f(I[] iArr, O[] oArr) {
        this.e = iArr;
        this.g = iArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = c();
        }
        this.f = oArr;
        this.h = oArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = d();
        }
        this.f4565a = new a();
        this.f4565a.start();
    }

    private boolean e() {
        return !this.f4567c.isEmpty() && this.h > 0;
    }

    private boolean f() throws InterruptedException {
        synchronized (this.f4566b) {
            while (!this.l && !e()) {
                this.f4566b.wait();
            }
            if (this.l) {
                return false;
            }
            I removeFirst = this.f4567c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (removeFirst.g()) {
                o.b(4);
            } else {
                if (removeFirst.f()) {
                    o.b(Integer.MIN_VALUE);
                }
                try {
                    this.j = a(removeFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.j = a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.j = a((Throwable) e2);
                }
                if (this.j != null) {
                    synchronized (this.f4566b) {
                    }
                    return false;
                }
            }
            synchronized (this.f4566b) {
                if (this.k) {
                    b((f<I, O, E>) o);
                } else if (o.f()) {
                    this.m++;
                    b((f<I, O, E>) o);
                } else {
                    o.q0 = this.m;
                    this.m = 0;
                    this.f4568d.addLast(o);
                }
                b((f<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    private void g() {
        if (e()) {
            this.f4566b.notify();
        }
    }

    private void h() throws Exception {
        E e = this.j;
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (f());
    }

    protected abstract E a(I i, O o, boolean z);

    protected abstract E a(Throwable th);

    protected abstract I c();

    protected abstract O d();

    @Override // com.google.android.exoplayer2.decoder.c
    public final void flush() {
        synchronized (this.f4566b) {
            this.k = true;
            this.m = 0;
            if (this.i != null) {
                b((f<I, O, E>) this.i);
                this.i = null;
            }
            while (!this.f4567c.isEmpty()) {
                b((f<I, O, E>) this.f4567c.removeFirst());
            }
            while (!this.f4568d.isEmpty()) {
                b((f<I, O, E>) this.f4568d.removeFirst());
            }
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public void release() {
        synchronized (this.f4566b) {
            this.l = true;
            this.f4566b.notify();
        }
        try {
            this.f4565a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final I b() throws Exception {
        I i;
        I i2;
        synchronized (this.f4566b) {
            h();
            com.google.android.exoplayer2.util.a.b(this.i == null);
            if (this.g == 0) {
                i = null;
            } else {
                I[] iArr = this.e;
                int i3 = this.g - 1;
                this.g = i3;
                i = iArr[i3];
            }
            this.i = i;
            i2 = this.i;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.decoder.c
    public /* bridge */ /* synthetic */ void a(Object obj) throws Exception {
        a((f<I, O, E>) ((DecoderInputBuffer) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i) {
        com.google.android.exoplayer2.util.a.b(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.f(i);
        }
    }

    public final void a(I i) throws Exception {
        synchronized (this.f4566b) {
            h();
            com.google.android.exoplayer2.util.a.a(i == this.i);
            this.f4567c.addLast(i);
            g();
            this.i = null;
        }
    }

    private void b(I i) {
        i.b();
        I[] iArr = this.e;
        int i2 = this.g;
        this.g = i2 + 1;
        iArr[i2] = i;
    }

    private void b(O o) {
        o.b();
        O[] oArr = this.f;
        int i = this.h;
        this.h = i + 1;
        oArr[i] = o;
    }

    @Override // com.google.android.exoplayer2.decoder.c
    public final O a() throws Exception {
        synchronized (this.f4566b) {
            h();
            if (this.f4568d.isEmpty()) {
                return null;
            }
            return this.f4568d.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(O o) {
        synchronized (this.f4566b) {
            b((f<I, O, E>) o);
            g();
        }
    }
}
