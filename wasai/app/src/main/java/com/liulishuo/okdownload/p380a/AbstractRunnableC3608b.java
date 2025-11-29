package com.liulishuo.okdownload.p380a;

/* compiled from: NamedRunnable.java */
/* renamed from: com.liulishuo.okdownload.a.b */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC3608b implements Runnable {

    /* renamed from: a */
    protected final String f16716a;

    /* renamed from: a */
    protected abstract void mo7169a() throws InterruptedException;

    /* renamed from: a */
    protected abstract void mo7159a(InterruptedException interruptedException);

    /* renamed from: b */
    protected abstract void mo7157b();

    public AbstractRunnableC3608b(String str) {
        this.f16716a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f16716a);
        try {
            try {
                mo7169a();
            } catch (InterruptedException e) {
                mo7159a(e);
            }
        } finally {
            Thread.currentThread().setName(name);
            mo7157b();
        }
    }
}
