package com.kwai.sodler.lib;

import android.content.Context;
import com.kwai.sodler.lib.j;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class i extends j {

    /* renamed from: a */
    private static volatile i f3990a;

    /* renamed from: b */
    private volatile boolean f3991b = false;
    private j c;
    private ExecutorService d;
    private Map<String, a> e;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private final com.kwai.sodler.lib.a.f f3995a;

        /* renamed from: b */
        private final Future<com.kwai.sodler.lib.a.f> f3996b;

        public a(com.kwai.sodler.lib.a.f fVar, Future<com.kwai.sodler.lib.a.f> future) {
            this.f3995a = fVar;
            this.f3996b = future;
        }

        public final void a() {
            this.f3995a.e();
            this.f3996b.cancel(true);
        }
    }

    private i() {
        super(null, null, null, null, null, null);
    }

    private synchronized a a(String str) {
        if (this.f3991b) {
            Map<String, a> a2 = a(this.e);
            this.e = a2;
            if (str == null) {
                return null;
            }
            return a2.get(str);
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    public static i a() {
        if (f3990a == null) {
            synchronized (i.class) {
                if (f3990a == null) {
                    f3990a = new i();
                }
            }
        }
        return f3990a;
    }

    private synchronized void a(String str, a aVar) {
        if (!this.f3991b) {
            throw new RuntimeException("Sodler has not yet been init.");
        }
        Map<String, a> a2 = a(this.e);
        this.e = a2;
        if (str != null) {
            a2.put(str, aVar);
        }
    }

    private a b(final com.kwai.sodler.lib.a.f fVar, final j.a aVar) {
        if (this.f3991b) {
            a a2 = a(fVar.i());
            if (a2 != null) {
                a2.a();
            }
            fVar.a(this);
            a aVar2 = new a(fVar, this.d.submit(new Callable<com.kwai.sodler.lib.a.f>() { // from class: com.kwai.sodler.lib.i.2
                {
                    i.this = this;
                }

                @Override // java.util.concurrent.Callable
                /* renamed from: a */
                public com.kwai.sodler.lib.a.f call() {
                    return i.this.a(fVar, aVar);
                }
            }));
            a(fVar.i(), aVar2);
            return aVar2;
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    private static ExecutorService i() {
        return new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwai.sodler.lib.i.1

            /* renamed from: a */
            private final AtomicInteger f3992a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "ksad-Sodler-" + this.f3992a.getAndIncrement());
            }
        });
    }

    private void j() {
        if (this.f3991b) {
            return;
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j
    public final com.kwai.sodler.lib.a.f a(com.kwai.sodler.lib.a.f fVar, j.a aVar) {
        if (this.f3991b) {
            com.kwai.sodler.lib.a.e b2 = fVar.b();
            j jVar = this.c;
            if (b2 == null) {
                b2 = jVar;
            }
            return jVar.a(fVar.a(b2), aVar);
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    public final a a(com.kwai.sodler.lib.a.f fVar, int i) {
        return b(fVar, j.a.a(this, 16));
    }

    public final synchronized void a(Context context, com.kwai.sodler.lib.ext.c cVar) {
        if (!this.f3991b) {
            d dVar = new d(context);
            e eVar = new e(context);
            c cVar2 = new c(context, cVar);
            b bVar = new b();
            this.d = i();
            this.c = new j(dVar, eVar, cVar2, bVar, cVar, new com.kwai.sodler.lib.ext.a());
            this.f3991b = true;
            j();
        }
    }

    public final void a(com.kwai.sodler.lib.a.f fVar) {
        a a2 = a(fVar.i());
        if (a2 != null) {
            a2.a();
        }
        a(fVar.i(), (a) null);
    }

    public final com.kwai.sodler.lib.a.e b() {
        if (this.f3991b) {
            return this.c;
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.ext.c c() {
        if (this.f3991b) {
            return this.c.c();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.a.d d() {
        if (this.f3991b) {
            return this.c.d();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.a.g e() {
        if (this.f3991b) {
            return this.c.e();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.a.c f() {
        if (this.f3991b) {
            return this.c.f();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.a.b g() {
        if (this.f3991b) {
            return this.c.g();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }

    @Override // com.kwai.sodler.lib.j, com.kwai.sodler.lib.a.e
    public final com.kwai.sodler.lib.ext.a h() {
        if (this.f3991b) {
            return this.c.h();
        }
        throw new RuntimeException("Sodler has not yet been init.");
    }
}
