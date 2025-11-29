package com.io.liquidlink;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* renamed from: com.io.liquidlink.d */
public class C2067d {

    /* renamed from: a */
    private final Executor f1443a = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    public Future mo33402a(Context context, String str, AbstractC2089f fVar) {
        FutureTask futureTask = new FutureTask(new CallableC2071e(context, str, fVar));
        this.f1443a.execute(futureTask);
        return futureTask;
    }
}
