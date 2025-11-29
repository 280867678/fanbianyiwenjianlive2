package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.common.DownloadTask;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.common.util.AsyncTasks;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpUriRequest;

/* renamed from: com.youdao.sdk.app.other.m */
/* loaded from: classes10.dex */
public final class RunnableC8945m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f4208a;

    /* renamed from: b */
    final /* synthetic */ Context f4209b;

    /* renamed from: c */
    final /* synthetic */ Map f4210c;

    /* renamed from: d */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4211d;

    public RunnableC8945m(String str, Context context, Map map, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4208a = str;
        this.f4209b = context;
        this.f4210c = map;
        this.f4211d = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpUriRequest initializeHttpPost = HttpClient.initializeHttpPost(this.f4208a, this.f4209b);
            initializeHttpPost.setEntity(new UrlEncodedFormEntity(C8950q.m182a(this.f4210c)));
            AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4211d), initializeHttpPost);
        } catch (Exception unused) {
            YouDaoLog.m162d("Failed to hit tracking endpoint: " + this.f4208a);
        }
    }
}
