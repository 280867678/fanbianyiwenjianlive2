package okhttp3;

import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000f"}, d2 = {"Lokhttp3/OkHttpClient$Companion;", "", "()V", "DEFAULT_CONNECTION_SPECS", "", "Lokhttp3/ConnectionSpec;", "getDEFAULT_CONNECTION_SPECS$okhttp", "()Ljava/util/List;", "DEFAULT_PROTOCOLS", "Lokhttp3/Protocol;", "getDEFAULT_PROTOCOLS$okhttp", "newSslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class OkHttpClient$Companion {
    private OkHttpClient$Companion() {
    }

    @NotNull
    public final List<Protocol> getDEFAULT_PROTOCOLS$okhttp() {
        return OkHttpClient.access$getDEFAULT_PROTOCOLS$cp();
    }

    @NotNull
    public final List<ConnectionSpec> getDEFAULT_CONNECTION_SPECS$okhttp() {
        return OkHttpClient.access$getDEFAULT_CONNECTION_SPECS$cp();
    }

    private final SSLSocketFactory newSslSocketFactory(X509TrustManager x509TrustManager) {
        try {
            SSLContext newSSLContext = Platform.Companion.get().newSSLContext();
            newSSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            x509TrustManager = newSSLContext.getSocketFactory();
            Intrinsics.checkExpressionValueIsNotNull(x509TrustManager, "sslContext.socketFactory");
            return x509TrustManager;
        } catch (X509TrustManager x509TrustManager2) {
            throw new AssertionError("No System TLS", x509TrustManager2);
        }
    }
}
