package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.ab */
/* loaded from: classes.dex */
final class RunnableC4168ab implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23638a;

    /* renamed from: b */
    private final /* synthetic */ C4167aa f23639b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4168ab(C4167aa aaVar, AbstractC4189k kVar) {
        this.f23639b = aaVar;
        this.f23638a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC4185g gVar;
        AbstractC4185g gVar2;
        obj = this.f23639b.f23636b;
        synchronized (obj) {
            gVar = this.f23639b.f23637c;
            if (gVar != null) {
                gVar2 = this.f23639b.f23637c;
                gVar2.mo18120a(this.f23638a.mo18154d());
            }
        }
    }
}
