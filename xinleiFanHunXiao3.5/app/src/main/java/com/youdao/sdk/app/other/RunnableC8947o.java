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
/* loaded from: classes10.dex */
public final class RunnableC8947o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f4212a;

    /* renamed from: b */
    final /* synthetic */ Context f4213b;

    /* renamed from: c */
    final /* synthetic */ Map f4214c;

    /* renamed from: d */
    final /* synthetic */ DownloadTask.DownloadTaskListener f4215d;

    public RunnableC8947o(String str, Context context, Map map, DownloadTask.DownloadTaskListener downloadTaskListener) {
        this.f4212a = str;
        this.f4213b = context;
        this.f4214c = map;
        this.f4215d = downloadTaskListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HttpUriRequest initializeHttpPost = HttpClient.initializeHttpPost(this.f4212a, this.f4213b);
            initializeHttpPost.setEntity(new UrlEncodedFormEntity(C8950q.m182a(this.f4214c)));
            AsyncTasks.safeExecuteOnExecutor(new DownloadTask(this.f4215d), initializeHttpPost);
        } catch (Exception unused) {
            YouDaoLog.m162d("Failed to hit tracking endpoint: " + this.f4212a);
        }
    }
}
