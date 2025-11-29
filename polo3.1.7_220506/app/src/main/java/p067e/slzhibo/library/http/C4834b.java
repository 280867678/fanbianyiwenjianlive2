package p067e.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: e.t.a.g.b */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4834b implements HostnameVerifier {

    /* renamed from: a */
    public static final /* synthetic */ C4834b f17646a = new C4834b();

    private /* synthetic */ C4834b() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return CacheApiRetrofit.m4337a(str, sSLSession);
    }
}
