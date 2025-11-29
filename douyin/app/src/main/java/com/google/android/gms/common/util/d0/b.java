package com.google.android.gms.common.util.d0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@KeepForSdk
/* loaded from: classes.dex */
public class b implements ThreadFactory {
    private final String o0;
    private final int p0;
    private final ThreadFactory q0;

    @KeepForSdk
    public b(String str) {
        this(str, 0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.q0.newThread(new d(runnable, 0));
        newThread.setName(this.o0);
        return newThread;
    }

    private b(String str, int i) {
        this.q0 = Executors.defaultThreadFactory();
        this.o0 = (String) a0.a(str, (Object) "Name must not be null");
        this.p0 = 0;
    }
}
