package tencent.p363kt;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2805v;
import tencent.p332jt.HttpUrl;
import tencent.p518pt.C4395c;
import tencent.p583s1.outline;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.C5969f;
import tencent.p704vt.C5975r;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: Util.java */
/* renamed from: tencent.kt.e */
/* loaded from: classes.dex */
public final class C3002e {

    /* renamed from: a */
    public static final byte[] f12975a;

    /* renamed from: b */
    public static final String[] f12976b = new String[0];

    /* renamed from: c */
    public static final C2805v f12977c = C2805v.m7602f(new String[0]);

    /* renamed from: d */
    public static final AbstractC2797k0 f12978d;

    /* renamed from: e */
    public static final C5975r f12979e;

    /* renamed from: f */
    public static final Charset f12980f;

    /* renamed from: g */
    public static final Charset f12981g;

    /* renamed from: h */
    public static final TimeZone f12982h;

    /* renamed from: i */
    public static final Comparator<String> f12983i;

    /* renamed from: j */
    public static final Method f12984j;

    /* renamed from: k */
    public static final Pattern f12985k;

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0108, code lost:
        continue;
     */
    static {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p363kt.C3002e.<clinit>():void");
    }

    /* renamed from: a */
    public static Charset m7307a(BufferedSource hVar, Charset charset) {
        int j0 = hVar.mo2069j0(f12979e);
        if (j0 == -1) {
            return charset;
        }
        if (j0 == 0) {
            return StandardCharsets.UTF_8;
        }
        if (j0 == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (j0 == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (j0 == 3) {
            return f12980f;
        }
        if (j0 == 4) {
            return f12981g;
        }
        throw new AssertionError();
    }

    /* renamed from: b */
    public static String m7306b(String str) {
        InetAddress inetAddress;
        int i = -1;
        int i2 = 0;
        if (str.contains(":")) {
            if (!str.startsWith("[") || !str.endsWith("]")) {
                inetAddress = m7300h(str, 0, str.length());
            } else {
                inetAddress = m7300h(str, 1, str.length() - 1);
            }
            if (inetAddress == null) {
                return null;
            }
            byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                C5969f fVar = new C5969f();
                while (i2 < address.length) {
                    if (i2 == i) {
                        fVar.m2112y0(58);
                        i2 += i4;
                        if (i2 == 16) {
                            fVar.m2112y0(58);
                        }
                    } else {
                        if (i2 > 0) {
                            fVar.m2112y0(58);
                        }
                        fVar.mo2085l(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                return fVar.m2121q0();
            } else if (address.length == 4) {
                return inetAddress.getHostAddress();
            } else {
                throw new AssertionError(outline.m3661E("Invalid IPv6 address: '", str, "'"));
            }
        } else {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                for (int i7 = 0; i7 < lowerCase.length(); i7++) {
                    char charAt = lowerCase.charAt(i7);
                    if (charAt > 31 && charAt < 127 && " #%/:?@[\\]".indexOf(charAt) == -1) {
                    }
                    i2 = 1;
                }
                if (i2 != 0) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    /* renamed from: c */
    public static int m7305c(String str, long j, TimeUnit timeUnit) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            Objects.requireNonNull(timeUnit, "unit == null");
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(outline.m3662D(str, " too large."));
            } else if (millis != 0 || i <= 0) {
                return (int) millis;
            } else {
                throw new IllegalArgumentException(outline.m3662D(str, " too small."));
            }
        } else {
            throw new IllegalArgumentException(outline.m3662D(str, " < 0"));
        }
    }

    /* renamed from: d */
    public static void m7304d(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: e */
    public static void m7303e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: f */
    public static void m7302f(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m7290r(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: g */
    public static int m7301g(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
        r14 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00db, code lost:
        if (r7 == r0) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00de, code lost:
        if (r8 != (-1)) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e0, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e1, code lost:
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f3, code lost:
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00f9, code lost:
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    @javax.annotation.Nullable
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.net.InetAddress m7300h(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p363kt.C3002e.m7300h(java.lang.String, int, int):java.net.InetAddress");
    }

    /* renamed from: i */
    public static int m7299i(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: j */
    public static int m7298j(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: k */
    public static boolean m7297k(AbstractC5977y yVar, int i, TimeUnit timeUnit) {
        try {
            return m7287u(yVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: l */
    public static String m7296l(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: m */
    public static String m7295m(HttpUrl wVar, boolean z) {
        String str;
        if (wVar.f12293d.contains(":")) {
            str = outline.m3653M(outline.m3646T("["), wVar.f12293d, "]");
        } else {
            str = wVar.f12293d;
        }
        if (!z && wVar.f12294e == HttpUrl.m7590d(wVar.f12290a)) {
            return str;
        }
        StringBuilder V = outline.m3644V(str, ":");
        V.append(wVar.f12294e);
        return V.toString();
    }

    /* renamed from: n */
    public static <T> List<T> m7294n(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    @SafeVarargs
    /* renamed from: o */
    public static <T> List<T> m7293o(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: p */
    public static int m7292p(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: q */
    public static String[] m7291q(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: r */
    public static boolean m7290r(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: s */
    public static boolean m7289s(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (!(strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0)) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: t */
    public static boolean m7288t(HttpUrl wVar, HttpUrl wVar2) {
        return wVar.f12293d.equals(wVar2.f12293d) && wVar.f12294e == wVar2.f12294e && wVar.f12290a.equals(wVar2.f12290a);
    }

    /* renamed from: u */
    public static boolean m7287u(AbstractC5977y yVar, int i, TimeUnit timeUnit) {
        long nanoTime = System.nanoTime();
        long c = yVar.mo2040d().mo2036e() ? yVar.mo2040d().mo2037c() - nanoTime : Long.MAX_VALUE;
        yVar.mo2040d().mo2035d(Math.min(c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C5969f fVar = new C5969f();
            while (yVar.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1) {
                fVar.m2129b();
            }
            if (c == RecyclerView.FOREVER_NS) {
                yVar.mo2040d().mo2039a();
            } else {
                yVar.mo2040d().mo2035d(nanoTime + c);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (c == RecyclerView.FOREVER_NS) {
                yVar.mo2040d().mo2039a();
            } else {
                yVar.mo2040d().mo2035d(nanoTime + c);
            }
            return false;
        } catch (Throwable th) {
            if (c == RecyclerView.FOREVER_NS) {
                yVar.mo2040d().mo2039a();
            } else {
                yVar.mo2040d().mo2035d(nanoTime + c);
            }
            throw th;
        }
    }

    /* renamed from: v */
    public static int m7286v(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: w */
    public static int m7285w(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char charAt = str.charAt(i3);
            if (!(charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ')) {
                return i3 + 1;
            }
        }
        return i;
    }

    /* renamed from: x */
    public static C2805v m7284x(List<C4395c> list) {
        C2805v.C2806a aVar = new C2805v.C2806a();
        for (C4395c cVar : list) {
            Internal.f12973a.mo7308a(aVar, cVar.f17397a.mo2047s(), cVar.f17398b.mo2047s());
        }
        return new C2805v(aVar);
    }

    /* renamed from: y */
    public static String m7283y(String str, int i, int i2) {
        int v = m7286v(str, i, i2);
        return str.substring(v, m7285w(str, v, i2));
    }
}
