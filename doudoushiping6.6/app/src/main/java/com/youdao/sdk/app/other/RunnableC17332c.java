package com.youdao.sdk.app.other;

import android.net.http.AndroidHttpClient;
import com.youdao.sdk.app.C17321c;
import com.youdao.sdk.app.HttpErrorCode;
import com.youdao.sdk.p449a.C17310c;
import com.youdao.sdk.p449a.C17313e;
import com.youdao.sdk.p449a.C17314f;
import com.youdao.sdk.p449a.C17316h;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.youdao.sdk.app.other.c */
/* loaded from: classes5.dex */
public final class RunnableC17332c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Map f55099a;

    /* renamed from: b */
    final /* synthetic */ String f55100b;

    /* renamed from: c */
    final /* synthetic */ int f55101c;

    /* renamed from: d */
    final /* synthetic */ C17321c.AbstractC17322a f55102d;

    public RunnableC17332c(Map map, String str, int i, C17321c.AbstractC17322a aVar) {
        this.f55099a = map;
        this.f55100b = str;
        this.f55101c = i;
        this.f55102d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f55099a.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f55100b);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, "utf-8"));
                androidHttpClient = C17313e.m18806a(this.f55101c);
                C17310c cVar = new C17310c(androidHttpClient.execute(httpPost));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                this.f55102d.onResult(C17314f.m18795c(cVar));
            } catch (Exception e) {
                C17316h.m18780f("Download task threw an internal exception", e);
                this.f55102d.onError(HttpErrorCode.REQUEST_ERROR);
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
