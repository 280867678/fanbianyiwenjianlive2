package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;

@Deprecated
/* loaded from: classes3.dex */
public class BrowserCompatHostnameVerifier extends AbstractVerifier {

    /* renamed from: c */
    public static final BrowserCompatHostnameVerifier f42875c = new BrowserCompatHostnameVerifier();

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    /* renamed from: a */
    public final void mo1777a(String str, String[] strArr, String[] strArr2) throws SSLException {
        m1811a(str, strArr, strArr2, false);
    }

    public final String toString() {
        return "BROWSER_COMPATIBLE";
    }
}
