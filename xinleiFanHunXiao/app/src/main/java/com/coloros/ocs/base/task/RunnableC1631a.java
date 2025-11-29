package com.coloros.ocs.base.task;

import java.util.concurrent.Callable;

/* renamed from: com.coloros.ocs.base.task.a */
/* loaded from: classes6.dex */
final class RunnableC1631a implements Runnable {

    /* renamed from: a */
    private Callable f1020a;

    /* renamed from: b */
    private TaskImpl f1021b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1631a(TaskImpl taskImpl, Callable callable) {
        this.f1021b = taskImpl;
        this.f1020a = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1021b.setResult(this.f1020a.call());
        } catch (Exception e) {
            this.f1021b.setException(e);
        }
    }
}
