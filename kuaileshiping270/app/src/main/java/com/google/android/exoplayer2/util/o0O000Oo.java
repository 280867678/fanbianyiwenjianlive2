package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o0O000Oo<K, A> extends o00OOO0O<K, A> {
    public final A OooO;

    public o0O000Oo(oOO0000<A> ooo0000) {
        this(ooo0000, null);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public A OooO(C1706oO<K> oOVar, float f) {
        return OooO0oo();
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public float OooO0OO() {
        return 1.0f;
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public A OooO0oo() {
        oOO0000<A> ooo0000 = this.OooO0o0;
        A a = this.OooO;
        return ooo0000.OooO0O0(0.0f, 0.0f, a, a, OooO0o(), OooO0o(), OooO0o());
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public void OooOO0O() {
        if (this.OooO0o0 != null) {
            super.OooOO0O();
        }
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public void OooOOO0(float f) {
        this.OooO0Oo = f;
    }

    public o0O000Oo(oOO0000<A> ooo0000, @Nullable A a) {
        super(Collections.emptyList());
        OooOOO(ooo0000);
        this.OooO = a;
    }
}
