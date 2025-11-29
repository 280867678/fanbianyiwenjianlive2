package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* renamed from: com.google.firebase.iid.al */
/* loaded from: classes2.dex */
final /* synthetic */ class ExecutorC4465al implements Executor {

    /* renamed from: a */
    static final Executor f25190a = new ExecutorC4465al();

    private ExecutorC4465al() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
