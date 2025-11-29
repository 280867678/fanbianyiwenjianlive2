package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Tuples.kt */
/* loaded from: classes.dex */
public final class Triple<A, B, C> implements Serializable {

    /* renamed from: a */
    public final A f40200a;

    /* renamed from: b */
    public final B f40201b;

    /* renamed from: c */
    public final C f40202c;

    public Triple(A a, B b, C c) {
        this.f40200a = a;
        this.f40201b = b;
        this.f40202c = c;
    }

    /* renamed from: b */
    public final A m4408b() {
        return this.f40200a;
    }

    /* renamed from: c */
    public final B m4407c() {
        return this.f40201b;
    }

    /* renamed from: d */
    public final C m4406d() {
        return this.f40202c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Intrinsics.m3933a(this.f40200a, triple.f40200a) && Intrinsics.m3933a(this.f40201b, triple.f40201b) && Intrinsics.m3933a(this.f40202c, triple.f40202c);
    }

    public int hashCode() {
        A a = this.f40200a;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.f40201b;
        int hashCode2 = (hashCode + (b != null ? b.hashCode() : 0)) * 31;
        C c = this.f40202c;
        if (c != null) {
            i = c.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return '(' + this.f40200a + ", " + this.f40201b + ", " + this.f40202c + ')';
    }
}
