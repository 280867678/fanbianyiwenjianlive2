package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.ThreadFactory;

@KeepForSdk
/* loaded from: classes.dex */
public class NamedThreadFactory implements ThreadFactory {

    /* renamed from: a */
    public final String f20103a;

    /* renamed from: b */
    public final ThreadFactory f20104b;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.f20104b.newThread(new zza(runnable, 0));
        newThread.setName(this.f20103a);
        return newThread;
    }
}
