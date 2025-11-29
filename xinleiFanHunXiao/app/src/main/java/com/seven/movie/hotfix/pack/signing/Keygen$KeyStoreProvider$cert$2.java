package com.seven.movie.hotfix.pack.signing;

import com.seven.movie.hotfix.pack.signing.Keygen;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/security/cert/X509Certificate;", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class Keygen$KeyStoreProvider$cert$2 extends Lambda implements Function0<X509Certificate> {
    final /* synthetic */ Keygen.KeyStoreProvider this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Keygen$KeyStoreProvider$cert$2(Keygen.KeyStoreProvider keyStoreProvider) {
        super(0);
        this.this$0 = keyStoreProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final X509Certificate invoke() {
        KeyStore ks;
        ks = this.this$0.getKs();
        Certificate certificate = ks.getCertificate("goodsee");
        if (certificate != null) {
            return (X509Certificate) certificate;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
    }
}
