package com.google.android.exoplayer2.util;

import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class ja0 extends ea0 {
    public ea0 OooO00o;

    /* loaded from: classes6.dex */
    public static class OooO extends ja0 {
        public OooO(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            if (i90Var == i90Var2) {
                return false;
            }
            for (i90 o00oO0o = i90Var2.Oooo00O(); !this.OooO00o.OooO00o(i90Var, o00oO0o); o00oO0o = o00oO0o.Oooo00O()) {
                if (o00oO0o == i90Var) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return String.format(":parent%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO00o extends ja0 {
        public OooO00o(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            Iterator<i90> it = i90Var2.Oooooo().iterator();
            while (it.hasNext()) {
                i90 next = it.next();
                if (next != i90Var2 && this.OooO00o.OooO00o(i90Var, next)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0O0 extends ja0 {
        public OooO0O0(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o00oO0o;
            return (i90Var == i90Var2 || (o00oO0o = i90Var2.Oooo00O()) == null || !this.OooO00o.OooO00o(i90Var, o00oO0o)) ? false : true;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0OO extends ja0 {
        public OooO0OO(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            i90 o0ooOO0;
            return (i90Var == i90Var2 || (o0ooOO0 = i90Var2.o0ooOO0()) == null || !this.OooO00o.OooO00o(i90Var, o0ooOO0)) ? false : true;
        }

        public String toString() {
            return String.format(":prev%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooO0o extends ja0 {
        public OooO0o(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return !this.OooO00o.OooO00o(i90Var, i90Var2);
        }

        public String toString() {
            return String.format(":not%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooOO0 extends ja0 {
        public OooOO0(ea0 ea0Var) {
            this.OooO00o = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            if (i90Var == i90Var2) {
                return false;
            }
            for (i90 o0ooOO0 = i90Var2.o0ooOO0(); o0ooOO0 != null; o0ooOO0 = o0ooOO0.o0ooOO0()) {
                if (this.OooO00o.OooO00o(i90Var, o0ooOO0)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", this.OooO00o);
        }
    }

    /* loaded from: classes6.dex */
    public static class OooOO0O extends ea0 {
        @Override // com.google.android.exoplayer2.util.ea0
        public boolean OooO00o(i90 i90Var, i90 i90Var2) {
            return i90Var == i90Var2;
        }
    }
}
