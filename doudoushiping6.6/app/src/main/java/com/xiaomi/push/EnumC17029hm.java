package com.xiaomi.push;

/* renamed from: com.xiaomi.push.hm */
/* loaded from: classes3.dex */
public enum EnumC17029hm {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);
    

    /* renamed from: a */
    private final int f53774a;

    EnumC17029hm(int i) {
        this.f53774a = i;
    }

    /* renamed from: a */
    public static EnumC17029hm m20259a(int i) {
        if (i == 1) {
            return INT;
        }
        if (i == 2) {
            return LONG;
        }
        if (i == 3) {
            return STRING;
        }
        if (i != 4) {
            return null;
        }
        return BOOLEAN;
    }
}
