package com.seven.movie.hotfix.pack.signing;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/seven/movie/hotfix/pack/signing/CertKeyProvider;", "", "cert", "Ljava/security/cert/X509Certificate;", "getCert", "()Ljava/security/cert/X509Certificate;", "key", "Ljava/security/PrivateKey;", "getKey", "()Ljava/security/PrivateKey;", "module_hotfix_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
interface CertKeyProvider {
    @NotNull
    X509Certificate getCert();

    @NotNull
    PrivateKey getKey();
}
