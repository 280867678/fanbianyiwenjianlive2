package okio;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\b\u001a1\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a1\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a1\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a1\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a1\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a1\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\b\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", "size", "okio"}, k = 2, mv = {1, 1, 16})
@JvmName(name = "Utf8")
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = (byte) 63;
    public static final char REPLACEMENT_CHARACTER = '�';
    public static final int REPLACEMENT_CODE_POINT = 65533;

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean isIsoControl(int r2) {
        /*
        if (r2 < 0) goto L_0x0006;
    L_0x0002:
        r0 = 31;
        if (r0 >= r2) goto L_0x000f;
    L_0x0006:
        r0 = 159; // 0x9f float:2.23E-43 double:7.86E-322;
        r1 = 127; // 0x7f float:1.78E-43 double:6.27E-322;
        if (r1 <= r2) goto L_0x000d;
    L_0x000c:
        goto L_0x0011;
    L_0x000d:
        if (r0 < r2) goto L_0x0011;
    L_0x000f:
        r2 = 1;
        goto L_0x0012;
    L_0x0011:
        r2 = 0;
    L_0x0012:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.isIsoControl(int):boolean");
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 192) == 128;
    }

    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull String str) {
        return size$default(str, 0, 0, 3, null);
    }

    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull String str, int i) {
        return size$default(str, i, 0, 2, null);
    }

    public static /* synthetic */ long size$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != null) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return size(str, i, i2);
    }

    @JvmOverloads
    @JvmName(name = "size")
    public static final long size(@NotNull String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "$this$utf8Size");
        Object obj = 1;
        if ((i >= 0 ? 1 : null) != null) {
            if ((i2 >= i ? 1 : null) != null) {
                if (i2 > str.length()) {
                    obj = null;
                }
                if (obj != null) {
                    long j = 0;
                    while (i < i2) {
                        char charAt = str.charAt(i);
                        if (charAt < '') {
                            j++;
                        } else {
                            int i3;
                            if (charAt < 'ࠀ') {
                                i3 = 2;
                            } else {
                                if (charAt >= '?') {
                                    if (charAt <= '?') {
                                        char charAt2;
                                        int i4 = i + 1;
                                        if (i4 < i2) {
                                            charAt2 = str.charAt(i4);
                                        } else {
                                            charAt2 = '\u0000';
                                        }
                                        if (charAt <= CharCompanionObject.MAX_HIGH_SURROGATE && charAt2 >= CharCompanionObject.MIN_LOW_SURROGATE) {
                                            if (charAt2 <= '?') {
                                                j += (long) 4;
                                                i += 2;
                                            }
                                        }
                                        j++;
                                        i = i4;
                                    }
                                }
                                i3 = 3;
                            }
                            j += (long) i3;
                        }
                        i++;
                    }
                    return j;
                }
                i = new StringBuilder();
                i.append("endIndex > string.length: ");
                i.append(i2);
                i.append(" > ");
                i.append(str.length());
                throw new IllegalArgumentException(i.toString().toString());
            }
            str = new StringBuilder();
            str.append("endIndex < beginIndex: ");
            str.append(i2);
            str.append(" < ");
            str.append(i);
            throw new IllegalArgumentException(str.toString().toString());
        }
        str = new StringBuilder();
        str.append("beginIndex < 0: ");
        str.append(i);
        throw new IllegalArgumentException(str.toString().toString());
    }

    public static final void processUtf8Bytes(@NotNull String str, int i, int i2, @NotNull Function1<? super Byte, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(str, "$this$processUtf8Bytes");
        Intrinsics.checkParameterIsNotNull(function1, "yield");
        while (i < i2) {
            char charAt = str.charAt(i);
            int i3;
            if (charAt < '') {
                function1.invoke(Byte.valueOf((byte) charAt));
                i++;
                while (i < i2 && str.charAt(i) < '') {
                    i3 = i + 1;
                    function1.invoke(Byte.valueOf((byte) str.charAt(i)));
                    i = i3;
                }
            } else {
                if (charAt < 'ࠀ') {
                    function1.invoke(Byte.valueOf((byte) ((charAt >> 6) | 192)));
                    function1.invoke(Byte.valueOf((byte) ((charAt & 63) | 128)));
                } else {
                    if ('?' <= charAt) {
                        if ('?' >= charAt) {
                            if (charAt <= CharCompanionObject.MAX_HIGH_SURROGATE) {
                                int i4 = i + 1;
                                if (i2 > i4) {
                                    char charAt2 = str.charAt(i4);
                                    if (CharCompanionObject.MIN_LOW_SURROGATE <= charAt2) {
                                        if ('?' >= charAt2) {
                                            i3 = ((charAt << 10) + str.charAt(i4)) - 56613888;
                                            function1.invoke(Byte.valueOf((byte) ((i3 >> 18) | 240)));
                                            function1.invoke(Byte.valueOf((byte) (((i3 >> 12) & 63) | 128)));
                                            function1.invoke(Byte.valueOf((byte) (((i3 >> 6) & 63) | 128)));
                                            function1.invoke(Byte.valueOf((byte) ((i3 & 63) | 128)));
                                            i += 2;
                                        }
                                    }
                                }
                            }
                            function1.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                        }
                    }
                    function1.invoke(Byte.valueOf((byte) ((charAt >> 12) | 224)));
                    function1.invoke(Byte.valueOf((byte) (((charAt >> 6) & 63) | 128)));
                    function1.invoke(Byte.valueOf((byte) ((charAt & 63) | 128)));
                }
                i++;
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void processUtf8CodePoints(@org.jetbrains.annotations.NotNull byte[] r16, int r17, int r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r19) {
        /*
        r0 = r16;
        r1 = r18;
        r2 = r19;
        r3 = "$this$processUtf8CodePoints";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r0, r3);
        r3 = "yield";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r3);
        r3 = r17;
    L_0x0012:
        if (r3 >= r1) goto L_0x018c;
    L_0x0014:
        r4 = r0[r3];
        if (r4 < 0) goto L_0x0034;
    L_0x0018:
        r4 = java.lang.Integer.valueOf(r4);
        r2.invoke(r4);
        r3 = r3 + 1;
    L_0x0021:
        if (r3 >= r1) goto L_0x0012;
    L_0x0023:
        r4 = r0[r3];
        if (r4 < 0) goto L_0x0012;
    L_0x0027:
        r4 = r3 + 1;
        r3 = r0[r3];
        r3 = java.lang.Integer.valueOf(r3);
        r2.invoke(r3);
        r3 = r4;
        goto L_0x0021;
    L_0x0034:
        r5 = r4 >> 5;
        r6 = -2;
        r8 = 0;
        r9 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r10 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        r11 = 1;
        if (r5 != r6) goto L_0x006e;
    L_0x0040:
        r4 = r3 + 1;
        if (r1 > r4) goto L_0x004c;
    L_0x0044:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x006c;
    L_0x004c:
        r5 = r0[r3];
        r4 = r0[r4];
        r6 = r4 & 192;
        if (r6 != r9) goto L_0x0055;
    L_0x0054:
        r8 = 1;
    L_0x0055:
        if (r8 != 0) goto L_0x0058;
    L_0x0057:
        goto L_0x0044;
    L_0x0058:
        r4 = r4 ^ 3968;
        r5 = r5 << 6;
        r4 = r4 ^ r5;
        if (r4 >= r9) goto L_0x0064;
    L_0x005f:
        r4 = java.lang.Integer.valueOf(r10);
        goto L_0x0068;
    L_0x0064:
        r4 = java.lang.Integer.valueOf(r4);
    L_0x0068:
        r2.invoke(r4);
        r11 = 2;
    L_0x006c:
        r3 = r3 + r11;
        goto L_0x0012;
    L_0x006e:
        r5 = r4 >> 4;
        r12 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        r13 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        r14 = 3;
        if (r5 != r6) goto L_0x00e3;
    L_0x0079:
        r4 = r3 + 2;
        if (r1 > r4) goto L_0x0096;
    L_0x007d:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        r4 = r3 + 1;
        if (r1 <= r4) goto L_0x0094;
    L_0x0088:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x008f;
    L_0x008e:
        r8 = 1;
    L_0x008f:
        if (r8 != 0) goto L_0x0092;
    L_0x0091:
        goto L_0x0094;
    L_0x0092:
        r7 = 2;
        goto L_0x00e0;
    L_0x0094:
        r7 = 1;
        goto L_0x00e0;
    L_0x0096:
        r5 = r0[r3];
        r6 = r3 + 1;
        r6 = r0[r6];
        r15 = r6 & 192;
        if (r15 != r9) goto L_0x00a2;
    L_0x00a0:
        r15 = 1;
        goto L_0x00a3;
    L_0x00a2:
        r15 = 0;
    L_0x00a3:
        if (r15 != 0) goto L_0x00ad;
    L_0x00a5:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0094;
    L_0x00ad:
        r4 = r0[r4];
        r15 = r4 & 192;
        if (r15 != r9) goto L_0x00b4;
    L_0x00b3:
        r8 = 1;
    L_0x00b4:
        if (r8 != 0) goto L_0x00be;
    L_0x00b6:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0092;
    L_0x00be:
        r7 = -123008; // 0xfffffffffffe1f80 float:NaN double:NaN;
        r4 = r4 ^ r7;
        r6 = r6 << 6;
        r4 = r4 ^ r6;
        r5 = r5 << 12;
        r4 = r4 ^ r5;
        r5 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        if (r4 >= r5) goto L_0x00d4;
    L_0x00cc:
        r4 = java.lang.Integer.valueOf(r10);
    L_0x00d0:
        r2.invoke(r4);
        goto L_0x00df;
    L_0x00d4:
        if (r12 <= r4) goto L_0x00d7;
    L_0x00d6:
        goto L_0x00da;
    L_0x00d7:
        if (r13 < r4) goto L_0x00da;
    L_0x00d9:
        goto L_0x00cc;
    L_0x00da:
        r4 = java.lang.Integer.valueOf(r4);
        goto L_0x00d0;
    L_0x00df:
        r7 = 3;
    L_0x00e0:
        r3 = r3 + r7;
        goto L_0x0012;
    L_0x00e3:
        r4 = r4 >> 3;
        if (r4 != r6) goto L_0x0181;
    L_0x00e7:
        r4 = r3 + 3;
        if (r1 > r4) goto L_0x0115;
    L_0x00eb:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        r4 = r3 + 1;
        if (r1 <= r4) goto L_0x0112;
    L_0x00f6:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x00fe;
    L_0x00fc:
        r4 = 1;
        goto L_0x00ff;
    L_0x00fe:
        r4 = 0;
    L_0x00ff:
        if (r4 != 0) goto L_0x0102;
    L_0x0101:
        goto L_0x0112;
    L_0x0102:
        r4 = r3 + 2;
        if (r1 <= r4) goto L_0x010f;
    L_0x0106:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x010d;
    L_0x010c:
        r8 = 1;
    L_0x010d:
        if (r8 != 0) goto L_0x017e;
    L_0x010f:
        r14 = 2;
        goto L_0x017e;
    L_0x0112:
        r14 = 1;
        goto L_0x017e;
    L_0x0115:
        r5 = r0[r3];
        r6 = r3 + 1;
        r6 = r0[r6];
        r15 = r6 & 192;
        if (r15 != r9) goto L_0x0121;
    L_0x011f:
        r15 = 1;
        goto L_0x0122;
    L_0x0121:
        r15 = 0;
    L_0x0122:
        if (r15 != 0) goto L_0x012c;
    L_0x0124:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0112;
    L_0x012c:
        r15 = r3 + 2;
        r15 = r0[r15];
        r7 = r15 & 192;
        if (r7 != r9) goto L_0x0136;
    L_0x0134:
        r7 = 1;
        goto L_0x0137;
    L_0x0136:
        r7 = 0;
    L_0x0137:
        if (r7 != 0) goto L_0x0141;
    L_0x0139:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x010f;
    L_0x0141:
        r4 = r0[r4];
        r7 = r4 & 192;
        if (r7 != r9) goto L_0x0148;
    L_0x0147:
        r8 = 1;
    L_0x0148:
        if (r8 != 0) goto L_0x0152;
    L_0x014a:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        goto L_0x017e;
    L_0x0152:
        r7 = 3678080; // 0x381f80 float:5.154088E-39 double:1.817213E-317;
        r4 = r4 ^ r7;
        r7 = r15 << 6;
        r4 = r4 ^ r7;
        r6 = r6 << 12;
        r4 = r4 ^ r6;
        r5 = r5 << 18;
        r4 = r4 ^ r5;
        r5 = 1114111; // 0x10ffff float:1.561202E-39 double:5.50444E-318;
        if (r4 <= r5) goto L_0x016c;
    L_0x0164:
        r4 = java.lang.Integer.valueOf(r10);
    L_0x0168:
        r2.invoke(r4);
        goto L_0x017c;
    L_0x016c:
        if (r12 <= r4) goto L_0x016f;
    L_0x016e:
        goto L_0x0172;
    L_0x016f:
        if (r13 < r4) goto L_0x0172;
    L_0x0171:
        goto L_0x0164;
    L_0x0172:
        r5 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r4 >= r5) goto L_0x0177;
    L_0x0176:
        goto L_0x0164;
    L_0x0177:
        r4 = java.lang.Integer.valueOf(r4);
        goto L_0x0168;
    L_0x017c:
        r7 = 4;
        r14 = 4;
    L_0x017e:
        r3 = r3 + r14;
        goto L_0x0012;
    L_0x0181:
        r4 = java.lang.Integer.valueOf(r10);
        r2.invoke(r4);
        r3 = r3 + 1;
        goto L_0x0012;
    L_0x018c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf8CodePoints(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void processUtf16Chars(@org.jetbrains.annotations.NotNull byte[] r16, int r17, int r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Character, kotlin.Unit> r19) {
        /*
        r0 = r16;
        r1 = r18;
        r2 = r19;
        r3 = "$this$processUtf16Chars";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r0, r3);
        r3 = "yield";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r3);
        r3 = r17;
    L_0x0012:
        if (r3 >= r1) goto L_0x01a7;
    L_0x0014:
        r4 = r0[r3];
        if (r4 < 0) goto L_0x0036;
    L_0x0018:
        r4 = (char) r4;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        r3 = r3 + 1;
    L_0x0022:
        if (r3 >= r1) goto L_0x0012;
    L_0x0024:
        r4 = r0[r3];
        if (r4 < 0) goto L_0x0012;
    L_0x0028:
        r4 = r3 + 1;
        r3 = r0[r3];
        r3 = (char) r3;
        r3 = java.lang.Character.valueOf(r3);
        r2.invoke(r3);
        r3 = r4;
        goto L_0x0022;
    L_0x0036:
        r5 = r4 >> 5;
        r6 = -2;
        r8 = 0;
        r9 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r10 = 65533; // 0xfffd float:9.1831E-41 double:3.23776E-319;
        r11 = 1;
        if (r5 != r6) goto L_0x006f;
    L_0x0042:
        r4 = r3 + 1;
        if (r1 > r4) goto L_0x004f;
    L_0x0046:
        r4 = (char) r10;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        goto L_0x006d;
    L_0x004f:
        r5 = r0[r3];
        r4 = r0[r4];
        r6 = r4 & 192;
        if (r6 != r9) goto L_0x0058;
    L_0x0057:
        r8 = 1;
    L_0x0058:
        if (r8 != 0) goto L_0x005b;
    L_0x005a:
        goto L_0x0046;
    L_0x005b:
        r4 = r4 ^ 3968;
        r5 = r5 << 6;
        r4 = r4 ^ r5;
        if (r4 >= r9) goto L_0x0064;
    L_0x0062:
        r4 = (char) r10;
        goto L_0x0065;
    L_0x0064:
        r4 = (char) r4;
    L_0x0065:
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        r11 = 2;
    L_0x006d:
        r3 = r3 + r11;
        goto L_0x0012;
    L_0x006f:
        r5 = r4 >> 4;
        r12 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        r13 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;
        r14 = 3;
        if (r5 != r6) goto L_0x00e5;
    L_0x007a:
        r4 = r3 + 2;
        if (r1 > r4) goto L_0x0098;
    L_0x007e:
        r4 = (char) r10;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        r4 = r3 + 1;
        if (r1 <= r4) goto L_0x0096;
    L_0x008a:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x0091;
    L_0x0090:
        r8 = 1;
    L_0x0091:
        if (r8 != 0) goto L_0x0094;
    L_0x0093:
        goto L_0x0096;
    L_0x0094:
        r7 = 2;
        goto L_0x00e2;
    L_0x0096:
        r7 = 1;
        goto L_0x00e2;
    L_0x0098:
        r5 = r0[r3];
        r6 = r3 + 1;
        r6 = r0[r6];
        r15 = r6 & 192;
        if (r15 != r9) goto L_0x00a4;
    L_0x00a2:
        r15 = 1;
        goto L_0x00a5;
    L_0x00a4:
        r15 = 0;
    L_0x00a5:
        if (r15 != 0) goto L_0x00b0;
    L_0x00a7:
        r4 = (char) r10;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        goto L_0x0096;
    L_0x00b0:
        r4 = r0[r4];
        r15 = r4 & 192;
        if (r15 != r9) goto L_0x00b7;
    L_0x00b6:
        r8 = 1;
    L_0x00b7:
        if (r8 != 0) goto L_0x00c2;
    L_0x00b9:
        r4 = (char) r10;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        goto L_0x0094;
    L_0x00c2:
        r7 = -123008; // 0xfffffffffffe1f80 float:NaN double:NaN;
        r4 = r4 ^ r7;
        r6 = r6 << 6;
        r4 = r4 ^ r6;
        r5 = r5 << 12;
        r4 = r4 ^ r5;
        r5 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        if (r4 >= r5) goto L_0x00d9;
    L_0x00d0:
        r4 = (char) r10;
    L_0x00d1:
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
        goto L_0x00e1;
    L_0x00d9:
        if (r12 <= r4) goto L_0x00dc;
    L_0x00db:
        goto L_0x00df;
    L_0x00dc:
        if (r13 < r4) goto L_0x00df;
    L_0x00de:
        goto L_0x00d0;
    L_0x00df:
        r4 = (char) r4;
        goto L_0x00d1;
    L_0x00e1:
        r7 = 3;
    L_0x00e2:
        r3 = r3 + r7;
        goto L_0x0012;
    L_0x00e5:
        r4 = r4 >> 3;
        if (r4 != r6) goto L_0x019c;
    L_0x00e9:
        r4 = r3 + 3;
        if (r1 > r4) goto L_0x0117;
    L_0x00ed:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        r4 = r3 + 1;
        if (r1 <= r4) goto L_0x0114;
    L_0x00f8:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x0100;
    L_0x00fe:
        r4 = 1;
        goto L_0x0101;
    L_0x0100:
        r4 = 0;
    L_0x0101:
        if (r4 != 0) goto L_0x0104;
    L_0x0103:
        goto L_0x0114;
    L_0x0104:
        r4 = r3 + 2;
        if (r1 <= r4) goto L_0x0111;
    L_0x0108:
        r4 = r0[r4];
        r4 = r4 & 192;
        if (r4 != r9) goto L_0x010f;
    L_0x010e:
        r8 = 1;
    L_0x010f:
        if (r8 != 0) goto L_0x0199;
    L_0x0111:
        r14 = 2;
        goto L_0x0199;
    L_0x0114:
        r14 = 1;
        goto L_0x0199;
    L_0x0117:
        r5 = r0[r3];
        r6 = r3 + 1;
        r6 = r0[r6];
        r15 = r6 & 192;
        if (r15 != r9) goto L_0x0123;
    L_0x0121:
        r15 = 1;
        goto L_0x0124;
    L_0x0123:
        r15 = 0;
    L_0x0124:
        if (r15 != 0) goto L_0x012e;
    L_0x0126:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0114;
    L_0x012e:
        r15 = r3 + 2;
        r15 = r0[r15];
        r7 = r15 & 192;
        if (r7 != r9) goto L_0x0138;
    L_0x0136:
        r7 = 1;
        goto L_0x0139;
    L_0x0138:
        r7 = 0;
    L_0x0139:
        if (r7 != 0) goto L_0x0143;
    L_0x013b:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0111;
    L_0x0143:
        r4 = r0[r4];
        r7 = r4 & 192;
        if (r7 != r9) goto L_0x014a;
    L_0x0149:
        r8 = 1;
    L_0x014a:
        if (r8 != 0) goto L_0x0154;
    L_0x014c:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0199;
    L_0x0154:
        r7 = 3678080; // 0x381f80 float:5.154088E-39 double:1.817213E-317;
        r4 = r4 ^ r7;
        r7 = r15 << 6;
        r4 = r4 ^ r7;
        r6 = r6 << 12;
        r4 = r4 ^ r6;
        r5 = r5 << 18;
        r4 = r4 ^ r5;
        r5 = 1114111; // 0x10ffff float:1.561202E-39 double:5.50444E-318;
        if (r4 <= r5) goto L_0x016e;
    L_0x0166:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        goto L_0x0197;
    L_0x016e:
        if (r12 <= r4) goto L_0x0171;
    L_0x0170:
        goto L_0x0174;
    L_0x0171:
        if (r13 < r4) goto L_0x0174;
    L_0x0173:
        goto L_0x0166;
    L_0x0174:
        r5 = 65536; // 0x10000 float:9.18355E-41 double:3.2379E-319;
        if (r4 >= r5) goto L_0x0179;
    L_0x0178:
        goto L_0x0166;
    L_0x0179:
        if (r4 == r10) goto L_0x0166;
    L_0x017b:
        r5 = r4 >>> 10;
        r6 = 55232; // 0xd7c0 float:7.7397E-41 double:2.7288E-319;
        r5 = r5 + r6;
        r5 = (char) r5;
        r5 = java.lang.Character.valueOf(r5);
        r2.invoke(r5);
        r4 = r4 & 1023;
        r5 = 56320; // 0xdc00 float:7.8921E-41 double:2.7826E-319;
        r4 = r4 + r5;
        r4 = (char) r4;
        r4 = java.lang.Character.valueOf(r4);
        r2.invoke(r4);
    L_0x0197:
        r7 = 4;
        r14 = 4;
    L_0x0199:
        r3 = r3 + r14;
        goto L_0x0012;
    L_0x019c:
        r4 = java.lang.Character.valueOf(r10);
        r2.invoke(r4);
        r3 = r3 + 1;
        goto L_0x0012;
    L_0x01a7:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Utf8.processUtf16Chars(byte[], int, int, kotlin.jvm.functions.Function1):void");
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i, int i2, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$process2Utf8Bytes");
        Intrinsics.checkParameterIsNotNull(function1, "yield");
        int i3 = i + 1;
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            function1.invoke(valueOf);
            return 1;
        }
        i = bArr[i];
        bArr = bArr[i3];
        if (((bArr & 192) == 128 ? 1 : 0) == 0) {
            function1.invoke(valueOf);
            return 1;
        }
        bArr = (bArr ^ MASK_2BYTES) ^ (i << 6);
        if (bArr < 128) {
            function1.invoke(valueOf);
        } else {
            function1.invoke(Integer.valueOf(bArr));
        }
        return 2;
    }

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i, int i2, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$process3Utf8Bytes");
        Intrinsics.checkParameterIsNotNull(function1, "yield");
        int i3 = i + 2;
        Object obj = null;
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            function1.invoke(valueOf);
            i++;
            if (i2 > i) {
                if ((bArr[i] & 192) == 128) {
                    obj = 1;
                }
                if (obj != null) {
                    return 2;
                }
            }
            return 1;
        }
        i2 = bArr[i];
        i = bArr[i + 1];
        if (((i & 192) == 128 ? 1 : null) == null) {
            function1.invoke(valueOf);
            return 1;
        }
        bArr = bArr[i3];
        if ((bArr & 192) == 128) {
            obj = 1;
        }
        if (obj == null) {
            function1.invoke(valueOf);
            return 2;
        }
        bArr = ((bArr ^ MASK_3BYTES) ^ (i << 6)) ^ (i2 << 12);
        if (bArr < 2048) {
            function1.invoke(valueOf);
        } else {
            if (55296 <= bArr) {
                if (57343 >= bArr) {
                    function1.invoke(valueOf);
                }
            }
            function1.invoke(Integer.valueOf(bArr));
        }
        return 3;
    }

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i, int i2, @NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$process4Utf8Bytes");
        Intrinsics.checkParameterIsNotNull(function1, "yield");
        int i3 = i + 3;
        Object obj = null;
        Integer valueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i2 <= i3) {
            function1.invoke(valueOf);
            function1 = i + 1;
            if (i2 > function1) {
                if (((bArr[function1] & 192) == 128 ? true : null) != null) {
                    i += 2;
                    if (i2 > i) {
                        if ((bArr[i] & 192) == 128) {
                            obj = 1;
                        }
                        if (obj != null) {
                            return 3;
                        }
                    }
                    return 2;
                }
            }
            return 1;
        }
        i2 = bArr[i];
        byte b = bArr[i + 1];
        if (((b & 192) == 128 ? 1 : null) == null) {
            function1.invoke(valueOf);
            return 1;
        }
        i = bArr[i + 2];
        if (((i & 192) == 128 ? 1 : null) == null) {
            function1.invoke(valueOf);
            return 2;
        }
        bArr = bArr[i3];
        if ((bArr & 192) == 128) {
            obj = 1;
        }
        if (obj == null) {
            function1.invoke(valueOf);
            return 3;
        }
        bArr = (((bArr ^ MASK_4BYTES) ^ (i << 6)) ^ (b << 12)) ^ (i2 << 18);
        if (bArr > 1114111) {
            function1.invoke(valueOf);
        } else {
            if (55296 <= bArr) {
                if (57343 >= bArr) {
                    function1.invoke(valueOf);
                }
            }
            if (bArr < 65536) {
                function1.invoke(valueOf);
            } else {
                function1.invoke(Integer.valueOf(bArr));
            }
        }
        return 4;
    }
}
