package com.google.firebase.iid;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class k0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Executor f7121a = m0.o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor a() {
        return f7121a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor b() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n0.o0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Thread a(Runnable runnable) {
        return new Thread(runnable, "firebase-iid-executor");
    }
}
