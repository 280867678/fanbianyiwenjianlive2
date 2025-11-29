package com.xiaomi.push;

/* renamed from: com.xiaomi.push.ht */
/* loaded from: classes3.dex */
public enum EnumC17036ht {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);
    

    /* renamed from: a */
    private final int f53929a;

    EnumC17036ht(int i) {
        this.f53929a = i;
    }

    /* renamed from: a */
    public static EnumC17036ht m20143a(int i) {
        if (i == 0) {
            return RegIdExpired;
        }
        if (i == 1) {
            return PackageUnregistered;
        }
        if (i != 2) {
            return null;
        }
        return Init;
    }

    /* renamed from: a */
    public int m20144a() {
        return this.f53929a;
    }
}
