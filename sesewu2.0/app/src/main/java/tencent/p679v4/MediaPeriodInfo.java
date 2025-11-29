package tencent.p679v4;

import tencent.p774y6.C6958m0;
import tencent.p804z5.AbstractC7134d0;

/* renamed from: tencent.v4.g1 */
/* loaded from: classes.dex */
public final class MediaPeriodInfo {

    /* renamed from: a */
    public final AbstractC7134d0.C7135a f21853a;

    /* renamed from: b */
    public final long f21854b;

    /* renamed from: c */
    public final long f21855c;

    /* renamed from: d */
    public final long f21856d;

    /* renamed from: e */
    public final long f21857e;

    /* renamed from: f */
    public final boolean f21858f;

    /* renamed from: g */
    public final boolean f21859g;

    /* renamed from: h */
    public final boolean f21860h;

    public MediaPeriodInfo(AbstractC7134d0.C7135a aVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3) {
        this.f21853a = aVar;
        this.f21854b = j;
        this.f21855c = j2;
        this.f21856d = j3;
        this.f21857e = j4;
        this.f21858f = z;
        this.f21859g = z2;
        this.f21860h = z3;
    }

    /* renamed from: a */
    public MediaPeriodInfo m2824a(long j) {
        if (j == this.f21855c) {
            return this;
        }
        return new MediaPeriodInfo(this.f21853a, this.f21854b, j, this.f21856d, this.f21857e, this.f21858f, this.f21859g, this.f21860h);
    }

    /* renamed from: b */
    public MediaPeriodInfo m2823b(long j) {
        if (j == this.f21854b) {
            return this;
        }
        return new MediaPeriodInfo(this.f21853a, j, this.f21855c, this.f21856d, this.f21857e, this.f21858f, this.f21859g, this.f21860h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MediaPeriodInfo.class != obj.getClass()) {
            return false;
        }
        MediaPeriodInfo g1Var = (MediaPeriodInfo) obj;
        return this.f21854b == g1Var.f21854b && this.f21855c == g1Var.f21855c && this.f21856d == g1Var.f21856d && this.f21857e == g1Var.f21857e && this.f21858f == g1Var.f21858f && this.f21859g == g1Var.f21859g && this.f21860h == g1Var.f21860h && C6958m0.m628a(this.f21853a, g1Var.f21853a);
    }

    public int hashCode() {
        return ((((((((((((((this.f21853a.hashCode() + 527) * 31) + ((int) this.f21854b)) * 31) + ((int) this.f21855c)) * 31) + ((int) this.f21856d)) * 31) + ((int) this.f21857e)) * 31) + (this.f21858f ? 1 : 0)) * 31) + (this.f21859g ? 1 : 0)) * 31) + (this.f21860h ? 1 : 0);
    }
}
