package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.a */
/* loaded from: classes2.dex */
public class RunnableC7784a implements Runnable, AbstractC7801l {

    /* renamed from: a */
    private final C7800k f30726a = new C7800k();

    /* renamed from: b */
    private final C7786c f30727b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC7784a(C7786c c7786c) {
        this.f30727b = c7786c;
    }

    @Override // org.greenrobot.eventbus.AbstractC7801l
    /* renamed from: a */
    public void mo147a(C7807q c7807q, Object obj) {
        this.f30726a.m150a(C7799j.m152a(c7807q, obj));
        this.f30727b.m176d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C7799j m149b = this.f30726a.m149b();
        if (m149b != null) {
            this.f30727b.m173g(m149b);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
