package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.util.AsyncTasks;

/* renamed from: com.youdao.sdk.app.other.k */
/* loaded from: classes14.dex */
public final class RunnableC8926k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Iterable f4202a;

    /* renamed from: b */
    final /* synthetic */ Context f4203b;

    /* renamed from: c */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4204c;

    public RunnableC8926k(Iterable iterable, Context context, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4202a = iterable;
        this.f4203b = context;
        this.f4204c = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (String str : this.f4202a) {
            try {
                AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4204c), HttpClient.initializeHttpGet(str, this.f4203b));
            } catch (Exception unused) {
                YouDaoLog.m289d("Failed to hit tracking endpoint: " + str);
            }
        }
    }
}
