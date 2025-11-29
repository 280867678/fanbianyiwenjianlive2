package com.flurry.sdk;

import android.support.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.flurry.sdk.dw */
/* loaded from: classes.dex */
public final class ThreadFactoryC1196dw implements ThreadFactory {

    /* renamed from: a */
    public final ThreadGroup f2750a;

    /* renamed from: b */
    public final int f2751b = 1;

    public ThreadFactoryC1196dw(String str) {
        this.f2750a = new ThreadGroup(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(this.f2750a, runnable);
        thread.setName(this.f2750a.getName() + ":" + thread.getId());
        thread.setPriority(this.f2751b);
        return thread;
    }
}
