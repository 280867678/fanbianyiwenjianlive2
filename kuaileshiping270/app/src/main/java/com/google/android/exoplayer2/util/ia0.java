package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class ia0 {

    /* loaded from: classes6.dex */
    public static class OooO00o extends IllegalStateException {
        public OooO00o(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    public static da0 OooO00o(String str, Iterable<i90> iterable) {
        z80.OooO0oo(str);
        z80.OooOO0(iterable);
        ea0 OooOo00 = ha0.OooOo00(str);
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        for (i90 i90Var : iterable) {
            Iterator<i90> it = OooO0OO(OooOo00, i90Var).iterator();
            while (it.hasNext()) {
                i90 next = it.next();
                if (!identityHashMap.containsKey(next)) {
                    arrayList.add(next);
                    identityHashMap.put(next, Boolean.TRUE);
                }
            }
        }
        return new da0(arrayList);
    }

    public static da0 OooO0O0(String str, i90 i90Var) {
        z80.OooO0oo(str);
        return OooO0OO(ha0.OooOo00(str), i90Var);
    }

    public static da0 OooO0OO(ea0 ea0Var, i90 i90Var) {
        z80.OooOO0(ea0Var);
        z80.OooOO0(i90Var);
        return ba0.OooO00o(ea0Var, i90Var);
    }
}
