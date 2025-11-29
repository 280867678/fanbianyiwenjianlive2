package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import okio.ByteString.Companion;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u000bJ\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J\u0011\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0000¢\u0006\u0002\b\u0011J\u0011\u0010\u0012\u001a\u00020\u000f*\u00020\u0010H\u0000¢\u0006\u0002\b\u0013R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lokhttp3/CertificatePinner$Companion;", "", "()V", "DEFAULT", "Lokhttp3/CertificatePinner;", "WILDCARD", "", "newPin", "Lokhttp3/CertificatePinner$Pin;", "pattern", "pin", "newPin$okhttp", "certificate", "Ljava/security/cert/Certificate;", "toSha1ByteString", "Lokio/ByteString;", "Ljava/security/cert/X509Certificate;", "toSha1ByteString$okhttp", "toSha256ByteString", "toSha256ByteString$okhttp", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CertificatePinner$Companion {
    private CertificatePinner$Companion() {
    }

    @JvmStatic
    @NotNull
    public final String pin(@NotNull Certificate certificate) {
        Intrinsics.checkParameterIsNotNull(certificate, "certificate");
        if (certificate instanceof X509Certificate) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sha256/");
            stringBuilder.append(toSha256ByteString$okhttp((X509Certificate) certificate).base64());
            return stringBuilder.toString();
        }
        throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
    }

    @NotNull
    public final ByteString toSha1ByteString$okhttp(@NotNull X509Certificate x509Certificate) {
        Intrinsics.checkParameterIsNotNull(x509Certificate, "$this$toSha1ByteString");
        Companion companion = ByteString.Companion;
        x509Certificate = x509Certificate.getPublicKey();
        Intrinsics.checkExpressionValueIsNotNull(x509Certificate, "publicKey");
        Object encoded = x509Certificate.getEncoded();
        Intrinsics.checkExpressionValueIsNotNull(encoded, "publicKey.encoded");
        return Companion.of$default(companion, encoded, 0, 0, 3, null).sha1();
    }

    @NotNull
    public final ByteString toSha256ByteString$okhttp(@NotNull X509Certificate x509Certificate) {
        Intrinsics.checkParameterIsNotNull(x509Certificate, "$this$toSha256ByteString");
        Companion companion = ByteString.Companion;
        x509Certificate = x509Certificate.getPublicKey();
        Intrinsics.checkExpressionValueIsNotNull(x509Certificate, "publicKey");
        Object encoded = x509Certificate.getEncoded();
        Intrinsics.checkExpressionValueIsNotNull(encoded, "publicKey.encoded");
        return Companion.of$default(companion, encoded, 0, 0, 3, null).sha256();
    }

    @NotNull
    public final CertificatePinner$Pin newPin$okhttp(@NotNull String str, @NotNull String str2) {
        String host;
        Intrinsics.checkParameterIsNotNull(str, "pattern");
        Intrinsics.checkParameterIsNotNull(str2, "pin");
        String str3 = "http://";
        String str4 = "(this as java.lang.String).substring(startIndex)";
        HttpUrl.Companion companion;
        StringBuilder stringBuilder;
        if (StringsKt__StringsJVMKt.startsWith$default(str, CertificatePinner.WILDCARD, false, 2, null)) {
            companion = HttpUrl.Companion;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            str3 = str.substring(2);
            Intrinsics.checkExpressionValueIsNotNull(str3, str4);
            stringBuilder.append(str3);
            host = companion.get(stringBuilder.toString()).host();
        } else {
            companion = HttpUrl.Companion;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append(str);
            host = companion.get(stringBuilder.toString()).host();
        }
        str3 = "sha1/";
        if (StringsKt__StringsJVMKt.startsWith$default(str2, str3, false, 2, null)) {
            Companion companion2 = ByteString.Companion;
            str2 = str2.substring(5);
            Intrinsics.checkExpressionValueIsNotNull(str2, str4);
            str2 = companion2.decodeBase64(str2);
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            return new CertificatePinner$Pin(str, host, str3, str2);
        }
        str3 = "sha256/";
        if (StringsKt__StringsJVMKt.startsWith$default(str2, str3, false, 2, null)) {
            companion2 = ByteString.Companion;
            str2 = str2.substring(7);
            Intrinsics.checkExpressionValueIsNotNull(str2, str4);
            str2 = companion2.decodeBase64(str2);
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            return new CertificatePinner$Pin(str, host, str3, str2);
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("pins must start with 'sha256/' or 'sha1/': ");
        stringBuilder2.append(str2);
        throw new IllegalArgumentException(stringBuilder2.toString());
    }
}
