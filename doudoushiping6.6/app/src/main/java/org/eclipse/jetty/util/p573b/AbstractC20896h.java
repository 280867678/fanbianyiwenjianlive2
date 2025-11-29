package org.eclipse.jetty.util.p573b;

import java.util.EventListener;

/* renamed from: org.eclipse.jetty.util.b.h */
/* loaded from: classes.dex */
public interface AbstractC20896h {

    /* renamed from: org.eclipse.jetty.util.b.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC20897a extends EventListener {
        /* renamed from: a */
        void mo3453a(AbstractC20896h hVar);

        /* renamed from: a */
        void mo3452a(AbstractC20896h hVar, Throwable th);

        /* renamed from: b */
        void mo3451b(AbstractC20896h hVar);

        /* renamed from: c */
        void mo3450c(AbstractC20896h hVar);

        /* renamed from: d */
        void mo3449d(AbstractC20896h hVar);
    }

    void addLifeCycleListener(AbstractC20897a aVar);

    boolean isFailed();

    boolean isRunning();

    boolean isStarted();

    boolean isStarting();

    boolean isStopped();

    boolean isStopping();

    void removeLifeCycleListener(AbstractC20897a aVar);

    void start() throws Exception;

    void stop() throws Exception;
}
