package com.google.firebase.iid;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.iid.aj */
/* loaded from: classes2.dex */
final class C4463aj {

    /* renamed from: a */
    private static final Executor f25183a = ExecutorC4465al.f25190a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Executor m16590a() {
        return f25183a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Executor m16588b() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ThreadFactoryC4466am.f25191a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ Thread m16589a(Runnable runnable) {
        return new Thread(runnable, "firebase-iid-executor");
    }
}
