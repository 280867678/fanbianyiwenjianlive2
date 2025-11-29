package com.squareup.okhttp;

import com.squareup.okhttp.internal.p331a.C11847e;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: com.squareup.okhttp.n */
/* loaded from: classes5.dex */
public final class C11942n {

    /* renamed from: a */
    private final String[] f40636a;

    private C11942n(C11944a aVar) {
        this.f40636a = (String[]) aVar.f40637a.toArray(new String[aVar.f40637a.size()]);
    }

    private C11942n(String[] strArr) {
        this.f40636a = strArr;
    }

    /* renamed from: a */
    public String m32078a(String str) {
        return m32076a(this.f40636a, str);
    }

    /* renamed from: b */
    public Date m32073b(String str) {
        String a = m32078a(str);
        if (a != null) {
            return C11847e.m32592a(a);
        }
        return null;
    }

    /* renamed from: a */
    public int m32080a() {
        return this.f40636a.length / 2;
    }

    /* renamed from: a */
    public String m32079a(int i) {
        int i2 = i * 2;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.f40636a;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    /* renamed from: b */
    public String m32074b(int i) {
        int i2 = (i * 2) + 1;
        if (i2 < 0) {
            return null;
        }
        String[] strArr = this.f40636a;
        if (i2 >= strArr.length) {
            return null;
        }
        return strArr[i2];
    }

    /* renamed from: b */
    public Set<String> m32075b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        for (int i = 0; i < m32080a(); i++) {
            treeSet.add(m32079a(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* renamed from: c */
    public List<String> m32071c(String str) {
        ArrayList arrayList = null;
        for (int i = 0; i < m32080a(); i++) {
            if (str.equalsIgnoreCase(m32079a(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m32074b(i));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    /* renamed from: c */
    public C11944a m32072c() {
        C11944a aVar = new C11944a();
        aVar.f40637a.addAll(Arrays.asList(this.f40636a));
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m32080a(); i++) {
            sb.append(m32079a(i));
            sb.append(": ");
            sb.append(m32074b(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: a */
    private static String m32076a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: a */
    public static C11942n m32077a(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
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
        return new C11942n(strArr2);
    }

    /* renamed from: com.squareup.okhttp.n$a */
    /* loaded from: classes5.dex */
    public static class C11944a {

        /* renamed from: a */
        private final List<String> f40637a = new ArrayList(20);

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public C11944a m32068a(String str) {
            int indexOf = str.indexOf(C16737c.f52579I, 1);
            if (indexOf != -1) {
                return m32063c(str.substring(0, indexOf), str.substring(indexOf + 1));
            }
            if (str.startsWith(C16737c.f52579I)) {
                return m32063c("", str.substring(1));
            }
            return m32063c("", str);
        }

        /* renamed from: a */
        public C11944a m32067a(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            } else if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            } else if (str.length() != 0 && str.indexOf(0) == -1 && str2.indexOf(0) == -1) {
                return m32063c(str, str2);
            } else {
                throw new IllegalArgumentException("Unexpected header: " + str + ": " + str2);
            }
        }

        /* renamed from: c */
        private C11944a m32063c(String str, String str2) {
            this.f40637a.add(str);
            this.f40637a.add(str2.trim());
            return this;
        }

        /* renamed from: b */
        public C11944a m32066b(String str) {
            int i = 0;
            while (i < this.f40637a.size()) {
                if (str.equalsIgnoreCase(this.f40637a.get(i))) {
                    this.f40637a.remove(i);
                    this.f40637a.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        /* renamed from: b */
        public C11944a m32065b(String str, String str2) {
            m32066b(str);
            m32067a(str, str2);
            return this;
        }

        /* renamed from: c */
        public String m32064c(String str) {
            for (int size = this.f40637a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f40637a.get(size))) {
                    return this.f40637a.get(size + 1);
                }
            }
            return null;
        }

        /* renamed from: a */
        public C11942n m32070a() {
            return new C11942n(this);
        }
    }
}
