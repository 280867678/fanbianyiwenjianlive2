package tencent.p429n2;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: tencent.n2.j */
/* loaded from: classes.dex */
public final class LazyHeaders implements AbstractC3357h {

    /* renamed from: b */
    public final Map<String, List<LazyHeaderFactory>> f14206b;

    /* renamed from: c */
    public volatile Map<String, String> f14207c;

    /* compiled from: LazyHeaders.java */
    /* renamed from: tencent.n2.j$a */
    /* loaded from: classes.dex */
    public static final class C3358a {

        /* renamed from: b */
        public static final String f14208b;

        /* renamed from: c */
        public static final Map<String, List<LazyHeaderFactory>> f14209c;

        /* renamed from: a */
        public Map<String, List<LazyHeaderFactory>> f14210a = f14209c;

        static {
            String property = System.getProperty("http.agent");
            if (!TextUtils.isEmpty(property)) {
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
                property = sb.toString();
            }
            f14208b = property;
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                hashMap.put("User-Agent", Collections.singletonList(new C3359b(property)));
            }
            f14209c = Collections.unmodifiableMap(hashMap);
        }
    }

    /* compiled from: LazyHeaders.java */
    /* renamed from: tencent.n2.j$b */
    /* loaded from: classes.dex */
    public static final class C3359b implements LazyHeaderFactory {

        /* renamed from: a */
        public final String f14211a;

        public C3359b(String str) {
            this.f14211a = str;
        }

        @Override // tencent.p429n2.LazyHeaderFactory
        /* renamed from: a */
        public String mo6891a() {
            return this.f14211a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof C3359b) {
                return this.f14211a.equals(((C3359b) obj).f14211a);
            }
            return false;
        }

        public int hashCode() {
            return this.f14211a.hashCode();
        }

        public String toString() {
            StringBuilder T = outline.m3646T("StringHeaderFactory{value='");
            T.append(this.f14211a);
            T.append('\'');
            T.append('}');
            return T.toString();
        }
    }

    public LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f14206b = Collections.unmodifiableMap(map);
    }

    @Override // tencent.p429n2.AbstractC3357h
    /* renamed from: a */
    public Map<String, String> mo6893a() {
        if (this.f14207c == null) {
            synchronized (this) {
                if (this.f14207c == null) {
                    this.f14207c = Collections.unmodifiableMap(m6892b());
                }
            }
        }
        return this.f14207c;
    }

    /* renamed from: b */
    public final Map<String, String> m6892b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f14206b.entrySet()) {
            List<LazyHeaderFactory> value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = value.size();
            for (int i = 0; i < size; i++) {
                String a = value.get(i).mo6891a();
                if (!TextUtils.isEmpty(a)) {
                    sb.append(a);
                    if (i != value.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String sb2 = sb.toString();
            if (!TextUtils.isEmpty(sb2)) {
                hashMap.put(entry.getKey(), sb2);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f14206b.equals(((LazyHeaders) obj).f14206b);
        }
        return false;
    }

    public int hashCode() {
        return this.f14206b.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LazyHeaders{headers=");
        T.append(this.f14206b);
        T.append('}');
        return T.toString();
    }
}
