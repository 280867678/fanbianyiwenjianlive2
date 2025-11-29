package e.j0.g;

import d.j.b.d;
import e.h0;
import e.j0.f.c;
import e.j0.g.e;
import e.j0.k.h;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final long f3117a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3118b;

    /* renamed from: c  reason: collision with root package name */
    public final a f3119c = new a(b.a.a.a.a.g(new StringBuilder(), e.j0.c.f3044g, " ConnectionPool"));

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentLinkedQueue<i> f3120d = new ConcurrentLinkedQueue<>();

    /* renamed from: e  reason: collision with root package name */
    public final int f3121e;

    /* loaded from: classes.dex */
    public static final class a extends e.j0.f.a {
        public a(String str) {
            super(str, true);
        }

        @Override // e.j0.f.a
        public long a() {
            j jVar = j.this;
            long nanoTime = System.nanoTime();
            Iterator<i> it = jVar.f3120d.iterator();
            i iVar = null;
            long j = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                i next = it.next();
                d.c(next, "connection");
                synchronized (next) {
                    if (jVar.b(next, nanoTime) > 0) {
                        i2++;
                    } else {
                        i++;
                        long j2 = nanoTime - next.p;
                        if (j2 > j) {
                            iVar = next;
                            j = j2;
                        }
                    }
                }
            }
            long j3 = jVar.f3117a;
            if (j >= j3 || i > jVar.f3121e) {
                d.b(iVar);
                synchronized (iVar) {
                    if (!(!iVar.o.isEmpty()) && iVar.p + j == nanoTime) {
                        iVar.i = true;
                        jVar.f3120d.remove(iVar);
                        Socket socket = iVar.f3112c;
                        d.b(socket);
                        e.j0.c.d(socket);
                        if (!jVar.f3120d.isEmpty()) {
                            return 0L;
                        }
                        jVar.f3118b.a();
                        return 0L;
                    }
                    return 0L;
                }
            } else if (i > 0) {
                return j3 - j;
            } else {
                if (i2 > 0) {
                    return j3;
                }
                return -1L;
            }
        }
    }

    public j(e.j0.f.d dVar, int i, long j, TimeUnit timeUnit) {
        d.d(dVar, "taskRunner");
        d.d(timeUnit, "timeUnit");
        this.f3121e = i;
        this.f3117a = timeUnit.toNanos(j);
        this.f3118b = dVar.f();
        if (!(j > 0)) {
            throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j).toString());
        }
    }

    public final boolean a(e.a aVar, e eVar, List<h0> list, boolean z) {
        d.d(aVar, "address");
        d.d(eVar, "call");
        Iterator<i> it = this.f3120d.iterator();
        while (it.hasNext()) {
            i next = it.next();
            d.c(next, "connection");
            synchronized (next) {
                if (z) {
                    if (!next.j()) {
                    }
                }
                if (next.h(aVar, list)) {
                    eVar.a(next);
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(i iVar, long j) {
        byte[] bArr = e.j0.c.f3038a;
        List<Reference<e>> list = iVar.o;
        int i = 0;
        while (i < list.size()) {
            Reference<e> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                StringBuilder i2 = b.a.a.a.a.i("A connection to ");
                i2.append(iVar.q.f3017a.f2948a);
                i2.append(" was leaked. ");
                i2.append("Did you forget to close a response body?");
                String sb = i2.toString();
                h.a aVar = h.f3345c;
                h.f3343a.k(sb, ((e.b) reference).f3105a);
                list.remove(i);
                iVar.i = true;
                if (list.isEmpty()) {
                    iVar.p = j - this.f3117a;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
