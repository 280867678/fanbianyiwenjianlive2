package com.io.liquidlink;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* loaded from: classes6.dex */
public class d {
    private final Executor a = Executors.newSingleThreadExecutor();

    public Future a(Context context, String str, f fVar) {
        FutureTask futureTask = new FutureTask(new e(context, str, fVar));
        this.a.execute(futureTask);
        return futureTask;
    }
}
