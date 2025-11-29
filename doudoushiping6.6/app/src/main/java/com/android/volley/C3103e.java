package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: com.android.volley.e */
/* loaded from: classes2.dex */
public class C3103e implements AbstractC3115k {

    /* renamed from: a */
    private final Executor f9309a;

    public C3103e(final Handler handler) {
        this.f9309a = new Executor() { // from class: com.android.volley.e.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public C3103e(Executor executor) {
        this.f9309a = executor;
    }

    @Override // com.android.volley.AbstractC3115k
    /* renamed from: a */
    public void mo61707a(Request<?> request, C3112j<?> jVar) {
        mo61706a(request, jVar, null);
    }

    @Override // com.android.volley.AbstractC3115k
    /* renamed from: a */
    public void mo61706a(Request<?> request, C3112j<?> jVar, Runnable runnable) {
        request.m61731x();
        request.m61754a("post-response");
        this.f9309a.execute(new RunnableC3105a(request, jVar, runnable));
    }

    @Override // com.android.volley.AbstractC3115k
    /* renamed from: a */
    public void mo61708a(Request<?> request, VolleyError volleyError) {
        request.m61754a("post-error");
        this.f9309a.execute(new RunnableC3105a(request, C3112j.m61710a(volleyError), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.volley.e$a */
    /* loaded from: classes2.dex */
    public class RunnableC3105a implements Runnable {

        /* renamed from: b */
        private final Request f9313b;

        /* renamed from: c */
        private final C3112j f9314c;

        /* renamed from: d */
        private final Runnable f9315d;

        public RunnableC3105a(Request request, C3112j jVar, Runnable runnable) {
            this.f9313b = request;
            this.f9314c = jVar;
            this.f9315d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f9313b.mo61673j()) {
                this.f9313b.m61748b("canceled-at-delivery");
                return;
            }
            if (this.f9314c.m61711a()) {
                this.f9313b.mo61586b((Request) this.f9314c.f9339a);
            } else {
                this.f9313b.m61749b(this.f9314c.f9341c);
            }
            if (this.f9314c.f9342d) {
                this.f9313b.m61754a("intermediate-response");
            } else {
                this.f9313b.m61748b("done");
            }
            Runnable runnable = this.f9315d;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
