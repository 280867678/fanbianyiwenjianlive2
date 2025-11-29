package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.util.AsyncTasks;

/* renamed from: com.youdao.sdk.app.other.k */
/* loaded from: classes10.dex */
public final class RunnableC8943k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Iterable f4205a;

    /* renamed from: b */
    final /* synthetic */ Context f4206b;

    /* renamed from: c */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4207c;

    public RunnableC8943k(Iterable iterable, Context context, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4205a = iterable;
        this.f4206b = context;
        this.f4207c = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (String str : this.f4205a) {
            try {
                AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4207c), HttpClient.initializeHttpGet(str, this.f4206b));
            } catch (Exception unused) {
                YouDaoLog.m162d("Failed to hit tracking endpoint: " + str);
            }
        }
    }
}
