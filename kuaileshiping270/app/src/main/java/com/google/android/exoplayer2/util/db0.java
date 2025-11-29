package com.google.android.exoplayer2.util;

import java.util.Objects;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public final class db0<T> {
    public final b60 OooO00o;
    @Nullable
    public final T OooO0O0;
    @Nullable
    public final c60 OooO0OO;

    public db0(b60 b60Var, @Nullable T t, @Nullable c60 c60Var) {
        this.OooO00o = b60Var;
        this.OooO0O0 = t;
        this.OooO0OO = c60Var;
    }

    public static <T> db0<T> OooO0OO(c60 c60Var, b60 b60Var) {
        Objects.requireNonNull(c60Var, "body == null");
        Objects.requireNonNull(b60Var, "rawResponse == null");
        if (!b60Var.OooOO0O()) {
            return new db0<>(b60Var, null, c60Var);
        }
        throw new IllegalArgumentException("rawResponse should not be successful response");
    }

    public static <T> db0<T> OooO0o(@Nullable T t, b60 b60Var) {
        Objects.requireNonNull(b60Var, "rawResponse == null");
        if (b60Var.OooOO0O()) {
            return new db0<>(b60Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    @Nullable
    public T OooO00o() {
        return this.OooO0O0;
    }

    public int OooO0O0() {
        return this.OooO00o.OooO0OO();
    }

    public boolean OooO0Oo() {
        return this.OooO00o.OooOO0O();
    }

    public String OooO0o0() {
        return this.OooO00o.OooOO0o();
    }

    public String toString() {
        return this.OooO00o.toString();
    }
}
