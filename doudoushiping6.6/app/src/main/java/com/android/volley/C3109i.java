package com.android.volley;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.android.volley.i */
/* loaded from: classes2.dex */
public class C3109i {

    /* renamed from: f */
    private static final int f9326f = 4;

    /* renamed from: a */
    private AtomicInteger f9327a;

    /* renamed from: b */
    private final Map<String, Queue<Request<?>>> f9328b;

    /* renamed from: c */
    private final Set<Request<?>> f9329c;

    /* renamed from: d */
    private final PriorityBlockingQueue<Request<?>> f9330d;

    /* renamed from: e */
    private final PriorityBlockingQueue<Request<?>> f9331e;

    /* renamed from: g */
    private final AbstractC3098b f9332g;

    /* renamed from: h */
    private final AbstractC3106f f9333h;

    /* renamed from: i */
    private final AbstractC3115k f9334i;

    /* renamed from: j */
    private C3107g[] f9335j;

    /* renamed from: k */
    private C3100c f9336k;

    /* renamed from: com.android.volley.i$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3111a {
        /* renamed from: a */
        boolean mo61712a(Request<?> request);
    }

    public C3109i(AbstractC3098b bVar, AbstractC3106f fVar, int i, AbstractC3115k kVar) {
        this.f9327a = new AtomicInteger();
        this.f9328b = new HashMap();
        this.f9329c = new HashSet();
        this.f9330d = new PriorityBlockingQueue<>();
        this.f9331e = new PriorityBlockingQueue<>();
        this.f9332g = bVar;
        this.f9333h = fVar;
        this.f9335j = new C3107g[i];
        this.f9334i = kVar;
    }

    public C3109i(AbstractC3098b bVar, AbstractC3106f fVar, int i) {
        this(bVar, fVar, i, new C3103e(new Handler(Looper.getMainLooper())));
    }

    public C3109i(AbstractC3098b bVar, AbstractC3106f fVar) {
        this(bVar, fVar, 4);
    }

    /* renamed from: a */
    public void m61720a() {
        m61716b();
        this.f9336k = new C3100c(this.f9330d, this.f9331e, this.f9332g, this.f9334i);
        this.f9336k.start();
        for (int i = 0; i < this.f9335j.length; i++) {
            C3107g gVar = new C3107g(this.f9331e, this.f9333h, this.f9332g, this.f9334i);
            this.f9335j[i] = gVar;
            gVar.start();
        }
    }

    /* renamed from: b */
    public void m61716b() {
        C3100c cVar = this.f9336k;
        if (cVar != null) {
            cVar.m61727a();
        }
        int i = 0;
        while (true) {
            C3107g[] gVarArr = this.f9335j;
            if (i < gVarArr.length) {
                if (gVarArr[i] != null) {
                    gVarArr[i].m61723a();
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public int m61714c() {
        return this.f9327a.incrementAndGet();
    }

    /* renamed from: d */
    public AbstractC3098b m61713d() {
        return this.f9332g;
    }

    /* renamed from: a */
    public void m61718a(AbstractC3111a aVar) {
        synchronized (this.f9329c) {
            for (Request<?> request : this.f9329c) {
                if (aVar.mo61712a(request)) {
                    request.m61740i();
                }
            }
        }
    }

    /* renamed from: a */
    public void m61717a(final Object obj) {
        if (obj != null) {
            m61718a(new AbstractC3111a() { // from class: com.android.volley.i.1
                @Override // com.android.volley.C3109i.AbstractC3111a
                /* renamed from: a */
                public boolean mo61712a(Request<?> request) {
                    return request.m61751b() == obj;
                }
            });
            return;
        }
        throw new IllegalArgumentException("Cannot cancelAll with a null tag");
    }

    /* renamed from: a */
    public <T> Request<T> m61719a(Request<T> request) {
        request.m61757a(this);
        synchronized (this.f9329c) {
            this.f9329c.add(request);
        }
        request.m61761a(m61714c());
        request.m61754a("add-to-queue");
        if (!request.m61734t()) {
            this.f9331e.add(request);
            return request;
        }
        synchronized (this.f9328b) {
            String g = request.m61742g();
            if (this.f9328b.containsKey(g)) {
                Queue<Request<?>> queue = this.f9328b.get(g);
                if (queue == null) {
                    queue = new LinkedList<>();
                }
                queue.add(request);
                this.f9328b.put(g, queue);
                if (C3117m.f9344b) {
                    C3117m.m61701a("Request for cacheKey=%s is in flight, putting on hold.", g);
                }
            } else {
                this.f9328b.put(g, null);
                this.f9330d.add(request);
            }
        }
        return request;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m61715b(Request<?> request) {
        synchronized (this.f9329c) {
            this.f9329c.remove(request);
        }
        if (request.m61734t()) {
            synchronized (this.f9328b) {
                String g = request.m61742g();
                Queue<Request<?>> remove = this.f9328b.remove(g);
                if (remove != null) {
                    if (C3117m.f9344b) {
                        C3117m.m61701a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(remove.size()), g);
                    }
                    this.f9330d.addAll(remove);
                }
            }
        }
    }
}
