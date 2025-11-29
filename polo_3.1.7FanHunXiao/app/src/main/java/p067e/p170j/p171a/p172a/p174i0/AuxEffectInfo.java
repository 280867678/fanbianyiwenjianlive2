package p067e.p170j.p171a.p172a.p174i0;

import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.i0.o */
/* loaded from: classes.dex */
public final class AuxEffectInfo {

    /* renamed from: a */
    public final int f13534a;

    /* renamed from: b */
    public final float f13535b;

    public AuxEffectInfo(int i, float f) {
        this.f13534a = i;
        this.f13535b = f;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuxEffectInfo.class != obj.getClass()) {
            return false;
        }
        AuxEffectInfo oVar = (AuxEffectInfo) obj;
        return this.f13534a == oVar.f13534a && Float.compare(oVar.f13535b, this.f13535b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f13534a) * 31) + Float.floatToIntBits(this.f13535b);
    }
}
