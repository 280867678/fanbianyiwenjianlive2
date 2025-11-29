package org.apache.http.impl.client.cache;

/* loaded from: classes3.dex */
public class CacheConfig implements Cloneable {

    /* renamed from: a */
    public static final CacheConfig f43443a = new Builder().m1384a();

    /* renamed from: b */
    public long f43444b;

    /* renamed from: c */
    public int f43445c;

    /* renamed from: d */
    public int f43446d;

    /* renamed from: e */
    public final boolean f43447e;

    /* renamed from: f */
    public final boolean f43448f;

    /* renamed from: g */
    public boolean f43449g;

    /* renamed from: h */
    public float f43450h;

    /* renamed from: i */
    public long f43451i;

    /* renamed from: j */
    public boolean f43452j;

    /* renamed from: k */
    public int f43453k;

    /* renamed from: l */
    public int f43454l;

    /* renamed from: m */
    public int f43455m;

    /* renamed from: n */
    public int f43456n;

    /* renamed from: o */
    public boolean f43457o;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public long f43458a = 8192;

        /* renamed from: b */
        public int f43459b = 1000;

        /* renamed from: c */
        public int f43460c = 1;

        /* renamed from: d */
        public boolean f43461d = false;

        /* renamed from: e */
        public boolean f43462e = false;

        /* renamed from: f */
        public boolean f43463f = false;

        /* renamed from: g */
        public float f43464g = 0.1f;

        /* renamed from: h */
        public long f43465h = 0;

        /* renamed from: i */
        public boolean f43466i = true;

        /* renamed from: j */
        public int f43467j = 1;

        /* renamed from: k */
        public int f43468k = 1;

        /* renamed from: l */
        public int f43469l = 60;

        /* renamed from: m */
        public int f43470m = 100;

        /* renamed from: n */
        public boolean f43471n;

        /* renamed from: a */
        public CacheConfig m1384a() {
            return new CacheConfig(this.f43458a, this.f43459b, this.f43460c, this.f43461d, this.f43462e, this.f43463f, this.f43464g, this.f43465h, this.f43466i, this.f43467j, this.f43468k, this.f43469l, this.f43470m, this.f43471n);
        }
    }

    @Deprecated
    public CacheConfig() {
        this.f43444b = 8192L;
        this.f43445c = 1000;
        this.f43446d = 1;
        this.f43447e = false;
        this.f43448f = false;
        this.f43449g = false;
        this.f43450h = 0.1f;
        this.f43451i = 0L;
        this.f43452j = true;
        this.f43453k = 1;
        this.f43454l = 1;
        this.f43455m = 60;
        this.f43456n = 100;
    }

    /* renamed from: a */
    public int m1397a() {
        return this.f43455m;
    }

    /* renamed from: c */
    public int m1396c() {
        return this.f43454l;
    }

    /* renamed from: d */
    public int m1395d() {
        return this.f43453k;
    }

    /* renamed from: e */
    public float m1394e() {
        return this.f43450h;
    }

    /* renamed from: f */
    public long m1393f() {
        return this.f43451i;
    }

    /* renamed from: g */
    public int m1392g() {
        return this.f43445c;
    }

    /* renamed from: h */
    public long m1391h() {
        return this.f43444b;
    }

    /* renamed from: i */
    public int m1390i() {
        return this.f43456n;
    }

    /* renamed from: j */
    public boolean m1389j() {
        return this.f43447e;
    }

    /* renamed from: k */
    public boolean m1388k() {
        return this.f43449g;
    }

    /* renamed from: l */
    public boolean m1387l() {
        return this.f43457o;
    }

    /* renamed from: m */
    public boolean m1386m() {
        return this.f43452j;
    }

    /* renamed from: n */
    public boolean m1385n() {
        return this.f43448f;
    }

    public String toString() {
        return "[maxObjectSize=" + this.f43444b + ", maxCacheEntries=" + this.f43445c + ", maxUpdateRetries=" + this.f43446d + ", 303CachingEnabled=" + this.f43447e + ", weakETagOnPutDeleteAllowed=" + this.f43448f + ", heuristicCachingEnabled=" + this.f43449g + ", heuristicCoefficient=" + this.f43450h + ", heuristicDefaultLifetime=" + this.f43451i + ", isSharedCache=" + this.f43452j + ", asynchronousWorkersMax=" + this.f43453k + ", asynchronousWorkersCore=" + this.f43454l + ", asynchronousWorkerIdleLifetimeSecs=" + this.f43455m + ", revalidationQueueSize=" + this.f43456n + ", neverCacheHTTP10ResponsesWithQuery=" + this.f43457o + "]";
    }

    public CacheConfig clone() throws CloneNotSupportedException {
        return (CacheConfig) super.clone();
    }

    public CacheConfig(long j, int i, int i2, boolean z, boolean z2, boolean z3, float f, long j2, boolean z4, int i3, int i4, int i5, int i6, boolean z5) {
        this.f43444b = j;
        this.f43445c = i;
        this.f43446d = i2;
        this.f43447e = z;
        this.f43448f = z2;
        this.f43449g = z3;
        this.f43450h = f;
        this.f43451i = j2;
        this.f43452j = z4;
        this.f43453k = i3;
        this.f43454l = i4;
        this.f43455m = i5;
        this.f43456n = i6;
    }
}
