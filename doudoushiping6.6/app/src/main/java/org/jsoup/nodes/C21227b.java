package org.jsoup.nodes;

import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.C19749ac;
import org.jsoup.SerializationException;
import org.jsoup.helper.C21220c;
import org.jsoup.nodes.Document;
import org.jsoup.p588a.C21200b;
import org.jsoup.p588a.C21201c;
import org.jsoup.parser.C21349d;

/* renamed from: org.jsoup.nodes.b */
/* loaded from: classes.dex */
public class C21227b implements Cloneable, Iterable<C21226a> {

    /* renamed from: a */
    protected static final String f65920a = "data-";

    /* renamed from: b */
    static final char f65921b = '/';

    /* renamed from: c */
    static final int f65922c = -1;

    /* renamed from: f */
    private static final int f65923f = 2;

    /* renamed from: g */
    private static final int f65924g = 2;

    /* renamed from: h */
    private static final String[] f65925h = new String[0];

    /* renamed from: i */
    private static final String f65926i = "";

    /* renamed from: d */
    String[] f65927d;

    /* renamed from: e */
    String[] f65928e;

    /* renamed from: j */
    private int f65929j = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m2122b(String str) {
        return str == null ? "" : str;
    }

    public C21227b() {
        String[] strArr = f65925h;
        this.f65927d = strArr;
        this.f65928e = strArr;
    }

    /* renamed from: a */
    private void m2135a(int i) {
        C21220c.m2333a(i >= this.f65929j);
        int length = this.f65927d.length;
        if (length < i) {
            int i2 = length >= 2 ? this.f65929j * 2 : 2;
            if (i <= i2) {
                i = i2;
            }
            this.f65927d = m2125a(this.f65927d, i);
            this.f65928e = m2125a(this.f65928e, i);
        }
    }

