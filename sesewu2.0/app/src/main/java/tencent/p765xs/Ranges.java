package tencent.p765xs;

/* renamed from: tencent.xs.c */
/* loaded from: classes.dex */
public final class Ranges extends Progressions {

    /* renamed from: d */
    public static final Ranges f25607d = null;

    /* renamed from: e */
    public static final Ranges f25608e = new Ranges(1, 0);

    public Ranges(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // tencent.p765xs.Progressions
    public boolean equals(Object obj) {
        if (obj instanceof Ranges) {
            if (!isEmpty() || !((Ranges) obj).isEmpty()) {
                Ranges cVar = (Ranges) obj;
                if (!(this.f25600a == cVar.f25600a && this.f25601b == cVar.f25601b)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // tencent.p765xs.Progressions
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f25600a * 31) + this.f25601b;
    }

    @Override // tencent.p765xs.Progressions
    public boolean isEmpty() {
        return this.f25600a > this.f25601b;
    }

    @Override // tencent.p765xs.Progressions
    public String toString() {
        return this.f25600a + ".." + this.f25601b;
    }
}
