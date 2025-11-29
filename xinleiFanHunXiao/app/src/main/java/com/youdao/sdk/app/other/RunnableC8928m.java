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
/* loaded from: classes14.dex */
public final class RunnableC8928m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f4205a;

    /* renamed from: b */
    final /* synthetic */ Context f4206b;

    /* renamed from: c */
    final /* synthetic */ Map f4207c;

    /* renamed from: d */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4208d;

    public RunnableC8928m(String str, Context context, Map map, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4205a = str;
        this.f4206b = context;
        this.f4207c = map;
        this.f4208d = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpUriRequest initializeHttpPost = HttpClient.initializeHttpPost(this.f4205a, this.f4206b);
            initializeHttpPost.setEntity(new UrlEncodedFormEntity(C8933q.m309a(this.f4207c)));
            AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4208d), initializeHttpPost);
        } catch (Exception unused) {
            YouDaoLog.m289d("Failed to hit tracking endpoint: " + this.f4205a);
        }
    }
}
