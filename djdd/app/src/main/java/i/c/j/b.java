package i.c.j;

import i.c.a;
import i.c.c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: AndroidLoggerFactory.java */
/* loaded from: classes.dex */
class b implements a {

    /* renamed from: b  reason: collision with root package name */
    static final String f12771b = "null";

    /* renamed from: c  reason: collision with root package name */
    static final int f12772c = 23;

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentMap<String, c> f12773a = new ConcurrentHashMap();

    private static String b(String str) {
        int length = str.length();
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            int i2 = lastIndexOf + 1;
            if (length - i2 <= 23) {
                return str.substring(i2);
            }
        }
        return '*' + str.substring((length - 23) + 1);
    }

    static String c(String str) {
        if (str == null) {
            return f12771b;
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb = new StringBuilder(26);
        int i2 = 0;
        int i3 = 0;
        do {
            int indexOf = str.indexOf(46, i2);
            if (indexOf != -1) {
                sb.append(str.charAt(i2));
                if (indexOf - i2 > 1) {
                    sb.append('*');
                }
                sb.append('.');
                i2 = indexOf + 1;
                i3 = sb.length();
            } else {
                int i4 = length - i2;
                if (i3 == 0 || i3 + i4 > 23) {
                    return b(str);
                }
                sb.append((CharSequence) str, i2, length);
                return sb.toString();
            }
        } while (i3 <= 23);
        return b(str);
    }

    @Override // i.c.a
    public c a(String str) {
        String c2 = c(str);
        c cVar = this.f12773a.get(c2);
        if (cVar != null) {
            return cVar;
        }
        a aVar = new a(c2);
        c putIfAbsent = this.f12773a.putIfAbsent(c2, aVar);
        return putIfAbsent == null ? aVar : putIfAbsent;
    }
}
