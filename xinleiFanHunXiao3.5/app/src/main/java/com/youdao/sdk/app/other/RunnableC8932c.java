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
/* loaded from: classes10.dex */
public final class RunnableC8932c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f4167a;

    /* renamed from: b */
    final /* synthetic */ String f4168b;

    /* renamed from: c */
    final /* synthetic */ int f4169c;

    /* renamed from: d */
    final /* synthetic */ HttpHelper.HttpJsonListener f4170d;

    public RunnableC8932c(Map map, String str, int i, HttpHelper.HttpJsonListener httpJsonListener) {
        this.f4167a = map;
        this.f4168b = str;
        this.f4169c = i;
        this.f4170d = httpJsonListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f4167a.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f4168b);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, EncryptUtil.CHARSET));
                androidHttpClient = HttpClient.getHttpClient(this.f4169c);
                DownloadResponse downloadResponse = new DownloadResponse(androidHttpClient.execute(httpPost));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                this.f4170d.onResult(HttpResponses.asResponseString(downloadResponse));
            } catch (Exception e) {
                YouDaoLog.m159e("Download task threw an internal exception", e);
                this.f4170d.onError(HttpErrorCode.REQUEST_ERROR);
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
