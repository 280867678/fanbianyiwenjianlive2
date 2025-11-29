package com.google.android.exoplayer2.util;

import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes6.dex */
public abstract class m80 {
    public static m80 OooO0O0(X509TrustManager x509TrustManager) {
        return i80.OooOOO0().OooO0Oo(x509TrustManager);
    }

    public abstract List<Certificate> OooO00o(List<Certificate> list, String str) throws SSLPeerUnverifiedException;
}
