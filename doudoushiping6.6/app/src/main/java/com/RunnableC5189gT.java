package com;

import android.os.Process;

/* compiled from: ۢۖۖۖۖۖۢۖۢۖۖۖۢۖۖۖۢۖۖۢۖۢۢۢۖۖۢۢۢۖ */
/* renamed from: com.gT */
/* loaded from: classes6.dex */
public class RunnableC5189gT implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Runnable f15438a;

    public RunnableC5189gT(ThreadFactoryC5190gU gUVar, Runnable runnable) {
        this.f15438a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        this.f15438a.run();
    }
}
