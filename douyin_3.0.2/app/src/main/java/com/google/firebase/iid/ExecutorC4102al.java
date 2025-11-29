package com.google.firebase.iid;

import java.util.concurrent.Executor;

/* renamed from: com.google.firebase.iid.al */
/* loaded from: classes.dex */
final /* synthetic */ class ExecutorC4102al implements Executor {

    /* renamed from: a */
    static final Executor f23164a = new ExecutorC4102al();

    private ExecutorC4102al() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
