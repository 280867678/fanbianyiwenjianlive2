package p067e.p170j.p171a.p172a.p175j0;

import android.support.annotation.Nullable;
import java.lang.Exception;
import java.util.ArrayDeque;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p175j0.OutputBuffer;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.j0.g */
/* loaded from: classes.dex */
public abstract class SimpleDecoder<I extends DecoderInputBuffer, O extends OutputBuffer, E extends Exception> implements Decoder<I, O, E> {

    /* renamed from: a */
    public final Thread f13673a;

    /* renamed from: b */
    public final Object f13674b = new Object();

    /* renamed from: c */
    public final ArrayDeque<I> f13675c = new ArrayDeque<>();

    /* renamed from: d */
    public final ArrayDeque<O> f13676d = new ArrayDeque<>();

    /* renamed from: e */
    public final I[] f13677e;

    /* renamed from: f */
    public final O[] f13678f;

    /* renamed from: g */
    public int f13679g;

    /* renamed from: h */
    public int f13680h;

    /* renamed from: i */
    public I f13681i;

    /* renamed from: j */
    public E f13682j;

    /* renamed from: k */
    public boolean f13683k;

    /* renamed from: l */
    public boolean f13684l;

    /* renamed from: m */
    public int f13685m;

    /* compiled from: SimpleDecoder.java */
    /* renamed from: e.j.a.a.j0.g$a */
    /* loaded from: classes.dex */
    public class C4380a extends Thread {
        public C4380a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SimpleDecoder.this.m8494i();
        }
    }

    public SimpleDecoder(I[] iArr, O[] oArr) {
        this.f13677e = iArr;
        this.f13679g = iArr.length;
        for (int i = 0; i < this.f13679g; i++) {
            this.f13677e[i] = mo6967d();
        }
        this.f13678f = oArr;
        this.f13680h = oArr.length;
        for (int i2 = 0; i2 < this.f13680h; i2++) {
            this.f13678f[i2] = mo6966e();
        }
        this.f13673a = new C4380a();
        this.f13673a.start();
    }

    @Nullable
    /* renamed from: a */
    public abstract E mo6971a(I i, O o, boolean z);

    /* renamed from: a */
    public abstract E mo6968a(Throwable th);

    /* renamed from: c */
    public final boolean m8498c() {
        return !this.f13675c.isEmpty() && this.f13680h > 0;
    }

    /* renamed from: d */
    public abstract I mo6967d();

    /* renamed from: e */
    public abstract O mo6966e();

    /* renamed from: f */
    public final boolean m8497f() throws InterruptedException {
        synchronized (this.f13674b) {
            while (!this.f13684l && !m8498c()) {
                this.f13674b.wait();
            }
            if (this.f13684l) {
                return false;
            }
            I removeFirst = this.f13675c.removeFirst();
            O[] oArr = this.f13678f;
            int i = this.f13680h - 1;
            this.f13680h = i;
            O o = oArr[i];
            boolean z = this.f13683k;
            this.f13683k = false;
            if (removeFirst.m8521d()) {
                o.m8524b(4);
            } else {
                if (removeFirst.m8523c()) {
                    o.m8524b(Integer.MIN_VALUE);
                }
                try {
                    this.f13682j = mo6971a(removeFirst, o, z);
                } catch (OutOfMemoryError e) {
                    this.f13682j = mo6968a((Throwable) e);
                } catch (RuntimeException e2) {
                    this.f13682j = mo6968a((Throwable) e2);
                }
                if (this.f13682j != null) {
                    synchronized (this.f13674b) {
                    }
                    return false;
                }
            }
            synchronized (this.f13674b) {
                if (this.f13683k) {
                    o.mo6872f();
                } else if (o.m8523c()) {
                    this.f13685m++;
                    o.mo6872f();
                } else {
                    o.f13672d = this.f13685m;
                    this.f13685m = 0;
                    this.f13676d.addLast(o);
                }
                m8500b((SimpleDecoder<I, O, E>) removeFirst);
            }
            return true;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    public final void flush() {
        synchronized (this.f13674b) {
            this.f13683k = true;
            this.f13685m = 0;
            if (this.f13681i != null) {
                m8500b((SimpleDecoder<I, O, E>) this.f13681i);
                this.f13681i = null;
            }
            while (!this.f13675c.isEmpty()) {
                m8500b((SimpleDecoder<I, O, E>) this.f13675c.removeFirst());
            }
            while (!this.f13676d.isEmpty()) {
                this.f13676d.removeFirst().mo6872f();
            }
        }
    }

    /* renamed from: g */
    public final void m8496g() {
        if (m8498c()) {
            this.f13674b.notify();
        }
    }

    /* renamed from: h */
    public final void m8495h() throws Exception {
        E e = this.f13682j;
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: i */
    public final void m8494i() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (m8497f());
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    public void release() {
        synchronized (this.f13674b) {
            this.f13684l = true;
            this.f13674b.notify();
        }
        try {
            this.f13673a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo6879a(Object obj) throws Exception {
        m8503a((SimpleDecoder<I, O, E>) ((DecoderInputBuffer) obj));
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    /* renamed from: b */
    public final I mo6878b() throws Exception {
        I i;
        I i2;
        synchronized (this.f13674b) {
            m8495h();
            Assertions.m6341b(this.f13681i == null);
            if (this.f13679g == 0) {
                i = null;
            } else {
                I[] iArr = this.f13677e;
                int i3 = this.f13679g - 1;
                this.f13679g = i3;
                i = iArr[i3];
            }
            this.f13681i = i;
            i2 = this.f13681i;
        }
        return i2;
    }

    /* renamed from: a */
    public final void m8504a(int i) {
        Assertions.m6341b(this.f13679g == this.f13677e.length);
        for (I i2 : this.f13677e) {
            i2.m8507g(i);
        }
    }

    /* renamed from: a */
    public final void m8503a(I i) throws Exception {
        synchronized (this.f13674b) {
            m8495h();
            Assertions.m6343a(i == this.f13681i);
            this.f13675c.addLast(i);
            m8496g();
            this.f13681i = null;
        }
    }

    /* renamed from: b */
    public final void m8500b(I i) {
        i.mo6962b();
        I[] iArr = this.f13677e;
        int i2 = this.f13679g;
        this.f13679g = i2 + 1;
        iArr[i2] = i;
    }

    /* renamed from: b */
    public final void m8499b(O o) {
        o.mo6962b();
        O[] oArr = this.f13678f;
        int i = this.f13680h;
        this.f13680h = i + 1;
        oArr[i] = o;
    }

    @Override // p067e.p170j.p171a.p172a.p175j0.Decoder
    /* renamed from: a */
    public final O mo6884a() throws Exception {
        synchronized (this.f13674b) {
            m8495h();
            if (this.f13676d.isEmpty()) {
                return null;
            }
            return this.f13676d.removeFirst();
        }
    }

    /* renamed from: a */
    public void m8502a(O o) {
        synchronized (this.f13674b) {
            m8499b((SimpleDecoder<I, O, E>) o);
            m8496g();
        }
    }
}
