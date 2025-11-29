package p063c.p118i.p195d.p215z.p216c;

import p063c.p118i.p195d.p199u.C2958b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.z.c.c */
/* loaded from: classes.dex */
public abstract class EnumC3066c extends Enum<EnumC3066c> {
    private static final /* synthetic */ EnumC3066c[] $VALUES;
    public static final EnumC3066c DATA_MASK_000;
    public static final EnumC3066c DATA_MASK_001;
    public static final EnumC3066c DATA_MASK_010;
    public static final EnumC3066c DATA_MASK_011;
    public static final EnumC3066c DATA_MASK_100;
    public static final EnumC3066c DATA_MASK_101;
    public static final EnumC3066c DATA_MASK_110;
    public static final EnumC3066c DATA_MASK_111;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.d.z.c.c$a */
    /* loaded from: classes.dex */
    public static class C3067a extends EnumC3066c {
        C3067a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
        boolean isMasked(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    static {
        C3067a c3067a = new C3067a("DATA_MASK_000", 0);
        DATA_MASK_000 = c3067a;
        EnumC3066c enumC3066c = new EnumC3066c("DATA_MASK_001", 1) { // from class: c.i.d.z.c.c.b
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (i & 1) == 0;
            }
        };
        DATA_MASK_001 = enumC3066c;
        EnumC3066c enumC3066c2 = new EnumC3066c("DATA_MASK_010", 2) { // from class: c.i.d.z.c.c.c
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return i2 % 3 == 0;
            }
        };
        DATA_MASK_010 = enumC3066c2;
        EnumC3066c enumC3066c3 = new EnumC3066c("DATA_MASK_011", 3) { // from class: c.i.d.z.c.c.d
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (i + i2) % 3 == 0;
            }
        };
        DATA_MASK_011 = enumC3066c3;
        EnumC3066c enumC3066c4 = new EnumC3066c("DATA_MASK_100", 4) { // from class: c.i.d.z.c.c.e
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (((i / 2) + (i2 / 3)) & 1) == 0;
            }
        };
        DATA_MASK_100 = enumC3066c4;
        EnumC3066c enumC3066c5 = new EnumC3066c("DATA_MASK_101", 5) { // from class: c.i.d.z.c.c.f
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 == 0;
            }
        };
        DATA_MASK_101 = enumC3066c5;
        EnumC3066c enumC3066c6 = new EnumC3066c("DATA_MASK_110", 6) { // from class: c.i.d.z.c.c.g
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 < 3;
            }
        };
        DATA_MASK_110 = enumC3066c6;
        EnumC3066c enumC3066c7 = new EnumC3066c("DATA_MASK_111", 7) { // from class: c.i.d.z.c.c.h
            @Override // p063c.p118i.p195d.p215z.p216c.EnumC3066c
            boolean isMasked(int i, int i2) {
                return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
            }
        };
        DATA_MASK_111 = enumC3066c7;
        $VALUES = new EnumC3066c[]{c3067a, enumC3066c, enumC3066c2, enumC3066c3, enumC3066c4, enumC3066c5, enumC3066c6, enumC3066c7};
    }

    private EnumC3066c(String str, int i) {
        super(str, i);
    }

    /* synthetic */ EnumC3066c(String str, int i, C3067a c3067a) {
        this(str, i);
    }

    public static EnumC3066c valueOf(String str) {
        return (EnumC3066c) Enum.valueOf(EnumC3066c.class, str);
    }

    public static EnumC3066c[] values() {
        return (EnumC3066c[]) $VALUES.clone();
    }

    abstract boolean isMasked(int i, int i2);

    public final void unmaskBitMatrix(C2958b c2958b, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    c2958b.m15676c(i3, i2);
                }
            }
        }
    }
}
