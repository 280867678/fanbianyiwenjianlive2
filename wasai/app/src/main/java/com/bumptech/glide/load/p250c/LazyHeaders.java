package com.bumptech.glide.load.p250c;

import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.c.j */
/* loaded from: classes.dex */
public final class LazyHeaders implements AbstractC2837h {

    /* renamed from: c */
    private final Map<String, List<LazyHeaderFactory>> f14130c;

    /* renamed from: d */
    private volatile Map<String, String> f14131d;

    LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f14130c = Collections.unmodifiableMap(map);
    }

    @Override // com.bumptech.glide.load.p250c.AbstractC2837h
    /* renamed from: a */
    public Map<String, String> mo10751a() {
        if (this.f14131d == null) {
            synchronized (this) {
                if (this.f14131d == null) {
                    this.f14131d = Collections.unmodifiableMap(m10749b());
                }
            }
        }
        return this.f14131d;
    }

    /* renamed from: b */
    private Map<String, String> m10749b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f14130c.entrySet()) {
            String a = m10750a(entry.getValue());
            if (!TextUtils.isEmpty(a)) {
                hashMap.put(entry.getKey(), a);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private String m10750a(List<LazyHeaderFactory> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a = list.get(i).mo10746a();
            if (!TextUtils.isEmpty(a)) {
                sb.append(a);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f14130c + '}';
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f14130c.equals(((LazyHeaders) obj).f14130c);
        }
        return false;
    }

    public int hashCode() {
        return this.f14130c.hashCode();
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: com.bumptech.glide.load.c.j$a */
    /* loaded from: classes.dex */
    public static final class C2839a {

        /* renamed from: a */
        private static final String f14132a = m10747b();

        /* renamed from: b */
        private static final Map<String, List<LazyHeaderFactory>> f14133b;

        /* renamed from: c */
        private boolean f14134c = true;

        /* renamed from: d */
        private Map<String, List<LazyHeaderFactory>> f14135d = f14133b;

        /* renamed from: e */
        private boolean f14136e = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(f14132a)) {
                hashMap.put(HttpConstants.Header.USER_AGENT, Collections.singletonList(new C2840b(f14132a)));
            }
            f14133b = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: a */
        public LazyHeaders m10748a() {
            this.f14134c = true;
            return new LazyHeaders(this.f14135d);
        }

        /* renamed from: b */
        static String m10747b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char charAt = property.charAt(i);
                if ((charAt > 31 || charAt == '\t') && charAt < 127) {
                    sb.append(charAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: com.bumptech.glide.load.c.j$b */
    /* loaded from: classes.dex */
    static final class C2840b implements LazyHeaderFactory {

        /* renamed from: a */
        private final String f14137a;

        C2840b(String str) {
            this.f14137a = str;
        }

        @Override // com.bumptech.glide.load.p250c.LazyHeaderFactory
        /* renamed from: a */
        public String mo10746a() {
            return this.f14137a;
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f14137a + "'}";
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2840b) {
                return this.f14137a.equals(((C2840b) obj).f14137a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14137a.hashCode();
        }
    }
}
