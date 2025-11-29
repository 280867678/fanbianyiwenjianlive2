package p067e.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: e.t.a.g.d */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4836d implements HostnameVerifier {

    /* renamed from: a */
    public static final /* synthetic */ C4836d f17648a = new C4836d();

    private /* synthetic */ C4836d() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return EventReportRetrofit.m4328a(str, sSLSession);
    }
}
