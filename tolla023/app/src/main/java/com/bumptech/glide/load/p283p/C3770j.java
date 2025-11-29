package com.bumptech.glide.load.p283p;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.p.j */
/* loaded from: classes.dex */
public final class C3770j implements AbstractC3767h {

    /* renamed from: c */
    private final Map<String, List<AbstractC3769i>> f14613c;

    /* renamed from: d */
    private volatile Map<String, String> f14614d;

    /* renamed from: com.bumptech.glide.load.p.j$a */
    /* loaded from: classes.dex */
    public static final class C3771a {

        /* renamed from: a */
        private static final String f14615a;

        /* renamed from: b */
        private static final Map<String, List<AbstractC3769i>> f14616b;

        /* renamed from: c */
        private boolean f14617c = true;

        /* renamed from: d */
        private Map<String, List<AbstractC3769i>> f14618d = f14616b;

        /* renamed from: e */
        private boolean f14619e = true;

        static {
            String m14523b = m14523b();
            f14615a = m14523b;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(m14523b)) {
                hashMap.put("User-Agent", Collections.singletonList(new C3772b(m14523b)));
            }
            f14616b = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: b */
        static String m14523b() {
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
        public C3770j m14524a() {
            this.f14617c = true;
            return new C3770j(this.f14618d);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.j$b */
    /* loaded from: classes.dex */
    static final class C3772b implements AbstractC3769i {

        /* renamed from: a */
        private final String f14620a;

        C3772b(String str) {
            this.f14620a = str;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3769i
        /* renamed from: a */
        public String mo14522a() {
            return this.f14620a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3772b) {
                return this.f14620a.equals(((C3772b) obj).f14620a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14620a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f14620a + "'}";
        }
    }

    C3770j(Map<String, List<AbstractC3769i>> map) {
        this.f14613c = Collections.unmodifiableMap(map);
    }

    /* renamed from: b */
    private String m14526b(List<AbstractC3769i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String mo14522a = list.get(i).mo14522a();
            if (!TextUtils.isEmpty(mo14522a)) {
                sb.append(mo14522a);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    private Map<String, String> m14525c() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<AbstractC3769i>> entry : this.f14613c.entrySet()) {
            String m14526b = m14526b(entry.getValue());
            if (!TextUtils.isEmpty(m14526b)) {
                hashMap.put(entry.getKey(), m14526b);
            }
        }
        return hashMap;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3767h
    /* renamed from: a */
    public Map<String, String> mo14527a() {
        if (this.f14614d == null) {
            synchronized (this) {
                if (this.f14614d == null) {
                    this.f14614d = Collections.unmodifiableMap(m14525c());
                }
            }
        }
        return this.f14614d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3770j) {
            return this.f14613c.equals(((C3770j) obj).f14613c);
        }
        return false;
    }

    public int hashCode() {
        return this.f14613c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f14613c + '}';
    }
}
