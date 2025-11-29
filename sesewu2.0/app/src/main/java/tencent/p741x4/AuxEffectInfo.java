package tencent.p741x4;

/* renamed from: tencent.x4.w */
/* loaded from: classes.dex */
public final class AuxEffectInfo {

    /* renamed from: a */
    public final int f25100a;

    /* renamed from: b */
    public final float f25101b;

    public AuxEffectInfo(int i, float f) {
        this.f25100a = i;
        this.f25101b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuxEffectInfo.class != obj.getClass()) {
            return false;
        }
        AuxEffectInfo wVar = (AuxEffectInfo) obj;
        return this.f25100a == wVar.f25100a && Float.compare(wVar.f25101b, this.f25101b) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f25101b) + ((527 + this.f25100a) * 31);
    }
}
