package p063c.p120j.p197d.p217z.p218c;

/* renamed from: c.j.d.z.c.f */
/* loaded from: classes.dex */
public enum EnumC3102f {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    private static final EnumC3102f[] FOR_BITS;
    private final int bits;

    static {
        EnumC3102f enumC3102f = L;
        EnumC3102f enumC3102f2 = M;
        EnumC3102f enumC3102f3 = Q;
        FOR_BITS = new EnumC3102f[]{enumC3102f2, enumC3102f, H, enumC3102f3};
    }

    EnumC3102f(int i) {
        this.bits = i;
    }

    public static EnumC3102f forBits(int i) {
        if (i >= 0) {
            EnumC3102f[] enumC3102fArr = FOR_BITS;
            if (i < enumC3102fArr.length) {
                return enumC3102fArr[i];
            }
        }
        throw new IllegalArgumentException();
    }

    public int getBits() {
        return this.bits;
    }
}
