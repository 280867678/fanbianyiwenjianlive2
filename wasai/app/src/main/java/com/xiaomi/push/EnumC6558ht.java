package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ht */
/* loaded from: classes2.dex */
public enum EnumC6558ht {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);
    

    /* renamed from: a */
    private final int f25222a;

    EnumC6558ht(int i) {
        this.f25222a = i;
    }

    /* renamed from: a */
    public static EnumC6558ht m1477a(int i) {
        switch (i) {
            case 0:
                return RegIdExpired;
            case 1:
                return PackageUnregistered;
            case 2:
                return Init;
            default:
                return null;
        }
    }

    /* renamed from: a */
    public int m1478a() {
        return this.f25222a;
    }
}
