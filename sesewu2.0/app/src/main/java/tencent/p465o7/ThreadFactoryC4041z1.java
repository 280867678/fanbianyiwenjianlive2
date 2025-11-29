package tencent.p465o7;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@20.1.2 */
/* renamed from: tencent.o7.z1 */
/* loaded from: classes.dex */
public final class ThreadFactoryC4041z1 implements ThreadFactory {

    /* renamed from: a */
    public final ThreadFactory f16169a = Executors.defaultThreadFactory();

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f16169a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
