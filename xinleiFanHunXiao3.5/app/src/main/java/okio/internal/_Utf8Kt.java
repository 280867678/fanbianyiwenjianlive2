package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m104d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "okio"}, m103k = 2, m102mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class _Utf8Kt {
    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        return commonToUtf8String(bArr, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
        if (((r17[r5] & 192) == 128) == false) goto L_0x004c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x010f, code lost:
        if (((r17[r5] & 192) == 128) == false) goto L_0x0111;
     */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String commonToUtf8String(@NotNull byte[] commonToUtf8String, int i, int i2) {
        int i3;
        int i4 = i;
        Intrinsics.checkParameterIsNotNull(commonToUtf8String, "$this$commonToUtf8String");
        if (i4 < 0 || i2 > commonToUtf8String.length || i4 > i2) {
            throw new ArrayIndexOutOfBoundsException("size=" + commonToUtf8String.length + " beginIndex=" + i4 + " endIndex=" + i2);
        }
        char[] cArr = new char[i2 - i4];
        int i5 = 0;
        while (i4 < i2) {
            byte b = commonToUtf8String[i4];
            if (b >= 0) {
                i5++;
                cArr[i5] = (char) b;
                i4++;
                while (i4 < i2 && commonToUtf8String[i4] >= 0) {
                    i4++;
                    i5++;
                    cArr[i5] = (char) commonToUtf8String[i4];
                }
            } else {
                if ((b >> 5) == -2) {
                    int i6 = i4 + 1;
                    if (i2 <= i6) {
                        i5++;
                        cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                    } else {
                        byte b2 = commonToUtf8String[i4];
                        byte b3 = commonToUtf8String[i6];
                        if (!((b3 & 192) == 128)) {
                            i5++;
                            cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                        } else {
                            int i7 = (b3 ^ ByteCompanionObject.MIN_VALUE) ^ (b2 << 6);
                            if (i7 < 128) {
                                i5++;
                                cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            } else {
                                i5++;
                                cArr[i5] = (char) i7;
                            }
                            i3 = 2;
                        }
                    }
                    i3 = 1;
                } else {
                    int i8 = 3;
                    if ((b >> 4) == -2) {
                        int i9 = i4 + 2;
                        if (i2 <= i9) {
                            i5++;
                            cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                            int i10 = i4 + 1;
                            if (i2 > i10) {
                            }
                            i3 = 1;
                        } else {
                            byte b4 = commonToUtf8String[i4];
                            byte b5 = commonToUtf8String[i4 + 1];
                            if (!((b5 & 192) == 128)) {
                                i5++;
                                cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                i3 = 1;
                            } else {
                                byte b6 = commonToUtf8String[i9];
                                if (!((b6 & 192) == 128)) {
                                    i5++;
                                    cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                    i3 = 2;
                                } else {
                                    int i11 = ((b6 ^ ByteCompanionObject.MIN_VALUE) ^ (b5 << 6)) ^ (b4 << 12);
                                    if (i11 < 2048) {
                                        i5++;
                                        cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                    } else if (55296 <= i11 && 57343 >= i11) {
                                        i5++;
                                        cArr[i5] = (char) Utf8.REPLACEMENT_CODE_POINT;
                                    } else {
                                        i5++;
                                        cArr[i5] = (char) i11;
                                    }
                                    i3 = 3;
                                }
                            }
                        }
                    } else if ((b >> 3) == -2) {
                        int i12 = i4 + 3;
                        if (i2 <= i12) {
                            i5++;
                            cArr[i5] = 65533;
                            int i13 = i4 + 1;
                            if (i2 > i13) {
                                if ((commonToUtf8String[i13] & 192) == 128) {
                                    int i14 = i4 + 2;
                                    if (i2 > i14) {
                                    }
                                    i8 = 2;
                                    i4 += i8;
                                }
                            }
                            i8 = 1;
                            i4 += i8;
                        } else {
                            byte b7 = commonToUtf8String[i4];
                            byte b8 = commonToUtf8String[i4 + 1];
                            if (!((b8 & 192) == 128)) {
                                i5++;
                                cArr[i5] = 65533;
                                i8 = 1;
                                i4 += i8;
                            } else {
                                byte b9 = commonToUtf8String[i4 + 2];
                                if (!((b9 & 192) == 128)) {
                                    i5++;
                                    cArr[i5] = 65533;
                                    i8 = 2;
                                    i4 += i8;
                                } else {
                                    byte b10 = commonToUtf8String[i12];
                                    if (!((b10 & 192) == 128)) {
                                        i5++;
                                        cArr[i5] = 65533;
                                    } else {
                                        int i15 = (((b10 ^ ByteCompanionObject.MIN_VALUE) ^ (b9 << 6)) ^ (b8 << 12)) ^ (b7 << 18);
                                        if (i15 > 1114111) {
                                            i5++;
                                            cArr[i5] = 65533;
                                        } else if (55296 <= i15 && 57343 >= i15) {
                                            i5++;
                                            cArr[i5] = 65533;
                                        } else if (i15 < 65536) {
                                            i5++;
                                            cArr[i5] = 65533;
                                        } else if (i15 != 65533) {
                                            int i16 = i5 + 1;
                                            cArr[i5] = (char) ((i15 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                            i5 = i16 + 1;
                                            cArr[i16] = (char) ((i15 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                        } else {
                                            i5++;
                                            cArr[i5] = 65533;
                                        }
                                        i8 = 4;
                                    }
                                    i4 += i8;
                                }
                            }
                        }
                    } else {
                        i5++;
                        cArr[i5] = 65533;
                        i4++;
                    }
                }
                i4 += i3;
            }
        }
        return new String(cArr, 0, i5);
    }

    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String commonAsUtf8ToByteArray) {
        int i;
        char charAt;
        Intrinsics.checkParameterIsNotNull(commonAsUtf8ToByteArray, "$this$commonAsUtf8ToByteArray");
        byte[] bArr = new byte[commonAsUtf8ToByteArray.length() * 4];
        int length = commonAsUtf8ToByteArray.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt2 = commonAsUtf8ToByteArray.charAt(i2);
            if (charAt2 >= 128) {
                int length2 = commonAsUtf8ToByteArray.length();
                int i3 = i2;
                while (i2 < length2) {
                    char charAt3 = commonAsUtf8ToByteArray.charAt(i2);
                    if (charAt3 < 128) {
                        int i4 = i3 + 1;
                        bArr[i3] = (byte) charAt3;
                        i2++;
                        while (i2 < length2 && commonAsUtf8ToByteArray.charAt(i2) < 128) {
                            i2++;
                            i4++;
                            bArr[i4] = (byte) commonAsUtf8ToByteArray.charAt(i2);
                        }
                        i3 = i4;
                    } else {
                        if (charAt3 < 2048) {
                            int i5 = i3 + 1;
                            bArr[i3] = (byte) ((charAt3 >> 6) | 192);
                            i3 = i5 + 1;
                            bArr[i5] = (byte) ((charAt3 & '?') | 128);
                        } else if (55296 > charAt3 || 57343 < charAt3) {
                            int i6 = i3 + 1;
                            bArr[i3] = (byte) ((charAt3 >> '\f') | 224);
                            int i7 = i6 + 1;
                            bArr[i6] = (byte) (((charAt3 >> 6) & 63) | 128);
                            i3 = i7 + 1;
                            bArr[i7] = (byte) ((charAt3 & '?') | 128);
                        } else if (charAt3 > 56319 || length2 <= (i = i2 + 1) || 56320 > (charAt = commonAsUtf8ToByteArray.charAt(i)) || 57343 < charAt) {
                            i3++;
                            bArr[i3] = Utf8.REPLACEMENT_BYTE;
                        } else {
                            int charAt4 = ((charAt3 << '\n') + commonAsUtf8ToByteArray.charAt(i)) - 56613888;
                            int i8 = i3 + 1;
                            bArr[i3] = (byte) ((charAt4 >> 18) | 240);
                            int i9 = i8 + 1;
                            bArr[i8] = (byte) (((charAt4 >> 12) & 63) | 128);
                            int i10 = i9 + 1;
                            bArr[i9] = (byte) (((charAt4 >> 6) & 63) | 128);
                            i3 = i10 + 1;
                            bArr[i10] = (byte) ((charAt4 & 63) | 128);
                            i2 += 2;
                        }
                        i2++;
                    }
                }
                byte[] copyOf = Arrays.copyOf(bArr, i3);
                Intrinsics.checkExpressionValueIsNotNull(copyOf, "java.util.Arrays.copyOf(this, newSize)");
                return copyOf;
            }
            bArr[i2] = (byte) charAt2;
            i2++;
        }
        byte[] copyOf2 = Arrays.copyOf(bArr, commonAsUtf8ToByteArray.length());
        Intrinsics.checkExpressionValueIsNotNull(copyOf2, "java.util.Arrays.copyOf(this, newSize)");
        return copyOf2;
    }
}
