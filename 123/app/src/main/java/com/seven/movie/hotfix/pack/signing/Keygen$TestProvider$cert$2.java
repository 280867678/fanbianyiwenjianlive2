package com.seven.movie.hotfix.pack.signing;

import java.io.ByteArrayInputStream;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/security/cert/X509Certificate;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes12.dex */
final class Keygen$TestProvider$cert$2 extends Lambda implements Function0<X509Certificate> {
    public static final Keygen$TestProvider$cert$2 INSTANCE = new Keygen$TestProvider$cert$2();

    Keygen$TestProvider$cert$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final X509Certificate invoke() {
        return CryptoUtils.readCertificate(new ByteArrayInputStream(KeyData.testCert()));
    }
}
