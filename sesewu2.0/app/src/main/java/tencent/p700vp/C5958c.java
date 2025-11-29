package tencent.p700vp;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: SSLIgnoreDefaultHttpDataSource.java */
/* renamed from: tencent.vp.c */
/* loaded from: classes.dex */
public class C5958c implements HostnameVerifier {
    public C5958c(C5959d dVar) {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return true;
    }
}
