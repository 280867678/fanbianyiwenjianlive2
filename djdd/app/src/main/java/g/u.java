package g;

import g.k0.c;
import g.k0.i.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.annotation.Nullable;

/* compiled from: Headers.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final String[] f12387a;

    u(a aVar) {
        List<String> list = aVar.f12388a;
        this.f12387a = (String[]) list.toArray(new String[list.size()]);
    }

    @Nullable
    public String a(String str) {
        return a(this.f12387a, str);
    }

    @Nullable
    public Date b(String str) {
        String a2 = a(str);
        if (a2 != null) {
            return d.a(a2);
        }
        return null;
    }

    public List<String> c(String str) {
        int d2 = d();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < d2; i2++) {
            if (str.equalsIgnoreCase(a(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(b(i2));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public int d() {
        return this.f12387a.length / 2;
    }

    public Map<String, List<String>> e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int d2 = d();
        for (int i2 = 0; i2 < d2; i2++) {
            String lowerCase = a(i2).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(b(i2));
        }
        return treeMap;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof u) && Arrays.equals(((u) obj).f12387a, this.f12387a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f12387a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int d2 = d();
        for (int i2 = 0; i2 < d2; i2++) {
            sb.append(a(i2));
            sb.append(": ");
            sb.append(b(i2));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* compiled from: Headers.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final List<String> f12388a = new ArrayList(20);

        public a a(String str) {
            int indexOf = str.indexOf(":");
            if (indexOf != -1) {
                return a(str.substring(0, indexOf).trim(), str.substring(indexOf + 1));
            }
            throw new IllegalArgumentException("Unexpected header: " + str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a b(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                return b(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(":")) {
                return b("", str.substring(1));
            }
            return b("", str);
        }

        public a c(String str, String str2) {
            u.d(str);
            return b(str, str2);
        }

        public a d(String str) {
            int i2 = 0;
            while (i2 < this.f12388a.size()) {
                if (str.equalsIgnoreCase(this.f12388a.get(i2))) {
                    this.f12388a.remove(i2);
                    this.f12388a.remove(i2);
                    i2 -= 2;
                }
                i2 += 2;
            }
            return this;
        }

        public String c(String str) {
            for (int size = this.f12388a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f12388a.get(size))) {
                    return this.f12388a.get(size + 1);
                }
            }
            return null;
        }

        public a a(String str, String str2) {
            u.d(str);
            u.a(str2, str);
            return b(str, str2);
        }

        public a d(String str, String str2) {
            u.d(str);
            u.a(str2, str);
            d(str);
            b(str, str2);
            return this;
        }

        public a b(String str, Date date) {
            if (date != null) {
                d(str, d.a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        public a a(u uVar) {
            int d2 = uVar.d();
            for (int i2 = 0; i2 < d2; i2++) {
                b(uVar.a(i2), uVar.b(i2));
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a b(String str, String str2) {
            this.f12388a.add(str);
            this.f12388a.add(str2.trim());
            return this;
        }

        public a a(String str, Date date) {
            if (date != null) {
                a(str, d.a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        public u a() {
            return new u(this);
        }
    }

    static void d(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(c.a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public String a(int i2) {
        return this.f12387a[i2 * 2];
    }

    private u(String[] strArr) {
        this.f12387a = strArr;
    }

    public long a() {
        String[] strArr = this.f12387a;
        long length = strArr.length * 2;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            length += this.f12387a[i2].length();
        }
        return length;
    }

    public String b(int i2) {
        return this.f12387a[(i2 * 2) + 1];
    }

    public Set<String> b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int d2 = d();
        for (int i2 = 0; i2 < d2; i2++) {
            treeSet.add(a(i2));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    private static String a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public a c() {
        a aVar = new a();
        Collections.addAll(aVar.f12388a, this.f12387a);
        return aVar;
    }

    public static u a(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        } else if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            for (int i2 = 0; i2 < strArr2.length; i2++) {
                if (strArr2[i2] != null) {
                    strArr2[i2] = strArr2[i2].trim();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            for (int i3 = 0; i3 < strArr2.length; i3 += 2) {
                String str = strArr2[i3];
                String str2 = strArr2[i3 + 1];
                d(str);
                a(str2, str);
            }
            return new u(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    public static u a(Map<String, String> map) {
        if (map != null) {
            String[] strArr = new String[map.size() * 2];
            int i2 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                String trim = entry.getKey().trim();
                String trim2 = entry.getValue().trim();
                d(trim);
                a(trim2, trim);
                strArr[i2] = trim;
                strArr[i2 + 1] = trim2;
                i2 += 2;
            }
            return new u(strArr);
        }
        throw new NullPointerException("headers == null");
    }

    static void a(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(c.a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }
}
