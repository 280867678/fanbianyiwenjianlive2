package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

@GwtCompatible
/* loaded from: classes.dex */
public final class CacheStats {

    /* renamed from: a */
    public final long f24607a;

    /* renamed from: b */
    public final long f24608b;

    /* renamed from: c */
    public final long f24609c;

    /* renamed from: d */
    public final long f24610d;

    /* renamed from: e */
    public final long f24611e;

    /* renamed from: f */
    public final long f24612f;

    public CacheStats(long j, long j2, long j3, long j4, long j5, long j6) {
        boolean z = true;
        Preconditions.m19032a(j >= 0);
        Preconditions.m19032a(j2 >= 0);
        Preconditions.m19032a(j3 >= 0);
        Preconditions.m19032a(j4 >= 0);
        Preconditions.m19032a(j5 >= 0);
        Preconditions.m19032a(j6 < 0 ? false : z);
        this.f24607a = j;
        this.f24608b = j2;
        this.f24609c = j3;
        this.f24610d = j4;
        this.f24611e = j5;
        this.f24612f = j6;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CacheStats)) {
            return false;
        }
        CacheStats cacheStats = (CacheStats) obj;
        return this.f24607a == cacheStats.f24607a && this.f24608b == cacheStats.f24608b && this.f24609c == cacheStats.f24609c && this.f24610d == cacheStats.f24610d && this.f24611e == cacheStats.f24611e && this.f24612f == cacheStats.f24612f;
    }

    public int hashCode() {
        return Objects.m19051a(Long.valueOf(this.f24607a), Long.valueOf(this.f24608b), Long.valueOf(this.f24609c), Long.valueOf(this.f24610d), Long.valueOf(this.f24611e), Long.valueOf(this.f24612f));
    }

    public String toString() {
        return MoreObjects.m19062a(this).m19056a("hitCount", this.f24607a).m19056a("missCount", this.f24608b).m19056a("loadSuccessCount", this.f24609c).m19056a("loadExceptionCount", this.f24610d).m19056a("totalLoadTime", this.f24611e).m19056a("evictionCount", this.f24612f).toString();
    }
}
