package com.xiaomi.push;

/* renamed from: com.xiaomi.push.hm */
/* loaded from: classes2.dex */
public enum EnumC6551hm {
    INT(1),
    LONG(2),
    STRING(3),
    BOOLEAN(4);
    

    /* renamed from: a */
    private final int f25067a;

    EnumC6551hm(int i) {
        this.f25067a = i;
    }

    /* renamed from: a */
    public static EnumC6551hm m1593a(int i) {
        switch (i) {
            case 1:
                return INT;
            case 2:
                return LONG;
            case 3:
                return STRING;
            case 4:
                return BOOLEAN;
            default:
                return null;
        }
    }
}
