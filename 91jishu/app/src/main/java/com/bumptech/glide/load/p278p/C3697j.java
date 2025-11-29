package com.bumptech.glide.load.p278p;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.j */
/* loaded from: classes.dex */
public final class C3697j implements AbstractC3694h {

    /* renamed from: c */
    private final Map<String, List<AbstractC3696i>> f14440c;

    /* renamed from: d */
    private volatile Map<String, String> f14441d;

    /* renamed from: com.bumptech.glide.load.p.j$a */
    /* loaded from: classes.dex */
    public static final class C3698a {

        /* renamed from: a */
        private static final String f14442a;

        /* renamed from: b */
        private static final Map<String, List<AbstractC3696i>> f14443b;

        /* renamed from: c */
        private boolean f14444c = true;

        /* renamed from: d */
        private Map<String, List<AbstractC3696i>> f14445d = f14443b;

        /* renamed from: e */
        private boolean f14446e = true;

        static {
            String m13612b = m13612b();
            f14442a = m13612b;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(m13612b)) {
                hashMap.put("User-Agent", Collections.singletonList(new C3699b(m13612b)));
            }
            f14443b = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: b */
        static String m13612b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char charAt = property.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    charAt = '?';
                }
                sb.append(charAt);
            }
            return sb.toString();
        }

        /* renamed from: a */
        public C3697j m13613a() {
            this.f14444c = true;
            return new C3697j(this.f14445d);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.j$b */
    /* loaded from: classes.dex */
    static final class C3699b implements AbstractC3696i {

        /* renamed from: a */
        private final String f14447a;

        C3699b(String str) {
            this.f14447a = str;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3696i
        /* renamed from: a */
        public String mo13611a() {
            return this.f14447a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3699b) {
                return this.f14447a.equals(((C3699b) obj).f14447a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14447a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f14447a + "'}";
        }
    }

    C3697j(Map<String, List<AbstractC3696i>> map) {
        this.f14440c = Collections.unmodifiableMap(map);
    }

    /* renamed from: b */
    private String m13615b(List<AbstractC3696i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String mo13611a = list.get(i).mo13611a();
            if (!TextUtils.isEmpty(mo13611a)) {
                sb.append(mo13611a);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    private Map<String, String> m13614c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<AbstractC3696i>> entry : this.f14440c.entrySet()) {
            String m13615b = m13615b(entry.getValue());
            if (!TextUtils.isEmpty(m13615b)) {
                hashMap.put(entry.getKey(), m13615b);
            }
        }
        return hashMap;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3694h
    /* renamed from: a */
    public Map<String, String> mo13616a() {
        if (this.f14441d == null) {
            synchronized (this) {
                if (this.f14441d == null) {
                    this.f14441d = Collections.unmodifiableMap(m13614c());
                }
            }
        }
        return this.f14441d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3697j) {
            return this.f14440c.equals(((C3697j) obj).f14440c);
        }
        return false;
    }

    public int hashCode() {
        return this.f14440c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f14440c + '}';
    }
}
