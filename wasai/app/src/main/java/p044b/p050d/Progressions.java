package p044b.p050d;

import p044b.p045a.AbstractC0808o;
import p044b.p046b.progressionUtil;
import p044b.p047c.p049b.DefaultConstructorMarker;

/* renamed from: b.d.a */
/* loaded from: classes.dex */
public class Progressions implements Iterable<Integer> {

    /* renamed from: a */
    public static final C0813a f4372a = new C0813a(null);

    /* renamed from: b */
    private final int f4373b;

    /* renamed from: c */
    private final int f4374c;

    /* renamed from: d */
    private final int f4375d;

    public Progressions(int i, int i2, int i3) {
        if (i3 != 0) {
            this.f4373b = i;
            this.f4374c = progressionUtil.m21627a(i, i2, i3);
            this.f4375d = i3;
            return;
        }
        throw new IllegalArgumentException("Step must be non-zero");
    }

    /* renamed from: a */
    public final int m21614a() {
        return this.f4373b;
    }

    /* renamed from: b */
    public final int m21613b() {
        return this.f4374c;
    }

    /* renamed from: c */
    public final int m21612c() {
        return this.f4375d;
    }

    /* renamed from: d */
    public AbstractC0808o iterator() {
        return new ProgressionIterators(this.f4373b, this.f4374c, this.f4375d);
    }

    /* renamed from: e */
    public boolean mo21608e() {
        if (this.f4375d > 0) {
            if (this.f4373b > this.f4374c) {
                return true;
            }
        } else if (this.f4373b < this.f4374c) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Progressions) {
            if (!mo21608e() || !((Progressions) obj).mo21608e()) {
                Progressions aVar = (Progressions) obj;
                if (!(this.f4373b == aVar.f4373b && this.f4374c == aVar.f4374c && this.f4375d == aVar.f4375d)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (mo21608e()) {
            return -1;
        }
        return (((this.f4373b * 31) + this.f4374c) * 31) + this.f4375d;
    }

    public String toString() {
        int i;
        StringBuilder sb;
        if (this.f4375d > 0) {
            sb = new StringBuilder();
            sb.append(this.f4373b);
            sb.append("..");
            sb.append(this.f4374c);
            sb.append(" step ");
            i = this.f4375d;
        } else {
            sb = new StringBuilder();
            sb.append(this.f4373b);
            sb.append(" downTo ");
            sb.append(this.f4374c);
            sb.append(" step ");
            i = -this.f4375d;
        }
        sb.append(i);
        return sb.toString();
    }

    /* compiled from: Progressions.kt */
    /* renamed from: b.d.a$a */
    /* loaded from: classes.dex */
    public static final class C0813a {
        private C0813a() {
        }

        public /* synthetic */ C0813a(DefaultConstructorMarker bVar) {
            this();
        }

        /* renamed from: a */
        public final Progressions m21610a(int i, int i2, int i3) {
            return new Progressions(i, i2, i3);
        }
    }
}
