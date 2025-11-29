package com.xiaomi.push;

/* renamed from: com.xiaomi.push.hl */
/* loaded from: classes2.dex */
public enum EnumC6550hl {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);
    

    /* renamed from: a */
    private final int f25061a;

    EnumC6550hl(int i) {
        this.f25061a = i;
    }

    /* renamed from: a */
    public static EnumC6550hl m1594a(int i) {
        switch (i) {
            case 1:
                return MISC_CONFIG;
            case 2:
                return PLUGIN_CONFIG;
            default:
                return null;
        }
    }

    /* renamed from: a */
    public int m1595a() {
        return this.f25061a;
    }
}
