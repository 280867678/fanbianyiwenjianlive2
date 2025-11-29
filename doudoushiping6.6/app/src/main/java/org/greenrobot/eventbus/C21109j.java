package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.j */
/* loaded from: classes3.dex */
public final class C21109j {

    /* renamed from: a */
    private C21108i f65543a;

    /* renamed from: b */
    private C21108i f65544b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m2850a(C21108i iVar) {
        try {
            if (iVar != null) {
                if (this.f65544b != null) {
                    this.f65544b.f65542c = iVar;
                    this.f65544b = iVar;
                } else if (this.f65543a == null) {
                    this.f65544b = iVar;
                    this.f65543a = iVar;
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
    /* renamed from: a */
    public synchronized C21108i m2852a() {
        C21108i iVar;
        iVar = this.f65543a;
        if (this.f65543a != null) {
            this.f65543a = this.f65543a.f65542c;
            if (this.f65543a == null) {
                this.f65544b = null;
            }
        }
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized C21108i m2851a(int i) throws InterruptedException {
        if (this.f65543a == null) {
            wait(i);
        }
        return m2852a();
    }
}
