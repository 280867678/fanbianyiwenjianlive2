package p054c;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.annotation.Nullable;
import p054c.p055a.Util;

/* renamed from: c.s */
/* loaded from: classes.dex */
public final class Headers {

    /* renamed from: a */
    private final String[] f5065a;

    Headers(C0892a aVar) {
        this.f5065a = (String[]) aVar.f5066a.toArray(new String[aVar.f5066a.size()]);
    }

    private Headers(String[] strArr) {
        this.f5065a = strArr;
    }

    @Nullable
    /* renamed from: a */
    public String m21046a(String str) {
        return m21044a(this.f5065a, str);
    }

    /* renamed from: a */
    public int m21048a() {
        return this.f5065a.length / 2;
    }

    /* renamed from: a */
    public String m21047a(int i) {
        return this.f5065a[i * 2];
    }

    /* renamed from: b */
    public String m21042b(int i) {
        return this.f5065a[(i * 2) + 1];
    }

    /* renamed from: b */
    public List<String> m21041b(String str) {
        int a = m21048a();
        ArrayList arrayList = null;
        for (int i = 0; i < a; i++) {
            if (str.equalsIgnoreCase(m21047a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m21042b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    /* renamed from: b */
    public C0892a m21043b() {
        C0892a aVar = new C0892a();
        Collections.addAll(aVar.f5066a, this.f5065a);
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof Headers) && Arrays.equals(((Headers) obj).f5065a, this.f5065a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f5065a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int a = m21048a();
        for (int i = 0; i < a; i++) {
            sb.append(m21047a(i));
            sb.append(": ");
            sb.append(m21042b(i));
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public Map<String, List<String>> m21040c() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int a = m21048a();
        for (int i = 0; i < a; i++) {
            String lowerCase = m21047a(i).toLowerCase(Locale.US);
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(m21042b(i));
        }
        return treeMap;
    }

    /* renamed from: a */
    private static String m21044a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Headers m21045a(String... strArr) {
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
                if (str.length() == 0 || str.indexOf(0) != -1 || str2.indexOf(0) != -1) {
                    throw new IllegalArgumentException("Unexpected header: " + str + ": " + str2);
                }
            }
            return new Headers(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    /* compiled from: Headers.java */
    /* renamed from: c.s$a */
    /* loaded from: classes.dex */
    public static final class C0892a {

        /* renamed from: a */
        final List<String> f5066a = new ArrayList(20);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C0892a m21038a(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                return m21035b(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(":")) {
                return m21035b("", str.substring(1));
            }
            return m21035b("", str);
        }

        /* renamed from: a */
        public C0892a m21037a(String str, String str2) {
            m21033d(str, str2);
            return m21035b(str, str2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public C0892a m21035b(String str, String str2) {
            this.f5066a.add(str);
            this.f5066a.add(str2.trim());
            return this;
        }

        /* renamed from: b */
        public C0892a m21036b(String str) {
            int i = 0;
            while (i < this.f5066a.size()) {
                if (str.equalsIgnoreCase(this.f5066a.get(i))) {
                    this.f5066a.remove(i);
                    this.f5066a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: c */
        public C0892a m21034c(String str, String str2) {
            m21033d(str, str2);
            m21036b(str);
            m21035b(str, str2);
            return this;
        }

        /* renamed from: d */
        private void m21033d(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("name == null");
            } else if (!str.isEmpty()) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (charAt <= ' ' || charAt >= 127) {
                        throw new IllegalArgumentException(Util.m21471a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                    }
                }
                if (str2 != null) {
                    int length2 = str2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        char charAt2 = str2.charAt(i2);
                        if ((charAt2 <= 31 && charAt2 != '\t') || charAt2 >= 127) {
                            throw new IllegalArgumentException(Util.m21471a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt2), Integer.valueOf(i2), str, str2));
                        }
                    }
                    return;
                }
                throw new NullPointerException("value for name " + str + " == null");
            } else {
                throw new IllegalArgumentException("name is empty");
            }
        }

        /* renamed from: a */
        public Headers m21039a() {
            return new Headers(this);
        }
    }
}
