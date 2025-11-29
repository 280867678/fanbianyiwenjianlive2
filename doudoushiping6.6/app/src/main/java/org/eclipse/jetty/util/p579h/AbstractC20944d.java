package org.eclipse.jetty.util.p579h;

/* renamed from: org.eclipse.jetty.util.h.d */
/* loaded from: classes.dex */
public interface AbstractC20944d {

    /* renamed from: org.eclipse.jetty.util.h.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC20945a extends AbstractC20944d {
        /* renamed from: c */
        void mo3143c(int i);

        /* renamed from: d */
        int mo3142d();

        /* renamed from: d */
        void mo3141d(int i);

        /* renamed from: e */
        int mo3140e();
    }

    boolean dispatch(Runnable runnable);

    int getIdleThreads();

    int getThreads();

    boolean isLowOnThreads();

    void join() throws InterruptedException;
}
