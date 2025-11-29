package tencent.p025a5;

/* renamed from: tencent.a5.a */
/* loaded from: classes.dex */
public final class DeviceInfo {

    /* renamed from: a */
    public final int f5336a;

    /* renamed from: b */
    public final int f5337b;

    /* renamed from: c */
    public final int f5338c;

    public DeviceInfo(int i, int i2, int i3) {
        this.f5336a = i;
        this.f5337b = i2;
        this.f5338c = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceInfo)) {
            return false;
        }
        DeviceInfo aVar = (DeviceInfo) obj;
        return this.f5336a == aVar.f5336a && this.f5337b == aVar.f5337b && this.f5338c == aVar.f5338c;
    }

    public int hashCode() {
        return ((((527 + this.f5336a) * 31) + this.f5337b) * 31) + this.f5338c;
    }
}
