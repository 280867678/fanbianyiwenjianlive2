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
public final class RunnableC4820c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f2898a;

    /* renamed from: b */
    final /* synthetic */ String f2899b;

    /* renamed from: c */
    final /* synthetic */ int f2900c;

    /* renamed from: d */
    final /* synthetic */ HttpHelper.HttpJsonListener f2901d;

    public RunnableC4820c(Map map, String str, int i, HttpHelper.HttpJsonListener httpJsonListener) {
        this.f2898a = map;
        this.f2899b = str;
        this.f2900c = i;
        this.f2901d = httpJsonListener;
    }

    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f2898a.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f2899b);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            httpPost.setEntity(new UrlEncodedFormEntity(arrayList, EncryptUtil.CHARSET));
            androidHttpClient = HttpClient.getHttpClient(this.f2900c);
            DownloadResponse downloadResponse = new DownloadResponse(androidHttpClient.execute(httpPost));
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            this.f2901d.onResult(HttpResponses.asResponseString(downloadResponse));
        } catch (Exception e) {
            YouDaoLog.m3210e("Download task threw an internal exception", e);
            this.f2901d.onError(HttpErrorCode.REQUEST_ERROR);
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
        } catch (Throwable th) {
            if (androidHttpClient != null) {
                androidHttpClient.close();
            }
            throw th;
        }
    }
}
