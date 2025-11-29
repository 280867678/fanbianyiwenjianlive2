package org.apache.http.conn.ssl;

import java.io.IOException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;

@Deprecated
/* loaded from: classes3.dex */
public interface X509HostnameVerifier extends HostnameVerifier {
    /* renamed from: a */
    void mo1778a(String str, SSLSocket sSLSocket) throws IOException;

    /* renamed from: a */
    void mo1777a(String str, String[] strArr, String[] strArr2) throws SSLException;
}
