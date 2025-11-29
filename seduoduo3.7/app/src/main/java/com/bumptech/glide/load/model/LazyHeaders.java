package com.bumptech.glide.load.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class LazyHeaders implements Headers {

    /* renamed from: a */
    public final Map<String, List<LazyHeaderFactory>> f11840a;

    /* renamed from: b */
    public volatile Map<String, String> f11841b;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public static final String f11842a = m32658b();

        /* renamed from: b */
        public static final Map<String, List<LazyHeaderFactory>> f11843b;

        /* renamed from: c */
        public boolean f11844c = true;

        /* renamed from: d */
        public Map<String, List<LazyHeaderFactory>> f11845d = f11843b;

        /* renamed from: e */
        public boolean f11846e = true;

        static {
            HashMap hashMap = new HashMap(2);
            if (!TextUtils.isEmpty(f11842a)) {
                hashMap.put("User-Agent", Collections.singletonList(new StringHeaderFactory(f11842a)));
            }
            f11843b = Collections.unmodifiableMap(hashMap);
        }

        @VisibleForTesting
        /* renamed from: b */
        public static String m32658b() {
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

        /* renamed from: a */
        public LazyHeaders m32659a() {
            this.f11844c = true;
            return new LazyHeaders(this.f11845d);
        }
    }

    /* loaded from: classes.dex */
    static final class StringHeaderFactory implements LazyHeaderFactory {
        @NonNull

        /* renamed from: a */
        public final String f11847a;

        public StringHeaderFactory(@NonNull String str) {
            this.f11847a = str;
        }

        @Override // com.bumptech.glide.load.model.LazyHeaderFactory
        /* renamed from: a */
        public String mo32657a() {
            return this.f11847a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof StringHeaderFactory) {
                return this.f11847a.equals(((StringHeaderFactory) obj).f11847a);
            }
            return false;
        }

        public int hashCode() {
            return this.f11847a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f11847a + "'}";
        }
    }

    public LazyHeaders(Map<String, List<LazyHeaderFactory>> map) {
        this.f11840a = Collections.unmodifiableMap(map);
    }

    @Override // com.bumptech.glide.load.model.Headers
    /* renamed from: a */
    public Map<String, String> mo32662a() {
        if (this.f11841b == null) {
            synchronized (this) {
                if (this.f11841b == null) {
                    this.f11841b = Collections.unmodifiableMap(m32660b());
                }
            }
        }
        return this.f11841b;
    }

    /* renamed from: b */
    public final Map<String, String> m32660b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<LazyHeaderFactory>> entry : this.f11840a.entrySet()) {
            String a = m32661a(entry.getValue());
            if (!TextUtils.isEmpty(a)) {
                hashMap.put(entry.getKey(), a);
            }
        }
        return hashMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LazyHeaders) {
            return this.f11840a.equals(((LazyHeaders) obj).f11840a);
        }
        return false;
    }

    public int hashCode() {
        return this.f11840a.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f11840a + '}';
    }

    @NonNull
    /* renamed from: a */
    public final String m32661a(@NonNull List<LazyHeaderFactory> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String a = list.get(i).mo32657a();
            if (!TextUtils.isEmpty(a)) {
                sb.append(a);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }
}
