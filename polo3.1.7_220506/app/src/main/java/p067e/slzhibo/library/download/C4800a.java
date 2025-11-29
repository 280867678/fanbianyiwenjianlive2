package p067e.slzhibo.library.download;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: e.t.a.f.a */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4800a implements HostnameVerifier {

    /* renamed from: a */
    public static final /* synthetic */ C4800a f17609a = new C4800a();

    private /* synthetic */ C4800a() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return DownLoadRetrofit.m4416a(str, sSLSession);
    }
}
