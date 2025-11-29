package org.apache.http.impl.conn;

import org.apache.http.HttpHost;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.UnsupportedSchemeException;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultSchemePortResolver implements SchemePortResolver {

    /* renamed from: a */
    public static final DefaultSchemePortResolver f43695a = new DefaultSchemePortResolver();

    @Override // org.apache.http.conn.SchemePortResolver
    /* renamed from: a */
    public int mo1052a(HttpHost httpHost) throws UnsupportedSchemeException {
        Args.m475a(httpHost, "HTTP host");
        int e = httpHost.m2112e();
        if (e > 0) {
            return e;
        }
        String f = httpHost.m2111f();
        if (f.equalsIgnoreCase("http")) {
            return 80;
        }
        if (f.equalsIgnoreCase("https")) {
            return 443;
        }
        throw new UnsupportedSchemeException(f + " protocol is not supported");
    }
}
