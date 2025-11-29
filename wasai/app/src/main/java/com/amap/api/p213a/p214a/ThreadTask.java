package com.amap.api.p213a.p214a;

/* renamed from: com.amap.api.a.a.kd */
/* loaded from: classes.dex */
public abstract class ThreadTask implements Runnable {

    /* renamed from: d */
    AbstractC2172a f10398d;

    /* compiled from: ThreadTask.java */
    /* renamed from: com.amap.api.a.a.kd$a */
    /* loaded from: classes.dex */
    interface AbstractC2172a {
        /* renamed from: a */
        void mo14310a(ThreadTask kdVar);

        /* renamed from: b */
        void mo14309b(ThreadTask kdVar);

        /* renamed from: c */
        void mo14308c(ThreadTask kdVar);
    }

    public abstract void runTask();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f10398d != null) {
                this.f10398d.mo14310a(this);
            }
            if (!Thread.interrupted()) {
                runTask();
                if (!Thread.interrupted() && this.f10398d != null) {
                    this.f10398d.mo14309b(this);
                }
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }

    public final void cancelTask() {
        try {
            if (this.f10398d != null) {
                this.f10398d.mo14308c(this);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "ThreadTask", "cancelTask");
            th.printStackTrace();
        }
    }
}
