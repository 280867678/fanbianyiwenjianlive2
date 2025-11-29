package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public class r20<T> {
    public Object[] OooO00o = new Object[16];
    public int OooO0O0;
    public int OooO0OO;

    public final void OooO00o(T t) {
        Object[] objArr = this.OooO00o;
        int i = this.OooO0OO;
        objArr[i] = t;
        int length = (objArr.length - 1) & (i + 1);
        this.OooO0OO = length;
        if (length == this.OooO0O0) {
            OooO0O0();
        }
    }

    public final void OooO0O0() {
        Object[] objArr = this.OooO00o;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        C1371et.OooO0OO(objArr, objArr2, 0, this.OooO0O0, 0, 10, null);
        Object[] objArr3 = this.OooO00o;
        int length2 = objArr3.length;
        int i = this.OooO0O0;
        C1371et.OooO0OO(objArr3, objArr2, length2 - i, 0, i, 4, null);
        this.OooO00o = objArr2;
        this.OooO0O0 = 0;
        this.OooO0OO = length;
    }

    public final boolean OooO0OO() {
        return this.OooO0O0 == this.OooO0OO;
    }

    public final T OooO0Oo() {
        int i = this.OooO0O0;
        if (i == this.OooO0OO) {
            return null;
        }
        Object[] objArr = this.OooO00o;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.OooO0O0 = (i + 1) & (objArr.length - 1);
        if (t != null) {
            return t;
        }
        throw new NullPointerException("null cannot be cast to non-null type T");
    }
}
