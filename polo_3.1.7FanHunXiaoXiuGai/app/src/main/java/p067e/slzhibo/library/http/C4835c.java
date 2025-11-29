package p067e.slzhibo.library.http;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* renamed from: e.t.a.g.c */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4835c implements HostnameVerifier {

    /* renamed from: a */
    public static final /* synthetic */ C4835c f17647a = new C4835c();

    private /* synthetic */ C4835c() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return EventConfigRetrofit.m4333a(str, sSLSession);
    }
}
