package org.apache.http.conn.ssl;

@Deprecated
/* loaded from: classes3.dex */
public class AllowAllHostnameVerifier extends AbstractVerifier {

    /* renamed from: c */
    public static final AllowAllHostnameVerifier f42874c = new AllowAllHostnameVerifier();

    @Override // org.apache.http.conn.ssl.X509HostnameVerifier
    /* renamed from: a */
    public final void mo1777a(String str, String[] strArr, String[] strArr2) {
    }

    public final String toString() {
        return "ALLOW_ALL";
    }
}
