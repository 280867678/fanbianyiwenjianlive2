package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.t50;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;

/* loaded from: classes6.dex */
public final class i70 implements t50.OooO00o {
    public final int OooO;
    public final List<t50> OooO00o;
    public final b70 OooO0O0;
    @Nullable
    public final u60 OooO0OO;
    public final int OooO0Oo;
    public final c50 OooO0o;
    public final z50 OooO0o0;
    public final int OooO0oO;
    public final int OooO0oo;
    public int OooOO0;

    public i70(List<t50> list, b70 b70Var, @Nullable u60 u60Var, int i, z50 z50Var, c50 c50Var, int i2, int i3, int i4) {
        this.OooO00o = list;
        this.OooO0O0 = b70Var;
        this.OooO0OO = u60Var;
        this.OooO0Oo = i;
        this.OooO0o0 = z50Var;
        this.OooO0o = c50Var;
        this.OooO0oO = i2;
        this.OooO0oo = i3;
        this.OooO = i4;
    }

    public b70 OooO() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    public z50 OooO00o() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    @Nullable
    public g50 OooO0O0() {
        u60 u60Var = this.OooO0OO;
        if (u60Var != null) {
            return u60Var.OooO0OO();
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    public int OooO0OO() {
        return this.OooO0oo;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    public int OooO0Oo() {
        return this.OooO;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    public int OooO0o() {
        return this.OooO0oO;
    }

    @Override // com.google.android.exoplayer2.util.t50.OooO00o
    public b60 OooO0o0(z50 z50Var) throws IOException {
        return OooO0oo(z50Var, this.OooO0O0, this.OooO0OO);
    }

    public u60 OooO0oO() {
        u60 u60Var = this.OooO0OO;
        if (u60Var != null) {
            return u60Var;
        }
        throw new IllegalStateException();
    }

    public b60 OooO0oo(z50 z50Var, b70 b70Var, @Nullable u60 u60Var) throws IOException {
        if (this.OooO0Oo < this.OooO00o.size()) {
            this.OooOO0++;
            u60 u60Var2 = this.OooO0OO;
            if (u60Var2 != null && !u60Var2.OooO0OO().OooOo0O(z50Var.OooOO0())) {
                throw new IllegalStateException("network interceptor " + this.OooO00o.get(this.OooO0Oo - 1) + " must retain the same host and port");
            } else if (this.OooO0OO == null || this.OooOO0 <= 1) {
                i70 i70Var = new i70(this.OooO00o, b70Var, u60Var, this.OooO0Oo + 1, z50Var, this.OooO0o, this.OooO0oO, this.OooO0oo, this.OooO);
                t50 t50Var = this.OooO00o.get(this.OooO0Oo);
                b60 OooO00o = t50Var.OooO00o(i70Var);
                if (u60Var != null && this.OooO0Oo + 1 < this.OooO00o.size() && i70Var.OooOO0 != 1) {
                    throw new IllegalStateException("network interceptor " + t50Var + " must call proceed() exactly once");
                } else if (OooO00o == null) {
                    throw new NullPointerException("interceptor " + t50Var + " returned null");
                } else if (OooO00o.OooO00o() != null) {
                    return OooO00o;
                } else {
                    throw new IllegalStateException("interceptor " + t50Var + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.OooO00o.get(this.OooO0Oo - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
