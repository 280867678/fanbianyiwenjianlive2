package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.Pair */
/* loaded from: classes.dex */
public final class Tuples<A, B> implements Serializable {

    /* renamed from: a */
    public final A f40184a;

    /* renamed from: b */
    public final B f40185b;

    public Tuples(A a, B b) {
        this.f40184a = a;
        this.f40185b = b;
    }

    /* renamed from: b */
    public final A m4422b() {
        return this.f40184a;
    }

    /* renamed from: c */
    public final B m4421c() {
        return this.f40185b;
    }

    /* renamed from: d */
    public final A m4420d() {
        return this.f40184a;
    }

    /* renamed from: e */
    public final B m4419e() {
        return this.f40185b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Tuples)) {
            return false;
        }
        Tuples pair = (Tuples) obj;
        return Intrinsics.m3933a(this.f40184a, pair.f40184a) && Intrinsics.m3933a(this.f40185b, pair.f40185b);
    }

    public int hashCode() {
        A a = this.f40184a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f40185b;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return '(' + this.f40184a + ", " + this.f40185b + ')';
    }
}
