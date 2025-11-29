package org.greenrobot.eventbus;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.greenrobot.eventbus.a */
/* loaded from: classes2.dex */
public class RunnableC7757a implements Runnable, AbstractC7774l {

    /* renamed from: a */
    private final C7773k f27877a = new C7773k();

    /* renamed from: b */
    private final C7759c f27878b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC7757a(C7759c c7759c) {
        this.f27878b = c7759c;
    }

    @Override // org.greenrobot.eventbus.AbstractC7774l
    /* renamed from: a */
    public void mo26417a(C7780q c7780q, Object obj) {
        this.f27877a.mo26438a(C7772j.m32715a(c7780q, obj));
        this.f27878b.mo26420d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C7772j mo26439b = this.f27877a.mo26439b();
        if (mo26439b != null) {
            this.f27878b.mo26422g(mo26439b);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}
