package i.b.a;

/* compiled from: PendingPostQueue.java */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a  reason: collision with root package name */
    private h f12636a;

    /* renamed from: b  reason: collision with root package name */
    private h f12637b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(h hVar) {
        try {
            if (hVar != null) {
                if (this.f12637b != null) {
                    this.f12637b.f12635c = hVar;
                    this.f12637b = hVar;
                } else if (this.f12636a == null) {
                    this.f12637b = hVar;
                    this.f12636a = hVar;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized h a() {
        h hVar;
        hVar = this.f12636a;
        if (this.f12636a != null) {
            this.f12636a = this.f12636a.f12635c;
            if (this.f12636a == null) {
                this.f12637b = null;
            }
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized h a(int i2) throws InterruptedException {
        if (this.f12636a == null) {
            wait(i2);
        }
        return a();
    }
}
