package p067e.p475x.p476a.p479b;

import android.net.http.AndroidHttpClient;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import p067e.p475x.p476a.p477a.p478j.C6129n;

/* renamed from: e.x.a.b.c */
/* loaded from: classes2.dex */
public class C6134c {
    /* renamed from: a */
    public static AndroidHttpClient m736a(int i) {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(C6129n.m740a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i);
        HttpConnectionParams.setSoTimeout(params, i);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }
}
