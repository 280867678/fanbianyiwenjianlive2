package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* loaded from: classes3.dex */
public class oOO0000<T> {
    public final oOO00000<T> OooO00o;
    @Nullable
    public T OooO0O0;

    public oOO0000() {
        this.OooO00o = new oOO00000<>();
        this.OooO0O0 = null;
    }

    @Nullable
    public T OooO00o(oOO00000<T> ooo00000) {
        return this.OooO0O0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T OooO0O0(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        oOO00000<T> ooo00000 = this.OooO00o;
        ooo00000.OooO00o(f, f2, t, t2, f3, f4, f5);
        return OooO00o(ooo00000);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void OooO0OO(@Nullable o00OOO0O<?, ?> o00ooo0o) {
    }

    public oOO0000(@Nullable T t) {
        this.OooO00o = new oOO00000<>();
        this.OooO0O0 = null;
        this.OooO0O0 = t;
    }
}
