package g.j;

import g.g.c;
import g.i.b.b;
import java.util.Iterator;

/* compiled from: Progressions.kt */
/* loaded from: classes2.dex */
public class h implements Iterable<Integer>, g.i.b.h.a {

    /* renamed from: e  reason: collision with root package name */
    public static final a f14609e = new a(null);

    /* renamed from: b  reason: collision with root package name */
    public final int f14610b;

    /* renamed from: c  reason: collision with root package name */
    public final int f14611c;

    /* renamed from: d  reason: collision with root package name */
    public final int f14612d;

    /* compiled from: Progressions.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final h a(int i2, int i3, int i4) {
            return new h(i2, i3, i4);
        }

        public /* synthetic */ a(b bVar) {
            this();
        }
    }

    public h(int i2, int i3, int i4) {
        if (i4 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i4 != Integer.MIN_VALUE) {
            this.f14610b = i2;
            this.f14611c = c.b(i2, i3, i4);
            this.f14612d = i4;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    public final int a() {
        return this.f14610b;
    }

    public final int b() {
        return this.f14611c;
    }

    public final int c() {
        return this.f14612d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            if (!isEmpty() || !((h) obj).isEmpty()) {
                h hVar = (h) obj;
                if (!(this.f14610b == hVar.f14610b && this.f14611c == hVar.f14611c && this.f14612d == hVar.f14612d)) {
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
        return (((this.f14610b * 31) + this.f14611c) * 31) + this.f14612d;
    }

    public boolean isEmpty() {
        if (this.f14612d > 0) {
            if (this.f14610b > this.f14611c) {
                return true;
            }
        } else if (this.f14610b < this.f14611c) {
            return true;
        }
        return false;
    }

    public String toString() {
        int i2;
        StringBuilder sb;
        if (this.f14612d > 0) {
            sb = new StringBuilder();
            sb.append(this.f14610b);
            sb.append("..");
            sb.append(this.f14611c);
            sb.append(" step ");
            i2 = this.f14612d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f14610b);
            sb.append(" downTo ");
            sb.append(this.f14611c);
            sb.append(" step ");
            i2 = -this.f14612d;
        }
        sb.append(i2);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Integer> iterator2() {
        return new i(this.f14610b, this.f14611c, this.f14612d);
    }
}
