package com.xiaomi.push;

/* renamed from: com.xiaomi.push.hl */
/* loaded from: classes3.dex */
public enum EnumC17028hl {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);
    

    /* renamed from: a */
    private final int f53768a;

    EnumC17028hl(int i) {
        this.f53768a = i;
    }

    /* renamed from: a */
    public static EnumC17028hl m20260a(int i) {
        if (i == 1) {
            return MISC_CONFIG;
        }
        if (i != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    /* renamed from: a */
    public int m20261a() {
        return this.f53768a;
    }
}
