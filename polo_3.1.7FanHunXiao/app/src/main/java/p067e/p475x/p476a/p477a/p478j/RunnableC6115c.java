package p067e.p475x.p476a.p477a.p478j;

import android.net.http.AndroidHttpClient;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.youdao.sdk.app.HttpErrorCode;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;
import p067e.p475x.p476a.p477a.C6104c;
import p067e.p475x.p476a.p479b.C6133b;
import p067e.p475x.p476a.p479b.C6134c;
import p067e.p475x.p476a.p479b.C6135d;
import p067e.p475x.p476a.p479b.C6137f;

/* renamed from: e.x.a.a.j.c */
/* loaded from: classes2.dex */
public final class RunnableC6115c implements Runnable {

    /* renamed from: b */
    public final /* synthetic */ Map f20487b;

    /* renamed from: c */
    public final /* synthetic */ String f20488c;

    /* renamed from: d */
    public final /* synthetic */ int f20489d;

    /* renamed from: e */
    public final /* synthetic */ C6104c.AbstractC6105a f20490e;

    public RunnableC6115c(Map map, String str, int i, C6104c.AbstractC6105a aVar) {
        this.f20487b = map;
        this.f20488c = str;
        this.f20489d = i;
        this.f20490e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f20487b.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f20488c);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, EncryptUtil.CHARSET));
                androidHttpClient = C6134c.m736a(this.f20489d);
                C6133b bVar = new C6133b(androidHttpClient.execute(httpPost));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                this.f20490e.onResult(C6135d.m735a(bVar));
            } catch (Exception e) {
                C6137f.m725b("Download task threw an internal exception", e);
                this.f20490e.onError(HttpErrorCode.REQUEST_ERROR);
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
