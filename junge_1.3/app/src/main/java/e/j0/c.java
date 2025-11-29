package e.j0;

import d.g.h;
import d.j.b.d;
import d.m.a;
import d.m.e;
import e.e0;
import e.g0;
import e.w;
import e.x;
import f.g;
import f.p;
import f.y;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f3038a;

    /* renamed from: b  reason: collision with root package name */
    public static final w f3039b = w.f3403c.c(new String[0]);

    /* renamed from: c  reason: collision with root package name */
    public static final g0 f3040c;

    /* renamed from: d  reason: collision with root package name */
    public static final p f3041d;

    /* renamed from: e  reason: collision with root package name */
    public static final TimeZone f3042e;

    /* renamed from: f  reason: collision with root package name */
    public static final d.m.c f3043f;

    /* renamed from: g  reason: collision with root package name */
    public static final String f3044g;

    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f2, code lost:
        continue;
     */
    static {
        /*
            Method dump skipped, instructions count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.c.<clinit>():void");
    }

    public static final boolean a(x xVar, x xVar2) {
        d.d(xVar, "$this$canReuseConnectionFor");
        d.d(xVar2, "other");
        return d.a(xVar.f3410e, xVar2.f3410e) && xVar.f3411f == xVar2.f3411f && d.a(xVar.f3407b, xVar2.f3407b);
    }

    public static final void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void c(Closeable closeable) {
        d.d(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void d(Socket socket) {
        d.d(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!d.a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(String str, char c2, int i, int i2) {
        d.d(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int f(String str, String str2, int i, int i2) {
        d.d(str, "$this$delimiterOffset");
        d.d(str2, "delimiters");
        while (i < i2) {
            if (e.a(str2, str.charAt(i), false, 2)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final boolean g(y yVar, int i, TimeUnit timeUnit) {
        d.d(yVar, "$this$discard");
        d.d(timeUnit, "timeUnit");
        try {
            return t(yVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String h(String str, Object... objArr) {
        d.d(str, "format");
        d.d(objArr, "args");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        d.c(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        d.d(strArr, "$this$hasIntersection");
        d.d(comparator, "comparator");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (comparator.compare(str, str2) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long j(e0 e0Var) {
        d.d(e0Var, "$this$headersContentLength");
        String a2 = e0Var.f2998g.a("Content-Length");
        if (a2 != null) {
            d.d(a2, "$this$toLongOrDefault");
            try {
                return Long.parseLong(a2);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    @SafeVarargs
    public static final <T> List<T> k(T... tArr) {
        d.d(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        d.d(copyOf, "elements");
        List<T> unmodifiableList = Collections.unmodifiableList(copyOf.length > 0 ? d.g.e.a(copyOf) : h.f2897b);
        d.c(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int l(String str) {
        d.d(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (d.e(charAt, 31) <= 0 || d.e(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(String str, int i, int i2) {
        d.d(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(String str, int i, int i2) {
        d.d(str, "$this$indexOfLastNonAsciiWhitespace");
        int i3 = i2 - 1;
        if (i3 >= i) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                    if (i3 == i) {
                        break;
                    }
                    i3--;
                } else {
                    return i3 + 1;
                }
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        d.d(strArr, "$this$intersect");
        d.d(strArr2, "other");
        d.d(comparator, "comparator");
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
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final int p(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        char c3 = 'a';
        if ('a' > c2 || 'f' < c2) {
            c3 = 'A';
            if ('A' > c2 || 'F' < c2) {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    public static final Charset q(g gVar, Charset charset) {
        String str;
        Charset charset2;
        Charset charset3;
        d.d(gVar, "$this$readBomAsCharset");
        d.d(charset, "default");
        int x = gVar.x(f3041d);
        if (x == -1) {
            return charset;
        }
        if (x == 0) {
            charset2 = StandardCharsets.UTF_8;
            str = "UTF_8";
        } else if (x == 1) {
            charset2 = StandardCharsets.UTF_16BE;
            str = "UTF_16BE";
        } else if (x != 2) {
            if (x == 3) {
                a aVar = a.f2931d;
                charset3 = a.f2930c;
                if (charset3 == null) {
                    charset3 = Charset.forName("UTF-32BE");
                    d.c(charset3, "Charset.forName(\"UTF-32BE\")");
                    a.f2930c = charset3;
                }
            } else if (x == 4) {
                a aVar2 = a.f2931d;
                charset3 = a.f2929b;
                if (charset3 == null) {
                    charset3 = Charset.forName("UTF-32LE");
                    d.c(charset3, "Charset.forName(\"UTF-32LE\")");
                    a.f2929b = charset3;
                }
            } else {
                throw new AssertionError();
            }
            return charset3;
        } else {
            charset2 = StandardCharsets.UTF_16LE;
            str = "UTF_16LE";
        }
        d.c(charset2, str);
        return charset2;
    }

    public static final int r(g gVar) {
        d.d(gVar, "$this$readMedium");
        return (gVar.w() & 255) | ((gVar.w() & 255) << 16) | ((gVar.w() & 255) << 8);
    }

    public static final int s(f.e eVar, byte b2) {
        d.d(eVar, "$this$skipAll");
        int i = 0;
        while (!eVar.r() && eVar.z(0L) == b2) {
            i++;
            eVar.w();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (r5 == Long.MAX_VALUE) goto L_0x006e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        if (r5 != Long.MAX_VALUE) goto L_0x0076;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
        r11.b().a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0076, code lost:
        r11.b().d(r0 + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
        return r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean t(f.y r11, int r12, java.util.concurrent.TimeUnit r13) {
        /*
            java.lang.String r0 = "$this$skipAll"
            d.j.b.d.d(r11, r0)
            java.lang.String r0 = "timeUnit"
            d.j.b.d.d(r13, r0)
            long r0 = java.lang.System.nanoTime()
            f.z r2 = r11.b()
            boolean r2 = r2.e()
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 == 0) goto L_0x0027
            f.z r2 = r11.b()
            long r5 = r2.c()
            long r5 = r5 - r0
            goto L_0x0028
        L_0x0027:
            r5 = r3
        L_0x0028:
            f.z r2 = r11.b()
            long r7 = (long) r12
            long r12 = r13.toNanos(r7)
            long r12 = java.lang.Math.min(r5, r12)
            long r12 = r12 + r0
            r2.d(r12)
            f.e r12 = new f.e     // Catch: all -> 0x0056, InterruptedIOException -> 0x0068
            r12.<init>()     // Catch: all -> 0x0056, InterruptedIOException -> 0x0068
        L_0x003e:
            r7 = 8192(0x2000, double:4.0474E-320)
            long r7 = r11.g(r12, r7)     // Catch: all -> 0x0056, InterruptedIOException -> 0x0068
            r9 = -1
            int r13 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r13 == 0) goto L_0x0050
            long r7 = r12.f3436c     // Catch: all -> 0x0056, InterruptedIOException -> 0x0068
            r12.j(r7)     // Catch: all -> 0x0056, InterruptedIOException -> 0x0068
            goto L_0x003e
        L_0x0050:
            r12 = 1
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 != 0) goto L_0x0076
            goto L_0x006e
        L_0x0056:
            r12 = move-exception
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            f.z r11 = r11.b()
            if (r13 != 0) goto L_0x0063
            r11.a()
            goto L_0x0067
        L_0x0063:
            long r0 = r0 + r5
            r11.d(r0)
        L_0x0067:
            throw r12
        L_0x0068:
            r12 = 0
            int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r13 != 0) goto L_0x0076
        L_0x006e:
            f.z r11 = r11.b()
            r11.a()
            goto L_0x007e
        L_0x0076:
            f.z r11 = r11.b()
            long r0 = r0 + r5
            r11.d(r0)
        L_0x007e:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.c.t(f.y, int, java.util.concurrent.TimeUnit):boolean");
    }

    public static final w u(List<e.j0.j.c> list) {
        d.d(list, "$this$toHeaders");
        ArrayList arrayList = new ArrayList(20);
        for (e.j0.j.c cVar : list) {
            f.h hVar = cVar.f3191b;
            f.h hVar2 = cVar.f3192c;
            String j = hVar.j();
            String j2 = hVar2.j();
            d.d(j, "name");
            d.d(j2, "value");
            arrayList.add(j);
            arrayList.add(e.x(j2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new w((String[]) array, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String v(e.x r4, boolean r5) {
        /*
            java.lang.String r0 = "$this$toHostHeader"
            d.j.b.d.d(r4, r0)
            java.lang.String r0 = r4.f3410e
            r1 = 0
            r2 = 2
            java.lang.String r3 = ":"
            boolean r0 = d.m.e.b(r0, r3, r1, r2)
            if (r0 == 0) goto L_0x002a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 91
            r0.append(r1)
            java.lang.String r1 = r4.f3410e
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L_0x002c
        L_0x002a:
            java.lang.String r0 = r4.f3410e
        L_0x002c:
            if (r5 != 0) goto L_0x005f
            int r5 = r4.f3411f
            java.lang.String r1 = r4.f3407b
            java.lang.String r2 = "scheme"
            d.j.b.d.d(r1, r2)
            int r2 = r1.hashCode()
            r3 = 3213448(0x310888, float:4.503E-39)
            if (r2 == r3) goto L_0x0051
            r3 = 99617003(0x5f008eb, float:2.2572767E-35)
            if (r2 == r3) goto L_0x0046
            goto L_0x005c
        L_0x0046:
            java.lang.String r2 = "https"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005c
            r1 = 443(0x1bb, float:6.21E-43)
            goto L_0x005d
        L_0x0051:
            java.lang.String r2 = "http"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005c
            r1 = 80
            goto L_0x005d
        L_0x005c:
            r1 = -1
        L_0x005d:
            if (r5 == r1) goto L_0x0075
        L_0x005f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            r0 = 58
            r5.append(r0)
            int r4 = r4.f3411f
            r5.append(r4)
            java.lang.String r0 = r5.toString()
        L_0x0075:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.c.v(e.x, boolean):java.lang.String");
    }

    public static final <T> List<T> w(List<? extends T> list) {
        d.d(list, "$this$toImmutableList");
        List<T> unmodifiableList = Collections.unmodifiableList(d.g.e.l(list));
        d.c(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final int x(String str, int i) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public static final String y(String str, int i, int i2) {
        d.d(str, "$this$trimSubstring");
        int m = m(str, i, i2);
        String substring = str.substring(m, n(str, m, i2));
        d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public static final Throwable z(Exception exc, List<? extends Exception> list) {
        d.d(exc, "$this$withSuppressed");
        d.d(list, "suppressed");
        for (Exception exc2 : list) {
            b.b.a.a.a.c(exc, exc2);
        }
        return exc;
    }
}
