package okhttp3;

import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20034c;
import okhttp3.internal.connection.C20036d;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p532g.C20075f;

/* renamed from: okhttp3.k */
/* loaded from: classes3.dex */
public final class C20133k {

    /* renamed from: c */
    static final /* synthetic */ boolean f62189c = !C20133k.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final Executor f62190d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C20026c.m8326a("OkHttp ConnectionPool", true));

    /* renamed from: a */
    final C20036d f62191a;

    /* renamed from: b */
    boolean f62192b;

    /* renamed from: e */
    private final int f62193e;

    /* renamed from: f */
    private final long f62194f;

    /* renamed from: g */
    private final Runnable f62195g;

    /* renamed from: h */
    private final Deque<C20034c> f62196h;

    public C20133k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public C20133k(int i, long j, TimeUnit timeUnit) {
        this.f62195g = new Runnable() { // from class: okhttp3.k.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long a = C20133k.this.m7870a(System.nanoTime());
                    if (a != -1) {
                        if (a > 0) {
                            long j2 = a / 1000000;
                            long j3 = a - (1000000 * j2);
                            synchronized (C20133k.this) {
                                try {
                                    C20133k.this.wait(j2, (int) j3);
                                } catch (InterruptedException unused) {
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        };
        this.f62196h = new ArrayDeque();
        this.f62191a = new C20036d();
        this.f62193e = i;
        this.f62194f = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
        }
    }

    /* renamed from: a */
    public synchronized int m7871a() {
        int i;
        i = 0;
        for (C20034c cVar : this.f62196h) {
            if (cVar.f61725d.isEmpty()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public synchronized int m7865b() {
        return this.f62196h.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public C20034c m7868a(C19967a aVar, C20039f fVar, C19982af afVar) {
        if (f62189c || Thread.holdsLock(this)) {
            for (C20034c cVar : this.f62196h) {
                if (cVar.m8283a(aVar, afVar)) {
                    fVar.m8253a(cVar, true);
                    return cVar;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public Socket m7869a(C19967a aVar, C20039f fVar) {
        if (f62189c || Thread.holdsLock(this)) {
            for (C20034c cVar : this.f62196h) {
                if (cVar.m8283a(aVar, null) && cVar.m8274f() && cVar != fVar.m8247c()) {
                    return fVar.m8254a(cVar);
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7867a(C20034c cVar) {
        if (f62189c || Thread.holdsLock(this)) {
            if (!this.f62192b) {
                this.f62192b = true;
                f62190d.execute(this.f62195g);
            }
            this.f62196h.add(cVar);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m7864b(C20034c cVar) {
        if (!f62189c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (cVar.f61722a || this.f62193e == 0) {
            this.f62196h.remove(cVar);
            return true;
        } else {
            notifyAll();
            return false;
        }
    }

    /* renamed from: c */
    public void m7863c() {
        ArrayList<C20034c> arrayList = new ArrayList();
        synchronized (this) {
            Iterator<C20034c> it2 = this.f62196h.iterator();
            while (it2.hasNext()) {
                C20034c next = it2.next();
                if (next.f61725d.isEmpty()) {
                    next.f61722a = true;
                    arrayList.add(next);
                    it2.remove();
                }
            }
        }
        for (C20034c cVar : arrayList) {
            C20026c.m8322a(cVar.mo7874b());
        }
    }

    /* renamed from: a */
    long m7870a(long j) {
        synchronized (this) {
            C20034c cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (C20034c cVar2 : this.f62196h) {
                if (m7866a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.f61726e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            if (j2 < this.f62194f && i <= this.f62193e) {
                if (i > 0) {
                    return this.f62194f - j2;
                } else if (i2 > 0) {
                    return this.f62194f;
                } else {
                    this.f62192b = false;
                    return -1L;
                }
            }
            this.f62196h.remove(cVar);
            C20026c.m8322a(cVar.mo7874b());
            return 0L;
        }
    }

    /* renamed from: a */
    private int m7866a(C20034c cVar, long j) {
        List<Reference<C20039f>> list = cVar.f61725d;
        int i = 0;
        while (i < list.size()) {
            Reference<C20039f> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                C20075f.m8134c().mo8147a("A connection to " + cVar.mo7875a().m8494a().m8597a() + " was leaked. Did you forget to close a response body?", ((C20039f.C20040a) reference).f61764a);
                list.remove(i);
                cVar.f61722a = true;
                if (list.isEmpty()) {
                    cVar.f61726e = j - this.f62194f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
