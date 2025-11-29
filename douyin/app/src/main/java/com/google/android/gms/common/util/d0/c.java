package com.google.android.gms.common.util.d0;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

@KeepForSdk
/* loaded from: classes.dex */
public class c implements ThreadFactory {
    private final String o0;
    private final int p0;
    private final AtomicInteger q0;
    private final ThreadFactory r0;

    @KeepForSdk
    public c(String str) {
        this(str, 0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.r0.newThread(new d(runnable, 0));
        String str = this.o0;
        int andIncrement = this.q0.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        newThread.setName(sb.toString());
        return newThread;
    }

    private c(String str, int i) {
        this.q0 = new AtomicInteger();
        this.r0 = Executors.defaultThreadFactory();
        this.o0 = (String) a0.a(str, (Object) "Name must not be null");
        this.p0 = 0;
    }
}
