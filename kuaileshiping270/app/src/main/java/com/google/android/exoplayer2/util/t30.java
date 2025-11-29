package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class t30 {
    public Object[] OooO00o;
    public int OooO0O0;
    public final AbstractC1582ku OooO0OO;

    public t30(AbstractC1582ku kuVar, int i) {
        this.OooO0OO = kuVar;
        this.OooO00o = new Object[i];
    }

    public final void OooO00o(Object obj) {
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        this.OooO0O0 = i + 1;
        objArr[i] = obj;
    }

    public final AbstractC1582ku OooO0O0() {
        return this.OooO0OO;
    }

    public final void OooO0OO() {
        this.OooO0O0 = 0;
    }

    public final Object OooO0Oo() {
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        this.OooO0O0 = i + 1;
        return objArr[i];
    }
}
