package g.j;

/* compiled from: RangesJVM.kt */
/* loaded from: classes2.dex */
public final class e implements f<Float> {

    /* renamed from: b  reason: collision with root package name */
    public final float f14607b;

    /* renamed from: c  reason: collision with root package name */
    public final float f14608c;

    public boolean a() {
        return this.f14607b > this.f14608c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            if (!a() || !((e) obj).a()) {
                e eVar = (e) obj;
                if (!(this.f14607b == eVar.f14607b && this.f14608c == eVar.f14608c)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.valueOf(this.f14607b).hashCode() * 31) + Float.valueOf(this.f14608c).hashCode();
    }

    public String toString() {
        return this.f14607b + ".." + this.f14608c;
    }
}
