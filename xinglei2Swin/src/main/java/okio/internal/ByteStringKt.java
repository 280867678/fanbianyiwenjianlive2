package okio.internal;

import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonservice.api.ApiConstant.SEARCH_RESULT;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import okio.-Base64;
import okio.-Platform;
import okio.-Util;
import okio.Buffer;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002\u001a\u0011\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\b\u001a\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a\r\u0010\u000f\u001a\u00020\u0010*\u00020\nH\b\u001a\r\u0010\u0011\u001a\u00020\u0010*\u00020\nH\b\u001a\u0015\u0010\u0012\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\b\u001a\u000f\u0010\u0014\u001a\u0004\u0018\u00010\n*\u00020\u0010H\b\u001a\r\u0010\u0015\u001a\u00020\n*\u00020\u0010H\b\u001a\r\u0010\u0016\u001a\u00020\n*\u00020\u0010H\b\u001a\u0015\u0010\u0017\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0007H\b\u001a\u0015\u0010\u0017\u001a\u00020\u0018*\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\b\u001a\u0017\u0010\u001a\u001a\u00020\u0018*\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001bH\b\u001a\u0015\u0010\u001c\u001a\u00020\u001d*\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0005H\b\u001a\r\u0010\u001f\u001a\u00020\u0005*\u00020\nH\b\u001a\r\u0010 \u001a\u00020\u0005*\u00020\nH\b\u001a\r\u0010!\u001a\u00020\u0010*\u00020\nH\b\u001a\u001d\u0010\"\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0005H\b\u001a\r\u0010$\u001a\u00020\u0007*\u00020\nH\b\u001a\u001d\u0010%\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0005H\b\u001a\u001d\u0010%\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0005H\b\u001a-\u0010&\u001a\u00020\u0018*\u00020\n2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\b\u001a-\u0010&\u001a\u00020\u0018*\u00020\n2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\b\u001a\u0015\u0010*\u001a\u00020\u0018*\u00020\n2\u0006\u0010+\u001a\u00020\u0007H\b\u001a\u0015\u0010*\u001a\u00020\u0018*\u00020\n2\u0006\u0010+\u001a\u00020\nH\b\u001a\u001d\u0010,\u001a\u00020\n*\u00020\n2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\b\u001a\r\u0010/\u001a\u00020\n*\u00020\nH\b\u001a\r\u00100\u001a\u00020\n*\u00020\nH\b\u001a\r\u00101\u001a\u00020\u0007*\u00020\nH\b\u001a\u001d\u00102\u001a\u00020\n*\u00020\u00072\u0006\u0010'\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\b\u001a\r\u00103\u001a\u00020\u0010*\u00020\nH\b\u001a\r\u00104\u001a\u00020\u0010*\u00020\nH\b\u001a$\u00105\u001a\u000206*\u00020\n2\u0006\u00107\u001a\u0002082\u0006\u0010'\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u00069"}, d2 = {"HEX_DIGIT_CHARS", "", "getHEX_DIGIT_CHARS", "()[C", "codePointIndexToCharIndex", "", "s", "", "codePointCount", "commonOf", "Lokio/ByteString;", "data", "decodeHexDigit", "c", "", "commonBase64", "", "commonBase64Url", "commonCompareTo", "other", "commonDecodeBase64", "commonDecodeHex", "commonEncodeUtf8", "commonEndsWith", "", "suffix", "commonEquals", "", "commonGetByte", "", "pos", "commonGetSize", "commonHashCode", "commonHex", "commonIndexOf", "fromIndex", "commonInternalArray", "commonLastIndexOf", "commonRangeEquals", "offset", "otherOffset", "byteCount", "commonStartsWith", "prefix", "commonSubstring", "beginIndex", "endIndex", "commonToAsciiLowercase", "commonToAsciiUppercase", "commonToByteArray", "commonToByteString", "commonToString", "commonUtf8", "commonWrite", "", "buffer", "Lokio/Buffer;", "okio"}, k = 2, mv = {1, 1, 16})
public final class ByteStringKt {
    @NotNull
    private static final char[] HEX_DIGIT_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NotNull
    public static final String commonUtf8(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonUtf8");
        String utf8$okio = byteString.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        utf8$okio = -Platform.toUtf8String(byteString.internalArray$okio());
        byteString.setUtf8$okio(utf8$okio);
        return utf8$okio;
    }

