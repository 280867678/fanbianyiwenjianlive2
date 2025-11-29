package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class o0OOooO0 implements oo0oO0 {
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final boolean OooO0OO;

    /* loaded from: classes3.dex */
    public enum OooO00o {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static OooO00o OooO00o(int i) {
            OooO00o oooO00o = MERGE;
            if (i == 1) {
                return oooO00o;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i != 4) {
                return i != 5 ? oooO00o : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public o0OOooO0(String str, OooO00o oooO00o, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = z;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    @Nullable
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        if (o000oo00.OooOOO()) {
            return new o00OO000(this);
        }
        oO0OO0O.OooO0OO("Animation contains merge paths but they are disabled.");
        return null;
    }

    public OooO00o OooO0O0() {
        return this.OooO0O0;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public String toString() {
        return "MergePaths{mode=" + this.OooO0O0 + '}';
    }
}
