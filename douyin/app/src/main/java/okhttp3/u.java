package okhttp3;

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
import okhttp3.i0.c;
import okhttp3.i0.g.d;

/* compiled from: Headers.java */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final String[] f10548a;

    u(a aVar) {
        List<String> list = aVar.f10549a;
        this.f10548a = (String[]) list.toArray(new String[list.size()]);
    }

    @Nullable
    public String a(String str) {
        return a(this.f10548a, str);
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
        for (int i = 0; i < d2; i++) {
            if (str.equalsIgnoreCase(a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public int d() {
        return this.f10548a.length / 2;
    }

    public Map<String, List<String>> e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int d2 = d();
        for (int i = 0; i < d2; i++) {
            String lowerCase = a(i).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(b(i));
        }
        return treeMap;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof u) && Arrays.equals(((u) obj).f10548a, this.f10548a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f10548a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int d2 = d();
        for (int i = 0; i < d2; i++) {
            sb.append(a(i));
            sb.append(": ");
            sb.append(b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* compiled from: Headers.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final List<String> f10549a = new ArrayList(20);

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
            int i = 0;
            while (i < this.f10549a.size()) {
                if (str.equalsIgnoreCase(this.f10549a.get(i))) {
                    this.f10549a.remove(i);
                    this.f10549a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        public String c(String str) {
            for (int size = this.f10549a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f10549a.get(size))) {
                    return this.f10549a.get(size + 1);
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
            for (int i = 0; i < d2; i++) {
                b(uVar.a(i), uVar.b(i));
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a b(String str, String str2) {
            this.f10549a.add(str);
            this.f10549a.add(str2.trim());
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
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(c.a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    public String a(int i) {
        return this.f10548a[i * 2];
    }

    private u(String[] strArr) {
        this.f10548a = strArr;
    }

    public long a() {
        String[] strArr = this.f10548a;
        long length = strArr.length * 2;
        for (int i = 0; i < strArr.length; i++) {
            length += this.f10548a[i].length();
        }
        return length;
    }

    public String b(int i) {
        return this.f10548a[(i * 2) + 1];
    }

    public Set<String> b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int d2 = d();
        for (int i = 0; i < d2; i++) {
            treeSet.add(a(i));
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
        Collections.addAll(aVar.f10549a, this.f10548a);
        return aVar;
    }

    public static u a(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("namesAndValues == null");
        } else if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            for (int i = 0; i < strArr2.length; i++) {
                if (strArr2[i] != null) {
                    strArr2[i] = strArr2[i].trim();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
                String str = strArr2[i2];
                String str2 = strArr2[i2 + 1];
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
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                String trim = entry.getKey().trim();
                String trim2 = entry.getValue().trim();
                d(trim);
                a(trim2, trim);
                strArr[i] = trim;
                strArr[i + 1] = trim2;
                i += 2;
            }
            return new u(strArr);
        }
        throw new NullPointerException("headers == null");
    }

    static void a(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(c.a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }
}
