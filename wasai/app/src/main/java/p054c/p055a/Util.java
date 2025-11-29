package p054c.p055a;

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
import p054c.HttpUrl;
import p054c.MediaType;
import p054c.RequestBody;
import p054c.ResponseBody;
import p462d.Buffer;
import p462d.BufferedSource;
import p462d.ByteString;
import p462d.Source;

/* renamed from: c.a.c */
/* loaded from: classes.dex */
public final class Util {

    /* renamed from: a */
    public static final byte[] f4516a = new byte[0];

    /* renamed from: b */
    public static final String[] f4517b = new String[0];

    /* renamed from: c */
    public static final ResponseBody f4518c = ResponseBody.m21145a(null, f4516a);

    /* renamed from: d */
    public static final RequestBody f4519d = RequestBody.create((MediaType) null, f4516a);

    /* renamed from: h */
    private static final ByteString f4523h = ByteString.m270b("efbbbf");

    /* renamed from: i */
    private static final ByteString f4524i = ByteString.m270b("feff");

    /* renamed from: j */
    private static final ByteString f4525j = ByteString.m270b("fffe");

    /* renamed from: k */
    private static final ByteString f4526k = ByteString.m270b("0000ffff");

    /* renamed from: l */
    private static final ByteString f4527l = ByteString.m270b("ffff0000");

    /* renamed from: e */
    public static final Charset f4520e = Charset.forName("UTF-8");

    /* renamed from: m */
    private static final Charset f4528m = Charset.forName("UTF-16BE");

    /* renamed from: n */
    private static final Charset f4529n = Charset.forName("UTF-16LE");

    /* renamed from: o */
    private static final Charset f4530o = Charset.forName("UTF-32BE");

    /* renamed from: p */
    private static final Charset f4531p = Charset.forName("UTF-32LE");

    /* renamed from: f */
    public static final TimeZone f4521f = TimeZone.getTimeZone("GMT");

    /* renamed from: g */
    public static final Comparator<String> f4522g = new Comparator<String>() { // from class: c.a.c.1
        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    /* renamed from: q */
    private static final Pattern f4532q = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: a */
    public static void m21483a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: a */
    public static boolean m21477a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m21479a(Closeable closeable) {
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
    public static void m21470a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m21478a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m21480a(Source sVar, int i, TimeUnit timeUnit) {
        try {
            return m21464b(sVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m21464b(Source sVar, int i, TimeUnit timeUnit) throws IOException {
        long nanoTime = System.nanoTime();
        long d = sVar.timeout().mo180t_() ? sVar.timeout().mo183d() - nanoTime : Long.MAX_VALUE;
        sVar.timeout().mo178a(Math.min(d, timeUnit.toNanos(i)) + nanoTime);
        try {
            Buffer cVar = new Buffer();
            while (sVar.mo184a(cVar, 8192L) != -1) {
                cVar.m280t();
            }
            if (d == Long.MAX_VALUE) {
                sVar.timeout().mo182f();
            } else {
                sVar.timeout().mo178a(nanoTime + d);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (d == Long.MAX_VALUE) {
                sVar.timeout().mo182f();
            } else {
                sVar.timeout().mo178a(nanoTime + d);
            }
            return false;
        } catch (Throwable th) {
            if (d == Long.MAX_VALUE) {
                sVar.timeout().mo182f();
            } else {
                sVar.timeout().mo178a(nanoTime + d);
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static <T> List<T> m21467a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: a */
    public static <T> List<T> m21466a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: a */
    public static ThreadFactory m21472a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: c.a.c.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    /* renamed from: a */
    public static String[] m21468a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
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
    public static boolean m21461b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0) {
            return false;
        }
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m21482a(HttpUrl tVar, boolean z) {
        String str;
        if (tVar.m21009g().contains(":")) {
            str = "[" + tVar.m21009g() + "]";
        } else {
            str = tVar.m21009g();
        }
        if (!z && tVar.m21008h() == HttpUrl.m21028a(tVar.m21016c())) {
            return str;
        }
        return str + ":" + tVar.m21008h();
    }

    /* renamed from: a */
    public static boolean m21478a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: a */
    public static int m21469a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String[] m21465a(String[] strArr, String str) {
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    /* renamed from: a */
    public static int m21475a(String str, int i, int i2) {
        while (i < i2) {
            switch (str.charAt(i)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    i++;
                default:
                    return i;
            }
        }
        return i2;
    }

    /* renamed from: b */
    public static int m21462b(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            switch (str.charAt(i3)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                default:
                    return i3 + 1;
            }
        }
        return i;
    }

    /* renamed from: c */
    public static String m21459c(String str, int i, int i2) {
        int a = m21475a(str, i, i2);
        return str.substring(a, m21462b(str, a, i2));
    }

    /* renamed from: a */
    public static int m21473a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m21474a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static String m21476a(String str) {
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (m21458d(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static boolean m21458d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m21463b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static boolean m21460c(String str) {
        return f4532q.matcher(str).matches();
    }

    /* renamed from: a */
    public static String m21471a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public static Charset m21481a(BufferedSource eVar, Charset charset) throws IOException {
        if (eVar.mo229a(0L, f4523h)) {
            eVar.mo213i(f4523h.mo187g());
            return f4520e;
        } else if (eVar.mo229a(0L, f4524i)) {
            eVar.mo213i(f4524i.mo187g());
            return f4528m;
        } else if (eVar.mo229a(0L, f4525j)) {
            eVar.mo213i(f4525j.mo187g());
            return f4529n;
        } else if (eVar.mo229a(0L, f4526k)) {
            eVar.mo213i(f4526k.mo187g());
            return f4530o;
        } else if (!eVar.mo229a(0L, f4527l)) {
            return charset;
        } else {
            eVar.mo213i(f4527l.mo187g());
            return f4531p;
        }
    }
}
