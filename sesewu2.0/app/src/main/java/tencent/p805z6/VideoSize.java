package tencent.p805z6;

/* renamed from: tencent.z6.z */
/* loaded from: classes.dex */
public final class VideoSize {

    /* renamed from: e */
    public static final VideoSize f27378e = new VideoSize(0, 0);

    /* renamed from: a */
    public final int f27379a;

    /* renamed from: b */
    public final int f27380b;

    /* renamed from: c */
    public final int f27381c;

    /* renamed from: d */
    public final float f27382d;

    public VideoSize(int i, int i2) {
        this.f27379a = i;
        this.f27380b = i2;
        this.f27381c = 0;
        this.f27382d = 1.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize zVar = (VideoSize) obj;
        return this.f27379a == zVar.f27379a && this.f27380b == zVar.f27380b && this.f27381c == zVar.f27381c && this.f27382d == zVar.f27382d;
    }

    public int hashCode() {
        return Float.floatToRawIntBits(this.f27382d) + ((((((217 + this.f27379a) * 31) + this.f27380b) * 31) + this.f27381c) * 31);
    }

    public VideoSize(int i, int i2, int i3, float f) {
        this.f27379a = i;
        this.f27380b = i2;
        this.f27381c = i3;
        this.f27382d = f;
    }
}
