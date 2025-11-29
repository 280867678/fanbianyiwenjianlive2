package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public final class Absent<T> extends Optional<T> {

    /* renamed from: a */
    public static final Absent<Object> f24335a = new Absent<>();

    /* renamed from: f */
    public static <T> Optional<T> m19146f() {
        return f24335a;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: c */
    public T mo18998c() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.common.base.Optional
    /* renamed from: d */
    public boolean mo18996d() {
        return false;
    }

    @Override // com.google.common.base.Optional
    /* renamed from: e */
    public T mo18995e() {
        return null;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }

    public String toString() {
        return "Optional.absent()";
    }

    @Override // com.google.common.base.Optional
    /* renamed from: c */
    public T mo18997c(T t) {
        Preconditions.m19034a(t, "use Optional.orNull() instead of Optional.or(null)");
        return t;
    }
}
