package com.io.liquidlink.p071f;

import android.content.Context;

/* renamed from: com.io.liquidlink.f.a */
public abstract class AbstractC2090a implements AbstractC2094e {

    /* renamed from: a */
    protected Context f1495a;

    /* renamed from: b */
    private volatile String f1496b = null;

    /* renamed from: c */
    private volatile boolean f1497c = false;

    public AbstractC2090a(Context context) {
        this.f1495a = context;
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2094e
    /* renamed from: a */
    public synchronized String mo33448a(String str) {
        if (this.f1497c) {
            return this.f1496b;
        }
        this.f1496b = mo33452c(str);
        this.f1497c = true;
        return this.f1496b;
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2094e
    /* renamed from: a */
    public synchronized void mo33449a(String str, String str2) {
        if (str2 != null) {
            if (!this.f1497c || !str2.equals(this.f1496b)) {
                if (mo33451b(str, str2)) {
                    this.f1497c = true;
                } else {
                    this.f1497c = false;
                }
                this.f1496b = str2;
            }
        }
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2094e
    /* renamed from: b */
    public synchronized void mo33450b(String str) {
        if (mo33453d(str)) {
            this.f1496b = null;
            this.f1497c = true;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract boolean mo33451b(String str, String str2);

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public abstract String mo33452c(String str);

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public abstract boolean mo33453d(String str);
}
