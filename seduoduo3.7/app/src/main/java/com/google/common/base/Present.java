package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public final class Present<T> extends Optional<T> {

    /* renamed from: a */
    public final T f24469a;

    public Present(T t) {
        this.f24469a = t;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: c */
    public T mo18998c() {
        return this.f24469a;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: d */
    public boolean mo18996d() {
        return true;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: e */
    public T mo18995e() {
        return this.f24469a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Present) {
            return this.f24469a.equals(((Present) obj).f24469a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24469a.hashCode() + 1502476572;
    }

    public String toString() {
        return "Optional.of(" + this.f24469a + ")";
    }

    @Override // com.google.common.base.Optional
    /* renamed from: c */
    public T mo18997c(T t) {
        Preconditions.m19034a(t, "use Optional.orNull() instead of Optional.or(null)");
        return this.f24469a;
    }
}
