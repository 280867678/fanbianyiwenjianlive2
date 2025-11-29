package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class da0 extends ArrayList<i90> {
    public da0() {
    }

    public String OooO() {
        StringBuilder sb = new StringBuilder();
        Iterator<i90> it = iterator();
        while (it.hasNext()) {
            i90 next = it.next();
            if (sb.length() != 0) {
                sb.append("\n");
            }
            sb.append(next.OooOoo0());
        }
        return sb.toString();
    }

    /* renamed from: OooO0o */
    public da0 clone() {
        da0 da0Var = new da0(size());
        Iterator<i90> it = iterator();
        while (it.hasNext()) {
            da0Var.add(it.next().clone());
        }
        return da0Var;
    }

    public i90 OooO0oO() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public String OooO0oo() {
        StringBuilder sb = new StringBuilder();
        Iterator<i90> it = iterator();
        while (it.hasNext()) {
            i90 next = it.next();
            if (sb.length() != 0) {
                sb.append("\n");
            }
            sb.append(next.ooOO());
        }
        return sb.toString();
    }

    public da0 OooOO0(String str) {
        return ia0.OooO00o(str, this);
    }

    public String OooOO0O() {
        StringBuilder sb = new StringBuilder();
        Iterator<i90> it = iterator();
        while (it.hasNext()) {
            i90 next = it.next();
            if (sb.length() != 0) {
                sb.append(" ");
            }
            sb.append(next.o0OO00O());
        }
        return sb.toString();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return OooO();
    }

    public da0(int i) {
        super(i);
    }

    public da0(List<i90> list) {
        super(list);
    }
}
