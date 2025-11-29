package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final /* synthetic */ class Utils$$Lambda$1 implements Continuation {

    /* renamed from: a */
    public final CountDownLatch f27059a;

    public Utils$$Lambda$1(CountDownLatch countDownLatch) {
        this.f27059a = countDownLatch;
    }

    /* renamed from: a */
    public static Continuation m16222a(CountDownLatch countDownLatch) {
        return new Utils$$Lambda$1(countDownLatch);
    }

    @Override // com.google.android.gms.tasks.Continuation
    /* renamed from: a */
    public Object mo16221a(Task task) {
        return this.f27059a.countDown();
    }
}
