package com.android.p331dx;

import com.android.p331dx.rop.code.RegisterSpec;

/* renamed from: com.android.dx.Local */
/* loaded from: classes.dex */
public final class Local<T> {

    /* renamed from: a */
    public final Code f9241a;

    /* renamed from: b */
    public final TypeId<T> f9242b;

    /* renamed from: c */
    public int f9243c = -1;

    /* renamed from: d */
    public RegisterSpec f9244d;

    public Local(Code code, TypeId<T> typeId) {
        this.f9241a = code;
        this.f9242b = typeId;
    }

    /* renamed from: a */
    public static <T> Local<T> m35055a(Code code, TypeId<T> typeId) {
        return new Local<>(code, typeId);
    }

    /* renamed from: b */
    public int m35054b() {
        return this.f9242b.f9264n.m33723h();
    }

    /* renamed from: c */
    public RegisterSpec m35053c() {
        if (this.f9244d == null) {
            this.f9241a.m35104b();
            if (this.f9244d == null) {
                throw new AssertionError();
            }
        }
        return this.f9244d;
    }

    public String toString() {
        return "v" + this.f9243c + "(" + this.f9242b + ")";
    }

    /* renamed from: a */
    public int m35056a(int i) {
        this.f9243c = i;
        this.f9244d = RegisterSpec.m33978a(i, this.f9242b.f9264n);
        return m35054b();
    }

    /* renamed from: a */
    public TypeId m35057a() {
        return this.f9242b;
    }
}
