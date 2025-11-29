package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class InetAddresses {

    /* renamed from: a */
    public static final Splitter f26092a = Splitter.m18990a('.').m18989a(4);

    /* renamed from: b */
    public static final Splitter f26093b = Splitter.m18990a(':').m18989a(10);

    /* renamed from: c */
    public static final Inet4Address f26094c = (Inet4Address) m17220b("127.0.0.1");

    /* renamed from: d */
    public static final Inet4Address f26095d = (Inet4Address) m17220b("0.0.0.0");

    @Beta
    /* loaded from: classes2.dex */
    public static final class TeredoInfo {
    }

    /* renamed from: a */
    public static String m17223a(String str) {
        int lastIndexOf = str.lastIndexOf(58) + 1;
        String substring = str.substring(0, lastIndexOf);
        byte[] f = m17216f(str.substring(lastIndexOf));
        if (f == null) {
            return null;
        }
        String hexString = Integer.toHexString(((f[0] & 255) << 8) | (f[1] & 255));
        String hexString2 = Integer.toHexString((f[3] & 255) | ((f[2] & 255) << 8));
        return substring + hexString + ":" + hexString2;
    }

    /* renamed from: b */
    public static InetAddress m17220b(String str) {
        byte[] c = m17219c(str);
        if (c != null) {
            return m17221a(c);
        }
        throw m17222a("'%s' is not an IP string literal.", str);
    }

    /* renamed from: c */
    public static byte[] m17219c(String str) {
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '.') {
                z2 = true;
            } else if (charAt == ':') {
                if (z2) {
                    return null;
                }
                z = true;
            } else if (Character.digit(charAt, 16) == -1) {
                return null;
            }
        }
        if (z) {
            if (!z2 || (str = m17223a(str)) != null) {
                return m17215g(str);
            }
            return null;
        } else if (z2) {
            return m17216f(str);
        } else {
            return null;
        }
    }

    /* renamed from: d */
    public static short m17218d(String str) {
        int parseInt = Integer.parseInt(str, 16);
        if (parseInt <= 65535) {
            return (short) parseInt;
        }
        throw new NumberFormatException();
    }

    /* renamed from: e */
    public static byte m17217e(String str) {
        int parseInt = Integer.parseInt(str);
        if (parseInt <= 255 && (!str.startsWith("0") || str.length() <= 1)) {
            return (byte) parseInt;
        }
        throw new NumberFormatException();
    }

    /* renamed from: f */
    public static byte[] m17216f(String str) {
        byte[] bArr = new byte[4];
        try {
            int i = 0;
            for (String str2 : f26092a.m18984a((CharSequence) str)) {
                i++;
                bArr[i] = m17217e(str2);
            }
            if (i == 4) {
                return bArr;
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static byte[] m17215g(String str) {
        int i;
        int i2;
        List<String> b = f26093b.m18979b((CharSequence) str);
        if (b.size() < 3 || b.size() > 9) {
            return null;
        }
        int i3 = -1;
        for (int i4 = 1; i4 < b.size() - 1; i4++) {
            if (b.get(i4).length() == 0) {
                if (i3 >= 0) {
                    return null;
                }
                i3 = i4;
            }
        }
        if (i3 >= 0) {
            i2 = (b.size() - i3) - 1;
            if (b.get(0).length() == 0) {
                i = i3 - 1;
                if (i != 0) {
                    return null;
                }
            } else {
                i = i3;
            }
            if (((String) Iterables.m18298b(b)).length() == 0 && i2 - 1 != 0) {
                return null;
            }
        } else {
            i = b.size();
            i2 = 0;
        }
        int i5 = 8 - (i + i2);
        if (i3 < 0 ? i5 != 0 : i5 < 1) {
            return null;
        }
        ByteBuffer allocate = ByteBuffer.allocate(16);
        for (int i6 = 0; i6 < i; i6++) {
            try {
                allocate.putShort(m17218d(b.get(i6)));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        for (int i7 = 0; i7 < i5; i7++) {
            allocate.putShort((short) 0);
        }
        while (i2 > 0) {
            allocate.putShort(m17218d(b.get(b.size() - i2)));
            i2--;
        }
        return allocate.array();
    }

    /* renamed from: a */
    public static InetAddress m17221a(byte[] bArr) {
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public static IllegalArgumentException m17222a(String str, Object... objArr) {
        return new IllegalArgumentException(String.format(Locale.ROOT, str, objArr));
    }
}
