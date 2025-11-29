package p063c.p118i.p195d.p215z.p216c;

/* renamed from: c.i.d.z.c.f */
/* loaded from: classes.dex */
public enum EnumC3060f {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    private static final EnumC3060f[] FOR_BITS;
    private final int bits;

    static {
        EnumC3060f enumC3060f = L;
        EnumC3060f enumC3060f2 = M;
        EnumC3060f enumC3060f3 = Q;
        FOR_BITS = new EnumC3060f[]{enumC3060f2, enumC3060f, H, enumC3060f3};
    }

    EnumC3060f(int i) {
        this.bits = i;
    }

    public static EnumC3060f forBits(int i) {
        if (i >= 0) {
            EnumC3060f[] enumC3060fArr = FOR_BITS;
            if (i < enumC3060fArr.length) {
                return enumC3060fArr[i];
            }
        }
        throw new IllegalArgumentException();
    }

    public int getBits() {
        return this.bits;
    }
}
