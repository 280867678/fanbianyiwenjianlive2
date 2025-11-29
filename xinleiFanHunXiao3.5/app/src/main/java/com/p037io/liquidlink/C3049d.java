package com.p037io.liquidlink;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: com.io.liquidlink.d */
/* loaded from: classes7.dex */
public class C3049d {

    /* renamed from: a */
    private final Executor f1272a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public Future m1449a(Context context, String str, AbstractC3071f fVar) {
        FutureTask futureTask = new FutureTask(new CallableC3053e(context, str, fVar));
        this.f1272a.execute(futureTask);
        return futureTask;
    }
}