    @NotNull
    public static final String commonBase64(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonBase64");
        return -Base64.encodeBase64$default(byteString.getData$okio(), null, 1, null);
    }

    @NotNull
    public static final String commonBase64Url(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonBase64Url");
        return -Base64.encodeBase64(byteString.getData$okio(), -Base64.getBASE64_URL_SAFE());
    }

    @NotNull
    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    @NotNull
    public static final String commonHex(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonHex");
        char[] cArr = new char[(byteString.getData$okio().length * 2)];
        int i = 0;
        for (byte b : byteString.getData$okio()) {
            int i2 = i + 1;
            cArr[i] = getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = getHEX_DIGIT_CHARS()[b & 15];
        }
        return new String(cArr);
    }

    @NotNull
    public static final ByteString commonToAsciiLowercase(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonToAsciiLowercase");
        for (int i = 0; i < byteString.getData$okio().length; i++) {
            byte b = byteString.getData$okio()[i];
            byte b2 = (byte) 65;
            if (b >= b2) {
                byte b3 = (byte) 90;
                if (b <= b3) {
                    byteString = byteString.getData$okio();
                    byteString = Arrays.copyOf(byteString, byteString.length);
                    Intrinsics.checkExpressionValueIsNotNull(byteString, "java.util.Arrays.copyOf(this, size)");
                    byteString[i] = (byte) (b + 32);
                    for (int i2 = i + 1; i2 < byteString.length; i2++) {
                        byte b4 = byteString[i2];
                        if (b4 >= b2) {
                            if (b4 <= b3) {
                                byteString[i2] = (byte) (b4 + 32);
                            }
                        }
                    }
                    return new ByteString(byteString);
                }
            }
        }
        return byteString;
    }

