package tencent.p740x3;

import java.util.concurrent.ThreadFactory;

/* renamed from: tencent.x3.h2 */
/* loaded from: classes.dex */
public final class ThreadFactoryC6433h2 implements ThreadFactory {

    /* renamed from: a */
    public final ThreadGroup f24266a;

    /* renamed from: b */
    public final int f24267b = 1;

    public ThreadFactoryC6433h2(String str) {
        this.f24266a = new ThreadGroup(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f24266a, runnable);
        thread.setName(this.f24266a.getName() + ":" + thread.getId());
        thread.setPriority(this.f24267b);
        return thread;
    }
}
