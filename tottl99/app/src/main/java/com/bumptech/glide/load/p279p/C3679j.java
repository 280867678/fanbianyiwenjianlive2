package com.bumptech.glide.load.p279p;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.j */
/* loaded from: classes.dex */
public final class C3679j implements AbstractC3676h {

    /* renamed from: c */
    private final Map<String, List<AbstractC3678i>> f14434c;

    /* renamed from: d */
    private volatile Map<String, String> f14435d;

    /* renamed from: com.bumptech.glide.load.p.j$a */
    /* loaded from: classes.dex */
    public static final class C3680a {

        /* renamed from: a */
        private static final String f14436a;

        /* renamed from: b */
        private static final Map<String, List<AbstractC3678i>> f14437b;

        /* renamed from: c */
        private boolean f14438c = true;

        /* renamed from: d */
        private Map<String, List<AbstractC3678i>> f14439d = f14437b;

        /* renamed from: e */
        private boolean f14440e = true;

        static {
            String m16505b = m16505b();
            f14436a = m16505b;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(m16505b)) {
                hashMap.put("User-Agent", Collections.singletonList(new C3681b(m16505b)));
            }
            f14437b = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: b */
        static String m16505b() {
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
        public C3679j mo13294a() {
            this.f14438c = true;
            return new C3679j(this.f14439d);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.j$b */
    /* loaded from: classes.dex */
    static final class C3681b implements AbstractC3678i {

        /* renamed from: a */
        private final String f14441a;

        C3681b(String str) {
            this.f14441a = str;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3678i
        /* renamed from: a */
        public String mo13290a() {
            return this.f14441a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3681b) {
                return this.f14441a.equals(((C3681b) obj).f14441a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14441a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f14441a + "'}";
        }
    }

    C3679j(Map<String, List<AbstractC3678i>> map) {
        this.f14434c = Collections.unmodifiableMap(map);
    }

    /* renamed from: b */
    private String m16502b(List<AbstractC3678i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String mo13290a = list.get(i).mo13290a();
            if (!TextUtils.isEmpty(mo13290a)) {
                sb.append(mo13290a);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    private Map<String, String> m16503c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<AbstractC3678i>> entry : this.f14434c.entrySet()) {
            String m16502b = m16502b(entry.getValue());
            if (!TextUtils.isEmpty(m16502b)) {
                hashMap.put(entry.getKey(), m16502b);
            }
        }
        return hashMap;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3676h
    /* renamed from: a */
    public Map<String, String> mo13289a() {
        if (this.f14435d == null) {
            synchronized (this) {
                if (this.f14435d == null) {
                    this.f14435d = Collections.unmodifiableMap(m16503c());
                }
            }
        }
        return this.f14435d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3679j) {
            return this.f14434c.equals(((C3679j) obj).f14434c);
        }
        return false;
    }

    public int hashCode() {
        return this.f14434c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f14434c + '}';
    }
}
