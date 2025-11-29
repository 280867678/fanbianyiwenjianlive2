package tencent.p700vp;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: tencent.vp.a */
/* loaded from: classes.dex */
public class SSLIgnoreDefaultHttpDataSource implements HostnameVerifier {
    public SSLIgnoreDefaultHttpDataSource(C5959d dVar) {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return true;
    }
}
