package h.a.a;

/* compiled from: PendingPostQueue.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public i f14679a;

    /* renamed from: b  reason: collision with root package name */
    public i f14680b;

    public synchronized void a(i iVar) {
        try {
            if (iVar != null) {
                if (this.f14680b != null) {
                    this.f14680b.f14678c = iVar;
                    this.f14680b = iVar;
                } else if (this.f14679a == null) {
                    this.f14680b = iVar;
                    this.f14679a = iVar;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } else {
                throw new NullPointerException("null cannot be enqueued");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized i a() {
        i iVar;
        iVar = this.f14679a;
        if (this.f14679a != null) {
            this.f14679a = this.f14679a.f14678c;
            if (this.f14679a == null) {
                this.f14680b = null;
            }
        }
        return iVar;
    }

    public synchronized i a(int i2) throws InterruptedException {
        if (this.f14679a == null) {
            wait(i2);
        }
        return a();
    }
}
