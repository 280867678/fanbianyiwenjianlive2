package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Pair;
import com.google.android.exoplayer2.text.webvtt.CssParser;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o0O0O0O<T> {
    @Nullable
    public T OooO00o;
    @Nullable
    public T OooO0O0;

    public static boolean OooO00o(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public void OooO0O0(T t, T t2) {
        this.OooO00o = t;
        this.OooO0O0 = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return OooO00o(pair.first, this.OooO00o) && OooO00o(pair.second, this.OooO0O0);
    }

    public int hashCode() {
        T t = this.OooO00o;
        int i = 0;
        int hashCode = t == null ? 0 : t.hashCode();
        T t2 = this.OooO0O0;
        if (t2 != null) {
            i = t2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "Pair{" + this.OooO00o + " " + this.OooO0O0 + CssParser.RULE_END;
    }
}
