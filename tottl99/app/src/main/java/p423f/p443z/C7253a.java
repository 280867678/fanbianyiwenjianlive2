package p423f.p443z;

import p423f.p427s.AbstractC7157y;
import p423f.p433v.C7186c;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.z.a */
/* loaded from: classes2.dex */
public class C7253a implements Iterable<Integer>, AbstractC7245a {

    /* renamed from: a */
    public static final C7254a f26360a = new C7254a(null);

    /* renamed from: b */
    private final int f26361b;

    /* renamed from: c */
    private final int f26362c;

    /* renamed from: d */
    private final int f26363d;

    /* renamed from: f.z.a$a */
    /* loaded from: classes2.dex */
    public static final class C7254a {
        private C7254a() {
        }

        public /* synthetic */ C7254a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7253a mo25055a(int i, int i2, int i3) {
            return new C7253a(i, i2, i3);
        }
    }

    public C7253a(int i, int i2, int i3) {
        if (i3 != 0) {
            if (i3 == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            }
            this.f26361b = i;
            this.f26362c = C7186c.m30582b(i, i2, i3);
            this.f26363d = i3;
            return;
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    /* renamed from: b */
    public final int mo25046b() {
        return this.f26361b;
    }

    /* renamed from: c */
    public final int mo25047c() {
        return this.f26362c;
    }

    /* renamed from: d */
    public final int mo25048d() {
        return this.f26363d;
    }

    @Override // java.lang.Iterable
    /* renamed from: e */
    public AbstractC7157y iterator() {
        return new C7255b(this.f26361b, this.f26362c, this.f26363d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7253a) {
            if (!isEmpty() || !((C7253a) obj).isEmpty()) {
                C7253a c7253a = (C7253a) obj;
                if (this.f26361b != c7253a.f26361b || this.f26362c != c7253a.f26362c || this.f26363d != c7253a.f26363d) {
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
        return (((this.f26361b * 31) + this.f26362c) * 31) + this.f26363d;
    }

    public boolean isEmpty() {
        if (this.f26363d > 0) {
            if (this.f26361b > this.f26362c) {
                return true;
            }
        } else if (this.f26361b < this.f26362c) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb;
        int i;
        if (this.f26363d > 0) {
            sb = new StringBuilder();
            sb.append(this.f26361b);
            sb.append("..");
            sb.append(this.f26362c);
            sb.append(" step ");
            i = this.f26363d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f26361b);
            sb.append(" downTo ");
            sb.append(this.f26362c);
            sb.append(" step ");
            i = -this.f26363d;
        }
        sb.append(i);
        return sb.toString();
    }
}
