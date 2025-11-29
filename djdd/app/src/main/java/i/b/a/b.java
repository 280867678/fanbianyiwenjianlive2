package i.b.a;

import android.util.Log;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BackgroundPoster.java */
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final i f12592a = new i();

    /* renamed from: b  reason: collision with root package name */
    private final c f12593b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f12594c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(c cVar) {
        this.f12593b = cVar;
    }

    public void a(n nVar, Object obj) {
        h a2 = h.a(nVar, obj);
        synchronized (this) {
            this.f12592a.a(a2);
            if (!this.f12594c) {
                this.f12594c = true;
                this.f12593b.a().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                h a2 = this.f12592a.a(1000);
                if (a2 == null) {
                    synchronized (this) {
                        a2 = this.f12592a.a();
                        if (a2 == null) {
                            return;
                        }
                    }
                }
                this.f12593b.a(a2);
            } catch (InterruptedException e2) {
                Log.w("Event", Thread.currentThread().getName() + " was interruppted", e2);
                return;
            } finally {
                this.f12594c = false;
            }
        }
    }
}
