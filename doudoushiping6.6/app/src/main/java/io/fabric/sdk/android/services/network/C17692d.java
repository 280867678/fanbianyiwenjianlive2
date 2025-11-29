package io.fabric.sdk.android.services.network;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* renamed from: io.fabric.sdk.android.services.network.d */
/* loaded from: classes.dex */
public final class C17692d {
    private C17692d() {
    }

    /* renamed from: a */
    public static final SSLSocketFactory m17494a(AbstractC17693e eVar) throws KeyManagementException, NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{new C17694f(new C17695g(eVar.mo17493a(), eVar.mo17492b()), eVar)}, null);
        return sSLContext.getSocketFactory();
    }
}