    /* renamed from: a */
    private static String[] m2125a(String[] strArr, int i) {
        String[] strArr2 = new String[i];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i));
        return strArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m2133a(String str) {
        C21220c.m2337a((Object) str);
        for (int i = 0; i < this.f65929j; i++) {
            if (str.equals(this.f65927d[i])) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: m */
    private int m2103m(String str) {
        C21220c.m2337a((Object) str);
        for (int i = 0; i < this.f65929j; i++) {
            if (str.equalsIgnoreCase(this.f65927d[i])) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public String m2118c(String str) {
        int a = m2133a(str);
        return a == -1 ? "" : m2122b(this.f65928e[a]);
    }

    /* renamed from: d */
    public String m2115d(String str) {
        int m = m2103m(str);
        return m == -1 ? "" : m2122b(this.f65928e[m]);
    }

    /* renamed from: a */
    public C21227b m2132a(String str, String str2) {
        m2135a(this.f65929j + 1);
        String[] strArr = this.f65927d;
        int i = this.f65929j;
        strArr[i] = str;
        this.f65928e[i] = str2;
        this.f65929j = i + 1;
        return this;
    }

    /* renamed from: b */
    public C21227b m2121b(String str, String str2) {
        C21220c.m2337a((Object) str);
        int a = m2133a(str);
        if (a != -1) {
            this.f65928e[a] = str2;
        } else {
            m2132a(str, str2);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m2117c(String str, String str2) {
        int m = m2103m(str);
        if (m != -1) {
            this.f65928e[m] = str2;
            if (!this.f65927d[m].equals(str)) {
                this.f65927d[m] = str;
                return;
            }
            return;
        }
        m2132a(str, str2);
    }

    /* renamed from: a */
    public C21227b m2131a(String str, boolean z) {
        if (z) {
            m2117c(str, null);
        } else {
            m2113e(str);
        }
        return this;
    }

    /* renamed from: a */
    public C21227b m2130a(C21226a aVar) {
        C21220c.m2337a(aVar);
        m2121b(aVar.getKey(), aVar.getValue());
        aVar.f65917a = this;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2123b(int i) {
        C21220c.m2328b(i >= this.f65929j);
        int i2 = (this.f65929j - i) - 1;
        if (i2 > 0) {
            String[] strArr = this.f65927d;
            int i3 = i + 1;
            System.arraycopy(strArr, i3, strArr, i, i2);
            String[] strArr2 = this.f65928e;
            System.arraycopy(strArr2, i3, strArr2, i, i2);
        }
        this.f65929j--;
        String[] strArr3 = this.f65927d;
        int i4 = this.f65929j;
        strArr3[i4] = null;
        this.f65928e[i4] = null;
    }

    /* renamed from: e */
    public void m2113e(String str) {
        int a = m2133a(str);
        if (a != -1) {
            m2123b(a);
        }
    }

    /* renamed from: f */
    public void m2111f(String str) {
        int m = m2103m(str);
        if (m != -1) {
            m2123b(m);
        }
    }

    /* renamed from: g */
    public boolean m2109g(String str) {
        return m2133a(str) != -1;
    }

    /* renamed from: h */
    public boolean m2108h(String str) {
        return m2103m(str) != -1;
    }

    /* renamed from: i */
    public boolean m2107i(String str) {
        int a = m2133a(str);
        return (a == -1 || this.f65928e[a] == null) ? false : true;
    }

    /* renamed from: j */
    public boolean m2106j(String str) {
        int m = m2103m(str);
        return (m == -1 || this.f65928e[m] == null) ? false : true;
    }

    /* renamed from: a */
    public int m2136a() {
        int i = 0;
        for (int i2 = 0; i2 < this.f65929j; i2++) {
            if (!m2101o(this.f65927d[i2])) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public boolean m2124b() {
        return this.f65929j == 0;
    }

    /* renamed from: a */
    public void m2129a(C21227b bVar) {
        if (bVar.m2136a() != 0) {
            m2135a(this.f65929j + bVar.f65929j);
            Iterator<C21226a> it2 = bVar.iterator();
            while (it2.hasNext()) {
                m2130a(it2.next());
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<C21226a> iterator() {
        return new Iterator<C21226a>() { // from class: org.jsoup.nodes.b.1

            /* renamed from: a */
            int f65930a = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.f65930a < C21227b.this.f65929j) {
                    C21227b bVar = C21227b.this;
                    if (!bVar.m2101o(bVar.f65927d[this.f65930a])) {
                        break;
                    }
                    this.f65930a++;
                }
                return this.f65930a < C21227b.this.f65929j;
            }

            /* renamed from: a */
            public C21226a next() {
                C21226a aVar = new C21226a(C21227b.this.f65927d[this.f65930a], C21227b.this.f65928e[this.f65930a], C21227b.this);
                this.f65930a++;
                return aVar;
            }

            @Override // java.util.Iterator
            public void remove() {
                C21227b bVar = C21227b.this;
                int i = this.f65930a - 1;
                this.f65930a = i;
                bVar.m2123b(i);
            }
        };
    }

    /* renamed from: c */
    public List<C21226a> m2119c() {
        ArrayList arrayList = new ArrayList(this.f65929j);
        for (int i = 0; i < this.f65929j; i++) {
            if (!m2101o(this.f65927d[i])) {
                arrayList.add(new C21226a(this.f65927d[i], this.f65928e[i], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: d */
    public Map<String, String> m2116d() {
        return new C21229a();
    }

    /* renamed from: e */
    public String m2114e() {
        StringBuilder a = C21201c.m2528a();
        try {
            m2134a(a, new Document("").m2293p());
            return C21201c.m2523a(a);
        } catch (IOException e) {
            throw new SerializationException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m2134a(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        int i = this.f65929j;
        for (int i2 = 0; i2 < i; i2++) {
            if (!m2101o(this.f65927d[i2])) {
                String str = this.f65927d[i2];
                String str2 = this.f65928e[i2];
                appendable.append(' ').append(str);
                if (!C21226a.m2146a(str, str2, outputSettings)) {
                    appendable.append("=\"");
                    if (str2 == null) {
                        str2 = "";
                    }
                    Entities.m2165a(appendable, str2, outputSettings, true, false, false);
                    appendable.append(C19749ac.f60351a);
                }
            }
        }
    }

    public String toString() {
        return m2114e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21227b bVar = (C21227b) obj;
        if (this.f65929j == bVar.f65929j && Arrays.equals(this.f65927d, bVar.f65927d)) {
            return Arrays.equals(this.f65928e, bVar.f65928e);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f65929j * 31) + Arrays.hashCode(this.f65927d)) * 31) + Arrays.hashCode(this.f65928e);
    }

    /* renamed from: f */
    public C21227b clone() {
        try {
            C21227b bVar = (C21227b) super.clone();
            bVar.f65929j = this.f65929j;
            this.f65927d = m2125a(this.f65927d, this.f65929j);
            this.f65928e = m2125a(this.f65928e, this.f65929j);
            return bVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: g */
    public void m2110g() {
        for (int i = 0; i < this.f65929j; i++) {
            String[] strArr = this.f65927d;
            strArr[i] = C21200b.m2531a(strArr[i]);
        }
    }

    /* renamed from: a */
    public int m2126a(C21349d dVar) {
        int i = 0;
        if (m2124b()) {
            return 0;
        }
        boolean b = dVar.m1810b();
        int i2 = 0;
        while (i < this.f65927d.length) {
            int i3 = i + 1;
            int i4 = i2;
            int i5 = i3;
            while (true) {
                String[] strArr = this.f65927d;
                if (i5 < strArr.length && strArr[i5] != null) {
                    if (!b || !strArr[i].equals(strArr[i5])) {
                        if (!b) {
                            String[] strArr2 = this.f65927d;
                            if (!strArr2[i].equalsIgnoreCase(strArr2[i5])) {
                            }
                        }
                        i5++;
                    }
                    i4++;
                    m2123b(i5);
                    i5--;
                    i5++;
                }
            }
            i = i3;
            i2 = i4;
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.jsoup.nodes.b$a */
    /* loaded from: classes.dex */
    public static class C21229a extends AbstractMap<String, String> {

        /* renamed from: a */
        private final C21227b f65932a;

        private C21229a(C21227b bVar) {
            this.f65932a = bVar;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return new C21231b();
        }

        /* renamed from: a */
        public String put(String str, String str2) {
            String n = C21227b.m2102n(str);
            String c = this.f65932a.m2109g(n) ? this.f65932a.m2118c(n) : null;
            this.f65932a.m2121b(n, str2);
            return c;
        }

        /* renamed from: org.jsoup.nodes.b$a$b */
        /* loaded from: classes.dex */
        private class C21231b extends AbstractSet<Map.Entry<String, String>> {
            private C21231b() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<String, String>> iterator() {
                return new C21230a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                while (new C21230a().hasNext()) {
                    i++;
                }
                return i;
            }
        }

        /* renamed from: org.jsoup.nodes.b$a$a */
        /* loaded from: classes.dex */
        private class C21230a implements Iterator<Map.Entry<String, String>> {

            /* renamed from: b */
            private Iterator<C21226a> f65934b;

            /* renamed from: c */
            private C21226a f65935c;

            private C21230a() {
                this.f65934b = C21229a.this.f65932a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.f65934b.hasNext()) {
                    this.f65935c = this.f65934b.next();
                    if (this.f65935c.m2138e()) {
                        return true;
                    }
                }
                return false;
            }

            /* renamed from: a */
            public Map.Entry<String, String> next() {
                return new C21226a(this.f65935c.getKey().substring(5), this.f65935c.getValue());
            }

            @Override // java.util.Iterator
            public void remove() {
                C21229a.this.f65932a.m2113e(this.f65935c.getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public static String m2102n(String str) {
        return f65920a + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static String m2105k(String str) {
        return '/' + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m2101o(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }
}
