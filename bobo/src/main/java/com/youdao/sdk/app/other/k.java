package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.util.AsyncTasks;
import org.apache.http.client.methods.HttpUriRequest;

public final class k implements Runnable {
    final /* synthetic */ Iterable a;
    final /* synthetic */ Context b;
    final /* synthetic */ DownloadTask.DownloadTaskListener c;

    public k(Iterable iterable, Context context, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.a = iterable;
        this.b = context;
        this.c = downloadTaskListener;
    }

    public void run() {
        for (String str : this.a) {
            try {
                HttpUriRequest initializeHttpGet = HttpClient.initializeHttpGet(str, this.b);
                AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.c), initializeHttpGet);
            } catch (Exception unused) {
                YouDaoLog.d("Failed to hit tracking endpoint: " + str);
            }
        }
    }
}
