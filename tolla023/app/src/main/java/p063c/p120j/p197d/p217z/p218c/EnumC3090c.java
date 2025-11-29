package p063c.p120j.p197d.p217z.p218c;

import p063c.p120j.p197d.p201u.C2982b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.z.c.c */
/* loaded from: classes.dex */
public abstract class EnumC3090c extends Enum<EnumC3090c> {
    private static final /* synthetic */ EnumC3090c[] $VALUES;
    public static final EnumC3090c DATA_MASK_000;
    public static final EnumC3090c DATA_MASK_001;
    public static final EnumC3090c DATA_MASK_010;
    public static final EnumC3090c DATA_MASK_011;
    public static final EnumC3090c DATA_MASK_100;
    public static final EnumC3090c DATA_MASK_101;
    public static final EnumC3090c DATA_MASK_110;
    public static final EnumC3090c DATA_MASK_111;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.d.z.c.c$a */
    /* loaded from: classes.dex */
    public static class C3091a extends EnumC3090c {
        C3091a(String str, int i) {
            super(str, i, null);
        }

        @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
        boolean isMasked(int i, int i2) {
            return ((i + i2) & 1) == 0;
        }
    }

    static {
        C3091a c3091a = new C3091a("DATA_MASK_000", 0);
        DATA_MASK_000 = c3091a;
        EnumC3090c enumC3090c = new EnumC3090c("DATA_MASK_001", 1) { // from class: c.j.d.z.c.c.b
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (i & 1) == 0;
            }
        };
        DATA_MASK_001 = enumC3090c;
        EnumC3090c enumC3090c2 = new EnumC3090c("DATA_MASK_010", 2) { // from class: c.j.d.z.c.c.c
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return i2 % 3 == 0;
            }
        };
        DATA_MASK_010 = enumC3090c2;
        EnumC3090c enumC3090c3 = new EnumC3090c("DATA_MASK_011", 3) { // from class: c.j.d.z.c.c.d
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (i + i2) % 3 == 0;
            }
        };
        DATA_MASK_011 = enumC3090c3;
        EnumC3090c enumC3090c4 = new EnumC3090c("DATA_MASK_100", 4) { // from class: c.j.d.z.c.c.e
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (((i / 2) + (i2 / 3)) & 1) == 0;
            }
        };
        DATA_MASK_100 = enumC3090c4;
        EnumC3090c enumC3090c5 = new EnumC3090c("DATA_MASK_101", 5) { // from class: c.j.d.z.c.c.f
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 == 0;
            }
        };
        DATA_MASK_101 = enumC3090c5;
        EnumC3090c enumC3090c6 = new EnumC3090c("DATA_MASK_110", 6) { // from class: c.j.d.z.c.c.g
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (i * i2) % 6 < 3;
            }
        };
        DATA_MASK_110 = enumC3090c6;
        EnumC3090c enumC3090c7 = new EnumC3090c("DATA_MASK_111", 7) { // from class: c.j.d.z.c.c.h
            @Override // p063c.p120j.p197d.p217z.p218c.EnumC3090c
            boolean isMasked(int i, int i2) {
                return (((i + i2) + ((i * i2) % 3)) & 1) == 0;
            }
        };
        DATA_MASK_111 = enumC3090c7;
        $VALUES = new EnumC3090c[]{c3091a, enumC3090c, enumC3090c2, enumC3090c3, enumC3090c4, enumC3090c5, enumC3090c6, enumC3090c7};
    }

    private EnumC3090c(String str, int i) {
        super(str, i);
    }

    /* synthetic */ EnumC3090c(String str, int i, C3091a c3091a) {
        this(str, i);
    }

    public static EnumC3090c valueOf(String str) {
        return (EnumC3090c) Enum.valueOf(EnumC3090c.class, str);
    }

    public static EnumC3090c[] values() {
        return (EnumC3090c[]) $VALUES.clone();
    }

    abstract boolean isMasked(int i, int i2);

    public final void unmaskBitMatrix(C2982b c2982b, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    c2982b.m16683c(i3, i2);
                }
            }
        }
    }
}
