package d.c.b.a.e;

import android.os.Handler;
import android.os.SystemClock;
import d.c.b.a.g.d;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExecutorDelivery.java */
/* loaded from: classes.dex */
public class j implements d {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f7430a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f7431b = Executors.newCachedThreadPool();

    /* compiled from: ExecutorDelivery.java */
    /* loaded from: classes.dex */
    class a implements Executor {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Handler f7432a;

        a(Handler handler) {
            this.f7432a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f7432a.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExecutorDelivery.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final c f7434a;

        /* renamed from: b  reason: collision with root package name */
        private final p f7435b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f7436c;

        public b(c cVar, p pVar, Runnable runnable) {
            this.f7434a = cVar;
            this.f7435b = pVar;
            this.f7436c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7434a.isCanceled()) {
                this.f7434a.a("canceled-at-delivery");
                return;
            }
            this.f7435b.a(SystemClock.elapsedRealtime() - this.f7434a.getStartTime());
            this.f7435b.b(this.f7434a.getNetDuration());
            try {
                if (this.f7435b.a()) {
                    this.f7434a.a(this.f7435b);
                } else {
                    this.f7434a.deliverError(this.f7435b);
                }
            } catch (Throwable unused) {
            }
            if (this.f7435b.f7465d) {
                this.f7434a.addMarker("intermediate-response");
            } else {
                this.f7434a.a("done");
            }
            Runnable runnable = this.f7436c;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Throwable unused2) {
                }
            }
        }
    }

    public j(Handler handler) {
        this.f7430a = new a(handler);
    }

    private Executor a(c<?> cVar) {
        return (cVar == null || cVar.isResponseOnMain()) ? this.f7430a : this.f7431b;
    }

    @Override // d.c.b.a.g.d
    public void a(c<?> cVar, p<?> pVar) {
        a(cVar, pVar, null);
    }

    @Override // d.c.b.a.g.d
    public void a(c<?> cVar, p<?> pVar, Runnable runnable) {
        cVar.markDelivered();
        cVar.addMarker("post-response");
        a(cVar).execute(new b(cVar, pVar, runnable));
    }

    @Override // d.c.b.a.g.d
    public void a(c<?> cVar, d.c.b.a.f.a aVar) {
        cVar.addMarker("post-error");
        a(cVar).execute(new b(cVar, p.a(aVar), null));
    }
}
