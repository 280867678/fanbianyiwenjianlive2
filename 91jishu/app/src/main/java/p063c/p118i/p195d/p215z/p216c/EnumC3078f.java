package p063c.p118i.p195d.p215z.p216c;

/* renamed from: c.i.d.z.c.f */
/* loaded from: classes.dex */
public enum EnumC3078f {
    L(1),
    M(0),
    Q(3),
    H(2);
    
    private static final EnumC3078f[] FOR_BITS;
    private final int bits;

    static {
        EnumC3078f enumC3078f = L;
        EnumC3078f enumC3078f2 = M;
        EnumC3078f enumC3078f3 = Q;
        FOR_BITS = new EnumC3078f[]{enumC3078f2, enumC3078f, H, enumC3078f3};
    }

    EnumC3078f(int i) {
        this.bits = i;
    }

    public static EnumC3078f forBits(int i) {
        if (i >= 0) {
            EnumC3078f[] enumC3078fArr = FOR_BITS;
            if (i < enumC3078fArr.length) {
                return enumC3078fArr[i];
            }
        }
        throw new IllegalArgumentException();
    }

    public int getBits() {
        return this.bits;
    }
}
