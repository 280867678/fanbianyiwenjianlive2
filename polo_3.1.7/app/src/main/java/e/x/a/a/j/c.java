package e.x.a.a.j;

import android.net.http.AndroidHttpClient;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.youdao.sdk.app.HttpErrorCode;
import e.x.a.a.c;
import e.x.a.b.b;
import e.x.a.b.d;
import e.x.a.b.f;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.message.BasicNameValuePair;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Map f14224b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f14225c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f14226d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c.a f14227e;

    public c(Map map, String str, int i2, c.a aVar) {
        this.f14224b = map;
        this.f14225c = str;
        this.f14226d = i2;
        this.f14227e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f14224b.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                arrayList.add(new BasicNameValuePair(str, str2));
            }
        }
        HttpPost httpPost = new HttpPost(this.f14225c);
        httpPost.setHeader("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        AndroidHttpClient androidHttpClient = null;
        try {
            try {
                httpPost.setEntity(new UrlEncodedFormEntity(arrayList, EncryptUtil.CHARSET));
                androidHttpClient = e.x.a.b.c.a(this.f14226d);
                b bVar = new b(androidHttpClient.execute(httpPost));
                if (androidHttpClient != null) {
                    androidHttpClient.close();
                }
                this.f14227e.onResult(d.a(bVar));
            } catch (Exception e2) {
                f.b("Download task threw an internal exception", e2);
                this.f14227e.onError(HttpErrorCode.REQUEST_ERROR);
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
