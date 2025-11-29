package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class o00O000<V> {
    @Nullable
    public final V OooO00o;
    @Nullable
    public final Throwable OooO0O0;

    public o00O000(V v) {
        this.OooO00o = v;
        this.OooO0O0 = null;
    }

    @Nullable
    public Throwable OooO00o() {
        return this.OooO0O0;
    }

    @Nullable
    public V OooO0O0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o00O000)) {
            return false;
        }
        o00O000 o00o000 = (o00O000) obj;
        if (OooO0O0() != null && OooO0O0().equals(o00o000.OooO0O0())) {
            return true;
        }
        if (OooO00o() == null || o00o000.OooO00o() == null) {
            return false;
        }
        return OooO00o().toString().equals(OooO00o().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{OooO0O0(), OooO00o()});
    }

    public o00O000(Throwable th) {
        this.OooO0O0 = th;
        this.OooO00o = null;
    }
}
