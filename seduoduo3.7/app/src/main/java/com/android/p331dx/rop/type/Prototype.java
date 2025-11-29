package com.android.p331dx.rop.type;

import de.robv.android.xposed.callbacks.XCallback;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.android.dx.rop.type.Prototype */
/* loaded from: classes.dex */
public final class Prototype implements Comparable<Prototype> {

    /* renamed from: a */
    public static final ConcurrentMap<String, Prototype> f10842a = new ConcurrentHashMap(XCallback.PRIORITY_HIGHEST, 0.75f);

    /* renamed from: b */
    public final String f10843b;

    /* renamed from: c */
    public final Type f10844c;

    /* renamed from: d */
    public final StdTypeList f10845d;

    /* renamed from: e */
    public StdTypeList f10846e;

    public Prototype(String str, Type type, StdTypeList stdTypeList) {
        if (str == null) {
            throw new NullPointerException("descriptor == null");
        } else if (type == null) {
            throw new NullPointerException("returnType == null");
        } else if (stdTypeList != null) {
            this.f10843b = str;
            this.f10844c = type;
            this.f10845d = stdTypeList;
            this.f10846e = null;
        } else {
            throw new NullPointerException("parameterTypes == null");
        }
    }

    /* renamed from: a */
    public static Prototype m33749a(String str) {
        int i;
        Prototype prototype = f10842a.get(str);
        if (prototype != null) {
            return prototype;
        }
        Type[] c = m33744c(str);
        int i2 = 1;
        int i3 = 0;
        while (true) {
            char charAt = str.charAt(i2);
            if (charAt == ')') {
                Type c2 = Type.m33724c(str.substring(i2 + 1));
                StdTypeList stdTypeList = new StdTypeList(i3);
                for (int i4 = 0; i4 < i3; i4++) {
                    stdTypeList.m33741a(i4, c[i4]);
                }
                return new Prototype(str, c2, stdTypeList);
            }
            int i5 = i2;
            while (charAt == '[') {
                i5++;
                charAt = str.charAt(i5);
            }
            if (charAt == 'L') {
                int indexOf = str.indexOf(59, i5);
                if (indexOf != -1) {
                    i = indexOf + 1;
                } else {
                    throw new IllegalArgumentException("bad descriptor");
                }
            } else {
                i = i5 + 1;
            }
            c[i3] = Type.m33727a(str.substring(i2, i));
            i3++;
            i2 = i;
        }
    }

    /* renamed from: b */
    public static Prototype m33746b(String str) {
        if (str != null) {
            Prototype prototype = f10842a.get(str);
            return prototype != null ? prototype : m33747b(m33749a(str));
        }
        throw new NullPointerException("descriptor == null");
    }

    /* renamed from: c */
    public static Type[] m33744c(String str) {
        int length = str.length();
        int i = 0;
        if (str.charAt(0) == '(') {
            int i2 = 1;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                char charAt = str.charAt(i2);
                if (charAt == ')') {
                    i = i2;
                    break;
                }
                if (charAt >= 'A' && charAt <= 'Z') {
                    i3++;
                }
                i2++;
            }
            if (i == 0 || i == length - 1) {
                throw new IllegalArgumentException("bad descriptor");
            } else if (str.indexOf(41, i + 1) == -1) {
                return new Type[i3];
            } else {
                throw new IllegalArgumentException("bad descriptor");
            }
        } else {
            throw new IllegalArgumentException("bad descriptor");
        }
    }

    /* renamed from: d */
    public StdTypeList m33743d() {
        return this.f10845d;
    }

    /* renamed from: e */
    public Type m33742e() {
        return this.f10844c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Prototype)) {
            return false;
        }
        return this.f10843b.equals(((Prototype) obj).f10843b);
    }

    public int hashCode() {
        return this.f10843b.hashCode();
    }

    public String toString() {
        return this.f10843b;
    }

    /* renamed from: b */
    public static Prototype m33747b(Prototype prototype) {
        Prototype putIfAbsent = f10842a.putIfAbsent(prototype.m33753a(), prototype);
        return putIfAbsent != null ? putIfAbsent : prototype;
    }

    /* renamed from: c */
    public StdTypeList m33745c() {
        if (this.f10846e == null) {
            int size = this.f10845d.size();
            StdTypeList stdTypeList = new StdTypeList(size);
            boolean z = false;
            for (int i = 0; i < size; i++) {
                Type type = this.f10845d.get(i);
                if (type.m33713v()) {
                    type = Type.f10903g;
                    z = true;
                }
                stdTypeList.m33741a(i, type);
            }
            if (!z) {
                stdTypeList = this.f10845d;
            }
            this.f10846e = stdTypeList;
        }
        return this.f10846e;
    }

    /* renamed from: a */
    public static Prototype m33748a(String str, Type type, boolean z, boolean z2) {
        Prototype b = m33746b(str);
        if (z) {
            return b;
        }
        if (z2) {
            type = type.m33729a(Integer.MAX_VALUE);
        }
        return b.m33751a(type);
    }

    /* renamed from: a */
    public static Prototype m33750a(Type type, int i) {
        StringBuilder sb = new StringBuilder(100);
        sb.append('(');
        for (int i2 = 0; i2 < i; i2++) {
            sb.append('I');
        }
        sb.append(')');
        sb.append(type.m33720k());
        return m33746b(sb.toString());
    }

    /* renamed from: a */
    public int compareTo(Prototype prototype) {
        if (this == prototype) {
            return 0;
        }
        int a = this.f10844c.compareTo(prototype.f10844c);
        if (a != 0) {
            return a;
        }
        int size = this.f10845d.size();
        int size2 = prototype.f10845d.size();
        int min = Math.min(size, size2);
        for (int i = 0; i < min; i++) {
            int a2 = this.f10845d.get(i).compareTo(prototype.f10845d.get(i));
            if (a2 != 0) {
                return a2;
            }
        }
        if (size < size2) {
            return -1;
        }
        return size > size2 ? 1 : 0;
    }

    /* renamed from: a */
    public String m33753a() {
        return this.f10843b;
    }

    /* renamed from: a */
    public Prototype m33751a(Type type) {
        String str = "(" + type.m33720k() + this.f10843b.substring(1);
        StdTypeList c = this.f10845d.m33732c(type);
        c.mo33273j();
        return m33747b(new Prototype(str, this.f10844c, c));
    }
}
