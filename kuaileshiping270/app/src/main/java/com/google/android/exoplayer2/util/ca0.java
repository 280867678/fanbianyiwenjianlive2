package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/* loaded from: classes6.dex */
public abstract class ca0 extends ea0 {
    public final ArrayList<ea0> OooO00o;
    public int OooO0O0;

    /* loaded from: classes6.dex */
    public static final class OooO00o extends ca0 {
        public OooO00o(Collection<ea0> collection) {
            super(collection);
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            for (int i = 0; i < this.OooO0O0; i++) {
                if (!this.OooO00o.get(i).OooO00o(i90Var, i90Var2)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return y80.OooO0oo(this.OooO00o, " ");
        }

        public OooO00o(ea0... ea0VarArr) {
            this(Arrays.asList(ea0VarArr));
        }
    }

    public ca0() {
        this.OooO0O0 = 0;
        this.OooO00o = new ArrayList<>();
    }

    public void OooO0O0(ea0 ea0Var) {
        this.OooO00o.set(this.OooO0O0 - 1, ea0Var);
    }

    public ea0 OooO0OO() {
        int i = this.OooO0O0;
        if (i > 0) {
            return this.OooO00o.get(i - 1);
        }
        return null;
    }

    public void OooO0Oo() {
        this.OooO0O0 = this.OooO00o.size();
    }

    public ca0(Collection<ea0> collection) {
        this();
        this.OooO00o.addAll(collection);
        OooO0Oo();
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends ca0 {
        public OooO0O0(Collection<ea0> collection) {
            if (this.OooO0O0 > 1) {
                this.OooO00o.add(new OooO00o(collection));
            } else {
                this.OooO00o.addAll(collection);
            }
            OooO0Oo();
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            for (int i = 0; i < this.OooO0O0; i++) {
                if (this.OooO00o.get(i).OooO00o(i90Var, i90Var2)) {
                    return true;
                }
            }
            return false;
        }

        public void OooO0o0(ea0 ea0Var) {
            this.OooO00o.add(ea0Var);
            OooO0Oo();
        }

        public String toString() {
            return y80.OooO0oo(this.OooO00o, ", ");
        }

        public OooO0O0(ea0... ea0VarArr) {
            this(Arrays.asList(ea0VarArr));
        }

        public OooO0O0() {
        }
    }
}
