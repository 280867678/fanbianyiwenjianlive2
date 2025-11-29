package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.exoplayer2.util.nb */
/* loaded from: classes6.dex */
public final class ThreadFactoryC1671nb implements ThreadFactory {
    public final ThreadGroup OooO00o;
    public final int OooO0O0 = 1;

    public ThreadFactoryC1671nb(String str) {
        this.OooO00o = new ThreadGroup(str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread thread = new Thread(this.OooO00o, runnable);
        thread.setName(this.OooO00o.getName() + ":" + thread.getId());
        thread.setPriority(this.OooO0O0);
        return thread;
    }
}
