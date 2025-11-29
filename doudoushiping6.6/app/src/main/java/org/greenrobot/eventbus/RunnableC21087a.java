package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.a */
/* loaded from: classes3.dex */
public class RunnableC21087a implements Runnable, AbstractC21110k {

    /* renamed from: a */
    private final C21109j f65471a = new C21109j();

    /* renamed from: b */
    private final C21094c f65472b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC21087a(C21094c cVar) {
        this.f65472b = cVar;
    }

    @Override // org.greenrobot.eventbus.AbstractC21110k
    /* renamed from: a */
    public void mo2849a(C21116p pVar, Object obj) {
        this.f65471a.m2850a(C21108i.m2853a(pVar, obj));
        this.f65472b.m2885e().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C21108i a = this.f65471a.m2852a();
        if (a != null) {
            this.f65472b.m2899a(a);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
