package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.s30;
import java.lang.Comparable;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class r30<T extends s30 & Comparable<? super T>> {
    public T[] OooO00o;
    public volatile int _size = 0;

    public final T OooO() {
        T OooO0oo;
        synchronized (this) {
            OooO0oo = OooO0OO() > 0 ? OooO0oo(0) : null;
        }
        return OooO0oo;
    }

    public final void OooO00o(T t) {
        if (c00.OooO00o()) {
            if (!(t.OooO0OO() == null)) {
                throw new AssertionError();
            }
        }
        t.OooO00o(this);
        T[] OooO0o = OooO0o();
        int OooO0OO = OooO0OO();
        OooOO0(OooO0OO + 1);
        OooO0o[OooO0OO] = t;
        t.setIndex(OooO0OO);
        OooOO0o(OooO0OO);
    }

    public final T OooO0O0() {
        T[] tArr = this.OooO00o;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int OooO0OO() {
        return this._size;
    }

    public final boolean OooO0Oo() {
        return OooO0OO() == 0;
    }

    public final T[] OooO0o() {
        T[] tArr = this.OooO00o;
        if (tArr == null) {
            T[] tArr2 = (T[]) new s30[4];
            this.OooO00o = tArr2;
            return tArr2;
        } else if (OooO0OO() < tArr.length) {
            return tArr;
        } else {
            Object[] copyOf = Arrays.copyOf(tArr, OooO0OO() * 2);
            C1907tw.OooO0Oo(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            T[] tArr3 = (T[]) ((s30[]) copyOf);
            this.OooO00o = tArr3;
            return tArr3;
        }
    }

    public final T OooO0o0() {
        T OooO0O0;
        synchronized (this) {
            OooO0O0 = OooO0O0();
        }
        return OooO0O0;
    }

    public final boolean OooO0oO(T t) {
        boolean z;
        synchronized (this) {
            z = true;
            boolean z2 = false;
            if (t.OooO0OO() == null) {
                z = false;
            } else {
                int OooO0o0 = t.OooO0o0();
                if (c00.OooO00o()) {
                    if (OooO0o0 >= 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        throw new AssertionError();
                    }
                }
                OooO0oo(OooO0o0);
            }
        }
        return z;
    }

    public final T OooO0oo(int i) {
        boolean z = false;
        if (c00.OooO00o()) {
            if (!(OooO0OO() > 0)) {
                throw new AssertionError();
            }
        }
        T[] tArr = this.OooO00o;
        C1907tw.OooO0OO(tArr);
        OooOO0(OooO0OO() - 1);
        if (i < OooO0OO()) {
            OooOOO0(i, OooO0OO());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t = tArr[i];
                C1907tw.OooO0OO(t);
                T t2 = tArr[i2];
                C1907tw.OooO0OO(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    OooOOO0(i, i2);
                    OooOO0o(i2);
                }
            }
            OooOO0O(i);
        }
        T t3 = tArr[OooO0OO()];
        C1907tw.OooO0OO(t3);
        if (c00.OooO00o()) {
            if (t3.OooO0OO() == this) {
                z = true;
            }
            if (!z) {
                throw new AssertionError();
            }
        }
        t3.OooO00o(null);
        t3.setIndex(-1);
        tArr[OooO0OO()] = null;
        return t3;
    }

    public final void OooOO0(int i) {
        this._size = i;
    }

    public final void OooOO0O(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 < OooO0OO()) {
                T[] tArr = this.OooO00o;
                C1907tw.OooO0OO(tArr);
                int i3 = i2 + 1;
                if (i3 < OooO0OO()) {
                    T t = tArr[i3];
                    C1907tw.OooO0OO(t);
                    T t2 = tArr[i2];
                    C1907tw.OooO0OO(t2);
                    if (((Comparable) t).compareTo(t2) < 0) {
                        i2 = i3;
                    }
                }
                T t3 = tArr[i];
                C1907tw.OooO0OO(t3);
                T t4 = tArr[i2];
                C1907tw.OooO0OO(t4);
                if (((Comparable) t3).compareTo(t4) > 0) {
                    OooOOO0(i, i2);
                    i = i2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void OooOO0o(int i) {
        while (i > 0) {
            T[] tArr = this.OooO00o;
            C1907tw.OooO0OO(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            C1907tw.OooO0OO(t);
            T t2 = tArr[i];
            C1907tw.OooO0OO(t2);
            if (((Comparable) t).compareTo(t2) > 0) {
                OooOOO0(i, i2);
                i = i2;
            } else {
                return;
            }
        }
    }

    public final void OooOOO0(int i, int i2) {
        T[] tArr = this.OooO00o;
        C1907tw.OooO0OO(tArr);
        T t = tArr[i2];
        C1907tw.OooO0OO(t);
        T t2 = tArr[i];
        C1907tw.OooO0OO(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.setIndex(i);
        t2.setIndex(i2);
    }
}
