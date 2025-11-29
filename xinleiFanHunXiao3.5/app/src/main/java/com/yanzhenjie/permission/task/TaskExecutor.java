package com.yanzhenjie.permission.task;

import android.content.Context;
import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes10.dex */
public abstract class TaskExecutor<T> extends AsyncTask<Void, Void, T> {
    private static Executor sExecutor = Executors.newSingleThreadExecutor();

    protected abstract void onFinish(T t);

    @Override // android.os.AsyncTask
    protected final void onPreExecute() {
    }

    public TaskExecutor(Context context) {
    }

    @Override // android.os.AsyncTask
    protected final void onPostExecute(T t) {
        onFinish(t);
    }

    public final void execute() {
        executeOnExecutor(sExecutor, new Void[0]);
    }
}
