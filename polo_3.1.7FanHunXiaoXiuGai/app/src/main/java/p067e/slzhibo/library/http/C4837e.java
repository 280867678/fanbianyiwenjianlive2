package p067e.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: e.t.a.g.e */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4837e implements HostnameVerifier {

    /* renamed from: a */
    public static final /* synthetic */ C4837e f17649a = new C4837e();

    private /* synthetic */ C4837e() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return StatisticsApiRetrofit.m4320a(str, sSLSession);
    }
}
