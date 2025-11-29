package d.k;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: e  reason: collision with root package name */
    public static final c f2917e = new c(1, 0);

    /* renamed from: f  reason: collision with root package name */
    public static final c f2918f = null;

    public c(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // d.k.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (!(this.f2910b == cVar.f2910b && this.f2911c == cVar.f2911c)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // d.k.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f2910b * 31) + this.f2911c;
    }

    @Override // d.k.a
    public boolean isEmpty() {
        return this.f2910b > this.f2911c;
    }

    @Override // d.k.a
    public String toString() {
        return this.f2910b + ".." + this.f2911c;
    }
}
