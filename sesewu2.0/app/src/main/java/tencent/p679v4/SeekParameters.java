package tencent.p679v4;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.v4.w1 */
/* loaded from: classes.dex */
public final class SeekParameters {

    /* renamed from: c */
    public static final SeekParameters f22123c;

    /* renamed from: d */
    public static final SeekParameters f22124d;

    /* renamed from: a */
    public final long f22125a;

    /* renamed from: b */
    public final long f22126b;

    static {
        SeekParameters w1Var = new SeekParameters(0L, 0L);
        f22123c = w1Var;
        boolean z = false;
        C5817h0.m2460f(RecyclerView.FOREVER_NS >= 0);
        C5817h0.m2460f(RecyclerView.FOREVER_NS >= 0);
        C5817h0.m2460f(RecyclerView.FOREVER_NS >= 0);
        C5817h0.m2460f(0 >= 0);
        C5817h0.m2460f(0 >= 0);
        if (RecyclerView.FOREVER_NS >= 0) {
            z = true;
        }
        C5817h0.m2460f(z);
        f22124d = w1Var;
    }

    public SeekParameters(long j, long j2) {
        boolean z = true;
        C5817h0.m2460f(j >= 0);
        C5817h0.m2460f(j2 < 0 ? false : z);
        this.f22125a = j;
        this.f22126b = j2;
    }

    /* renamed from: a */
    public long m2646a(long j, long j2, long j3) {
        long j4 = this.f22125a;
        if (j4 == 0 && this.f22126b == 0) {
            return j;
        }
        long j5 = Long.MIN_VALUE;
        int i = C6958m0.f26345a;
        long j6 = j - j4;
        if (((j4 ^ j) & (j ^ j6)) >= 0) {
            j5 = j6;
        }
        long j7 = this.f22126b;
        long j8 = RecyclerView.FOREVER_NS;
        long j9 = j + j7;
        if (((j7 ^ j9) & (j ^ j9)) >= 0) {
            j8 = j9;
        }
        boolean z = true;
        boolean z2 = j5 <= j2 && j2 <= j8;
        if (j5 > j3 || j3 > j8) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : j5 : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters w1Var = (SeekParameters) obj;
        return this.f22125a == w1Var.f22125a && this.f22126b == w1Var.f22126b;
    }

    public int hashCode() {
        return (((int) this.f22125a) * 31) + ((int) this.f22126b);
    }
}
