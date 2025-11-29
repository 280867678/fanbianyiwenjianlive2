package tencent.p189fa;

import java.util.concurrent.ThreadFactory;

/* compiled from: lambda */
/* renamed from: tencent.fa.d */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC1945d implements ThreadFactory {

    /* renamed from: a */
    public static final /* synthetic */ ThreadFactoryC1945d f9175a = new ThreadFactoryC1945d();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i = DefaultHeartBeatController.f9179f;
        return new Thread(runnable, "heartbeat-information-executor");
    }
}
