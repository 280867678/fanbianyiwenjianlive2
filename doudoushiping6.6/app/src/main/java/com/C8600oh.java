package com;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: ۢۢۖۢۢۢۖۖۖۖۢۢۖۢۢۢۖۢۢۢۖۢۢۖۖۢۖۖۢۢ */
/* renamed from: com.oh */
/* loaded from: classes6.dex */
public final class C8600oh {

    /* renamed from: a */
    public static final byte[] f27719a;

    /* renamed from: c */
    public static final AbstractC7953jc f27721c;

    /* renamed from: b */
    public static final String[] f27720b = new String[0];

    /* renamed from: d */
    public static final Charset f27722d = Charset.forName("UTF-8");

    /* renamed from: e */
    public static final TimeZone f27723e = TimeZone.getTimeZone("GMT");

    /* renamed from: f */
    public static final Comparator<String> f27724f = new C8598of();

    /* renamed from: g */
    public static final Pattern f27725g = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    static {
        byte[] bArr = new byte[0];
        f27719a = bArr;
        C13445tf tfVar = new C13445tf();
        tfVar.write(bArr);
        f27721c = new C7718jK(bArr.length, tfVar);
        byte[] bArr2 = f27719a;
        m42083a(bArr2.length, 0, bArr2.length);
        C3492bg.decodeHex("efbbbf");
        C3492bg.decodeHex("feff");
        C3492bg.decodeHex("fffe");
        C3492bg.decodeHex("0000ffff");
        C3492bg.decodeHex("ffff0000");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        Charset.forName("UTF-32BE");
        Charset.forName("UTF-32LE");
    }

    /* renamed from: a */
    public static int m42076a(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m42075a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m42074a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m42070a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String m42077a(String str) {
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            boolean z = false;
            for (int i = 0; i < lowerCase.length(); i++) {
                char charAt = lowerCase.charAt(i);
                if (charAt > 31 && charAt < 127 && " #%/:?@[\\]".indexOf(charAt) == -1) {
                }
                z = true;
            }
            if (z) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m42072a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public static <T> List<T> m42068a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: a */
    public static <T> List<T> m42067a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: a */
    public static ThreadFactory m42073a(String str, boolean z) {
        return new ThreadFactoryC8599og(str, z);
    }

    /* renamed from: a */
    public static void m42083a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: a */
    public static void m42080a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m42071a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m42079a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m42082a(AbstractC2608ak akVar, int i, TimeUnit timeUnit) {
        try {
            return m42066b(akVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m42079a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: a */
    public static boolean m42078a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static String[] m42069a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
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

    /* renamed from: b */
    public static int m42065b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static int m42064b(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char charAt = str.charAt(i3);
            if (!(charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ')) {
                return i3 + 1;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static boolean m42066b(AbstractC2608ak akVar, int i, TimeUnit timeUnit) {
        long nanoTime = System.nanoTime();
        long c = akVar.mo26143b().mo55540d() ? akVar.mo26143b().mo55541c() - nanoTime : Long.MAX_VALUE;
        akVar.mo26143b().mo43466a(Math.min(c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C13445tf tfVar = new C13445tf();
            while (akVar.mo26140b(tfVar, 8192L) != -1) {
                tfVar.m26127j();
            }
            int i2 = (c > Long.MAX_VALUE ? 1 : (c == Long.MAX_VALUE ? 0 : -1));
            C3991cl b = akVar.mo26143b();
            if (i2 == 0) {
                b.mo55543a();
            } else {
                b.mo43466a(nanoTime + c);
            }
            return true;
        } catch (InterruptedIOException unused) {
            int i3 = (c > Long.MAX_VALUE ? 1 : (c == Long.MAX_VALUE ? 0 : -1));
            C3991cl b2 = akVar.mo26143b();
            if (i3 == 0) {
                b2.mo55543a();
            } else {
                b2.mo43466a(nanoTime + c);
            }
            return false;
        } catch (Throwable th) {
            int i4 = (c > Long.MAX_VALUE ? 1 : (c == Long.MAX_VALUE ? 0 : -1));
            C3991cl b3 = akVar.mo26143b();
            if (i4 == 0) {
                b3.mo55543a();
            } else {
                b3.mo43466a(nanoTime + c);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static boolean m42063b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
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

    /* renamed from: c */
    public static String m42062c(String str, int i, int i2) {
        int a = m42076a(str, i, i2);
        return str.substring(a, m42064b(str, a, i2));
    }

    /* renamed from: a */
    public static String m42081a(C4490dd ddVar, boolean z) {
        String str;
        if (ddVar.f13106d.contains(C16737c.f52579I)) {
            StringBuilder a = C7565hQ.m44562a("[");
            a.append(ddVar.f13106d);
            a.append("]");
            str = a.toString();
        } else {
            str = ddVar.f13106d;
        }
        if (!z && ddVar.f13107e == C4490dd.m55573a(ddVar.f13103a)) {
            return str;
        }
        return str + C16737c.f52579I + ddVar.f13107e;
    }
}
