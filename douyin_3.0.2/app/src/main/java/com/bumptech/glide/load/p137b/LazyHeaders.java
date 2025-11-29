package com.bumptech.glide.load.p137b;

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
    private final Map<String, List<LazyHeaderFactory>> f11590c;

    /* renamed from: d */
    private volatile Map<String, String> f11591d;

    LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f11590c = Collections.unmodifiableMap(map);
    }

    @Override // com.bumptech.glide.load.p137b.Headers
    /* renamed from: a */
    public Map<String, String> mo25211a() {
        if (this.f11591d == null) {
            synchronized (this) {
                if (this.f11591d == null) {
                    this.f11591d = Collections.unmodifiableMap(m25209b());
                }
            }
        }
        return this.f11591d;
    }

    /* renamed from: b */
    private Map<String, String> m25209b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f11590c.entrySet()) {
            String a = m25210a(entry.getValue());
            if (!TextUtils.isEmpty(a)) {
                hashMap.put(entry.getKey(), a);
            }
        }
        return hashMap;
    }

    @NonNull
    /* renamed from: a */
    private String m25210a(@NonNull List<LazyHeaderFactory> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a = list.get(i).mo25199a();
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
        return "LazyHeaders{headers=" + this.f11590c + '}';
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f11590c.equals(((LazyHeaders) obj).f11590c);
        }
        return false;
    }

    public int hashCode() {
        return this.f11590c.hashCode();
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: com.bumptech.glide.load.b.j$a */
    /* loaded from: classes.dex */
    public static final class C1808a {

        /* renamed from: a */
        private static final String f11592a = "User-Agent";

        /* renamed from: b */
        private static final String f11593b = m25204b();

        /* renamed from: c */
        private static final Map<String, List<LazyHeaderFactory>> f11594c;

        /* renamed from: d */
        private boolean f11595d = true;

        /* renamed from: e */
        private Map<String, List<LazyHeaderFactory>> f11596e = f11594c;

        /* renamed from: f */
        private boolean f11597f = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(f11593b)) {
                hashMap.put("User-Agent", Collections.singletonList(new C1809b(f11593b)));
            }
            f11594c = Collections.unmodifiableMap(hashMap);
        }

        /* renamed from: a */
        public C1808a m25205a(@NonNull String str, @NonNull String str2) {
            return m25206a(str, new C1809b(str2));
        }

        /* renamed from: a */
        public C1808a m25206a(@NonNull String str, @NonNull LazyHeaderFactory iVar) {
            if (this.f11597f && "User-Agent".equalsIgnoreCase(str)) {
                return m25203b(str, iVar);
            }
            m25201c();
            m25207a(str).add(iVar);
            return this;
        }

        /* renamed from: b */
        public C1808a m25202b(@NonNull String str, @Nullable String str2) {
            return m25203b(str, str2 == null ? null : new C1809b(str2));
        }

        /* renamed from: b */
        public C1808a m25203b(@NonNull String str, @Nullable LazyHeaderFactory iVar) {
            m25201c();
            if (iVar == null) {
                this.f11596e.remove(str);
            } else {
                List<LazyHeaderFactory> a = m25207a(str);
                a.clear();
                a.add(iVar);
            }
            if (this.f11597f && "User-Agent".equalsIgnoreCase(str)) {
                this.f11597f = false;
            }
            return this;
        }

        /* renamed from: a */
        private List<LazyHeaderFactory> m25207a(String str) {
            List<LazyHeaderFactory> list = this.f11596e.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f11596e.put(str, arrayList);
            return arrayList;
        }

        /* renamed from: c */
        private void m25201c() {
            if (this.f11595d) {
                this.f11595d = false;
                this.f11596e = m25200d();
            }
        }

        /* renamed from: a */
        public LazyHeaders m25208a() {
            this.f11595d = true;
            return new LazyHeaders(this.f11596e);
        }

        /* renamed from: d */
        private Map<String, List<LazyHeaderFactory>> m25200d() {
            HashMap hashMap = new HashMap(this.f11596e.size());
            for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f11596e.entrySet()) {
                hashMap.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return hashMap;
        }

        @VisibleForTesting
        /* renamed from: b */
        static String m25204b() {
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
    static final class C1809b implements LazyHeaderFactory {
        @NonNull

        /* renamed from: a */
        private final String f11598a;

        C1809b(@NonNull String str) {
            this.f11598a = str;
        }

        @Override // com.bumptech.glide.load.p137b.LazyHeaderFactory
        /* renamed from: a */
        public String mo25199a() {
            return this.f11598a;
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f11598a + "'}";
        }

        public boolean equals(Object obj) {
            if (obj instanceof C1809b) {
                return this.f11598a.equals(((C1809b) obj).f11598a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11598a.hashCode();
        }
    }
}
