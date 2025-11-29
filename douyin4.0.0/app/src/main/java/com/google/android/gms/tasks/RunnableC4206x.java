package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.x */
/* loaded from: classes.dex */
final class RunnableC4206x implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23693a;

    /* renamed from: b */
    private final /* synthetic */ C4205w f23694b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4206x(C4205w wVar, AbstractC4189k kVar) {
        this.f23694b = wVar;
        this.f23693a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC4183e eVar;
        AbstractC4183e eVar2;
        obj = this.f23694b.f23691b;
        synchronized (obj) {
            eVar = this.f23694b.f23692c;
            if (eVar != null) {
                eVar2 = this.f23694b.f23692c;
                eVar2.mo18178a(this.f23693a);
            }
        }
    }
}
