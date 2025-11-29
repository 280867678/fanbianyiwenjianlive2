package p426f.p446z;

import p426f.p430s.AbstractC7526y;
import p426f.p436v.C7555c;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.z.a */
/* loaded from: classes2.dex */
public class C7623a implements Iterable<Integer>, AbstractC7615a {

    /* renamed from: a */
    public static final C7624a f29968a = new C7624a(null);

    /* renamed from: b */
    private final int f29969b;

    /* renamed from: c */
    private final int f29970c;

    /* renamed from: d */
    private final int f29971d;

    /* renamed from: f.z.a$a */
    /* loaded from: classes2.dex */
    public static final class C7624a {
        private C7624a() {
        }

        public /* synthetic */ C7624a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7623a m1933a(int i, int i2, int i3) {
            return new C7623a(i, i2, i3);
        }
    }

    public C7623a(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            this.f29969b = i;
            this.f29970c = C7555c.m2010b(i, i2, i3);
            this.f29971d = i3;
            return;
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    /* renamed from: b */
    public final int m1937b() {
        return this.f29969b;
    }

    /* renamed from: c */
    public final int m1936c() {
        return this.f29970c;
    }

    /* renamed from: d */
    public final int m1935d() {
        return this.f29971d;
    }

    @Override // java.lang.Iterable
    /* renamed from: e */
    public AbstractC7526y iterator() {
        return new C7625b(this.f29969b, this.f29970c, this.f29971d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7623a) {
            if (!isEmpty() || !((C7623a) obj).isEmpty()) {
                C7623a c7623a = (C7623a) obj;
                if (this.f29969b != c7623a.f29969b || this.f29970c != c7623a.f29970c || this.f29971d != c7623a.f29971d) {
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
        return (((this.f29969b * 31) + this.f29970c) * 31) + this.f29971d;
    }

    public boolean isEmpty() {
        if (this.f29971d > 0) {
            if (this.f29969b > this.f29970c) {
                return true;
            }
        } else if (this.f29969b < this.f29970c) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f29971d > 0) {
            sb = new StringBuilder();
            sb.append(this.f29969b);
            sb.append("..");
            sb.append(this.f29970c);
            sb.append(" step ");
            i = this.f29971d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f29969b);
            sb.append(" downTo ");
            sb.append(this.f29970c);
            sb.append(" step ");
            i = -this.f29971d;
        }
        sb.append(i);
        return sb.toString();
    }
}
