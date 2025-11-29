package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.p199u.C2940b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.z.c.c */
/* loaded from: classes.dex */
public abstract class EnumC3048c extends Enum<EnumC3048c> {
    private static final /* synthetic */ EnumC3048c[] $VALUES;
    public static final EnumC3048c DATA_MASK_000;
    public static final EnumC3048c DATA_MASK_001;
    public static final EnumC3048c DATA_MASK_010;
    public static final EnumC3048c DATA_MASK_011;
    public static final EnumC3048c DATA_MASK_100;
    public static final EnumC3048c DATA_MASK_101;
    public static final EnumC3048c DATA_MASK_110;
    public static final EnumC3048c DATA_MASK_111;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.z.c.c$a */
    /* loaded from: classes.dex */
    public static class C3049a extends EnumC3048c {
        C3049a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
        boolean isMasked(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    static {
        C3049a c3049a = new C3049a("DATA_MASK_000", 0);
        DATA_MASK_000 = c3049a;
        EnumC3048c enumC3048c = new EnumC3048c("DATA_MASK_001", 1) { // from class: c.i.d.z.c.c.b
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (i & 1) == 0;
            }
        };
        DATA_MASK_001 = enumC3048c;
        EnumC3048c enumC3048c2 = new EnumC3048c("DATA_MASK_010", 2) { // from class: c.i.d.z.c.c.c
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return i2 % 3 == 0;
            }
        };
        DATA_MASK_010 = enumC3048c2;
        EnumC3048c enumC3048c3 = new EnumC3048c("DATA_MASK_011", 3) { // from class: c.i.d.z.c.c.d
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (i + i2) % 3 == 0;
            }
        };
        DATA_MASK_011 = enumC3048c3;
        EnumC3048c enumC3048c4 = new EnumC3048c("DATA_MASK_100", 4) { // from class: c.i.d.z.c.c.e
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (((i / 2) + (i2 / 3)) & 1) == 0;
            }
        };
        DATA_MASK_100 = enumC3048c4;
        EnumC3048c enumC3048c5 = new EnumC3048c("DATA_MASK_101", 5) { // from class: c.i.d.z.c.c.f
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 == 0;
            }
        };
        DATA_MASK_101 = enumC3048c5;
        EnumC3048c enumC3048c6 = new EnumC3048c("DATA_MASK_110", 6) { // from class: c.i.d.z.c.c.g
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 < 3;
            }
        };
        DATA_MASK_110 = enumC3048c6;
        EnumC3048c enumC3048c7 = new EnumC3048c("DATA_MASK_111", 7) { // from class: c.i.d.z.c.c.h
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3048c
            boolean isMasked(int i, int i2) {
                return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
            }
        };
        DATA_MASK_111 = enumC3048c7;
        $VALUES = new EnumC3048c[]{c3049a, enumC3048c, enumC3048c2, enumC3048c3, enumC3048c4, enumC3048c5, enumC3048c6, enumC3048c7};
    }

    private EnumC3048c(String str, int i) {
        super(str, i);
    }

    /* synthetic */ EnumC3048c(String str, int i, C3049a c3049a) {
        this(str, i);
    }

    public static EnumC3048c valueOf(String str) {
        return (EnumC3048c) Enum.valueOf(EnumC3048c.class, str);
    }

    public static EnumC3048c[] values() {
        return (EnumC3048c[]) $VALUES.clone();
    }

    abstract boolean isMasked(int i, int i2);

    public final void unmaskBitMatrix(C2940b c2940b, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    c2940b.mo10187c(i3, i2);
                }
            }
        }
    }
}
