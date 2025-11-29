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
import okhttp3.internal.C7516c;
import okhttp3.internal.p349c.HttpDate;

/* compiled from: Headers.java */
/* renamed from: okhttp3.u */
/* loaded from: classes2.dex */
public final class C7580u {

    /* renamed from: a */
    private final String[] f37307a;

    C7580u(C7581a aVar) {
        this.f37307a = (String[]) aVar.f37308a.toArray(new String[aVar.f37308a.size()]);
    }

    private C7580u(String[] strArr) {
        this.f37307a = strArr;
    }

    @Nullable
    /* renamed from: a */
    public String m1063a(String str) {
        return m1059a(this.f37307a, str);
    }

    @Nullable
    /* renamed from: b */
    public Date m1056b(String str) {
        String a = m1063a(str);
        if (a != null) {
            return HttpDate.m1605a(a);
        }
        return null;
    }

    /* renamed from: a */
    public int m1065a() {
        return this.f37307a.length / 2;
    }

    /* renamed from: a */
    public String m1064a(int i) {
        return this.f37307a[i * 2];
    }

    /* renamed from: b */
    public String m1057b(int i) {
        return this.f37307a[(i * 2) + 1];
    }

    /* renamed from: b */
    public Set<String> m1058b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int a = m1065a();
        for (int i = 0; i < a; i++) {
            treeSet.add(m1064a(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* renamed from: c */
    public List<String> m1054c(String str) {
        int a = m1065a();
        ArrayList arrayList = null;
        for (int i = 0; i < a; i++) {
            if (str.equalsIgnoreCase(m1064a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m1057b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* renamed from: c */
    public long m1055c() {
        String[] strArr = this.f37307a;
        long length = strArr.length * 2;
        for (int i = 0; i < strArr.length; i++) {
            length += this.f37307a[i].length();
        }
        return length;
    }

    /* renamed from: d */
    public C7581a m1053d() {
        C7581a aVar = new C7581a();
        Collections.addAll(aVar.f37308a, this.f37307a);
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C7580u) && Arrays.equals(((C7580u) obj).f37307a, this.f37307a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f37307a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int a = m1065a();
        for (int i = 0; i < a; i++) {
            sb.append(m1064a(i));
            sb.append(": ");
            sb.append(m1057b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: e */
    public Map<String, List<String>> m1051e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int a = m1065a();
        for (int i = 0; i < a; i++) {
            String lowerCase = m1064a(i).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(m1057b(i));
        }
        return treeMap;
    }

    /* renamed from: a */
    private static String m1059a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C7580u m1060a(String... strArr) {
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
                m1052d(str);
                m1062a(str2, str);
            }
            return new C7580u(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    /* renamed from: a */
    public static C7580u m1061a(Map<String, String> map) {
        if (map != null) {
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                String trim = entry.getKey().trim();
                String trim2 = entry.getValue().trim();
                m1052d(trim);
                m1062a(trim2, trim);
                strArr[i] = trim;
                strArr[i + 1] = trim2;
                i += 2;
            }
            return new C7580u(strArr);
        }
        throw new NullPointerException("headers == null");
    }

    /* renamed from: d */
    static void m1052d(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(C7516c.m1630a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    /* renamed from: a */
    static void m1062a(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(C7516c.m1630a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }

    /* compiled from: Headers.java */
    /* renamed from: okhttp3.u$a */
    /* loaded from: classes2.dex */
    public static final class C7581a {

        /* renamed from: a */
        final List<String> f37308a = new ArrayList(20);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C7581a m1049a(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                return m1041c(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(":")) {
                return m1041c("", str.substring(1));
            }
            return m1041c("", str);
        }

        /* renamed from: b */
        public C7581a m1045b(String str) {
            int indexOf = str.indexOf(":");
            if (indexOf != -1) {
                return m1048a(str.substring(0, indexOf).trim(), str.substring(indexOf + 1));
            }
            throw new IllegalArgumentException("Unexpected header: " + str);
        }

        /* renamed from: a */
        public C7581a m1048a(String str, String str2) {
            C7580u.m1052d(str);
            C7580u.m1062a(str2, str);
            return m1041c(str, str2);
        }

        /* renamed from: b */
        public C7581a m1044b(String str, String str2) {
            C7580u.m1052d(str);
            return m1041c(str, str2);
        }

        /* renamed from: a */
        public C7581a m1046a(C7580u uVar) {
            int a = uVar.m1065a();
            for (int i = 0; i < a; i++) {
                m1041c(uVar.m1064a(i), uVar.m1057b(i));
            }
            return this;
        }

        /* renamed from: a */
        public C7581a m1047a(String str, Date date) {
            if (date != null) {
                m1048a(str, HttpDate.m1604a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        /* renamed from: b */
        public C7581a m1043b(String str, Date date) {
            if (date != null) {
                m1039d(str, HttpDate.m1604a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public C7581a m1041c(String str, String str2) {
            this.f37308a.add(str);
            this.f37308a.add(str2.trim());
            return this;
        }

        /* renamed from: c */
        public C7581a m1042c(String str) {
            int i = 0;
            while (i < this.f37308a.size()) {
                if (str.equalsIgnoreCase(this.f37308a.get(i))) {
                    this.f37308a.remove(i);
                    this.f37308a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: d */
        public C7581a m1039d(String str, String str2) {
            C7580u.m1052d(str);
            C7580u.m1062a(str2, str);
            m1042c(str);
            m1041c(str, str2);
            return this;
        }

        /* renamed from: d */
        public String m1040d(String str) {
            for (int size = this.f37308a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f37308a.get(size))) {
                    return this.f37308a.get(size + 1);
                }
            }
            return null;
        }

        /* renamed from: a */
        public C7580u m1050a() {
            return new C7580u(this);
        }
    }
}
