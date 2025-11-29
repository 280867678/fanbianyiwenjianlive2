package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.fx */
/* loaded from: classes5.dex */
public class C1410fx implements Iterable<Integer> {
    public static final OooO00o OooO0oO = new OooO00o(null);
    public final int OooO0Oo;
    public final int OooO0o;
    public final int OooO0o0;

    /* renamed from: com.google.android.exoplayer2.util.fx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final C1410fx OooO00o(int i, int i2, int i3) {
            return new C1410fx(i, i2, i3);
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public C1410fx(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.OooO0Oo = i;
            this.OooO0o0 = C1336dv.OooO0O0(i, i2, i3);
            this.OooO0o = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int OooO00o() {
        return this.OooO0Oo;
    }

    public final int OooO0O0() {
        return this.OooO0o0;
    }

    public final int OooO0OO() {
        return this.OooO0o;
    }

    /* renamed from: OooO0Oo */
    public AbstractC2013wt iterator() {
        return new C1445gx(this.OooO0Oo, this.OooO0o0, this.OooO0o);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1410fx) {
            if (!isEmpty() || !((C1410fx) obj).isEmpty()) {
                C1410fx fxVar = (C1410fx) obj;
                if (!(this.OooO0Oo == fxVar.OooO0Oo && this.OooO0o0 == fxVar.OooO0o0 && this.OooO0o == fxVar.OooO0o)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.OooO0Oo * 31) + this.OooO0o0) * 31) + this.OooO0o;
    }

    public boolean isEmpty() {
        if (this.OooO0o > 0) {
            if (this.OooO0Oo > this.OooO0o0) {
                return true;
            }
        } else if (this.OooO0Oo < this.OooO0o0) {
            return true;
        }
        return false;
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.OooO0o > 0) {
            sb = new StringBuilder();
            sb.append(this.OooO0Oo);
            sb.append("..");
            sb.append(this.OooO0o0);
            sb.append(" step ");
            i = this.OooO0o;
        } else {
            sb = new StringBuilder();
            sb.append(this.OooO0Oo);
            sb.append(" downTo ");
            sb.append(this.OooO0o0);
            sb.append(" step ");
            i = -this.OooO0o;
        }
        sb.append(i);
        return sb.toString();
    }
}
