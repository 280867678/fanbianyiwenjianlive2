package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzas implements ThreadFactory {

    /* renamed from: a */
    public ThreadFactory f20224a = Executors.defaultThreadFactory();

    public zzas(zzag zzagVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f20224a.newThread(runnable);
        newThread.setName("ScionFrontendApi");
        return newThread;
    }
}
