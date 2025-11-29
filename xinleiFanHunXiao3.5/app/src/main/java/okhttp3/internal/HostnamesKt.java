package okhttp3.internal;

import com.seven.movie.commonservice.api.ApiConstant;
import com.slzhibo.library.p115ui.activity.shelf.VodPreviewPlayerActivity;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"}, m104d2 = {"decodeIpv4Suffix", "", "input", "", VodPreviewPlayerActivity.PARAM_POS, "", "limit", ApiConstant.PHONE.ADDRESS, "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp"}, m103k = 2, m102mv = {1, 1, 15})
/* loaded from: classes12.dex */
public final class HostnamesKt {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String toCanonicalHost(@NotNull String toCanonicalHost) {
        boolean contains$default;
        boolean startsWith$default;
        InetAddress inetAddress;
        boolean endsWith$default;
        Intrinsics.checkParameterIsNotNull(toCanonicalHost, "$this$toCanonicalHost");
        boolean z = false;
        contains$default = StringsKt__StringsKt.contains$default((CharSequence) toCanonicalHost, (CharSequence) ":", false, 2, (Object) null);
        if (contains$default) {
            startsWith$default = StringsKt__StringsJVMKt.startsWith$default(toCanonicalHost, "[", false, 2, null);
            if (startsWith$default) {
                endsWith$default = StringsKt__StringsJVMKt.endsWith$default(toCanonicalHost, "]", false, 2, null);
                if (endsWith$default) {
                    inetAddress = decodeIpv6(toCanonicalHost, 1, toCanonicalHost.length() - 1);
                    if (inetAddress != null) {
                        return null;
                    }
                    byte[] address = inetAddress.getAddress();
                    if (address.length == 16) {
                        Intrinsics.checkExpressionValueIsNotNull(address, "address");
                        return inet6AddressToAscii(address);
                    } else if (address.length == 4) {
                        return inetAddress.getHostAddress();
                    } else {
                        throw new AssertionError("Invalid IPv6 address: '" + toCanonicalHost + '\'');
                    }
                }
            }
            inetAddress = decodeIpv6(toCanonicalHost, 0, toCanonicalHost.length());
            if (inetAddress != null) {
            }
        } else {
            try {
                String ascii = IDN.toASCII(toCanonicalHost);
                Intrinsics.checkExpressionValueIsNotNull(ascii, "IDN.toASCII(host)");
                Locale locale = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
                if (ascii != null) {
                    String lowerCase = ascii.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    if (lowerCase.length() == 0) {
                        z = true;
                    }
                    if (!z && !containsInvalidHostnameAsciiCodes(lowerCase)) {
                        return lowerCase;
                    }
                    return null;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    private static final boolean containsInvalidHostnameAsciiCodes(@NotNull String str) {
        int indexOf$default;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return true;
            }
            indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) " #%/:?@[\\]", charAt, 0, false, 6, (Object) null);
            if (indexOf$default != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0098, code lost:
        if (r12 == r8.length) goto L_0x00ac;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009a, code lost:
        if (r13 != (-1)) goto L_0x009d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009c, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009d, code lost:
        r1 = r12 - r13;
        java.lang.System.arraycopy(r8, r13, r8, r8.length - r1, r1);
        java.util.Arrays.fill(r8, r13, (r8.length - r12) + r13, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b0, code lost:
        return java.net.InetAddress.getByAddress(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress decodeIpv6(String str, int i, int i2) {
        int i3;
        boolean startsWith$default;
        boolean startsWith$default2;
        boolean startsWith$default3;
        byte[] bArr = new byte[16];
        int i4 = i;
        int i5 = 0;
        int i6 = -1;
        i4 = -1;
        while (true) {
            if (i4 < i2) {
                if (i5 != bArr.length) {
                    int i7 = i4 + 2;
                    if (i7 <= i2) {
                        startsWith$default3 = StringsKt__StringsJVMKt.startsWith$default(str, "::", i4, false, 4, null);
                        if (startsWith$default3) {
                            if (i6 != -1) {
                                return null;
                            }
                            i5 += 2;
                            if (i7 == i2) {
                                i6 = i5;
                                break;
                            }
                            i4 = i7;
                            i6 = i5;
                            i4 = i4;
                            int i8 = 0;
                            while (i4 < i2) {
                                int parseHexDigit = Util.parseHexDigit(str.charAt(i4));
                                if (parseHexDigit == -1) {
                                    break;
                                }
                                i8 = (i8 << 4) + parseHexDigit;
                                i4++;
                            }
                            i3 = i4 - i4;
                            if (i3 == 0 || i3 > 4) {
                                break;
                            }
                            int i9 = i5 + 1;
                            bArr[i5] = (byte) ((i8 >>> 8) & 255);
                            i5 = i9 + 1;
                            bArr[i9] = (byte) (i8 & 255);
                        }
                    }
                    if (i5 != 0) {
                        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(str, ":", i4, false, 4, null);
                        if (startsWith$default) {
                            i4++;
                        } else {
                            startsWith$default2 = StringsKt__StringsJVMKt.startsWith$default(str, ".", i4, false, 4, null);
                            if (!startsWith$default2 || !decodeIpv4Suffix(str, i4, i2, bArr, i5 - 2)) {
                                return null;
                            }
                            i5 += 2;
                        }
                    }
                    i4 = i4;
                    int i82 = 0;
                    while (i4 < i2) {
                    }
                    i3 = i4 - i4;
                    if (i3 == 0) {
                        break;
                    }
                    break;
                }
                return null;
            }
            break;
        }
        return null;
    }

    private static final boolean decodeIpv4Suffix(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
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
                if (charAt < '0' || charAt > '9') {
                    break;
                } else if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i5++;
                }
            }
            if (i5 - i == 0) {
                return false;
            }
            i4++;
            bArr[i4] = (byte) i6;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i2 < bArr.length) {
            int i5 = i2;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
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
                buffer.writeHexadecimalUnsignedLong((Util.and(bArr[i], 255) << 8) | Util.and(bArr[i + 1], 255));
                i += 2;
            }
        }
        return buffer.readUtf8();
    }
}
