package com.huawei.hms.push;

/* renamed from: com.huawei.hms.push.a */
/* loaded from: classes.dex */
public class BaseException extends Exception {

    /* renamed from: a */
    private final int f16047a;

    /* renamed from: b */
    private final EnumC3426d f16048b;

    public BaseException(int i) {
        this.f16048b = EnumC3426d.m8180a(i);
        this.f16047a = this.f16048b.m8179b();
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f16048b.m8178c();
    }
}
