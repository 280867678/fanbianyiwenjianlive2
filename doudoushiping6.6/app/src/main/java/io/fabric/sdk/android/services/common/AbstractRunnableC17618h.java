package io.fabric.sdk.android.services.common;

import android.os.Process;

/* renamed from: io.fabric.sdk.android.services.common.h */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC17618h implements Runnable {
    /* renamed from: a */
    protected abstract void mo17801a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo17801a();
    }
}
