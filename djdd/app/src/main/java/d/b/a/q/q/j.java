package d.b.a.q.q;

import a.b.a.g0;
import a.b.a.w0;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LazyHeaders.java */
/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List<i>> f6849a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Map<String, String> f6850b;

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d  reason: collision with root package name */
        private static final String f6851d = "User-Agent";

        /* renamed from: e  reason: collision with root package name */
        private static final String f6852e = d();

        /* renamed from: f  reason: collision with root package name */
        private static final Map<String, List<i>> f6853f;

        /* renamed from: a  reason: collision with root package name */
        private boolean f6854a = true;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, List<i>> f6855b = f6853f;

        /* renamed from: c  reason: collision with root package name */
        private boolean f6856c = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(f6852e)) {
                hashMap.put(f6851d, Collections.singletonList(new b(f6852e)));
            }
            f6853f = Collections.unmodifiableMap(hashMap);
        }

        private void c() {
            if (this.f6854a) {
                this.f6854a = false;
                this.f6855b = b();
            }
        }

        @w0
        static String d() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = property.charAt(i2);
                if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                    sb.append(charAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public a a(String str, String str2) {
            return a(str, new b(str2));
        }

        public a b(String str, String str2) {
            return b(str, str2 == null ? null : new b(str2));
        }

        public a a(String str, i iVar) {
            if (this.f6856c && f6851d.equalsIgnoreCase(str)) {
                return b(str, iVar);
            }
            c();
            a(str).add(iVar);
            return this;
        }

        public a b(String str, i iVar) {
            c();
            if (iVar == null) {
                this.f6855b.remove(str);
            } else {
                List<i> a2 = a(str);
                a2.clear();
                a2.add(iVar);
            }
            if (this.f6856c && f6851d.equalsIgnoreCase(str)) {
                this.f6856c = false;
            }
            return this;
        }

        private List<i> a(String str) {
            List<i> list = this.f6855b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f6855b.put(str, arrayList);
            return arrayList;
        }

        private Map<String, List<i>> b() {
            HashMap hashMap = new HashMap(this.f6855b.size());
            for (Map.Entry<String, List<i>> entry : this.f6855b.entrySet()) {
                hashMap.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return hashMap;
        }

        public j a() {
            this.f6854a = true;
            return new j(this.f6855b);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    static final class b implements i {

        /* renamed from: a  reason: collision with root package name */
        private final String f6857a;

        b(String str) {
            this.f6857a = str;
        }

        @Override // d.b.a.q.q.i
        public String a() {
            return this.f6857a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f6857a.equals(((b) obj).f6857a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6857a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f6857a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f6849a = Collections.unmodifiableMap(map);
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f6849a.entrySet()) {
            String a2 = a(entry.getValue());
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put(entry.getKey(), a2);
            }
        }
        return hashMap;
    }

    @Override // d.b.a.q.q.h
    public Map<String, String> a() {
        if (this.f6850b == null) {
            synchronized (this) {
                if (this.f6850b == null) {
                    this.f6850b = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f6850b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f6849a.equals(((j) obj).f6849a);
        }
        return false;
    }

    public int hashCode() {
        return this.f6849a.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f6849a + '}';
    }

    @g0
    private String a(@g0 List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            String a2 = list.get(i2).a();
            if (!TextUtils.isEmpty(a2)) {
                sb.append(a2);
                if (i2 != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }
}
