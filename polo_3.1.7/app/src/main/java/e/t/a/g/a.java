package e.t.a.g;

import com.slzhibo.library.http.ApiRetrofit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* compiled from: lambda */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements HostnameVerifier {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ a f11853a = new a();

    private /* synthetic */ a() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        return ApiRetrofit.a(str, sSLSession);
    }
}
