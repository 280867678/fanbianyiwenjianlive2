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
public final class PairedStats implements Serializable {

    /* renamed from: a */
    public final Stats f26073a;

    /* renamed from: b */
    public final Stats f26074b;

    /* renamed from: c */
    public final double f26075c;

    /* renamed from: b */
    public long m17229b() {
        return this.f26073a.m17227b();
    }

    /* renamed from: c */
    public double m17228c() {
        Preconditions.m19019b(m17229b() != 0);
        return this.f26075c / m17229b();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.f26073a.equals(pairedStats.f26073a) && this.f26074b.equals(pairedStats.f26074b) && Double.doubleToLongBits(this.f26075c) == Double.doubleToLongBits(pairedStats.f26075c);
    }

    public int hashCode() {
        return Objects.m19051a(this.f26073a, this.f26074b, Double.valueOf(this.f26075c));
    }

    public String toString() {
        if (m17229b() > 0) {
            return MoreObjects.m19062a(this).m19055a("xStats", this.f26073a).m19055a("yStats", this.f26074b).m19058a("populationCovariance", m17228c()).toString();
        }
        return MoreObjects.m19062a(this).m19055a("xStats", this.f26073a).m19055a("yStats", this.f26074b).toString();
    }
}
