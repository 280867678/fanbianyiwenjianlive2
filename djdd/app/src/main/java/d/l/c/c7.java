package d.l.c;

/* loaded from: classes.dex */
public enum c7 {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);
    

    /* renamed from: d  reason: collision with root package name */
    private final int f10130d;

    c7(int i2) {
        this.f10130d = i2;
    }

    public static c7 a(int i2) {
        if (i2 == 0) {
            return RegIdExpired;
        }
        if (i2 == 1) {
            return PackageUnregistered;
        }
        if (i2 != 2) {
            return null;
        }
        return Init;
    }

    public int a() {
        return this.f10130d;
    }
}
