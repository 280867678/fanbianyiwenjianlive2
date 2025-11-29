package d.c.b.a.e;

import android.os.Handler;
import android.os.Looper;
import d.c.b.a.g.c;
import d.c.b.a.g.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RequestQueue.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicInteger f7451a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<c<?>> f7452b;

    /* renamed from: c  reason: collision with root package name */
    private final PriorityBlockingQueue<c<?>> f7453c;

    /* renamed from: d  reason: collision with root package name */
    private final PriorityBlockingQueue<c<?>> f7454d;

    /* renamed from: e  reason: collision with root package name */
    private final d.c.b.a.g.b f7455e;

    /* renamed from: f  reason: collision with root package name */
    private final c f7456f;

    /* renamed from: g  reason: collision with root package name */
    private final d f7457g;

    /* renamed from: h  reason: collision with root package name */
    private final l[] f7458h;

    /* renamed from: i  reason: collision with root package name */
    private g f7459i;

    /* renamed from: j  reason: collision with root package name */
    private final List<b> f7460j;

    /* renamed from: k  reason: collision with root package name */
    private final List<a> f7461k;

    /* compiled from: RequestQueue.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(c<?> cVar, int i2);
    }

    /* compiled from: RequestQueue.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(c<T> cVar);
    }

    public o(d.c.b.a.g.b bVar, c cVar, int i2, d dVar) {
        this.f7451a = new AtomicInteger();
        this.f7452b = new HashSet();
        this.f7453c = new PriorityBlockingQueue<>();
        this.f7454d = new PriorityBlockingQueue<>();
        this.f7460j = new ArrayList();
        this.f7461k = new ArrayList();
        this.f7455e = bVar;
        this.f7456f = cVar;
        this.f7458h = new l[i2];
        this.f7457g = dVar;
    }

    public void a() {
        b();
        this.f7459i = new g(this.f7453c, this.f7454d, this.f7455e, this.f7457g);
        this.f7459i.start();
        for (int i2 = 0; i2 < this.f7458h.length; i2++) {
            l lVar = new l(this.f7454d, this.f7456f, this.f7455e, this.f7457g);
            this.f7458h[i2] = lVar;
            lVar.start();
        }
    }

    public void b() {
        l[] lVarArr;
        g gVar = this.f7459i;
        if (gVar != null) {
            gVar.a();
        }
        for (l lVar : this.f7458h) {
            if (lVar != null) {
                lVar.a();
            }
        }
    }

    public int c() {
        return this.f7451a.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void b(c<T> cVar) {
        synchronized (this.f7452b) {
            this.f7452b.remove(cVar);
        }
        synchronized (this.f7460j) {
            for (b bVar : this.f7460j) {
                bVar.a(cVar);
            }
        }
        a(cVar, 5);
    }

    public <T> c<T> a(c<T> cVar) {
        cVar.setStartTime();
        cVar.setRequestQueue(this);
        synchronized (this.f7452b) {
            this.f7452b.add(cVar);
        }
        cVar.setSequence(c());
        cVar.addMarker("add-to-queue");
        a(cVar, 0);
        if (!cVar.shouldCache()) {
            this.f7454d.add(cVar);
            return cVar;
        }
        this.f7453c.add(cVar);
        return cVar;
    }

    public o(d.c.b.a.g.b bVar, c cVar, int i2) {
        this(bVar, cVar, i2, new j(new Handler(Looper.getMainLooper())));
    }

    public o(d.c.b.a.g.b bVar, c cVar) {
        this(bVar, cVar, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(c<?> cVar, int i2) {
        synchronized (this.f7461k) {
            for (a aVar : this.f7461k) {
                aVar.a(cVar, i2);
            }
        }
    }
}
