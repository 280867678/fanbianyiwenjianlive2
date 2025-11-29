package com.seven.movie.hotfix.pack.signing;

import com.seven.movie.hotfix.pack.signing.Keygen.KeyStoreProvider;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/security/cert/X509Certificate;", "invoke"}, k = 3, mv = {1, 4, 0})
final class Keygen$KeyStoreProvider$cert$2 extends Lambda implements Function0<X509Certificate> {
    final /* synthetic */ KeyStoreProvider this$0;

    Keygen$KeyStoreProvider$cert$2(KeyStoreProvider keyStoreProvider) {
        this.this$0 = keyStoreProvider;
        super(0);
    }

    @NotNull
    public final X509Certificate invoke() {
        Certificate certificate = this.this$0.getKs().getCertificate("goodsee");
        if (certificate != null) {
            return (X509Certificate) certificate;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    }
}
