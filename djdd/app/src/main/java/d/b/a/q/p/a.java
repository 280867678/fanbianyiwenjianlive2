package d.b.a.q.p;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import d.b.a.q.h;
import d.b.a.q.p.o;
import d.b.a.w.j;
import d.b.a.w.l;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActiveResources.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: i  reason: collision with root package name */
    private static final int f6478i = 1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f6479a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f6480b = new Handler(Looper.getMainLooper(), new C0165a());
    @w0

    /* renamed from: c  reason: collision with root package name */
    final Map<h, d> f6481c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private o.a f6482d;
    @h0

    /* renamed from: e  reason: collision with root package name */
    private ReferenceQueue<o<?>> f6483e;
    @h0

    /* renamed from: f  reason: collision with root package name */
    private Thread f6484f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f6485g;
    @h0

    /* renamed from: h  reason: collision with root package name */
    private volatile c f6486h;

    /* compiled from: ActiveResources.java */
    /* renamed from: d.b.a.q.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0165a implements Handler.Callback {
        C0165a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            a.this.a((d) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            a.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @w0
    /* loaded from: classes.dex */
    public interface c {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ActiveResources.java */
    @w0
    /* loaded from: classes.dex */
    public static final class d extends WeakReference<o<?>> {

        /* renamed from: a  reason: collision with root package name */
        final h f6489a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f6490b;
        @h0

        /* renamed from: c  reason: collision with root package name */
        u<?> f6491c;

        d(@g0 h hVar, @g0 o<?> oVar, @g0 ReferenceQueue<? super o<?>> referenceQueue, boolean z) {
            super(oVar, referenceQueue);
            this.f6489a = (h) j.a(hVar);
            this.f6491c = (!oVar.f() || !z) ? null : (u) j.a(oVar.e());
            this.f6490b = oVar.f();
        }

        void a() {
            this.f6491c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(boolean z) {
        this.f6479a = z;
    }

    private ReferenceQueue<o<?>> c() {
        if (this.f6483e == null) {
            this.f6483e = new ReferenceQueue<>();
            this.f6484f = new Thread(new b(), "glide-active-resources");
            this.f6484f.start();
        }
        return this.f6483e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(o.a aVar) {
        this.f6482d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @h0
    public o<?> b(h hVar) {
        d dVar = this.f6481c.get(hVar);
        if (dVar == null) {
            return null;
        }
        o<?> oVar = dVar.get();
        if (oVar == null) {
            a(dVar);
        }
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar, o<?> oVar) {
        d put = this.f6481c.put(hVar, new d(hVar, oVar, c(), this.f6479a));
        if (put != null) {
            put.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @w0
    public void b() {
        this.f6485g = true;
        Thread thread = this.f6484f;
        if (thread != null) {
            thread.interrupt();
            try {
                this.f6484f.join(TimeUnit.SECONDS.toMillis(5L));
                if (this.f6484f.isAlive()) {
                    throw new RuntimeException("Failed to join in time");
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar) {
        d remove = this.f6481c.remove(hVar);
        if (remove != null) {
            remove.a();
        }
    }

    void a(@g0 d dVar) {
        u<?> uVar;
        l.b();
        this.f6481c.remove(dVar.f6489a);
        if (dVar.f6490b && (uVar = dVar.f6491c) != null) {
            o<?> oVar = new o<>(uVar, true, false);
            oVar.a(dVar.f6489a, this.f6482d);
            this.f6482d.a(dVar.f6489a, oVar);
        }
    }

    void a() {
        while (!this.f6485g) {
            try {
                this.f6480b.obtainMessage(1, (d) this.f6483e.remove()).sendToTarget();
                c cVar = this.f6486h;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @w0
    void a(c cVar) {
        this.f6486h = cVar;
    }
}
