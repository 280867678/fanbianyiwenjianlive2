package com.google.firebase.analytics.connector;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.e */
/* loaded from: classes.dex */
final /* synthetic */ class ExecutorC4024e implements Executor {

    /* renamed from: a */
    static final Executor f22963a = new ExecutorC4024e();

    private ExecutorC4024e() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
