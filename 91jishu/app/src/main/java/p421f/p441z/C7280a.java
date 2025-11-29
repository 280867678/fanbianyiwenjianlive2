package p421f.p441z;

import p421f.p425s.AbstractC7184y;
import p421f.p431v.C7213c;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.z.a */
/* loaded from: classes2.dex */
public class C7280a implements Iterable<Integer>, AbstractC7272a {

    /* renamed from: a */
    public static final C7281a f29209a = new C7281a(null);

    /* renamed from: b */
    private final int f29210b;

    /* renamed from: c */
    private final int f29211c;

    /* renamed from: d */
    private final int f29212d;

    /* renamed from: f.z.a$a */
    /* loaded from: classes2.dex */
    public static final class C7281a {
        private C7281a() {
        }

        public /* synthetic */ C7281a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7280a m1816a(int i, int i2, int i3) {
            return new C7280a(i, i2, i3);
        }
    }

    public C7280a(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            this.f29210b = i;
            this.f29211c = C7213c.m1893b(i, i2, i3);
            this.f29212d = i3;
            return;
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    /* renamed from: b */
    public final int m1820b() {
        return this.f29210b;
    }

    /* renamed from: c */
    public final int m1819c() {
        return this.f29211c;
    }

    /* renamed from: d */
    public final int m1818d() {
        return this.f29212d;
    }

    @Override // java.lang.Iterable
    /* renamed from: e */
    public AbstractC7184y iterator() {
        return new C7282b(this.f29210b, this.f29211c, this.f29212d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7280a) {
            if (!isEmpty() || !((C7280a) obj).isEmpty()) {
                C7280a c7280a = (C7280a) obj;
                if (this.f29210b != c7280a.f29210b || this.f29211c != c7280a.f29211c || this.f29212d != c7280a.f29212d) {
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
        return (((this.f29210b * 31) + this.f29211c) * 31) + this.f29212d;
    }

    public boolean isEmpty() {
        if (this.f29212d > 0) {
            if (this.f29210b > this.f29211c) {
                return true;
            }
        } else if (this.f29210b < this.f29211c) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f29212d > 0) {
            sb = new StringBuilder();
            sb.append(this.f29210b);
            sb.append("..");
            sb.append(this.f29211c);
            sb.append(" step ");
            i = this.f29212d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f29210b);
            sb.append(" downTo ");
            sb.append(this.f29211c);
            sb.append(" step ");
            i = -this.f29212d;
        }
        sb.append(i);
        return sb.toString();
    }
}
