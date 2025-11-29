package com.amap.api.p215b.p216a;

/* compiled from: ThreadTask.java */
/* renamed from: com.amap.api.b.a.cm */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC2322cm implements Runnable {

    /* renamed from: d */
    AbstractC2323a f11234d;

    /* compiled from: ThreadTask.java */
    /* renamed from: com.amap.api.b.a.cm$a */
    /* loaded from: classes.dex */
    interface AbstractC2323a {
        /* renamed from: a */
        void mo13325a(AbstractRunnableC2322cm cmVar);

        /* renamed from: b */
        void mo13324b(AbstractRunnableC2322cm cmVar);
    }

    /* renamed from: a */
    public abstract void mo13326a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f11234d != null) {
                this.f11234d.mo13325a(this);
            }
            if (!Thread.interrupted()) {
                mo13326a();
                if (!Thread.interrupted() && this.f11234d != null) {
                    this.f11234d.mo13324b(this);
                }
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}
