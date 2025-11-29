package okio;

import com.seven.movie.common.utils.IOUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0007H\u0000\u001a\u0016\u0010\b\u001a\u00020\u0007*\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\n"}, d2 = {"BASE64", "", "getBASE64", "()[B", "BASE64_URL_SAFE", "getBASE64_URL_SAFE", "decodeBase64ToArray", "", "encodeBase64", "map", "okio"}, k = 2, mv = {1, 1, 16})
@JvmName(name = "-Base64")
public final class -Base64 {
    @NotNull
    private static final byte[] BASE64 = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
    @NotNull
    private static final byte[] BASE64_URL_SAFE = ByteString.Companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();

    @NotNull
    public static final byte[] getBASE64() {
        return BASE64;
    }

    @NotNull
    public static final byte[] getBASE64_URL_SAFE() {
        return BASE64_URL_SAFE;
    }

    @Nullable
    public static final byte[] decodeBase64ToArray(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$decodeBase64ToArray");
        int length = str.length();
        while (length > 0) {
            char charAt = str.charAt(length - 1);
            if (charAt != '=' && charAt != '\n' && charAt != '\r' && charAt != ' ' && charAt != '\t') {
                break;
            }
            length--;
        }
        byte[] bArr = new byte[((int) ((((long) length) * 6) / 8))];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5;
            char charAt2 = str.charAt(i4);
            if ('A' <= charAt2) {
                if (Matrix.MATRIX_TYPE_ZERO >= charAt2) {
                    i5 = charAt2 - 65;
                    i2 = (i2 << 6) | i5;
                    i++;
                    if (i % 4 == 0) {
                        int i6 = i3 + 1;
                        bArr[i3] = (byte) (i2 >> 16);
                        i3 = i6 + 1;
                        bArr[i6] = (byte) (i2 >> 8);
                        i6 = i3 + 1;
                        bArr[i3] = (byte) i2;
                        i3 = i6;
                    }
                }
            }
            if ('a' <= charAt2) {
                if ('z' >= charAt2) {
                    i5 = charAt2 - 71;
                    i2 = (i2 << 6) | i5;
                    i++;
                    if (i % 4 == 0) {
                        int i62 = i3 + 1;
                        bArr[i3] = (byte) (i2 >> 16);
                        i3 = i62 + 1;
                        bArr[i62] = (byte) (i2 >> 8);
                        i62 = i3 + 1;
                        bArr[i3] = (byte) i2;
                        i3 = i62;
                    }
                }
            }
            if ('0' <= charAt2) {
                if ('9' >= charAt2) {
                    i5 = charAt2 + 4;
                    i2 = (i2 << 6) | i5;
                    i++;
                    if (i % 4 == 0) {
                        int i622 = i3 + 1;
                        bArr[i3] = (byte) (i2 >> 16);
                        i3 = i622 + 1;
                        bArr[i622] = (byte) (i2 >> 8);
                        i622 = i3 + 1;
                        bArr[i3] = (byte) i2;
                        i3 = i622;
                    }
                }
            }
            if (charAt2 != '+') {
                if (charAt2 != '-') {
                    if (charAt2 != IOUtils.DIR_SEPARATOR_UNIX) {
                        if (charAt2 != '_') {
                            if (!(charAt2 == '\n' || charAt2 == '\r' || charAt2 == ' ')) {
                                if (charAt2 != '\t') {
                                    return null;
                                }
                            }
                        }
                    }
                    i5 = 63;
                    i2 = (i2 << 6) | i5;
                    i++;
                    if (i % 4 == 0) {
                        int i6222 = i3 + 1;
                        bArr[i3] = (byte) (i2 >> 16);
                        i3 = i6222 + 1;
                        bArr[i6222] = (byte) (i2 >> 8);
                        i6222 = i3 + 1;
                        bArr[i3] = (byte) i2;
                        i3 = i6222;
                    }
                }
            }
            i5 = 62;
            i2 = (i2 << 6) | i5;
            i++;
            if (i % 4 == 0) {
                int i62222 = i3 + 1;
                bArr[i3] = (byte) (i2 >> 16);
                i3 = i62222 + 1;
                bArr[i62222] = (byte) (i2 >> 8);
                i62222 = i3 + 1;
                bArr[i3] = (byte) i2;
                i3 = i62222;
            }
        }
        i %= 4;
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            length = i3 + 1;
            bArr[i3] = (byte) ((i2 << 12) >> 16);
            i3 = length;
        } else if (i == 3) {
            str = i2 << 6;
            length = i3 + 1;
            bArr[i3] = (byte) (str >> 16);
            i3 = length + 1;
            bArr[length] = (byte) (str >> 8);
        }
        if (i3 == bArr.length) {
            return bArr;
        }
        str = Arrays.copyOf(bArr, i3);
        Intrinsics.checkExpressionValueIsNotNull(str, "java.util.Arrays.copyOf(this, newSize)");
        return str;
    }

    public static /* synthetic */ String encodeBase64$default(byte[] bArr, byte[] bArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr2 = BASE64;
        }
        return encodeBase64(bArr, bArr2);
    }

    @NotNull
    public static final String encodeBase64(@NotNull byte[] bArr, @NotNull byte[] bArr2) {
        int i;
        Intrinsics.checkParameterIsNotNull(bArr, "$this$encodeBase64");
        Intrinsics.checkParameterIsNotNull(bArr2, "map");
        byte[] bArr3 = new byte[(((bArr.length + 2) / 3) * 4)];
        int length = bArr.length - (bArr.length % 3);
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            i = i2 + 1;
            byte b = bArr[i2];
            int i4 = i + 1;
            byte b2 = bArr[i];
            int i5 = i4 + 1;
            byte b3 = bArr[i4];
            int i6 = i3 + 1;
            bArr3[i3] = bArr2[(b & 255) >> 2];
            i3 = i6 + 1;
            bArr3[i6] = bArr2[((b & 3) << 4) | ((b2 & 255) >> 4)];
            i2 = i3 + 1;
            bArr3[i3] = bArr2[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i3 = i2 + 1;
            bArr3[i2] = bArr2[b3 & 63];
            i2 = i5;
        }
        i = bArr.length - length;
        if (i == 1) {
            bArr = bArr[i2];
            i2 = i3 + 1;
            bArr3[i3] = bArr2[(bArr & 255) >> 2];
            int i7 = i2 + 1;
            bArr3[i2] = bArr2[(bArr & 3) << 4];
            bArr = i7 + 1;
            bArr2 = (byte) 61;
            bArr3[i7] = bArr2;
            bArr3[bArr] = bArr2;
        } else if (i == 2) {
            i = i2 + 1;
            b = bArr[i2];
            bArr = bArr[i];
            i = i3 + 1;
            bArr3[i3] = bArr2[(b & 255) >> 2];
            i3 = i + 1;
            bArr3[i] = bArr2[((b & 3) << 4) | ((bArr & 255) >> 4)];
            i2 = i3 + 1;
            bArr3[i3] = bArr2[(bArr & 15) << 2];
            bArr3[i2] = (byte) 61;
        }
        return -Platform.toUtf8String(bArr3);
    }
}
