package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: com.google.android.exoplayer2.upstream.r */
/* loaded from: classes.dex */
public final class C4558r {

    /* renamed from: a */
    public final Uri f17528a;

    /* renamed from: b */
    public final long f17529b;

    /* renamed from: c */
    public final int f17530c;

    /* renamed from: d */
    public final byte[] f17531d;

    /* renamed from: e */
    public final Map<String, String> f17532e;
    @Deprecated

    /* renamed from: f */
    public final long f17533f;

    /* renamed from: g */
    public final long f17534g;

    /* renamed from: h */
    public final long f17535h;

    /* renamed from: i */
    public final String f17536i;

    /* renamed from: j */
    public final int f17537j;

    /* renamed from: k */
    public final Object f17538k;

    /* renamed from: com.google.android.exoplayer2.upstream.r$b */
    /* loaded from: classes.dex */
    public static final class C4560b {

        /* renamed from: a */
        private Uri f17539a;

        /* renamed from: b */
        private long f17540b;

        /* renamed from: c */
        private int f17541c;

        /* renamed from: d */
        private byte[] f17542d;

        /* renamed from: e */
        private Map<String, String> f17543e;

        /* renamed from: f */
        private long f17544f;

        /* renamed from: g */
        private long f17545g;

        /* renamed from: h */
        private String f17546h;

        /* renamed from: i */
        private int f17547i;

        /* renamed from: j */
        private Object f17548j;

        public C4560b() {
            this.f17541c = 1;
            this.f17543e = Collections.emptyMap();
            this.f17545g = -1L;
        }

        private C4560b(C4558r c4558r) {
            this.f17539a = c4558r.f17528a;
            this.f17540b = c4558r.f17529b;
            this.f17541c = c4558r.f17530c;
            this.f17542d = c4558r.f17531d;
            this.f17543e = c4558r.f17532e;
            this.f17544f = c4558r.f17534g;
            this.f17545g = c4558r.f17535h;
            this.f17546h = c4558r.f17536i;
            this.f17547i = c4558r.f17537j;
            this.f17548j = c4558r.f17538k;
        }

        /* renamed from: a */
        public C4558r mo15866a() {
            C2427f.m11770i(this.f17539a, "The uri must be set.");
            return new C4558r(this.f17539a, this.f17540b, this.f17541c, this.f17542d, this.f17543e, this.f17544f, this.f17545g, this.f17546h, this.f17547i, this.f17548j);
        }

        /* renamed from: b */
        public C4560b mo15867b(int i) {
            this.f17547i = i;
            return this;
        }

        /* renamed from: c */
        public C4560b mo15868c(byte[] bArr) {
            this.f17542d = bArr;
            return this;
        }

        /* renamed from: d */
        public C4560b mo15869d(int i) {
            this.f17541c = i;
            return this;
        }

        /* renamed from: e */
        public C4560b mo15870e(Map<String, String> map) {
            this.f17543e = map;
            return this;
        }

        /* renamed from: f */
        public C4560b mo15871f(String str) {
            this.f17546h = str;
            return this;
        }

        /* renamed from: g */
        public C4560b mo15872g(long j) {
            this.f17545g = j;
            return this;
        }

        /* renamed from: h */
        public C4560b mo15873h(long j) {
            this.f17544f = j;
            return this;
        }

        /* renamed from: i */
        public C4560b mo15874i(Uri uri) {
            this.f17539a = uri;
            return this;
        }

        /* renamed from: j */
        public C4560b mo15875j(String str) {
            this.f17539a = Uri.parse(str);
            return this;
        }

        /* renamed from: k */
        public C4560b mo15876k(long j) {
            this.f17540b = j;
            return this;
        }
    }

    public C4558r(Uri uri) {
        this(uri, 0L, -1L);
    }

    private C4558r(Uri uri, long j, int i, byte[] bArr, Map<String, String> map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        boolean z = true;
        C2427f.m11762a(j4 >= 0);
        C2427f.m11762a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        C2427f.m11762a(z);
        this.f17528a = uri;
        this.f17529b = j;
        this.f17530c = i;
        this.f17531d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f17532e = Collections.unmodifiableMap(new HashMap(map));
        this.f17534g = j2;
        this.f17533f = j4;
        this.f17535h = j3;
        this.f17536i = str;
        this.f17537j = i2;
        this.f17538k = obj;
    }

    public C4558r(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    /* renamed from: c */
    public static String m19745c(int i) {
        if (i != 1) {
            if (i == 2) {
                return "POST";
            }
            if (i != 3) {
                throw new IllegalStateException();
            }
            return "HEAD";
        }
        return "GET";
    }

    /* renamed from: a */
    public C4560b mo15860a() {
        return new C4560b();
    }

    /* renamed from: b */
    public final String mo15861b() {
        return m19745c(this.f17530c);
    }

    /* renamed from: d */
    public boolean mo15862d(int i) {
        return (this.f17537j & i) == i;
    }

    /* renamed from: e */
    public C4558r mo15863e(long j) {
        long j2 = this.f17535h;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return mo15864f(j, j3);
    }

    /* renamed from: f */
    public C4558r mo15864f(long j, long j2) {
        return (j == 0 && this.f17535h == j2) ? this : new C4558r(this.f17528a, this.f17529b, this.f17530c, this.f17531d, this.f17532e, this.f17534g + j, j2, this.f17536i, this.f17537j, this.f17538k);
    }

    public String toString() {
        String mo15861b = mo15861b();
        String valueOf = String.valueOf(this.f17528a);
        long j = this.f17534g;
        long j2 = this.f17535h;
        String str = this.f17536i;
        int i = this.f17537j;
        StringBuilder sb = new StringBuilder(String.valueOf(mo15861b).length() + 70 + valueOf.length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(mo15861b);
        sb.append(" ");
        sb.append(valueOf);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(j2);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }
}
