package com.bumptech.glide.load.p144b;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.b.j */
/* loaded from: classes.dex */
public final class LazyHeaders implements Headers {

    /* renamed from: c */
    private final Map<String, List<LazyHeaderFactory>> f13334c;

    /* renamed from: d */
    private volatile Map<String, String> f13335d;

    LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f13334c = Collections.unmodifiableMap(map);
    }

    @Override // com.bumptech.glide.load.p144b.Headers
    /* renamed from: a */
    public Map<String, String> mo28344a() {
        if (this.f13335d == null) {
            synchronized (this) {
                if (this.f13335d == null) {
                    this.f13335d = Collections.unmodifiableMap(m28342b());
                }
            }
        }
        return this.f13335d;
    }

    /* renamed from: b */
    private Map<String, String> m28342b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f13334c.entrySet()) {
            String a = m28343a(entry.getValue());
            if (!TextUtils.isEmpty(a)) {
                hashMap.put(entry.getKey(), a);
            }
        }
        return hashMap;
    }

    @NonNull
    /* renamed from: a */
    private String m28343a(@NonNull List<LazyHeaderFactory> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a = list.get(i).mo28332a();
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
        return "LazyHeaders{headers=" + this.f13334c + '}';
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f13334c.equals(((LazyHeaders) obj).f13334c);
        }
        return false;
    }

    public int hashCode() {
        return this.f13334c.hashCode();
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: com.bumptech.glide.load.b.j$a */
    /* loaded from: classes.dex */
    public static final class C2092a {

        /* renamed from: a */
        private static final String f13336a = "User-Agent";

        /* renamed from: b */
        private static final String f13337b = m28337b();

        /* renamed from: c */
        private static final Map<String, List<LazyHeaderFactory>> f13338c;

        /* renamed from: d */
        private boolean f13339d = true;

        /* renamed from: e */
        private Map<String, List<LazyHeaderFactory>> f13340e = f13338c;

        /* renamed from: f */
        private boolean f13341f = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(f13337b)) {
                hashMap.put("User-Agent", Collections.singletonList(new C2093b(f13337b)));
            }
            f13338c = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: a */
        public C2092a m28338a(@NonNull String str, @NonNull String str2) {
            return m28339a(str, new C2093b(str2));
        }

        /* renamed from: a */
        public C2092a m28339a(@NonNull String str, @NonNull LazyHeaderFactory iVar) {
            if (this.f13341f && "User-Agent".equalsIgnoreCase(str)) {
                return m28336b(str, iVar);
            }
            m28334c();
            m28340a(str).add(iVar);
            return this;
        }

        /* renamed from: b */
        public C2092a m28335b(@NonNull String str, @Nullable String str2) {
            return m28336b(str, str2 == null ? null : new C2093b(str2));
        }

        /* renamed from: b */
        public C2092a m28336b(@NonNull String str, @Nullable LazyHeaderFactory iVar) {
            m28334c();
            if (iVar == null) {
                this.f13340e.remove(str);
            } else {
                List<LazyHeaderFactory> a = m28340a(str);
                a.clear();
                a.add(iVar);
            }
            if (this.f13341f && "User-Agent".equalsIgnoreCase(str)) {
                this.f13341f = false;
            }
            return this;
        }

        /* renamed from: a */
        private List<LazyHeaderFactory> m28340a(String str) {
            List<LazyHeaderFactory> list = this.f13340e.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f13340e.put(str, arrayList);
            return arrayList;
        }

        /* renamed from: c */
        private void m28334c() {
            if (this.f13339d) {
                this.f13339d = false;
                this.f13340e = m28333d();
            }
        }

        /* renamed from: a */
        public LazyHeaders m28341a() {
            this.f13339d = true;
            return new LazyHeaders(this.f13340e);
        }

        /* renamed from: d */
        private Map<String, List<LazyHeaderFactory>> m28333d() {
            HashMap hashMap = new HashMap(this.f13340e.size());
            for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f13340e.entrySet()) {
                hashMap.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return hashMap;
        }

        @VisibleForTesting
        /* renamed from: b */
        static String m28337b() {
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
    /* renamed from: com.bumptech.glide.load.b.j$b */
    /* loaded from: classes.dex */
    static final class C2093b implements LazyHeaderFactory {
        @NonNull

        /* renamed from: a */
        private final String f13342a;

        C2093b(@NonNull String str) {
            this.f13342a = str;
        }

        @Override // com.bumptech.glide.load.p144b.LazyHeaderFactory
        /* renamed from: a */
        public String mo28332a() {
            return this.f13342a;
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f13342a + "'}";
        }

        public boolean equals(Object obj) {
            if (obj instanceof C2093b) {
                return this.f13342a.equals(((C2093b) obj).f13342a);
            }
            return false;
        }

        public int hashCode() {
            return this.f13342a.hashCode();
        }
    }
}
