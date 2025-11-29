package com.google.firebase.analytics.connector;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.e */
/* loaded from: classes2.dex */
final /* synthetic */ class ExecutorC4387e implements Executor {

    /* renamed from: a */
    static final Executor f24989a = new ExecutorC4387e();

    private ExecutorC4387e() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
