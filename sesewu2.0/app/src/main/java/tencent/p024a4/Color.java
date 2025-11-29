package tencent.p024a4;

/* renamed from: tencent.a4.a */
/* loaded from: classes.dex */
public final class Color {

    /* renamed from: a */
    public boolean f5332a;

    /* renamed from: b */
    public int f5333b;

    /* renamed from: c */
    public int f5334c;

    /* renamed from: d */
    public int f5335d;

    public Color(boolean z, int i, int i2, int i3, int i4) {
        z = (i4 & 1) != 0 ? false : z;
        i = (i4 & 2) != 0 ? (int) 4294949802L : i;
        i2 = (i4 & 4) != 0 ? (int) 4294967295L : i2;
        i3 = (i4 & 8) != 0 ? (int) 4293227379L : i3;
        this.f5332a = z;
        this.f5333b = i;
        this.f5334c = i2;
        this.f5335d = i3;
    }
}
