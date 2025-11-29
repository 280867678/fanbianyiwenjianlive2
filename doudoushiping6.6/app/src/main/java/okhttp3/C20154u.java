package okhttp3;

import com.xiaomi.mipush.sdk.C16737c;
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
import okhttp3.internal.C20026c;
import okhttp3.internal.p529d.C20046d;

/* renamed from: okhttp3.u */
/* loaded from: classes3.dex */
public final class C20154u {

    /* renamed from: a */
    private final String[] f62261a;

    C20154u(C20155a aVar) {
        this.f62261a = (String[]) aVar.f62262a.toArray(new String[aVar.f62262a.size()]);
    }

    private C20154u(String[] strArr) {
        this.f62261a = strArr;
    }

    @Nullable
    /* renamed from: a */
    public String m7748a(String str) {
        return m7744a(this.f62261a, str);
    }

    @Nullable
    /* renamed from: b */
    public Date m7741b(String str) {
        String a = m7748a(str);
        if (a != null) {
            return C20046d.m8238a(a);
        }
        return null;
    }

    /* renamed from: a */
    public int m7750a() {
        return this.f62261a.length / 2;
    }

    /* renamed from: a */
    public String m7749a(int i) {
        return this.f62261a[i * 2];
    }

    /* renamed from: b */
    public String m7742b(int i) {
        return this.f62261a[(i * 2) + 1];
    }

    /* renamed from: b */
    public Set<String> m7743b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int a = m7750a();
        for (int i = 0; i < a; i++) {
            treeSet.add(m7749a(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* renamed from: c */
    public List<String> m7739c(String str) {
        int a = m7750a();
        ArrayList arrayList = null;
        for (int i = 0; i < a; i++) {
            if (str.equalsIgnoreCase(m7749a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m7742b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* renamed from: c */
    public long m7740c() {
        String[] strArr = this.f62261a;
        long length = strArr.length * 2;
        for (int i = 0; i < strArr.length; i++) {
            length += this.f62261a[i].length();
        }
        return length;
    }

    /* renamed from: d */
    public C20155a m7738d() {
        C20155a aVar = new C20155a();
        Collections.addAll(aVar.f62262a, this.f62261a);
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C20154u) && Arrays.equals(((C20154u) obj).f62261a, this.f62261a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f62261a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int a = m7750a();
        for (int i = 0; i < a; i++) {
            sb.append(m7749a(i));
            sb.append(": ");
            sb.append(m7742b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: e */
    public Map<String, List<String>> m7736e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int a = m7750a();
        for (int i = 0; i < a; i++) {
            String lowerCase = m7749a(i).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(m7742b(i));
        }
        return treeMap;
    }

    /* renamed from: a */
    private static String m7744a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C20154u m7745a(String... strArr) {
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
                m7737d(str);
                m7747a(str2, str);
            }
            return new C20154u(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    /* renamed from: a */
    public static C20154u m7746a(Map<String, String> map) {
        if (map != null) {
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                String trim = entry.getKey().trim();
                String trim2 = entry.getValue().trim();
                m7737d(trim);
                m7747a(trim2, trim);
                strArr[i] = trim;
                strArr[i + 1] = trim2;
                i += 2;
            }
            return new C20154u(strArr);
        }
        throw new NullPointerException("headers == null");
    }

    /* renamed from: d */
    static void m7737d(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(C20026c.m8325a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    /* renamed from: a */
    static void m7747a(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(C20026c.m8325a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }

    /* renamed from: okhttp3.u$a */
    /* loaded from: classes3.dex */
    public static final class C20155a {

        /* renamed from: a */
        final List<String> f62262a = new ArrayList(20);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C20155a m7734a(String str) {
            int indexOf = str.indexOf(C16737c.f52579I, 1);
            if (indexOf != -1) {
                return m7726c(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(C16737c.f52579I)) {
                return m7726c("", str.substring(1));
            }
            return m7726c("", str);
        }

        /* renamed from: b */
        public C20155a m7730b(String str) {
            int indexOf = str.indexOf(C16737c.f52579I);
            if (indexOf != -1) {
                return m7733a(str.substring(0, indexOf).trim(), str.substring(indexOf + 1));
            }
            throw new IllegalArgumentException("Unexpected header: " + str);
        }

        /* renamed from: a */
        public C20155a m7733a(String str, String str2) {
            C20154u.m7737d(str);
            C20154u.m7747a(str2, str);
            return m7726c(str, str2);
        }

        /* renamed from: b */
        public C20155a m7729b(String str, String str2) {
            C20154u.m7737d(str);
            return m7726c(str, str2);
        }

        /* renamed from: a */
        public C20155a m7731a(C20154u uVar) {
            int a = uVar.m7750a();
            for (int i = 0; i < a; i++) {
                m7726c(uVar.m7749a(i), uVar.m7742b(i));
            }
            return this;
        }

        /* renamed from: a */
        public C20155a m7732a(String str, Date date) {
            if (date != null) {
                m7733a(str, C20046d.m8237a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        /* renamed from: b */
        public C20155a m7728b(String str, Date date) {
            if (date != null) {
                m7724d(str, C20046d.m8237a(date));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public C20155a m7726c(String str, String str2) {
            this.f62262a.add(str);
            this.f62262a.add(str2.trim());
            return this;
        }

        /* renamed from: c */
        public C20155a m7727c(String str) {
            int i = 0;
            while (i < this.f62262a.size()) {
                if (str.equalsIgnoreCase(this.f62262a.get(i))) {
                    this.f62262a.remove(i);
                    this.f62262a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: d */
        public C20155a m7724d(String str, String str2) {
            C20154u.m7737d(str);
            C20154u.m7747a(str2, str);
            m7727c(str);
            m7726c(str, str2);
            return this;
        }

        /* renamed from: d */
        public String m7725d(String str) {
            for (int size = this.f62262a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f62262a.get(size))) {
                    return this.f62262a.get(size + 1);
                }
            }
            return null;
        }

        /* renamed from: a */
        public C20154u m7735a() {
            return new C20154u(this);
        }
    }
}
