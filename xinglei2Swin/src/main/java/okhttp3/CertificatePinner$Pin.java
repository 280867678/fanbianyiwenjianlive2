package okhttp3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0003J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001b"}, d2 = {"Lokhttp3/CertificatePinner$Pin;", "", "pattern", "", "canonicalHostname", "hashAlgorithm", "hash", "Lokio/ByteString;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "getHash", "()Lokio/ByteString;", "getHashAlgorithm", "()Ljava/lang/String;", "getPattern", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "matches", "hostname", "toString", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CertificatePinner$Pin {
    private final String canonicalHostname;
    @NotNull
    private final ByteString hash;
    @NotNull
    private final String hashAlgorithm;
    @NotNull
    private final String pattern;

    private final String component2() {
        return this.canonicalHostname;
    }

    public static /* synthetic */ CertificatePinner$Pin copy$default(CertificatePinner$Pin certificatePinner$Pin, String str, String str2, String str3, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = certificatePinner$Pin.pattern;
        }
        if ((i & 2) != 0) {
            str2 = certificatePinner$Pin.canonicalHostname;
        }
        if ((i & 4) != 0) {
            str3 = certificatePinner$Pin.hashAlgorithm;
        }
        if ((i & 8) != 0) {
            byteString = certificatePinner$Pin.hash;
        }
        return certificatePinner$Pin.copy(str, str2, str3, byteString);
    }

    @NotNull
    public final String component1() {
        return this.pattern;
    }

    @NotNull
    public final String component3() {
        return this.hashAlgorithm;
    }

    @NotNull
    public final ByteString component4() {
        return this.hash;
    }

    @NotNull
    public final CertificatePinner$Pin copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(str, "pattern");
        Intrinsics.checkParameterIsNotNull(str2, "canonicalHostname");
        Intrinsics.checkParameterIsNotNull(str3, "hashAlgorithm");
        Intrinsics.checkParameterIsNotNull(byteString, "hash");
        return new CertificatePinner$Pin(str, str2, str3, byteString);
    }

    public boolean equals(@Nullable Object obj) {
        if (this != obj) {
            if (obj instanceof CertificatePinner$Pin) {
                CertificatePinner$Pin certificatePinner$Pin = (CertificatePinner$Pin) obj;
                if (Intrinsics.areEqual(this.pattern, certificatePinner$Pin.pattern) && Intrinsics.areEqual(this.canonicalHostname, certificatePinner$Pin.canonicalHostname) && Intrinsics.areEqual(this.hashAlgorithm, certificatePinner$Pin.hashAlgorithm) && Intrinsics.areEqual(this.hash, certificatePinner$Pin.hash)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.pattern;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.canonicalHostname;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        str2 = this.hashAlgorithm;
        hashCode = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ByteString byteString = this.hash;
        if (byteString != null) {
            i = byteString.hashCode();
        }
        return hashCode + i;
    }

    public CertificatePinner$Pin(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(str, "pattern");
        Intrinsics.checkParameterIsNotNull(str2, "canonicalHostname");
        Intrinsics.checkParameterIsNotNull(str3, "hashAlgorithm");
        Intrinsics.checkParameterIsNotNull(byteString, "hash");
        this.pattern = str;
        this.canonicalHostname = str2;
        this.hashAlgorithm = str3;
        this.hash = byteString;
    }

    @NotNull
    public final String getPattern() {
        return this.pattern;
    }

    @NotNull
    public final String getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    @NotNull
    public final ByteString getHash() {
        return this.hash;
    }

    public final boolean matches(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "hostname");
        boolean z = false;
        if (!StringsKt__StringsJVMKt.startsWith$default(this.pattern, CertificatePinner.WILDCARD, false, 2, null)) {
            return Intrinsics.areEqual((Object) str, this.canonicalHostname);
        }
        int indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, '.', 0, false, 6, null);
        if ((str.length() - indexOf$default) - 1 == this.canonicalHostname.length()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, this.canonicalHostname, indexOf$default + 1, false, 4, null) != null) {
                z = true;
            }
        }
        return z;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.hashAlgorithm);
        stringBuilder.append(this.hash.base64());
        return stringBuilder.toString();
    }
}
