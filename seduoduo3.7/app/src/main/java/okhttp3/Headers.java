package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public final class Headers {

    /* renamed from: a */
    public final String[] f41509a;

    public Headers(Builder builder) {
        List<String> list = builder.f41510a;
        this.f41509a = (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: a */
    public String m3305a(int i) {
        return this.f41509a[i * 2];
    }

    /* renamed from: b */
    public String m3298b(String str) {
        return m3301a(this.f41509a, str);
    }

    /* renamed from: c */
    public List<String> m3297c(String str) {
        int b = m3300b();
        ArrayList arrayList = null;
        for (int i = 0; i < b; i++) {
            if (str.equalsIgnoreCase(m3305a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m3299b(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public boolean equals(Object obj) {
        return (obj instanceof Headers) && Arrays.equals(((Headers) obj).f41509a, this.f41509a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f41509a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int b = m3300b();
        for (int i = 0; i < b; i++) {
            sb.append(m3305a(i));
            sb.append(": ");
            sb.append(m3299b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: a */
        public final List<String> f41510a = new ArrayList(20);

        /* renamed from: a */
        public Builder m3295a(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                return m3291b(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(":")) {
                return m3291b("", str.substring(1));
            }
            return m3291b("", str);
        }

        /* renamed from: b */
        public Builder m3291b(String str, String str2) {
            this.f41510a.add(str);
            this.f41510a.add(str2.trim());
            return this;
        }

        /* renamed from: c */
        public Builder m3289c(String str, String str2) {
            Headers.m3304a(str);
            return m3291b(str, str2);
        }

        /* renamed from: d */
        public Builder m3288d(String str, String str2) {
            Headers.m3304a(str);
            Headers.m3303a(str2, str);
            m3290c(str);
            m3291b(str, str2);
            return this;
        }

        /* renamed from: b */
        public String m3292b(String str) {
            for (int size = this.f41510a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f41510a.get(size))) {
                    return this.f41510a.get(size + 1);
                }
            }
            return null;
        }

        /* renamed from: c */
        public Builder m3290c(String str) {
            int i = 0;
            while (i < this.f41510a.size()) {
                if (str.equalsIgnoreCase(this.f41510a.get(i))) {
                    this.f41510a.remove(i);
                    this.f41510a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: a */
        public Builder m3294a(String str, String str2) {
            Headers.m3304a(str);
            Headers.m3303a(str2, str);
            return m3291b(str, str2);
        }

        /* renamed from: a */
        public Builder m3293a(Headers headers) {
            int b = headers.m3300b();
            for (int i = 0; i < b; i++) {
                m3291b(headers.m3305a(i), headers.m3299b(i));
            }
            return this;
        }

        /* renamed from: a */
        public Headers m3296a() {
            return new Headers(this);
        }
    }

    /* renamed from: a */
    public Builder m3306a() {
        Builder builder = new Builder();
        Collections.addAll(builder.f41510a, this.f41509a);
        return builder;
    }

    /* renamed from: b */
    public int m3300b() {
        return this.f41509a.length / 2;
    }

    public Headers(String[] strArr) {
        this.f41509a = strArr;
    }

    /* renamed from: b */
    public String m3299b(int i) {
        return this.f41509a[(i * 2) + 1];
    }

    /* renamed from: a */
    public static String m3301a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Headers m3302a(String... strArr) {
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
                m3304a(str);
                m3303a(str2, str);
            }
            return new Headers(strArr2);
        } else {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
    }

    /* renamed from: a */
    public static void m3304a(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(Util.m3060a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }

    /* renamed from: a */
    public static void m3303a(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(Util.m3060a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }
}
