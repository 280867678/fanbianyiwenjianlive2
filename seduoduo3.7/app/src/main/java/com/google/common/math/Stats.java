package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class Stats implements Serializable {

    /* renamed from: a */
    public final long f26079a;

    /* renamed from: b */
    public final double f26080b;

    /* renamed from: c */
    public final double f26081c;

    /* renamed from: d */
    public final double f26082d;

    /* renamed from: e */
    public final double f26083e;

    /* renamed from: b */
    public long m17227b() {
        return this.f26079a;
    }

    /* renamed from: c */
    public double m17226c() {
        return Math.sqrt(m17225d());
    }

    /* renamed from: d */
    public double m17225d() {
        Preconditions.m19019b(this.f26079a > 0);
        if (Double.isNaN(this.f26081c)) {
            return Double.NaN;
        }
        if (this.f26079a == 1) {
            return 0.0d;
        }
        return DoubleUtils.m17244a(this.f26081c) / m17227b();
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.f26079a == stats.f26079a && Double.doubleToLongBits(this.f26080b) == Double.doubleToLongBits(stats.f26080b) && Double.doubleToLongBits(this.f26081c) == Double.doubleToLongBits(stats.f26081c) && Double.doubleToLongBits(this.f26082d) == Double.doubleToLongBits(stats.f26082d) && Double.doubleToLongBits(this.f26083e) == Double.doubleToLongBits(stats.f26083e);
    }

    public int hashCode() {
        return Objects.m19051a(Long.valueOf(this.f26079a), Double.valueOf(this.f26080b), Double.valueOf(this.f26081c), Double.valueOf(this.f26082d), Double.valueOf(this.f26083e));
    }

    public String toString() {
        if (m17227b() > 0) {
            return MoreObjects.m19062a(this).m19056a("count", this.f26079a).m19058a("mean", this.f26080b).m19058a("populationStandardDeviation", m17226c()).m19058a("min", this.f26082d).m19058a("max", this.f26083e).toString();
        }
        return MoreObjects.m19062a(this).m19056a("count", this.f26079a).toString();
    }
}
