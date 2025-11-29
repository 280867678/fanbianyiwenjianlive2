package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: com.google.android.exoplayer2.upstream.r */
/* loaded from: classes.dex */
public final class C4653r {

    /* renamed from: a */
    public final Uri f17714a;

    /* renamed from: b */
    public final long f17715b;

    /* renamed from: c */
    public final int f17716c;

    /* renamed from: d */
    public final byte[] f17717d;

    /* renamed from: e */
    public final Map<String, String> f17718e;
    @Deprecated

    /* renamed from: f */
    public final long f17719f;

    /* renamed from: g */
    public final long f17720g;

    /* renamed from: h */
    public final long f17721h;

    /* renamed from: i */
    public final String f17722i;

    /* renamed from: j */
    public final int f17723j;

    /* renamed from: k */
    public final Object f17724k;

    /* renamed from: com.google.android.exoplayer2.upstream.r$b */
    /* loaded from: classes.dex */
    public static final class C4655b {

        /* renamed from: a */
        private Uri f17725a;

        /* renamed from: b */
        private long f17726b;

        /* renamed from: c */
        private int f17727c;

        /* renamed from: d */
        private byte[] f17728d;

        /* renamed from: e */
        private Map<String, String> f17729e;

        /* renamed from: f */
        private long f17730f;

        /* renamed from: g */
        private long f17731g;

        /* renamed from: h */
        private String f17732h;

        /* renamed from: i */
        private int f17733i;

        /* renamed from: j */
        private Object f17734j;

        public C4655b() {
            this.f17727c = 1;
            this.f17729e = Collections.emptyMap();
            this.f17731g = -1L;
        }

        private C4655b(C4653r c4653r) {
            this.f17725a = c4653r.f17714a;
            this.f17726b = c4653r.f17715b;
            this.f17727c = c4653r.f17716c;
            this.f17728d = c4653r.f17717d;
            this.f17729e = c4653r.f17718e;
            this.f17730f = c4653r.f17720g;
            this.f17731g = c4653r.f17721h;
            this.f17732h = c4653r.f17722i;
            this.f17733i = c4653r.f17723j;
            this.f17734j = c4653r.f17724k;
        }

        /* renamed from: a */
        public C4653r m11928a() {
            C2469f.m18563i(this.f17725a, "The uri must be set.");
            return new C4653r(this.f17725a, this.f17726b, this.f17727c, this.f17728d, this.f17729e, this.f17730f, this.f17731g, this.f17732h, this.f17733i, this.f17734j);
        }

        /* renamed from: b */
        public C4655b m11927b(int i) {
            this.f17733i = i;
            return this;
        }

        /* renamed from: c */
        public C4655b m11926c(byte[] bArr) {
            this.f17728d = bArr;
            return this;
        }

        /* renamed from: d */
        public C4655b m11925d(int i) {
            this.f17727c = i;
            return this;
        }

        /* renamed from: e */
        public C4655b m11924e(Map<String, String> map) {
            this.f17729e = map;
            return this;
        }

        /* renamed from: f */
        public C4655b m11923f(String str) {
            this.f17732h = str;
            return this;
        }

        /* renamed from: g */
        public C4655b m11922g(long j) {
            this.f17731g = j;
            return this;
        }

        /* renamed from: h */
        public C4655b m11921h(long j) {
            this.f17730f = j;
            return this;
        }

        /* renamed from: i */
        public C4655b m11920i(Uri uri) {
            this.f17725a = uri;
            return this;
        }

        /* renamed from: j */
        public C4655b m11919j(String str) {
            this.f17725a = Uri.parse(str);
            return this;
        }

        /* renamed from: k */
        public C4655b m11918k(long j) {
            this.f17726b = j;
            return this;
        }
    }

    public C4653r(Uri uri) {
        this(uri, 0L, -1L);
    }

    private C4653r(Uri uri, long j, int i, byte[] bArr, Map<String, String> map, long j2, long j3, String str, int i2, Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        boolean z = true;
        C2469f.m18571a(j4 >= 0);
        C2469f.m18571a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        C2469f.m18571a(z);
        this.f17714a = uri;
        this.f17715b = j;
        this.f17716c = i;
        this.f17717d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f17718e = Collections.unmodifiableMap(new HashMap(map));
        this.f17720g = j2;
        this.f17719f = j4;
        this.f17721h = j3;
        this.f17722i = str;
        this.f17723j = i2;
        this.f17724k = obj;
    }

    public C4653r(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    /* renamed from: c */
    public static String m11932c(int i) {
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
    public C4655b m11934a() {
        return new C4655b();
    }

    /* renamed from: b */
    public final String m11933b() {
        return m11932c(this.f17716c);
    }

    /* renamed from: d */
    public boolean m11931d(int i) {
        return (this.f17723j & i) == i;
    }

    /* renamed from: e */
    public C4653r m11930e(long j) {
        long j2 = this.f17721h;
        long j3 = -1;
        if (j2 != -1) {
            j3 = j2 - j;
        }
        return m11929f(j, j3);
    }

    /* renamed from: f */
    public C4653r m11929f(long j, long j2) {
        return (j == 0 && this.f17721h == j2) ? this : new C4653r(this.f17714a, this.f17715b, this.f17716c, this.f17717d, this.f17718e, this.f17720g + j, j2, this.f17722i, this.f17723j, this.f17724k);
    }

    public String toString() {
        String m11933b = m11933b();
        String valueOf = String.valueOf(this.f17714a);
        long j = this.f17720g;
        long j2 = this.f17721h;
        String str = this.f17722i;
        int i = this.f17723j;
        StringBuilder sb = new StringBuilder(String.valueOf(m11933b).length() + 70 + valueOf.length() + String.valueOf(str).length());
        sb.append("DataSpec[");
        sb.append(m11933b);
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