    @NotNull
    public static final ByteString commonToAsciiUppercase(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonToAsciiUppercase");
        for (int i = 0; i < byteString.getData$okio().length; i++) {
            byte b = byteString.getData$okio()[i];
            byte b2 = (byte) 97;
            if (b >= b2) {
                byte b3 = (byte) 122;
                if (b <= b3) {
                    byteString = byteString.getData$okio();
                    byteString = Arrays.copyOf(byteString, byteString.length);
                    Intrinsics.checkExpressionValueIsNotNull(byteString, "java.util.Arrays.copyOf(this, size)");
                    byteString[i] = (byte) (b - 32);
                    for (int i2 = i + 1; i2 < byteString.length; i2++) {
                        byte b4 = byteString[i2];
                        if (b4 >= b2) {
                            if (b4 <= b3) {
                                byteString[i2] = (byte) (b4 - 32);
                            }
                        }
                    }
                    return new ByteString(byteString);
                }
            }
        }
        return byteString;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull ByteString byteString, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonSubstring");
        Object obj = 1;
        if ((i >= 0 ? 1 : null) != null) {
            if ((i2 <= byteString.getData$okio().length ? 1 : null) != null) {
                if (i2 - i < 0) {
                    obj = null;
                }
                if (obj == null) {
                    throw new IllegalArgumentException("endIndex < beginIndex".toString());
                } else if (i == 0 && i2 == byteString.getData$okio().length) {
                    return byteString;
                } else {
                    return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(byteString.getData$okio(), i, i2));
                }
            }
            i = new StringBuilder();
            i.append("endIndex > length(");
            i.append(byteString.getData$okio().length);
            i.append(')');
            throw new IllegalArgumentException(i.toString().toString());
        }
        throw new IllegalArgumentException("beginIndex < 0".toString());
    }

    public static final byte commonGetByte(@NotNull ByteString byteString, int i) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonGetByte");
        return byteString.getData$okio()[i];
    }

    public static final int commonGetSize(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonGetSize");
        return byteString.getData$okio().length;
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonToByteArray");
        byteString = byteString.getData$okio();
        byteString = Arrays.copyOf(byteString, byteString.length);
        Intrinsics.checkExpressionValueIsNotNull(byteString, "java.util.Arrays.copyOf(this, size)");
        return byteString;
    }

    @NotNull
    public static final byte[] commonInternalArray(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonInternalArray");
        return byteString.getData$okio();
    }

    public static final boolean commonRangeEquals(@NotNull ByteString byteString, int i, @NotNull ByteString byteString2, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonRangeEquals");
        Intrinsics.checkParameterIsNotNull(byteString2, SEARCH_RESULT.OTHER);
        return byteString2.rangeEquals(i2, byteString.getData$okio(), i, i3);
    }

    public static final boolean commonRangeEquals(@NotNull ByteString byteString, int i, @NotNull byte[] bArr, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonRangeEquals");
        Intrinsics.checkParameterIsNotNull(bArr, SEARCH_RESULT.OTHER);
        return (i < 0 || i > byteString.getData$okio().length - i3 || i2 < 0 || i2 > bArr.length - i3 || -Util.arrayRangeEquals(byteString.getData$okio(), i, bArr, i2, i3) == null) ? null : true;
    }

    public static final boolean commonStartsWith(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonStartsWith");
        Intrinsics.checkParameterIsNotNull(byteString2, "prefix");
        return byteString.rangeEquals(0, byteString2, 0, byteString2.size());
    }

    public static final boolean commonStartsWith(@NotNull ByteString byteString, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonStartsWith");
        Intrinsics.checkParameterIsNotNull(bArr, "prefix");
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }

    public static final boolean commonEndsWith(@NotNull ByteString byteString, @NotNull ByteString byteString2) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonEndsWith");
        Intrinsics.checkParameterIsNotNull(byteString2, "suffix");
        return byteString.rangeEquals(byteString.size() - byteString2.size(), byteString2, 0, byteString2.size());
    }

    public static final boolean commonEndsWith(@NotNull ByteString byteString, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonEndsWith");
        Intrinsics.checkParameterIsNotNull(bArr, "suffix");
        return byteString.rangeEquals(byteString.size() - bArr.length, bArr, 0, bArr.length);
    }

    public static final int commonIndexOf(@NotNull ByteString byteString, @NotNull byte[] bArr, int i) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonIndexOf");
        Intrinsics.checkParameterIsNotNull(bArr, SEARCH_RESULT.OTHER);
        int length = byteString.getData$okio().length - bArr.length;
        i = Math.max(i, 0);
        if (i <= length) {
            while (!-Util.arrayRangeEquals(byteString.getData$okio(), i, bArr, 0, bArr.length)) {
                if (i != length) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    public static final int commonLastIndexOf(@NotNull ByteString byteString, @NotNull ByteString byteString2, int i) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonLastIndexOf");
        Intrinsics.checkParameterIsNotNull(byteString2, SEARCH_RESULT.OTHER);
        return byteString.lastIndexOf(byteString2.internalArray$okio(), i);
    }

    public static final int commonLastIndexOf(@NotNull ByteString byteString, @NotNull byte[] bArr, int i) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonLastIndexOf");
        Intrinsics.checkParameterIsNotNull(bArr, SEARCH_RESULT.OTHER);
        for (i = Math.min(i, byteString.getData$okio().length - bArr.length); i >= 0; i--) {
            if (-Util.arrayRangeEquals(byteString.getData$okio(), i, bArr, 0, bArr.length)) {
                return i;
            }
        }
        return -1;
    }

    public static final boolean commonEquals(@NotNull ByteString byteString, @Nullable Object obj) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonEquals");
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString2 = (ByteString) obj;
            if (byteString2.size() == byteString.getData$okio().length && byteString2.rangeEquals(0, byteString.getData$okio(), 0, byteString.getData$okio().length) != null) {
                return true;
            }
        }
        return false;
    }

    public static final int commonHashCode(@NotNull ByteString byteString) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonHashCode");
        int hashCode$okio = byteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        hashCode$okio = Arrays.hashCode(byteString.getData$okio());
        byteString.setHashCode$okio(hashCode$okio);
        return hashCode$okio;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int commonCompareTo(@org.jetbrains.annotations.NotNull okio.ByteString r9, @org.jetbrains.annotations.NotNull okio.ByteString r10) {
        /*
        r0 = "$this$commonCompareTo";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r9, r0);
        r0 = "other";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r10, r0);
        r0 = r9.size();
        r1 = r10.size();
        r2 = java.lang.Math.min(r0, r1);
        r3 = 0;
        r4 = 0;
    L_0x0018:
        r5 = -1;
        r6 = 1;
        if (r4 >= r2) goto L_0x0032;
    L_0x001c:
        r7 = r9.getByte(r4);
        r7 = r7 & 255;
        r8 = r10.getByte(r4);
        r8 = r8 & 255;
        if (r7 != r8) goto L_0x002d;
    L_0x002a:
        r4 = r4 + 1;
        goto L_0x0018;
    L_0x002d:
        if (r7 >= r8) goto L_0x0030;
    L_0x002f:
        goto L_0x0031;
    L_0x0030:
        r5 = 1;
    L_0x0031:
        return r5;
    L_0x0032:
        if (r0 != r1) goto L_0x0035;
    L_0x0034:
        return r3;
    L_0x0035:
        if (r0 >= r1) goto L_0x0038;
    L_0x0037:
        goto L_0x0039;
    L_0x0038:
        r5 = 1;
    L_0x0039:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ByteStringKt.commonCompareTo(okio.ByteString, okio.ByteString):int");
    }

    @NotNull
    public static final ByteString commonOf(@NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(bArr, "data");
        bArr = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkExpressionValueIsNotNull(bArr, "java.util.Arrays.copyOf(this, size)");
        return new ByteString(bArr);
    }

    @NotNull
    public static final ByteString commonToByteString(@NotNull byte[] bArr, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$commonToByteString");
        -Util.checkOffsetAndCount((long) bArr.length, (long) i, (long) i2);
        return new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(bArr, i, i2 + i));
    }

    @NotNull
    public static final ByteString commonEncodeUtf8(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$commonEncodeUtf8");
        ByteString byteString = new ByteString(-Platform.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    @Nullable
    public static final ByteString commonDecodeBase64(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$commonDecodeBase64");
        str = -Base64.decodeBase64ToArray(str);
        return str != null ? new ByteString(str) : null;
    }

    @NotNull
    public static final ByteString commonDecodeHex(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "$this$commonDecodeHex");
        if ((str.length() % 2 == 0 ? 1 : null) != null) {
            byte[] bArr = new byte[(str.length() / 2)];
            int length = bArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = i * 2;
                bArr[i] = (byte) ((decodeHexDigit(str.charAt(i2)) << 4) + decodeHexDigit(str.charAt(i2 + 1)));
            }
            return new ByteString(bArr);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected hex string: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    public static final void commonWrite(@NotNull ByteString byteString, @NotNull Buffer buffer, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(byteString, "$this$commonWrite");
        Intrinsics.checkParameterIsNotNull(buffer, "buffer");
        buffer.write(byteString.getData$okio(), i, i2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final int decodeHexDigit(char r3) {
        /*
        r0 = 48;
        if (r0 <= r3) goto L_0x0005;
    L_0x0004:
        goto L_0x000b;
    L_0x0005:
        r1 = 57;
        if (r1 < r3) goto L_0x000b;
    L_0x0009:
        r3 = r3 - r0;
        goto L_0x0021;
    L_0x000b:
        r0 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        r1 = 97;
        if (r1 <= r3) goto L_0x0012;
    L_0x0011:
        goto L_0x0018;
    L_0x0012:
        if (r0 < r3) goto L_0x0018;
    L_0x0014:
        r3 = r3 - r1;
        r3 = r3 + 10;
        goto L_0x0021;
    L_0x0018:
        r0 = 70;
        r1 = 65;
        if (r1 > r3) goto L_0x0022;
    L_0x001e:
        if (r0 < r3) goto L_0x0022;
    L_0x0020:
        goto L_0x0014;
    L_0x0021:
        return r3;
    L_0x0022:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Unexpected hex digit: ";
        r1.append(r2);
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        goto L_0x003a;
    L_0x0039:
        throw r0;
    L_0x003a:
        goto L_0x0039;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ByteStringKt.decodeHexDigit(char):int");
    }

    @NotNull
    public static final String commonToString(@NotNull ByteString byteString) {
        ByteString byteString2 = byteString;
        Intrinsics.checkParameterIsNotNull(byteString2, "$this$commonToString");
        Object obj = 1;
        if ((byteString.getData$okio().length == 0 ? 1 : null) != null) {
            return "[size=0]";
        }
        int access$codePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData$okio(), 64);
        String str = "…]";
        String str2 = "[size=";
        StringBuilder stringBuilder;
        String stringBuilder2;
        if (access$codePointIndexToCharIndex == -1) {
            if (byteString.getData$okio().length <= 64) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("[hex=");
                stringBuilder.append(byteString.hex());
                stringBuilder.append(']');
                stringBuilder2 = stringBuilder.toString();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(byteString.getData$okio().length);
                stringBuilder.append(" hex=");
                if (64 > byteString.getData$okio().length) {
                    obj = null;
                }
                if (obj != null) {
                    if (64 != byteString.getData$okio().length) {
                        byteString2 = new ByteString(ArraysKt___ArraysJvmKt.copyOfRange(byteString.getData$okio(), 0, 64));
                    }
                    stringBuilder.append(byteString2.hex());
                    stringBuilder.append(str);
                    stringBuilder2 = stringBuilder.toString();
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("endIndex > length(");
                    stringBuilder.append(byteString.getData$okio().length);
                    stringBuilder.append(')');
                    throw new IllegalArgumentException(stringBuilder.toString().toString());
                }
            }
            return stringBuilder2;
        }
        String utf8 = byteString.utf8();
        if (utf8 != null) {
            String substring = utf8.substring(0, access$codePointIndexToCharIndex);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String replace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(substring, "\\", "\\\\", false, 4, null), IOUtils.LINE_SEPARATOR_UNIX, "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (access$codePointIndexToCharIndex < utf8.length()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(byteString.getData$okio().length);
                stringBuilder.append(" text=");
                stringBuilder.append(replace$default);
                stringBuilder.append(str);
                stringBuilder2 = stringBuilder.toString();
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("[text=");
                stringBuilder.append(replace$default);
                stringBuilder.append(']');
                stringBuilder2 = stringBuilder.toString();
            }
            return stringBuilder2;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final int codePointIndexToCharIndex(byte[] r20, int r21) {
        /*
        r0 = r20;
        r1 = r21;
        r2 = r0.length;
        r4 = 0;
        r5 = 0;
        r6 = 0;
    L_0x0008:
        if (r4 >= r2) goto L_0x01df;
    L_0x000a:
        r7 = r0[r4];
        r8 = 127; // 0x7f float:1.78E-43 double:6.27E-322;
        r9 = 159; // 0x9f float:2.23E-43 double:7.86E-322;
        r10 = 31;
        r11 = 13;
        r12 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        r13 = 10;
        r14 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        r16 = -1;
        r17 = 1;
        if (r7 < 0) goto L_0x0078;
    L_0x0021:
        r18 = r6 + 1;
        if (r6 != r1) goto L_0x0026;
    L_0x0025:
        return r5;
    L_0x0026:
        if (r7 == r13) goto L_0x0038;
    L_0x0028:
        if (r7 == r11) goto L_0x0038;
    L_0x002a:
        if (r7 < 0) goto L_0x002e;
    L_0x002c:
        if (r10 >= r7) goto L_0x0033;
    L_0x002e:
        if (r8 <= r7) goto L_0x0031;
    L_0x0030:
        goto L_0x0035;
    L_0x0031:
        if (r9 < r7) goto L_0x0035;
    L_0x0033:
        r6 = 1;
        goto L_0x0036;
    L_0x0035:
        r6 = 0;
    L_0x0036:
        if (r6 != 0) goto L_0x003a;
    L_0x0038:
        if (r7 != r12) goto L_0x003b;
    L_0x003a:
        return r16;
    L_0x003b:
        if (r7 >= r14) goto L_0x003f;
    L_0x003d:
        r6 = 1;
        goto L_0x0040;
    L_0x003f:
        r6 = 2;
    L_0x0040:
        r5 = r5 + r6;
        r4 = r4 + 1;
        r6 = r5;
    L_0x0044:
        r5 = r18;
        if (r4 >= r2) goto L_0x0072;
    L_0x0048:
        r7 = r0[r4];
        if (r7 < 0) goto L_0x0072;
    L_0x004c:
        r7 = r4 + 1;
        r4 = r0[r4];
        r18 = r5 + 1;
        if (r5 != r1) goto L_0x0055;
    L_0x0054:
        return r6;
    L_0x0055:
        if (r4 == r13) goto L_0x0067;
    L_0x0057:
        if (r4 == r11) goto L_0x0067;
    L_0x0059:
        if (r4 < 0) goto L_0x005d;
    L_0x005b:
        if (r10 >= r4) goto L_0x0062;
    L_0x005d:
        if (r8 <= r4) goto L_0x0060;
    L_0x005f:
        goto L_0x0064;
    L_0x0060:
        if (r9 < r4) goto L_0x0064;
    L_0x0062:
        r5 = 1;
        goto L_0x0065;
    L_0x0064:
        r5 = 0;
    L_0x0065:
        if (r5 != 0) goto L_0x0069;
    L_0x0067:
        if (r4 != r12) goto L_0x006a;
    L_0x0069:
        return r16;
    L_0x006a:
        if (r4 >= r14) goto L_0x006e;
    L_0x006c:
        r4 = 1;
        goto L_0x006f;
    L_0x006e:
        r4 = 2;
    L_0x006f:
        r6 = r6 + r4;
        r4 = r7;
        goto L_0x0044;
    L_0x0072:
        r19 = r6;
        r6 = r5;
        r5 = r19;
        goto L_0x0008;
    L_0x0078:
        r3 = r7 >> 5;
        r15 = -2;
        r14 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        if (r3 != r15) goto L_0x00cb;
    L_0x007f:
        r3 = r4 + 1;
        if (r2 > r3) goto L_0x0087;
    L_0x0083:
        if (r6 != r1) goto L_0x0086;
    L_0x0085:
        return r5;
    L_0x0086:
        return r16;
    L_0x0087:
        r7 = r0[r4];
        r3 = r0[r3];
        r15 = r3 & 192;
        if (r15 != r14) goto L_0x0091;
    L_0x008f:
        r15 = 1;
        goto L_0x0092;
    L_0x0091:
        r15 = 0;
    L_0x0092:
        if (r15 != 0) goto L_0x0098;
    L_0x0094:
        if (r6 != r1) goto L_0x0097;
    L_0x0096:
        return r5;
    L_0x0097:
        return r16;
    L_0x0098:
        r3 = r3 ^ 3968;
        r7 = r7 << 6;
        r3 = r3 ^ r7;
        if (r3 >= r14) goto L_0x00a3;
    L_0x009f:
        if (r6 != r1) goto L_0x00a2;
    L_0x00a1:
        return r5;
    L_0x00a2:
        return r16;
    L_0x00a3:
        r7 = r6 + 1;
        if (r6 != r1) goto L_0x00a8;
    L_0x00a7:
        return r5;
    L_0x00a8:
        if (r3 == r13) goto L_0x00ba;
    L_0x00aa:
        if (r3 == r11) goto L_0x00ba;
    L_0x00ac:
        if (r3 < 0) goto L_0x00b0;
    L_0x00ae:
        if (r10 >= r3) goto L_0x00b5;
    L_0x00b0:
        if (r8 <= r3) goto L_0x00b3;
    L_0x00b2:
        goto L_0x00b7;
    L_0x00b3:
        if (r9 < r3) goto L_0x00b7;
    L_0x00b5:
        r6 = 1;
        goto L_0x00b8;
    L_0x00b7:
        r6 = 0;
    L_0x00b8:
        if (r6 != 0) goto L_0x00bc;
    L_0x00ba:
        if (r3 != r12) goto L_0x00bd;
    L_0x00bc:
        return r16;
    L_0x00bd:
        r6 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r3 >= r6) goto L_0x00c2;
    L_0x00c1:
        goto L_0x00c4;
    L_0x00c2:
        r17 = 2;
    L_0x00c4:
        r5 = r5 + r17;
        r4 = r4 + 2;
    L_0x00c8:
        r6 = r7;
        goto L_0x0008;
    L_0x00cb:
        r3 = r7 >> 4;
        if (r3 != r15) goto L_0x0143;
    L_0x00cf:
        r3 = r4 + 2;
        if (r2 > r3) goto L_0x00d7;
    L_0x00d3:
        if (r6 != r1) goto L_0x00d6;
    L_0x00d5:
        return r5;
    L_0x00d6:
        return r16;
    L_0x00d7:
        r7 = r0[r4];
        r15 = r4 + 1;
        r15 = r0[r15];
        r12 = r15 & 192;
        if (r12 != r14) goto L_0x00e3;
    L_0x00e1:
        r12 = 1;
        goto L_0x00e4;
    L_0x00e3:
        r12 = 0;
    L_0x00e4:
        if (r12 != 0) goto L_0x00ea;
    L_0x00e6:
        if (r6 != r1) goto L_0x00e9;
    L_0x00e8:
        return r5;
    L_0x00e9:
        return r16;
    L_0x00ea:
        r3 = r0[r3];
        r12 = r3 & 192;
        if (r12 != r14) goto L_0x00f2;
    L_0x00f0:
        r12 = 1;
        goto L_0x00f3;
    L_0x00f2:
        r12 = 0;
    L_0x00f3:
        if (r12 != 0) goto L_0x00f9;
    L_0x00f5:
        if (r6 != r1) goto L_0x00f8;
    L_0x00f7:
        return r5;
    L_0x00f8:
        return r16;
    L_0x00f9:
        r12 = -123008; // 0xfffffffffffe1f80 float:NaN double:NaN;
        r3 = r3 ^ r12;
        r12 = r15 << 6;
        r3 = r3 ^ r12;
        r7 = r7 << 12;
        r3 = r3 ^ r7;
        r7 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        if (r3 >= r7) goto L_0x010b;
    L_0x0107:
        if (r6 != r1) goto L_0x010a;
    L_0x0109:
        return r5;
    L_0x010a:
        return r16;
    L_0x010b:
        r7 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        r12 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        if (r12 <= r3) goto L_0x0114;
    L_0x0113:
        goto L_0x011a;
    L_0x0114:
        if (r7 < r3) goto L_0x011a;
    L_0x0116:
        if (r6 != r1) goto L_0x0119;
    L_0x0118:
        return r5;
    L_0x0119:
        return r16;
    L_0x011a:
        r7 = r6 + 1;
        if (r6 != r1) goto L_0x011f;
    L_0x011e:
        return r5;
    L_0x011f:
        if (r3 == r13) goto L_0x0131;
    L_0x0121:
        if (r3 == r11) goto L_0x0131;
    L_0x0123:
        if (r3 < 0) goto L_0x0127;
    L_0x0125:
        if (r10 >= r3) goto L_0x012c;
    L_0x0127:
        if (r8 <= r3) goto L_0x012a;
    L_0x0129:
        goto L_0x012e;
    L_0x012a:
        if (r9 < r3) goto L_0x012e;
    L_0x012c:
        r6 = 1;
        goto L_0x012f;
    L_0x012e:
        r6 = 0;
    L_0x012f:
        if (r6 != 0) goto L_0x0136;
    L_0x0131:
        r6 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        if (r3 != r6) goto L_0x0137;
    L_0x0136:
        return r16;
    L_0x0137:
        r6 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r3 >= r6) goto L_0x013c;
    L_0x013b:
        goto L_0x013e;
    L_0x013c:
        r17 = 2;
    L_0x013e:
        r5 = r5 + r17;
        r4 = r4 + 3;
        goto L_0x00c8;
    L_0x0143:
        r3 = r7 >> 3;
        if (r3 != r15) goto L_0x01db;
    L_0x0147:
        r3 = r4 + 3;
        if (r2 > r3) goto L_0x014f;
    L_0x014b:
        if (r6 != r1) goto L_0x014e;
    L_0x014d:
        return r5;
    L_0x014e:
        return r16;
    L_0x014f:
        r7 = r0[r4];
        r12 = r4 + 1;
        r12 = r0[r12];
        r15 = r12 & 192;
        if (r15 != r14) goto L_0x015b;
    L_0x0159:
        r15 = 1;
        goto L_0x015c;
    L_0x015b:
        r15 = 0;
    L_0x015c:
        if (r15 != 0) goto L_0x0162;
    L_0x015e:
        if (r6 != r1) goto L_0x0161;
    L_0x0160:
        return r5;
    L_0x0161:
        return r16;
    L_0x0162:
        r15 = r4 + 2;
        r15 = r0[r15];
        r9 = r15 & 192;
        if (r9 != r14) goto L_0x016c;
    L_0x016a:
        r9 = 1;
        goto L_0x016d;
    L_0x016c:
        r9 = 0;
    L_0x016d:
        if (r9 != 0) goto L_0x0173;
    L_0x016f:
        if (r6 != r1) goto L_0x0172;
    L_0x0171:
        return r5;
    L_0x0172:
        return r16;
    L_0x0173:
        r3 = r0[r3];
        r9 = r3 & 192;
        if (r9 != r14) goto L_0x017b;
    L_0x0179:
        r9 = 1;
        goto L_0x017c;
    L_0x017b:
        r9 = 0;
    L_0x017c:
        if (r9 != 0) goto L_0x0182;
    L_0x017e:
        if (r6 != r1) goto L_0x0181;
    L_0x0180:
        return r5;
    L_0x0181:
        return r16;
    L_0x0182:
        r9 = 3678080; // 0x381f80 float:5.154088E-39 double:1.817213E-317;
        r3 = r3 ^ r9;
        r9 = r15 << 6;
        r3 = r3 ^ r9;
        r9 = r12 << 12;
        r3 = r3 ^ r9;
        r7 = r7 << 18;
        r3 = r3 ^ r7;
        r7 = 1114111; // 0x10ffff float:1.561202E-39 double:5.50444E-318;
        if (r3 <= r7) goto L_0x0198;
    L_0x0194:
        if (r6 != r1) goto L_0x0197;
    L_0x0196:
        return r5;
    L_0x0197:
        return r16;
    L_0x0198:
        r7 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        r9 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        if (r9 <= r3) goto L_0x01a1;
    L_0x01a0:
        goto L_0x01a7;
    L_0x01a1:
        if (r7 < r3) goto L_0x01a7;
    L_0x01a3:
        if (r6 != r1) goto L_0x01a6;
    L_0x01a5:
        return r5;
    L_0x01a6:
        return r16;
    L_0x01a7:
        r7 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r3 >= r7) goto L_0x01af;
    L_0x01ab:
        if (r6 != r1) goto L_0x01ae;
    L_0x01ad:
        return r5;
    L_0x01ae:
        return r16;
    L_0x01af:
        r7 = r6 + 1;
        if (r6 != r1) goto L_0x01b4;
    L_0x01b3:
        return r5;
    L_0x01b4:
        if (r3 == r13) goto L_0x01c8;
    L_0x01b6:
        if (r3 == r11) goto L_0x01c8;
    L_0x01b8:
        if (r3 < 0) goto L_0x01bc;
    L_0x01ba:
        if (r10 >= r3) goto L_0x01c3;
    L_0x01bc:
        if (r8 <= r3) goto L_0x01bf;
    L_0x01be:
        goto L_0x01c5;
    L_0x01bf:
        r6 = 159; // 0x9f float:2.23E-43 double:7.86E-322;
        if (r6 < r3) goto L_0x01c5;
    L_0x01c3:
        r6 = 1;
        goto L_0x01c6;
    L_0x01c5:
        r6 = 0;
    L_0x01c6:
        if (r6 != 0) goto L_0x01cd;
    L_0x01c8:
        r6 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        if (r3 != r6) goto L_0x01ce;
    L_0x01cd:
        return r16;
    L_0x01ce:
        r6 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r3 >= r6) goto L_0x01d3;
    L_0x01d2:
        goto L_0x01d5;
    L_0x01d3:
        r17 = 2;
    L_0x01d5:
        r5 = r5 + r17;
        r4 = r4 + 4;
        goto L_0x00c8;
    L_0x01db:
        if (r6 != r1) goto L_0x01de;
    L_0x01dd:
        return r5;
    L_0x01de:
        return r16;
    L_0x01df:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ByteStringKt.codePointIndexToCharIndex(byte[], int):int");
    }
}
