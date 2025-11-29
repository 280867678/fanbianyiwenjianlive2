package com.coloros.ocs.base.p129b;

/* renamed from: com.coloros.ocs.base.b.w */
/* loaded from: classes2.dex */
final class RunnableC4052w implements Runnable {

    /* renamed from: a */
    private AbstractC4032g f11784a;

    /* renamed from: b */
    private C4043n f11785b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4052w(C4043n nVar, AbstractC4032g gVar) {
        this.f11785b = nVar;
        this.f11784a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11784a.mo57084c()) {
            this.f11785b.f11763b.m57081f();
            return;
        }
        Object obj = null;
        try {
            obj = this.f11785b.f11762a.mo57052a(this.f11784a);
        } catch (RuntimeException e) {
            if (e.getCause() instanceof Exception) {
                this.f11785b.f11763b.m57097a((Exception) e.getCause());
            } else {
                this.f11785b.f11763b.m57097a(e);
            }
        } catch (Exception e2) {
            this.f11785b.f11763b.m57097a(e2);
        }
        this.f11785b.f11763b.m57096a((C4036j<TContinuationResult>) obj);
    }
}
