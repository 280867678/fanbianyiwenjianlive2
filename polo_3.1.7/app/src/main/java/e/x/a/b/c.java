package e.x.a.b;

import android.net.http.AndroidHttpClient;
import e.x.a.a.j.n;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* loaded from: classes2.dex */
public class c {
    public static AndroidHttpClient a(int i2) {
        AndroidHttpClient newInstance = AndroidHttpClient.newInstance(n.a());
        HttpParams params = newInstance.getParams();
        HttpConnectionParams.setConnectionTimeout(params, i2);
        HttpConnectionParams.setSoTimeout(params, i2);
        HttpClientParams.setRedirecting(params, true);
        return newInstance;
    }
}
