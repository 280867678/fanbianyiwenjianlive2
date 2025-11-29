package p509g.p518j;

import java.util.Iterator;
import p509g.p511g.progressionUtil;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.p517h.KMarkers;

/* compiled from: Progressions.kt */
/* renamed from: g.j.h */
/* loaded from: classes2.dex */
public class C6245h implements Iterable<Integer>, KMarkers {

    /* renamed from: e */
    public static final C6246a f20889e = new C6246a(null);

    /* renamed from: b */
    public final int f20890b;

    /* renamed from: c */
    public final int f20891c;

    /* renamed from: d */
    public final int f20892d;

    /* compiled from: Progressions.kt */
    /* renamed from: g.j.h$a */
    /* loaded from: classes2.dex */
    public static final class C6246a {
        public C6246a() {
        }

        /* renamed from: a */
        public final C6245h m361a(int i, int i2, int i3) {
            return new C6245h(i, i2, i3);
        }

        public /* synthetic */ C6246a(DefaultConstructorMarker bVar) {
            this();
        }
    }

    public C6245h(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        } else if (i3 != Integer.MIN_VALUE) {
            this.f20890b = i;
            this.f20891c = progressionUtil.m388b(i, i2, i3);
            this.f20892d = i3;
        } else {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
    }

    /* renamed from: a */
    public final int m364a() {
        return this.f20890b;
    }

    /* renamed from: b */
    public final int m363b() {
        return this.f20891c;
    }

    /* renamed from: c */
    public final int m362c() {
        return this.f20892d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6245h) {
            if (!isEmpty() || !((C6245h) obj).isEmpty()) {
                C6245h hVar = (C6245h) obj;
                if (!(this.f20890b == hVar.f20890b && this.f20891c == hVar.f20891c && this.f20892d == hVar.f20892d)) {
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
        return (((this.f20890b * 31) + this.f20891c) * 31) + this.f20892d;
    }

    public boolean isEmpty() {
        if (this.f20892d > 0) {
            if (this.f20890b > this.f20891c) {
                return true;
            }
        } else if (this.f20890b < this.f20891c) {
            return true;
        }
        return false;
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f20892d > 0) {
            sb = new StringBuilder();
            sb.append(this.f20890b);
            sb.append("..");
            sb.append(this.f20891c);
            sb.append(" step ");
            i = this.f20892d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f20890b);
            sb.append(" downTo ");
            sb.append(this.f20891c);
            sb.append(" step ");
            i = -this.f20892d;
        }
        sb.append(i);
        return sb.toString();
    }

    @Override // java.lang.Iterable
    /* renamed from: iterator */
    public Iterator<Integer> iterator2() {
        return new C6247i(this.f20890b, this.f20891c, this.f20892d);
    }
}
