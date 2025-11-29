package com.bumptech.glide.load.k;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: LazyHeaders.java */
/* loaded from: classes.dex */
public final class j implements h {

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, List<i>> f3950c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Map<String, String> f3951d;

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d  reason: collision with root package name */
        private static final String f3952d = "User-Agent";
        private static final String e = d();
        private static final Map<String, List<i>> f;

        /* renamed from: a  reason: collision with root package name */
        private boolean f3953a = true;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, List<i>> f3954b = f;

        /* renamed from: c  reason: collision with root package name */
        private boolean f3955c = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(e)) {
                hashMap.put("User-Agent", Collections.singletonList(new b(e)));
            }
            f = Collections.unmodifiableMap(hashMap);
        }

        private void c() {
            if (this.f3953a) {
                this.f3953a = false;
                this.f3954b = b();
            }
        }

        @VisibleForTesting
        static String d() {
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

        public a a(@NonNull String str, @NonNull String str2) {
            return a(str, new b(str2));
        }

        public a b(@NonNull String str, @Nullable String str2) {
            return b(str, str2 == null ? null : new b(str2));
        }

        public a a(@NonNull String str, @NonNull i iVar) {
            if (this.f3955c && "User-Agent".equalsIgnoreCase(str)) {
                return b(str, iVar);
            }
            c();
            a(str).add(iVar);
            return this;
        }

        public a b(@NonNull String str, @Nullable i iVar) {
            c();
            if (iVar == null) {
                this.f3954b.remove(str);
            } else {
                List<i> a2 = a(str);
                a2.clear();
                a2.add(iVar);
            }
            if (this.f3955c && "User-Agent".equalsIgnoreCase(str)) {
                this.f3955c = false;
            }
            return this;
        }

        private List<i> a(String str) {
            List<i> list = this.f3954b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f3954b.put(str, arrayList);
            return arrayList;
        }

        private Map<String, List<i>> b() {
            HashMap hashMap = new HashMap(this.f3954b.size());
            for (Map.Entry<String, List<i>> entry : this.f3954b.entrySet()) {
                hashMap.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return hashMap;
        }

        public j a() {
            this.f3953a = true;
            return new j(this.f3954b);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* loaded from: classes.dex */
    static final class b implements i {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final String f3956a;

        b(@NonNull String str) {
            this.f3956a = str;
        }

        @Override // com.bumptech.glide.load.k.i
        public String a() {
            return this.f3956a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f3956a.equals(((b) obj).f3956a);
            }
            return false;
        }

        public int hashCode() {
            return this.f3956a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f3956a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f3950c = Collections.unmodifiableMap(map);
    }

    private Map<String, String> b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f3950c.entrySet()) {
            String a2 = a(entry.getValue());
            if (!TextUtils.isEmpty(a2)) {
                hashMap.put(entry.getKey(), a2);
            }
        }
        return hashMap;
    }

    @Override // com.bumptech.glide.load.k.h
    public Map<String, String> a() {
        if (this.f3951d == null) {
            synchronized (this) {
                if (this.f3951d == null) {
                    this.f3951d = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f3951d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f3950c.equals(((j) obj).f3950c);
        }
        return false;
    }

    public int hashCode() {
        return this.f3950c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f3950c + '}';
    }

    @NonNull
    private String a(@NonNull List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a2 = list.get(i).a();
            if (!TextUtils.isEmpty(a2)) {
                sb.append(a2);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }
}
