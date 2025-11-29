package com.google.android.exoplayer2.util;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class o0O00OOO {
    public static final o0O00OOO OooO0OO = new o0O00OOO("COMPOSITION");
    public final List<String> OooO00o;
    @Nullable
    public o0oO0Ooo OooO0O0;

    public o0O00OOO(String... strArr) {
        this.OooO00o = Arrays.asList(strArr);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o0O00OOO OooO(o0oO0Ooo o0oo0ooo) {
        o0O00OOO o0o00ooo = new o0O00OOO(this);
        o0o00ooo.OooO0O0 = o0oo0ooo;
        return o0o00ooo;
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o0O00OOO OooO00o(String str) {
        o0O00OOO o0o00ooo = new o0O00OOO(this);
        o0o00ooo.OooO00o.add(str);
        return o0o00ooo;
    }

    public final boolean OooO0O0() {
        List<String> list = this.OooO00o;
        return list.get(list.size() - 1).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean OooO0OO(String str, int i) {
        if (i >= this.OooO00o.size()) {
            return false;
        }
        boolean z = i == this.OooO00o.size() - 1;
        String str2 = this.OooO00o.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.OooO00o.size() + (-2) && OooO0O0())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z && this.OooO00o.get(i + 1).equals(str)) {
            return i == this.OooO00o.size() + (-2) || (i == this.OooO00o.size() + (-3) && OooO0O0());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.OooO00o.size() - 1) {
            return false;
        }
        return this.OooO00o.get(i2).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public o0oO0Ooo OooO0Oo() {
        return this.OooO0O0;
    }

    public final boolean OooO0o(String str) {
        return "__container".equals(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int OooO0o0(String str, int i) {
        if (OooO0o(str)) {
            return 0;
        }
        if (!this.OooO00o.get(i).equals("**")) {
            return 1;
        }
        return (i != this.OooO00o.size() - 1 && this.OooO00o.get(i + 1).equals(str)) ? 2 : 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean OooO0oO(String str, int i) {
        if (OooO0o(str)) {
            return true;
        }
        if (i >= this.OooO00o.size()) {
            return false;
        }
        return this.OooO00o.get(i).equals(str) || this.OooO00o.get(i).equals("**") || this.OooO00o.get(i).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean OooO0oo(String str, int i) {
        return "__container".equals(str) || i < this.OooO00o.size() - 1 || this.OooO00o.get(i).equals("**");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.OooO00o);
        sb.append(",resolved=");
        sb.append(this.OooO0O0 != null);
        sb.append('}');
        return sb.toString();
    }

    public o0O00OOO(o0O00OOO o0o00ooo) {
        this.OooO00o = new ArrayList(o0o00ooo.OooO00o);
        this.OooO0O0 = o0o00ooo.OooO0O0;
    }
}
