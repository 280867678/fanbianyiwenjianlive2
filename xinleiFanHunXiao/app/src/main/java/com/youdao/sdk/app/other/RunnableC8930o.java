package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.util.AsyncTasks;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: com.youdao.sdk.app.other.o */
/* loaded from: classes14.dex */
public final class RunnableC8930o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f4209a;

    /* renamed from: b */
    final /* synthetic */ Context f4210b;

    /* renamed from: c */
    final /* synthetic */ Map f4211c;

    /* renamed from: d */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4212d;

    public RunnableC8930o(String str, Context context, Map map, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4209a = str;
        this.f4210b = context;
        this.f4211c = map;
        this.f4212d = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpUriRequest initializeHttpPost = HttpClient.initializeHttpPost(this.f4209a, this.f4210b);
            initializeHttpPost.setEntity(new UrlEncodedFormEntity(C8933q.m309a(this.f4211c)));
            AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4212d), initializeHttpPost);
        } catch (Exception unused) {
            YouDaoLog.m289d("Failed to hit tracking endpoint: " + this.f4209a);
        }
    }
}
