package defpackage;

import defpackage.db;
import defpackage.eb;
import java.lang.Exception;
import java.util.ArrayDeque;

/* compiled from: SimpleDecoder.java */
/* renamed from: fb  reason: default package */
/* loaded from: classes.dex */
public abstract class fb<I extends db, O extends eb, E extends Exception> implements bb<I, O, E> {
    private final Thread a;
    private final Object b = new Object();
    private final ArrayDeque<I> c = new ArrayDeque<>();
    private final ArrayDeque<O> d = new ArrayDeque<>();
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
    /* renamed from: fb$a */
    /* loaded from: classes.dex */
    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            fb.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public fb(I[] iArr, O[] oArr) {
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
        this.a = new a();
        this.a.start();
    }

    private boolean e() {
        return !this.c.isEmpty() && this.h > 0;
    }

    private boolean f() throws InterruptedException {
        synchronized (this.b) {
            while (!this.l && !e()) {
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            I removeFirst = this.c.removeFirst();
            O[] oArr = this.f;
            int i = this.h - 1;
            this.h = i;
            O o = oArr[i];
            boolean z = this.k;
            this.k = false;
            if (removeFirst.d()) {
                o.b(4);
            } else {
                if (removeFirst.c()) {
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
                    synchronized (this.b) {
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    b((fb<I, O, E>) o);
                } else if (o.c()) {
                    this.m++;
                    b((fb<I, O, E>) o);
                } else {
                    o.c = this.m;
                    this.m = 0;
                    this.d.addLast(o);
                }
                b((fb<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    private void g() {
        if (e()) {
            this.b.notify();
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

    @Override // defpackage.bb
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            if (this.i != null) {
                b((fb<I, O, E>) this.i);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                b((fb<I, O, E>) this.c.removeFirst());
            }
            while (!this.d.isEmpty()) {
                b((fb<I, O, E>) this.d.removeFirst());
            }
        }
    }

    @Override // defpackage.bb
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // defpackage.bb
    public final I b() throws Exception {
        I i;
        I i2;
        synchronized (this.b) {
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
    @Override // defpackage.bb
    public /* bridge */ /* synthetic */ void a(Object obj) throws Exception {
        a((fb<I, O, E>) ((db) obj));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void a(int i) {
        com.google.android.exoplayer2.util.a.b(this.g == this.e.length);
        for (I i2 : this.e) {
            i2.f(i);
        }
    }

    public final void a(I i) throws Exception {
        synchronized (this.b) {
            h();
            com.google.android.exoplayer2.util.a.a(i == this.i);
            this.c.addLast(i);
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

    @Override // defpackage.bb
    public final O a() throws Exception {
        synchronized (this.b) {
            h();
            if (this.d.isEmpty()) {
                return null;
            }
            return this.d.removeFirst();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(O o) {
        synchronized (this.b) {
            b((fb<I, O, E>) o);
            g();
        }
    }
}
