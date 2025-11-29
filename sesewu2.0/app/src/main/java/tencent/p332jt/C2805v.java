package tencent.p332jt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p583s1.outline;

/* compiled from: Headers.java */
/* renamed from: tencent.jt.v */
/* loaded from: classes.dex */
public final class C2805v {

    /* renamed from: a */
    public final String[] f12287a;

    /* compiled from: Headers.java */
    /* renamed from: tencent.jt.v$a */
    /* loaded from: classes.dex */
    public static final class C2806a {

        /* renamed from: a */
        public final List<String> f12288a = new ArrayList(20);

        /* renamed from: a */
        public C2806a m7598a(String str, String str2) {
            C2805v.m7607a(str);
            C2805v.m7606b(str2, str);
            this.f12288a.add(str);
            this.f12288a.add(str2.trim());
            return this;
        }

        /* renamed from: b */
        public C2806a m7597b(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                m7596c(str.substring(0, indexOf), str.substring(indexOf + 1));
                return this;
            } else if (str.startsWith(":")) {
                String substring = str.substring(1);
                this.f12288a.add("");
                this.f12288a.add(substring.trim());
                return this;
            } else {
                this.f12288a.add("");
                this.f12288a.add(str.trim());
                return this;
            }
        }

        /* renamed from: c */
        public C2806a m7596c(String str, String str2) {
            this.f12288a.add(str);
            this.f12288a.add(str2.trim());
            return this;
        }

        @Nullable
        /* renamed from: d */
        public String m7595d(String str) {
            for (int size = this.f12288a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f12288a.get(size))) {
                    return this.f12288a.get(size + 1);
                }
            }
            return null;
        }

        /* renamed from: e */
        public C2806a m7594e(String str) {
            int i = 0;
            while (i < this.f12288a.size()) {
                if (str.equalsIgnoreCase(this.f12288a.get(i))) {
                    this.f12288a.remove(i);
                    this.f12288a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }
    }

    public C2805v(C2806a aVar) {
        List<String> list = aVar.f12288a;
        this.f12287a = (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: a */
    public static void m7607a(String str) {
        Objects.requireNonNull(str, "name == null");
        if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(C3002e.m7296l("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    /* renamed from: b */
    public static void m7606b(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    throw new IllegalArgumentException(C3002e.m7296l("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException(outline.m3661E("value for name ", str2, " == null"));
    }

    /* renamed from: f */
    public static C2805v m7602f(String... strArr) {
        if (strArr.length % 2 == 0) {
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
                m7607a(str);
                m7606b(str2, str);
            }
            return new C2805v(strArr2);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    @Nullable
    /* renamed from: c */
    public String m7605c(String str) {
        String[] strArr = this.f12287a;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    /* renamed from: d */
    public String m7604d(int i) {
        return this.f12287a[i * 2];
    }

    /* renamed from: e */
    public C2806a m7603e() {
        C2806a aVar = new C2806a();
        Collections.addAll(aVar.f12288a, this.f12287a);
        return aVar;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C2805v) && Arrays.equals(((C2805v) obj).f12287a, this.f12287a);
    }

    /* renamed from: g */
    public int m7601g() {
        return this.f12287a.length / 2;
    }

    /* renamed from: h */
    public String m7600h(int i) {
        return this.f12287a[(i * 2) + 1];
    }

    public int hashCode() {
        return Arrays.hashCode(this.f12287a);
    }

    /* renamed from: i */
    public List<String> m7599i(String str) {
        int g = m7601g();
        ArrayList arrayList = null;
        for (int i = 0; i < g; i++) {
            if (str.equalsIgnoreCase(m7604d(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m7600h(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int g = m7601g();
        for (int i = 0; i < g; i++) {
            sb.append(m7604d(i));
            sb.append(": ");
            sb.append(m7600h(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public C2805v(String[] strArr) {
        this.f12287a = strArr;
    }
}
