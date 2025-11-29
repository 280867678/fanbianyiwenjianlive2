package d.g.a.a;

import android.content.Context;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HttpContext;

/* compiled from: SyncHttpClient.java */
/* loaded from: classes.dex */
public class z extends a {
    public z() {
        super(false, 80, 443);
    }

    @Override // d.g.a.a.a
    protected s b(DefaultHttpClient defaultHttpClient, HttpContext httpContext, HttpUriRequest httpUriRequest, String str, u uVar, Context context) {
        if (str != null) {
            httpUriRequest.addHeader("Content-Type", str);
        }
        uVar.a(true);
        a(defaultHttpClient, httpContext, httpUriRequest, str, uVar, context).run();
        return new s(null);
    }

    public z(int i2) {
        super(false, i2, 443);
    }

    public z(int i2, int i3) {
        super(false, i2, i3);
    }

    public z(boolean z, int i2, int i3) {
        super(z, i2, i3);
    }

    public z(SchemeRegistry schemeRegistry) {
        super(schemeRegistry);
    }
}
