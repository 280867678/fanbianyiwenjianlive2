package okio;

import com.amazonaws.services.s3.internal.Constants;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f"}, d2 = {"Lokio/HashingSource$Companion;", "", "()V", "hmacSha1", "Lokio/HashingSource;", "source", "Lokio/Source;", "key", "Lokio/ByteString;", "hmacSha256", "hmacSha512", "md5", "sha1", "sha256", "sha512", "okio"}, k = 1, mv = {1, 1, 16})
public final class HashingSource$Companion {
    private HashingSource$Companion() {
    }

    @JvmStatic
    @NotNull
    public final HashingSource md5(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        return new HashingSource(source, "MD5");
    }

    @JvmStatic
    @NotNull
    public final HashingSource sha1(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        return new HashingSource(source, McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    @JvmStatic
    @NotNull
    public final HashingSource sha256(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        return new HashingSource(source, "SHA-256");
    }

    @JvmStatic
    @NotNull
    public final HashingSource sha512(@NotNull Source source) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        return new HashingSource(source, "SHA-512");
    }

    @JvmStatic
    @NotNull
    public final HashingSource hmacSha1(@NotNull Source source, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return new HashingSource(source, byteString, Constants.HMAC_SHA1_ALGORITHM);
    }

    @JvmStatic
    @NotNull
    public final HashingSource hmacSha256(@NotNull Source source, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return new HashingSource(source, byteString, "HmacSHA256");
    }

    @JvmStatic
    @NotNull
    public final HashingSource hmacSha512(@NotNull Source source, @NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(source, LogConstants.ENTER_SOURCE);
        Intrinsics.checkParameterIsNotNull(byteString, "key");
        return new HashingSource(source, byteString, "HmacSHA512");
    }
}
