package okhttp3.internal;

import java.net.InetAddress;
import java.util.Arrays;
import kotlin.Metadata;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"}, d2 = {"decodeIpv4Suffix", "", "input", "", "pos", "", "limit", "address", "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp"}, k = 2, mv = {1, 1, 15})
public final class HostnamesKt {
    @org.jetbrains.annotations.Nullable
    public static final java.lang.String toCanonicalHost(@org.jetbrains.annotations.NotNull java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "$this$toCanonicalHost";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
        r0 = 2;
        r1 = 0;
        r2 = 0;
        r3 = ":";
        r3 = kotlin.text.StringsKt__StringsKt.contains$default(r5, r3, r1, r0, r2);
        r4 = 1;
        if (r3 == 0) goto L_0x006e;
    L_0x0011:
        r3 = "[";
        r3 = kotlin.text.StringsKt__StringsJVMKt.startsWith$default(r5, r3, r1, r0, r2);
        if (r3 == 0) goto L_0x002b;
    L_0x0019:
        r3 = "]";
        r0 = kotlin.text.StringsKt__StringsJVMKt.endsWith$default(r5, r3, r1, r0, r2);
        if (r0 == 0) goto L_0x002b;
    L_0x0021:
        r0 = r5.length();
        r0 = r0 - r4;
        r0 = decodeIpv6(r5, r4, r0);
        goto L_0x0033;
    L_0x002b:
        r0 = r5.length();
        r0 = decodeIpv6(r5, r1, r0);
    L_0x0033:
        if (r0 == 0) goto L_0x006d;
    L_0x0035:
        r1 = r0.getAddress();
        r2 = r1.length;
        r3 = 16;
        if (r2 != r3) goto L_0x0048;
    L_0x003e:
        r5 = "address";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r5);
        r5 = inet6AddressToAscii(r1);
        return r5;
    L_0x0048:
        r1 = r1.length;
        r2 = 4;
        if (r1 != r2) goto L_0x0051;
    L_0x004c:
        r5 = r0.getHostAddress();
        return r5;
    L_0x0051:
        r0 = new java.lang.AssertionError;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "Invalid IPv6 address: '";
        r1.append(r2);
        r1.append(r5);
        r5 = 39;
        r1.append(r5);
        r5 = r1.toString();
        r0.<init>(r5);
        throw r0;
    L_0x006d:
        return r2;
    L_0x006e:
        r5 = java.net.IDN.toASCII(r5);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r0 = "IDN.toASCII(host)";	 Catch:{ IllegalArgumentException -> 0x00a3 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r0 = java.util.Locale.US;	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r3 = "Locale.US";	 Catch:{ IllegalArgumentException -> 0x00a3 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        if (r5 == 0) goto L_0x009b;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x0080:
        r5 = r5.toLowerCase(r0);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r0 = "(this as java.lang.String).toLowerCase(locale)";	 Catch:{ IllegalArgumentException -> 0x00a3 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r0 = r5.length();	 Catch:{ IllegalArgumentException -> 0x00a3 }
        if (r0 != 0) goto L_0x0090;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x008f:
        r1 = 1;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x0090:
        if (r1 == 0) goto L_0x0093;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x0092:
        return r2;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x0093:
        r0 = containsInvalidHostnameAsciiCodes(r5);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        if (r0 == 0) goto L_0x009a;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x0099:
        r5 = r2;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x009a:
        return r5;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x009b:
        r5 = new kotlin.TypeCastException;	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r0 = "null cannot be cast to non-null type java.lang.String";	 Catch:{ IllegalArgumentException -> 0x00a3 }
        r5.<init>(r0);	 Catch:{ IllegalArgumentException -> 0x00a3 }
        throw r5;	 Catch:{ IllegalArgumentException -> 0x00a3 }
    L_0x00a3:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.HostnamesKt.toCanonicalHost(java.lang.String):java.lang.String");
    }

    private static final boolean containsInvalidHostnameAsciiCodes(@NotNull String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt > '\u001f') {
                if (charAt < '') {
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) " #%/:?@[\\]", charAt, 0, false, 6, null) != -1) {
                        return true;
                    }
                    i++;
                }
            }
            return true;
        }
        return false;
    }

    private static final InetAddress decodeIpv6(String str, int i, int i2) {
        String str2 = str;
        int i3 = i2;
        Object obj = new byte[16];
        int i4 = i;
        int i5 = 0;
        int i6 = -1;
        int i7 = -1;
        while (i4 < i3) {
            if (i5 == obj.length) {
                return null;
            }
            int i8;
            int parseHexDigit;
            int i9 = i4 + 2;
            if (i9 <= i3) {
                int i10 = i9;
                if (StringsKt__StringsJVMKt.startsWith$default(str, "::", i4, false, 4, null)) {
                    if (i6 != -1) {
                        return null;
                    }
                    i5 += 2;
                    if (i10 == i3) {
                        i6 = i5;
                        break;
                    }
                    i7 = i10;
                    i6 = i5;
                    i4 = i7;
                    i8 = 0;
                    while (i4 < i3) {
                        parseHexDigit = Util.parseHexDigit(str2.charAt(i4));
                        if (parseHexDigit == -1) {
                            break;
                        }
                        i8 = (i8 << 4) + parseHexDigit;
                        i4++;
                    }
                    parseHexDigit = i4 - i7;
                    if (parseHexDigit == 0) {
                        if (parseHexDigit > 4) {
                            parseHexDigit = i5 + 1;
                            obj[i5] = (byte) ((i8 >>> 8) & 255);
                            i5 = parseHexDigit + 1;
                            obj[parseHexDigit] = (byte) (i8 & 255);
                        }
                    }
                    return null;
                }
            }
            if (i5 != 0) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, ":", i4, false, 4, null)) {
                    i4++;
                } else {
                    if (!StringsKt__StringsJVMKt.startsWith$default(str, ".", i4, false, 4, null) || !decodeIpv4Suffix(str2, r14, i3, obj, i5 - 2)) {
                        return null;
                    }
                    i5 += 2;
                }
            }
            i7 = i4;
            i4 = i7;
            i8 = 0;
            while (i4 < i3) {
                parseHexDigit = Util.parseHexDigit(str2.charAt(i4));
                if (parseHexDigit == -1) {
                    break;
                }
                i8 = (i8 << 4) + parseHexDigit;
                i4++;
            }
            parseHexDigit = i4 - i7;
            if (parseHexDigit == 0) {
                if (parseHexDigit > 4) {
                    parseHexDigit = i5 + 1;
                    obj[i5] = (byte) ((i8 >>> 8) & 255);
                    i5 = parseHexDigit + 1;
                    obj[parseHexDigit] = (byte) (i8 & 255);
                }
            }
            return null;
        }
        if (i5 != obj.length) {
            if (i6 == -1) {
                return null;
            }
            parseHexDigit = i5 - i6;
            System.arraycopy(obj, i6, obj, obj.length - parseHexDigit, parseHexDigit);
            Arrays.fill(obj, i6, (obj.length - i5) + i6, (byte) 0);
        }
        return InetAddress.getByAddress(obj);
    }

    private static final boolean decodeIpv4Suffix(String str, int i, int i2, byte[] bArr, int i3) {
        boolean z;
        int i4 = i3;
        while (true) {
            z = false;
            if (i >= i2) {
                break;
            } else if (i4 == bArr.length) {
                return false;
            } else {
                if (i4 != i3) {
                    if (str.charAt(i) != '.') {
                        return false;
                    }
                    i++;
                }
                int i5 = i;
                int i6 = 0;
                while (i5 < i2) {
                    char charAt = str.charAt(i5);
                    if (charAt < '0') {
                        break;
                    } else if (charAt > '9') {
                        break;
                    } else if (i6 == 0 && i != i5) {
                        return false;
                    } else {
                        i6 = ((i6 * 10) + charAt) - 48;
                        if (i6 > 255) {
                            return false;
                        }
                        i5++;
                    }
                }
                if (i5 - i == 0) {
                    return false;
                }
                i = i4 + 1;
                bArr[i4] = (byte) i6;
                i4 = i;
                i = i5;
            }
        }
        if (i4 == i3 + 4) {
            z = true;
        }
        return z;
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i2 < bArr.length) {
            int i5 = i2;
            while (i5 < 16 && bArr[i5] == (byte) 0 && bArr[i5 + 1] == (byte) 0) {
                i5 += 2;
            }
            int i6 = i5 - i2;
            if (i6 > i4 && i6 >= 4) {
                i3 = i2;
                i4 = i6;
            }
            i2 = i5 + 2;
        }
        Buffer buffer = new Buffer();
        while (i < bArr.length) {
            if (i == i3) {
                buffer.writeByte(58);
                i += i4;
                if (i == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i > 0) {
                    buffer.writeByte(58);
                }
                buffer.writeHexadecimalUnsignedLong((long) ((Util.and(bArr[i], 255) << 8) | Util.and(bArr[i + 1], 255)));
                i += 2;
            }
        }
        return buffer.readUtf8();
    }
}
