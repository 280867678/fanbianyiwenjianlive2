package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o0O00o00 {
    public static final o0O00o00 OooO0O0 = new o0O00o00();
    public final LruCache<String, o000O0O0> OooO00o = new LruCache<>(20);

    public static o0O00o00 OooO0O0() {
        return OooO0O0;
    }

    @Nullable
    public o000O0O0 OooO00o(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return this.OooO00o.get(str);
    }

    public void OooO0OO(@Nullable String str, o000O0O0 o000o0o0) {
        if (str != null) {
            this.OooO00o.put(str, o000o0o0);
        }
    }
}
