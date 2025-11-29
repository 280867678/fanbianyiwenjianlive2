package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.qs */
/* loaded from: classes5.dex */
public final class C1795qs<A, B> implements Serializable {
    public final A OooO0Oo;
    public final B OooO0o0;

    public C1795qs(A a, B b) {
        this.OooO0Oo = a;
        this.OooO0o0 = b;
    }

    public final A OooO00o() {
        return this.OooO0Oo;
    }

    public final B OooO0O0() {
        return this.OooO0o0;
    }

    public final A OooO0OO() {
        return this.OooO0Oo;
    }

    public final B OooO0Oo() {
        return this.OooO0o0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1795qs)) {
            return false;
        }
        C1795qs qsVar = (C1795qs) obj;
        return C1907tw.OooO00o(this.OooO0Oo, qsVar.OooO0Oo) && C1907tw.OooO00o(this.OooO0o0, qsVar.OooO0o0);
    }

    public int hashCode() {
        A a = this.OooO0Oo;
        int i = 0;
        int hashCode = (a != null ? a.hashCode() : 0) * 31;
        B b = this.OooO0o0;
        if (b != null) {
            i = b.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return '(' + this.OooO0Oo + ", " + this.OooO0o0 + ')';
    }
}
