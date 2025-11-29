package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.z */
/* loaded from: classes.dex */
final class RunnableC3845z implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21672a;

    /* renamed from: b */
    private final /* synthetic */ C3844y f21673b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3845z(C3844y yVar, AbstractC3826k kVar) {
        this.f21673b = yVar;
        this.f21672a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC3821f fVar;
        AbstractC3821f fVar2;
        obj = this.f21673b.f21670b;
        synchronized (obj) {
            fVar = this.f21673b.f21671c;
            if (fVar != null) {
                fVar2 = this.f21673b.f21671c;
                fVar2.mo15536a(this.f21672a.mo15568e());
            }
        }
    }
}
