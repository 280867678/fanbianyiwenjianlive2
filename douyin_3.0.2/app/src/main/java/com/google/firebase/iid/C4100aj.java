package com.google.firebase.iid;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.iid.aj */
/* loaded from: classes.dex */
final class C4100aj {

    /* renamed from: a */
    private static final Executor f23157a = ExecutorC4102al.f23164a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Executor m14005a() {
        return f23157a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Executor m14003b() {
        return new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), ThreadFactoryC4103am.f23165a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static final /* synthetic */ Thread m14004a(Runnable runnable) {
        return new Thread(runnable, "firebase-iid-executor");
    }
}
