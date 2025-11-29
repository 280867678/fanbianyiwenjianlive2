package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.a */
/* loaded from: classes2.dex */
public class RunnableC8160a implements Runnable, AbstractC8177l {

    /* renamed from: a */
    private final C8176k f31624a = new C8176k();

    /* renamed from: b */
    private final C8162c f31625b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC8160a(C8162c c8162c) {
        this.f31625b = c8162c;
    }

    @Override // org.greenrobot.eventbus.AbstractC8177l
    /* renamed from: a */
    public void mo147a(C8183q c8183q, Object obj) {
        this.f31624a.m150a(C8175j.m152a(c8183q, obj));
        this.f31625b.m176d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C8175j m149b = this.f31624a.m149b();
        if (m149b != null) {
            this.f31625b.m173g(m149b);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
