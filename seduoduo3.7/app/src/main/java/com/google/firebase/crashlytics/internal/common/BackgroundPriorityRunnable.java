package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

/* loaded from: classes2.dex */
public abstract class BackgroundPriorityRunnable implements Runnable {
    /* renamed from: a */
    public abstract void mo15723a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        mo15723a();
    }
}
