package com.youdao.sdk.app.other;

import android.net.http.AndroidHttpClient;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.app.HttpHelper;
import com.youdao.sdk.common.DownloadResponse;
import com.youdao.sdk.common.HttpClient;
import com.youdao.sdk.common.HttpResponses;
import com.youdao.sdk.common.YouDaoLog;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.youdao.sdk.app.other.c */
/* loaded from: classes14.dex */
public final class RunnableC8915c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f4164a;

    /* renamed from: b */
    final /* synthetic */ String f4165b;

    /* renamed from: c */
    final /* synthetic */ int f4166c;

    /* renamed from: d */
    final /* synthetic */ HttpHelper.HttpJsonListener f4167d;

    public RunnableC8915c(Map map, String str, int i, HttpHelper.HttpJsonListener httpJsonListener) {
        this.f4164a = map;
        this.f4165b = str;
        this.f4166c = i;
        this.f4167d = httpJsonListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f4164a.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f4165b);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, EncryptUtil.CHARSET));
                androidHttpClient = HttpClient.getHttpClient(this.f4166c);
                DownloadResponse downloadResponse = new DownloadResponse(androidHttpClient.execute(httpPost));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                this.f4167d.onResult(HttpResponses.asResponseString(downloadResponse));
            } catch (Exception e) {
                YouDaoLog.m286e("Download task threw an internal exception", e);
                this.f4167d.onError(HttpErrorCode.REQUEST_ERROR);
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
            }
        } catch (Throwable th) {
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            throw th;
        }
    }
}
