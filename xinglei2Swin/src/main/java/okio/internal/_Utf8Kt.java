package okio.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "okio"}, k = 2, mv = {1, 1, 16})
public final class _Utf8Kt {
    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        return commonToUtf8String(bArr, i, i2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String commonToUtf8String(@org.jetbrains.annotations.NotNull byte[] r17, int r18, int r19) {
        /*
        r0 = r17;
        r1 = r18;
        r2 = r19;
        r3 = "$this$commonToUtf8String";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r0, r3);
        if (r1 < 0) goto L_0x01a9;
    L_0x000d:
        r3 = r0.length;
        if (r2 > r3) goto L_0x01a9;
    L_0x0010:
        if (r1 > r2) goto L_0x01a9;
    L_0x0012:
        r3 = r2 - r1;
        r3 = new char[r3];
        r4 = 0;
        r5 = 0;
    L_0x0018:
        if (r1 >= r2) goto L_0x01a3;
    L_0x001a:
        r6 = r0[r1];
        if (r6 < 0) goto L_0x0039;
    L_0x001e:
        r6 = (char) r6;
        r7 = r5 + 1;
        r3[r5] = r6;
        r1 = r1 + 1;
    L_0x0025:
        if (r1 >= r2) goto L_0x0037;
    L_0x0027:
        r5 = r0[r1];
        if (r5 < 0) goto L_0x0037;
    L_0x002b:
        r5 = r1 + 1;
        r1 = r0[r1];
        r1 = (char) r1;
        r6 = r7 + 1;
        r3[r7] = r1;
        r1 = r5;
        r7 = r6;
        goto L_0x0025;
    L_0x0037:
        r5 = r7;
        goto L_0x0018;
    L_0x0039:
        r7 = r6 >> 5;
        r8 = -2;
        r10 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r11 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        if (r7 != r8) goto L_0x0076;
    L_0x0043:
        r6 = r1 + 1;
        if (r2 > r6) goto L_0x004e;
    L_0x0047:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
    L_0x004c:
        r12 = 1;
        goto L_0x0074;
    L_0x004e:
        r7 = r0[r1];
        r6 = r0[r6];
        r8 = r6 & 192;
        if (r8 != r10) goto L_0x0058;
    L_0x0056:
        r8 = 1;
        goto L_0x0059;
    L_0x0058:
        r8 = 0;
    L_0x0059:
        if (r8 != 0) goto L_0x0061;
    L_0x005b:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x004c;
    L_0x0061:
        r6 = r6 ^ 3968;
        r7 = r7 << 6;
        r6 = r6 ^ r7;
        if (r6 >= r10) goto L_0x006e;
    L_0x0068:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x0073;
    L_0x006e:
        r6 = (char) r6;
        r7 = r5 + 1;
        r3[r5] = r6;
    L_0x0073:
        r12 = 2;
    L_0x0074:
        r1 = r1 + r12;
        goto L_0x0037;
    L_0x0076:
        r7 = r6 >> 4;
        r13 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        r14 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        r15 = 3;
        if (r7 != r8) goto L_0x00e6;
    L_0x0081:
        r6 = r1 + 2;
        if (r2 > r6) goto L_0x009a;
    L_0x0085:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        r5 = r1 + 1;
        if (r2 <= r5) goto L_0x004c;
    L_0x008e:
        r5 = r0[r5];
        r5 = r5 & 192;
        if (r5 != r10) goto L_0x0096;
    L_0x0094:
        r5 = 1;
        goto L_0x0097;
    L_0x0096:
        r5 = 0;
    L_0x0097:
        if (r5 != 0) goto L_0x0073;
    L_0x0099:
        goto L_0x004c;
    L_0x009a:
        r7 = r0[r1];
        r8 = r1 + 1;
        r8 = r0[r8];
        r9 = r8 & 192;
        if (r9 != r10) goto L_0x00a6;
    L_0x00a4:
        r9 = 1;
        goto L_0x00a7;
    L_0x00a6:
        r9 = 0;
    L_0x00a7:
        if (r9 != 0) goto L_0x00af;
    L_0x00a9:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x004c;
    L_0x00af:
        r6 = r0[r6];
        r9 = r6 & 192;
        if (r9 != r10) goto L_0x00b7;
    L_0x00b5:
        r12 = 1;
        goto L_0x00b8;
    L_0x00b7:
        r12 = 0;
    L_0x00b8:
        if (r12 != 0) goto L_0x00c0;
    L_0x00ba:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x0073;
    L_0x00c0:
        r9 = -123008; // 0xfffffffffffe1f80 float:NaN double:NaN;
        r6 = r6 ^ r9;
        r8 = r8 << 6;
        r6 = r6 ^ r8;
        r7 = r7 << 12;
        r6 = r6 ^ r7;
        r7 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        if (r6 >= r7) goto L_0x00d4;
    L_0x00ce:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x00e4;
    L_0x00d4:
        if (r13 <= r6) goto L_0x00d7;
    L_0x00d6:
        goto L_0x00df;
    L_0x00d7:
        if (r14 < r6) goto L_0x00df;
    L_0x00d9:
        r6 = (char) r11;
        r7 = r5 + 1;
        r3[r5] = r6;
        goto L_0x00e4;
    L_0x00df:
        r6 = (char) r6;
        r7 = r5 + 1;
        r3[r5] = r6;
    L_0x00e4:
        r12 = 3;
        goto L_0x0074;
    L_0x00e6:
        r6 = r6 >> 3;
        if (r6 != r8) goto L_0x019a;
    L_0x00ea:
        r6 = r1 + 3;
        if (r2 > r6) goto L_0x0117;
    L_0x00ee:
        r6 = r5 + 1;
        r3[r5] = r11;
        r5 = r1 + 1;
        if (r2 <= r5) goto L_0x0114;
    L_0x00f6:
        r5 = r0[r5];
        r5 = r5 & 192;
        if (r5 != r10) goto L_0x00fe;
    L_0x00fc:
        r5 = 1;
        goto L_0x00ff;
    L_0x00fe:
        r5 = 0;
    L_0x00ff:
        if (r5 != 0) goto L_0x0102;
    L_0x0101:
        goto L_0x0114;
    L_0x0102:
        r5 = r1 + 2;
        if (r2 <= r5) goto L_0x0111;
    L_0x0106:
        r5 = r0[r5];
        r5 = r5 & 192;
        if (r5 != r10) goto L_0x010e;
    L_0x010c:
        r12 = 1;
        goto L_0x010f;
    L_0x010e:
        r12 = 0;
    L_0x010f:
        if (r12 != 0) goto L_0x0198;
    L_0x0111:
        r15 = 2;
        goto L_0x0198;
    L_0x0114:
        r15 = 1;
        goto L_0x0198;
    L_0x0117:
        r7 = r0[r1];
        r8 = r1 + 1;
        r8 = r0[r8];
        r9 = r8 & 192;
        if (r9 != r10) goto L_0x0123;
    L_0x0121:
        r9 = 1;
        goto L_0x0124;
    L_0x0123:
        r9 = 0;
    L_0x0124:
        if (r9 != 0) goto L_0x012b;
    L_0x0126:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0114;
    L_0x012b:
        r9 = r1 + 2;
        r9 = r0[r9];
        r12 = r9 & 192;
        if (r12 != r10) goto L_0x0135;
    L_0x0133:
        r12 = 1;
        goto L_0x0136;
    L_0x0135:
        r12 = 0;
    L_0x0136:
        if (r12 != 0) goto L_0x013d;
    L_0x0138:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0111;
    L_0x013d:
        r6 = r0[r6];
        r12 = r6 & 192;
        if (r12 != r10) goto L_0x0146;
    L_0x0143:
        r16 = 1;
        goto L_0x0148;
    L_0x0146:
        r16 = 0;
    L_0x0148:
        if (r16 != 0) goto L_0x014f;
    L_0x014a:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0198;
    L_0x014f:
        r10 = 3678080; // 0x381f80 float:5.154088E-39 double:1.817213E-317;
        r6 = r6 ^ r10;
        r9 = r9 << 6;
        r6 = r6 ^ r9;
        r8 = r8 << 12;
        r6 = r6 ^ r8;
        r7 = r7 << 18;
        r6 = r6 ^ r7;
        r7 = 1114111; // 0x10ffff float:1.561202E-39 double:5.50444E-318;
        if (r6 <= r7) goto L_0x0166;
    L_0x0161:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0196;
    L_0x0166:
        if (r13 <= r6) goto L_0x0169;
    L_0x0168:
        goto L_0x0170;
    L_0x0169:
        if (r14 < r6) goto L_0x0170;
    L_0x016b:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0196;
    L_0x0170:
        r7 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r6 >= r7) goto L_0x0179;
    L_0x0174:
        r6 = r5 + 1;
        r3[r5] = r11;
        goto L_0x0196;
    L_0x0179:
        if (r6 == r11) goto L_0x0192;
    L_0x017b:
        r7 = r6 >>> 10;
        r8 = 55232; // 0xd7c0 float:7.7397E-41 double:2.7288E-319;
        r7 = r7 + r8;
        r7 = (char) r7;
        r8 = r5 + 1;
        r3[r5] = r7;
        r5 = r6 & 1023;
        r6 = 56320; // 0xdc00 float:7.8921E-41 double:2.7826E-319;
        r5 = r5 + r6;
        r5 = (char) r5;
        r6 = r8 + 1;
        r3[r8] = r5;
        goto L_0x0196;
    L_0x0192:
        r6 = r5 + 1;
        r3[r5] = r11;
    L_0x0196:
        r9 = 4;
        r15 = 4;
    L_0x0198:
        r1 = r1 + r15;
        goto L_0x01a0;
    L_0x019a:
        r6 = r5 + 1;
        r3[r5] = r11;
        r1 = r1 + 1;
    L_0x01a0:
        r5 = r6;
        goto L_0x0018;
    L_0x01a3:
        r0 = new java.lang.String;
        r0.<init>(r3, r4, r5);
        return r0;
    L_0x01a9:
        r3 = new java.lang.ArrayIndexOutOfBoundsException;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "size=";
        r4.append(r5);
        r0 = r0.length;
        r4.append(r0);
        r0 = " beginIndex=";
        r4.append(r0);
        r4.append(r1);
        r0 = " endIndex=";
        r4.append(r0);
        r4.append(r2);
        r0 = r4.toString();
        r3.<init>(r0);
        goto L_0x01d2;
    L_0x01d1:
        throw r3;
    L_0x01d2:
        goto L_0x01d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._Utf8Kt.commonToUtf8String(byte[], int, int):java.lang.String");
    }

    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String str) {
        String str2;
        Intrinsics.checkParameterIsNotNull(str, "$this$commonAsUtf8ToByteArray");
        byte[] bArr = new byte[(str.length() * 4)];
        int length = str.length();
        int i = 0;
        while (true) {
            str2 = "java.util.Arrays.copyOf(this, newSize)";
            if (i < length) {
                char charAt = str.charAt(i);
                if (charAt >= '') {
                    break;
                }
                bArr[i] = (byte) charAt;
                i++;
            } else {
                str = Arrays.copyOf(bArr, str.length());
                Intrinsics.checkExpressionValueIsNotNull(str, str2);
                return str;
            }
        }
        length = str.length();
        int i2 = i;
        while (i < length) {
            char charAt2 = str.charAt(i);
            int i3;
            int i4;
            if (charAt2 < '') {
                i3 = i2 + 1;
                bArr[i2] = (byte) charAt2;
                i++;
                while (i < length && str.charAt(i) < '') {
                    i2 = i + 1;
                    i4 = i3 + 1;
                    bArr[i3] = (byte) str.charAt(i);
                    i = i2;
                    i3 = i4;
                }
                i2 = i3;
            } else {
                if (charAt2 < 'ࠀ') {
                    int i5 = i2 + 1;
                    bArr[i2] = (byte) ((charAt2 >> 6) | 192);
                    i4 = i5 + 1;
                    bArr[i5] = (byte) ((charAt2 & 63) | 128);
                } else {
                    int i6;
                    if ('?' <= charAt2) {
                        if ('?' >= charAt2) {
                            if (charAt2 <= CharCompanionObject.MAX_HIGH_SURROGATE) {
                                i6 = i + 1;
                                if (length > i6) {
                                    char charAt3 = str.charAt(i6);
                                    if (CharCompanionObject.MIN_LOW_SURROGATE <= charAt3) {
                                        if ('?' >= charAt3) {
                                            i4 = ((charAt2 << 10) + str.charAt(i6)) - 56613888;
                                            i6 = i2 + 1;
                                            bArr[i2] = (byte) ((i4 >> 18) | 240);
                                            i3 = i6 + 1;
                                            bArr[i6] = (byte) (((i4 >> 12) & 63) | 128);
                                            i6 = i3 + 1;
                                            bArr[i3] = (byte) (((i4 >> 6) & 63) | 128);
                                            i4 = i6 + 1;
                                            bArr[i6] = (byte) ((i4 & 63) | 128);
                                            i += 2;
                                            i2 = i4;
                                        }
                                    }
                                }
                            }
                            i4 = i2 + 1;
                            bArr[i2] = Utf8.REPLACEMENT_BYTE;
                        }
                    }
                    i6 = i2 + 1;
                    bArr[i2] = (byte) ((charAt2 >> 12) | 224);
                    i3 = i6 + 1;
                    bArr[i6] = (byte) (((charAt2 >> 6) & 63) | 128);
                    i4 = i3 + 1;
                    bArr[i3] = (byte) ((charAt2 & 63) | 128);
                }
                i++;
                i2 = i4;
            }
        }
        str = Arrays.copyOf(bArr, i2);
        Intrinsics.checkExpressionValueIsNotNull(str, str2);
        return str;
    }
}
