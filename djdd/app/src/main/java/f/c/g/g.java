package f.c.g;

import f.b.c.e;
import f.c.j.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Mtop.java */
/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f11589a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(a aVar) {
        this.f11589a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            synchronized (this.f11589a.f11583h) {
                long currentTimeMillis = System.currentTimeMillis();
                this.f11589a.a();
                this.f11589a.f11580e.executeCoreTask(this.f11589a.f11579d);
                d.a(new h(this));
                e.c("mtopsdk.Mtop", this.f11589a.f11578c + " [init]do executeCoreTask cost[ms]: " + (System.currentTimeMillis() - currentTimeMillis));
                this.f11589a.f11582g = true;
                this.f11589a.f11583h.notifyAll();
            }
        } catch (Exception e2) {
            e.a("mtopsdk.Mtop", this.f11589a.f11578c + " [init] executeCoreTask error.", e2);
        }
    }
}
