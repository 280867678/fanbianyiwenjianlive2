package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: com.google.android.exoplayer2.upstream.r */
/* loaded from: classes.dex */
public final class C4580r {

    /* renamed from: a */
    public final Uri f17541a;

    /* renamed from: b */
    public final long f17542b;

    /* renamed from: c */
    public final int f17543c;

    /* renamed from: d */
    public final byte[] f17544d;

    /* renamed from: e */
    public final Map<String, String> f17545e;
    @Deprecated

    /* renamed from: f */
    public final long f17546f;

    /* renamed from: g */
    public final long f17547g;

    /* renamed from: h */
    public final long f17548h;

    /* renamed from: i */
    public final String f17549i;

    /* renamed from: j */
    public final int f17550j;

    /* renamed from: k */
    public final Object f17551k;

    /* renamed from: com.google.android.exoplayer2.upstream.r$b */
    /* loaded from: classes.dex */
    public static final class C4582b {

        /* renamed from: a */
        private Uri f17552a;

        /* renamed from: b */
        private long f17553b;

        /* renamed from: c */
        private int f17554c;

        /* renamed from: d */
        private byte[] f17555d;

        /* renamed from: e */
        private Map<String, String> f17556e;

        /* renamed from: f */
        private long f17557f;

        /* renamed from: g */
        private long f17558g;

        /* renamed from: h */
        private String f17559h;

        /* renamed from: i */
        private int f17560i;

        /* renamed from: j */
        private Object f17561j;

        public C4582b() {
            this.f17554c = 1;
            this.f17556e = Collections.emptyMap();
            this.f17558g = -1L;
        }

        private C4582b(C4580r c4580r) {
            this.f17552a = c4580r.f17541a;
            this.f17553b = c4580r.f17542b;
            this.f17554c = c4580r.f17543c;
            this.f17555d = c4580r.f17544d;
            this.f17556e = c4580r.f17545e;
            this.f17557f = c4580r.f17547g;
            this.f17558g = c4580r.f17548h;
            this.f17559h = c4580r.f17549i;
            this.f17560i = c4580r.f17550j;
            this.f17561j = c4580r.f17551k;
        }

        /* renamed from: a */
        public C4580r m11018a() {
            C2445f.m17556i(this.f17552a, "The uri must be set.");
            return new C4580r(this.f17552a, this.f17553b, this.f17554c, this.f17555d, this.f17556e, this.f17557f, this.f17558g, this.f17559h, this.f17560i, this.f17561j);
        }

        /* renamed from: b */
        public C4582b m11017b(int i) {
            this.f17560i = i;
            return this;
        }

        /* renamed from: c */
        public C4582b m11016c(byte[] bArr) {
            this.f17555d = bArr;
            return this;
        }

        /* renamed from: d */
        public C4582b m11015d(int i) {
            this.f17554c = i;
            return this;
        }

        /* renamed from: e */
        public C4582b m11014e(Map<String, String> map) {
            this.f17556e = map;
            return this;
        }

        /* renamed from: f */
        public C4582b m11013f(String str) {
            this.f17559h = str;
            return this;
        }

        /* renamed from: g */
        public C4582b m11012g(long j) {
            this.f17558g = j;
            return this;
        }

        /* renamed from: h */
        public C4582b m11011h(long j) {
            this.f17557f = j;
            return this;
        }

        /* renamed from: i */
        public C4582b m11010i(Uri uri) {
            this.f17552a = uri;
            return this;
        }

        /* renamed from: j */
        public C4582b m11009j(String str) {
            this.f17552a = Uri.parse(str);
            return this;
        }

        /* renamed from: k */
        public C4582b m11008k(long j) {
            this.f17553b = j;
            return this;
        }
    }

    public C4580r(Uri uri) {
        this(uri, 0L, -1L);
    }

    private C4580r(Uri uri, long j, int i, byte[] bArr, Map<String, String> map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        boolean z = true;
        C2445f.m17564a(j4 >= 0);
        C2445f.m17564a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        C2445f.m17564a(z);
        this.f17541a = uri;
        this.f17542b = j;
        this.f17543c = i;
        this.f17544d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f17545e = Collections.unmodifiableMap(new HashMap(map));
        this.f17547g = j2;
        this.f17546f = j4;
        this.f17548h = j3;
        this.f17549i = str;
        this.f17550j = i2;
        this.f17551k = obj;
    }

    public C4580r(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    /* renamed from: c */
    public static String m11022c(int i) {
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
    public C4582b m11024a() {
        return new C4582b();
    }

    /* renamed from: b */
    public final String m11023b() {
        return m11022c(this.f17543c);
    }

    /* renamed from: d */
    public boolean m11021d(int i) {
        return (this.f17550j & i) == i;
    }

    /* renamed from: e */
    public C4580r m11020e(long j) {
        long j2 = this.f17548h;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m11019f(j, j3);
    }

    /* renamed from: f */
    public C4580r m11019f(long j, long j2) {
        return (j == 0 && this.f17548h == j2) ? this : new C4580r(this.f17541a, this.f17542b, this.f17543c, this.f17544d, this.f17545e, this.f17547g + j, j2, this.f17549i, this.f17550j, this.f17551k);
    }

    public String toString() {
        String m11023b = m11023b();
        String valueOf = String.valueOf(this.f17541a);
        long j = this.f17547g;
        long j2 = this.f17548h;
        String str = this.f17549i;
        int i = this.f17550j;
        StringBuilder sb = new StringBuilder(String.valueOf(m11023b).length() + 70 + valueOf.length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(m11023b);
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
