package com.android.p331dx.util;

/* renamed from: com.android.dx.util.MutabilityControl */
/* loaded from: classes.dex */
public class MutabilityControl {

    /* renamed from: a */
    public boolean f11143a;

    public MutabilityControl() {
        this.f11143a = true;
    }

    /* renamed from: h */
    public final boolean m33275h() {
        return this.f11143a;
    }

    /* renamed from: i */
    public final boolean m33274i() {
        return !this.f11143a;
    }

    /* renamed from: j */
    public void mo33273j() {
        this.f11143a = false;
    }

    /* renamed from: k */
    public final void m33272k() {
        if (!this.f11143a) {
            throw new MutabilityException("immutable instance");
        }
    }

    /* renamed from: p */
    public final void m33271p() {
        if (this.f11143a) {
            throw new MutabilityException("mutable instance");
        }
    }

    public MutabilityControl(boolean z) {
        this.f11143a = z;
    }
}
