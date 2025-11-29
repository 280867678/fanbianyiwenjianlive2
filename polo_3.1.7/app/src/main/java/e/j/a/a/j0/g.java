package e.j.a.a.j0;

import android.support.annotation.Nullable;
import e.j.a.a.j0.e;
import e.j.a.a.j0.f;
import java.lang.Exception;
import java.util.ArrayDeque;

/* compiled from: SimpleDecoder.java */
/* loaded from: classes.dex */
public abstract class g<I extends e, O extends f, E extends Exception> implements c<I, O, E> {

    /* renamed from: a  reason: collision with root package name */
    public final Thread f9101a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f9102b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayDeque<I> f9103c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque<O> f9104d = new ArrayDeque<>();

    /* renamed from: e  reason: collision with root package name */
    public final I[] f9105e;

    /* renamed from: f  reason: collision with root package name */
    public final O[] f9106f;

    /* renamed from: g  reason: collision with root package name */
    public int f9107g;

    /* renamed from: h  reason: collision with root package name */
    public int f9108h;

    /* renamed from: i  reason: collision with root package name */
    public I f9109i;
    public E j;
    public boolean k;
    public boolean l;
    public int m;

    /* compiled from: SimpleDecoder.java */
    /* loaded from: classes.dex */
    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            g.this.i();
        }
    }

    public g(I[] iArr, O[] oArr) {
        this.f9105e = iArr;
        this.f9107g = iArr.length;
        for (int i2 = 0; i2 < this.f9107g; i2++) {
            this.f9105e[i2] = d();
        }
        this.f9106f = oArr;
        this.f9108h = oArr.length;
        for (int i3 = 0; i3 < this.f9108h; i3++) {
            this.f9106f[i3] = e();
        }
        this.f9101a = new a();
        this.f9101a.start();
    }

    @Nullable
    public abstract E a(I i2, O o, boolean z);

    public abstract E a(Throwable th);

    public final boolean c() {
        return !this.f9103c.isEmpty() && this.f9108h > 0;
    }

    public abstract I d();

    public abstract O e();

    public final boolean f() throws InterruptedException {
        synchronized (this.f9102b) {
            while (!this.l && !c()) {
                this.f9102b.wait();
            }
            if (this.l) {
                return false;
            }
            I removeFirst = this.f9103c.removeFirst();
            O[] oArr = this.f9106f;
            int i2 = this.f9108h - 1;
            this.f9108h = i2;
            O o = oArr[i2];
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
                } catch (OutOfMemoryError e2) {
                    this.j = a((Throwable) e2);
                } catch (RuntimeException e3) {
                    this.j = a((Throwable) e3);
                }
                if (this.j != null) {
                    synchronized (this.f9102b) {
                    }
                    return false;
                }
            }
            synchronized (this.f9102b) {
                if (this.k) {
                    o.f();
                } else if (o.c()) {
                    this.m++;
                    o.f();
                } else {
                    o.f9100d = this.m;
                    this.m = 0;
                    this.f9104d.addLast(o);
                }
                b((g<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    @Override // e.j.a.a.j0.c
    public final void flush() {
        synchronized (this.f9102b) {
            this.k = true;
            this.m = 0;
            if (this.f9109i != null) {
                b((g<I, O, E>) this.f9109i);
                this.f9109i = null;
            }
            while (!this.f9103c.isEmpty()) {
                b((g<I, O, E>) this.f9103c.removeFirst());
            }
            while (!this.f9104d.isEmpty()) {
                this.f9104d.removeFirst().f();
            }
        }
    }

    public final void g() {
        if (c()) {
            this.f9102b.notify();
        }
    }

    public final void h() throws Exception {
        E e2 = this.j;
        if (e2 != null) {
            throw e2;
        }
    }

    public final void i() {
        do {
            try {
            } catch (InterruptedException e2) {
                throw new IllegalStateException(e2);
            }
        } while (f());
    }

    @Override // e.j.a.a.j0.c
    public void release() {
        synchronized (this.f9102b) {
            this.l = true;
            this.f9102b.notify();
        }
        try {
            this.f9101a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e.j.a.a.j0.c
    public /* bridge */ /* synthetic */ void a(Object obj) throws Exception {
        a((g<I, O, E>) ((e) obj));
    }

    @Override // e.j.a.a.j0.c
    public final I b() throws Exception {
        I i2;
        I i3;
        synchronized (this.f9102b) {
            h();
            e.j.a.a.w0.e.b(this.f9109i == null);
            if (this.f9107g == 0) {
                i2 = null;
            } else {
                I[] iArr = this.f9105e;
                int i4 = this.f9107g - 1;
                this.f9107g = i4;
                i2 = iArr[i4];
            }
            this.f9109i = i2;
            i3 = this.f9109i;
        }
        return i3;
    }

    public final void a(int i2) {
        e.j.a.a.w0.e.b(this.f9107g == this.f9105e.length);
        for (I i3 : this.f9105e) {
            i3.g(i2);
        }
    }

    public final void a(I i2) throws Exception {
        synchronized (this.f9102b) {
            h();
            e.j.a.a.w0.e.a(i2 == this.f9109i);
            this.f9103c.addLast(i2);
            g();
            this.f9109i = null;
        }
    }

    public final void b(I i2) {
        i2.b();
        I[] iArr = this.f9105e;
        int i3 = this.f9107g;
        this.f9107g = i3 + 1;
        iArr[i3] = i2;
    }

    public final void b(O o) {
        o.b();
        O[] oArr = this.f9106f;
        int i2 = this.f9108h;
        this.f9108h = i2 + 1;
        oArr[i2] = o;
    }

    @Override // e.j.a.a.j0.c
    public final O a() throws Exception {
        synchronized (this.f9102b) {
            h();
            if (this.f9104d.isEmpty()) {
                return null;
            }
            return this.f9104d.removeFirst();
        }
    }

    public void a(O o) {
        synchronized (this.f9102b) {
            b((g<I, O, E>) o);
            g();
        }
    }
}
