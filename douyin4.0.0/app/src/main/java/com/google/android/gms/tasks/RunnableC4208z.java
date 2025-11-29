package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.z */
/* loaded from: classes.dex */
final class RunnableC4208z implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23698a;

    /* renamed from: b */
    private final /* synthetic */ C4207y f23699b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4208z(C4207y yVar, AbstractC4189k kVar) {
        this.f23699b = yVar;
        this.f23698a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC4184f fVar;
        AbstractC4184f fVar2;
        obj = this.f23699b.f23696b;
        synchronized (obj) {
            fVar = this.f23699b.f23697c;
            if (fVar != null) {
                fVar2 = this.f23699b.f23697c;
                fVar2.mo18121a(this.f23698a.mo18153e());
            }
        }
    }
}
