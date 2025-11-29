package e.j.a.a.i0;

import android.support.annotation.Nullable;

/* compiled from: AuxEffectInfo.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final int f9011a;

    /* renamed from: b  reason: collision with root package name */
    public final float f9012b;

    public o(int i2, float f2) {
        this.f9011a = i2;
        this.f9012b = f2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f9011a == oVar.f9011a && Float.compare(oVar.f9012b, this.f9012b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f9011a) * 31) + Float.floatToIntBits(this.f9012b);
    }
}
