package org.apache.http.conn.ssl;

import javax.net.ssl.SSLException;

@Deprecated
/* loaded from: classes3.dex */
public class StrictHostnameVerifier extends AbstractVerifier {

    /* renamed from: c */
    public static final StrictHostnameVerifier f42904c = new StrictHostnameVerifier();

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    /* renamed from: a */
    public final void mo1777a(String str, String[] strArr, String[] strArr2) throws SSLException {
        m1811a(str, strArr, strArr2, true);
    }

    public final String toString() {
        return "STRICT";
    }
}
