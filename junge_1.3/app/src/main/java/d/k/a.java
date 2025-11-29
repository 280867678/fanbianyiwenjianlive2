package d.k;

import java.util.Iterator;

/* loaded from: classes.dex */
public class a implements Iterable<Integer>, d.j.b.k.a {

    /* renamed from: b  reason: collision with root package name */
    public final int f2910b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2911c;

    /* renamed from: d  reason: collision with root package name */
    public final int f2912d;

    public a(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f2910b = i;
            if (i3 > 0) {
                if (i < i2) {
                    i2 -= b.b.a.a.a.H(b.b.a.a.a.H(i2, i3) - b.b.a.a.a.H(i, i3), i3);
                }
            } else if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            } else if (i > i2) {
                int i4 = -i3;
                i2 += b.b.a.a.a.H(b.b.a.a.a.H(i, i4) - b.b.a.a.a.H(i2, i4), i4);
            }
            this.f2911c = i2;
            this.f2912d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (!(this.f2910b == aVar.f2910b && this.f2911c == aVar.f2911c && this.f2912d == aVar.f2912d)) {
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
        return (((this.f2910b * 31) + this.f2911c) * 31) + this.f2912d;
    }

    public boolean isEmpty() {
        if (this.f2912d > 0) {
            if (this.f2910b > this.f2911c) {
                return true;
            }
        } else if (this.f2910b < this.f2911c) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<Integer> iterator() {
        return new b(this.f2910b, this.f2911c, this.f2912d);
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f2912d > 0) {
            sb = new StringBuilder();
            sb.append(this.f2910b);
            sb.append("..");
            sb.append(this.f2911c);
            sb.append(" step ");
            i = this.f2912d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f2910b);
            sb.append(" downTo ");
            sb.append(this.f2911c);
            sb.append(" step ");
            i = -this.f2912d;
        }
        sb.append(i);
        return sb.toString();
    }
}
