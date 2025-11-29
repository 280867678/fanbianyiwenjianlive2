package tencent.p765xs;

import java.util.Iterator;
import tencent.p331js.RxJavaPlugins;

/* renamed from: tencent.xs.a */
/* loaded from: classes.dex */
public class Progressions implements Iterable<Integer> {

    /* renamed from: a */
    public final int f25600a;

    /* renamed from: b */
    public final int f25601b;

    /* renamed from: c */
    public final int f25602c;

    public Progressions(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f25600a = i;
            if (i3 > 0) {
                if (i < i2) {
                    i2 -= RxJavaPlugins.m7679l(RxJavaPlugins.m7679l(i2, i3) - RxJavaPlugins.m7679l(i, i3), i3);
                }
            } else if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (i > i2) {
                int i4 = -i3;
                i2 += RxJavaPlugins.m7679l(RxJavaPlugins.m7679l(i, i4) - RxJavaPlugins.m7679l(i2, i4), i4);
            }
            this.f25601b = i2;
            this.f25602c = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof Progressions) {
            if (!isEmpty() || !((Progressions) obj).isEmpty()) {
                Progressions aVar = (Progressions) obj;
                if (!(this.f25600a == aVar.f25600a && this.f25601b == aVar.f25601b && this.f25602c == aVar.f25602c)) {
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
        return (((this.f25600a * 31) + this.f25601b) * 31) + this.f25602c;
    }

    public boolean isEmpty() {
        if (this.f25602c > 0) {
            if (this.f25600a > this.f25601b) {
                return true;
            }
        } else if (this.f25600a < this.f25601b) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return new ProgressionIterators(this.f25600a, this.f25601b, this.f25602c);
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f25602c > 0) {
            sb = new StringBuilder();
            sb.append(this.f25600a);
            sb.append("..");
            sb.append(this.f25601b);
            sb.append(" step ");
            i = this.f25602c;
        } else {
            sb = new StringBuilder();
            sb.append(this.f25600a);
            sb.append(" downTo ");
            sb.append(this.f25601b);
            sb.append(" step ");
            i = -this.f25602c;
        }
        sb.append(i);
        return sb.toString();
    }
}
