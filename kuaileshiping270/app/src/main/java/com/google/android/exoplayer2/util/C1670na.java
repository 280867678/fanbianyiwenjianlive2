package com.google.android.exoplayer2.util;

import java.util.Comparator;

/* renamed from: com.google.android.exoplayer2.util.na */
/* loaded from: classes6.dex */
public final class C1670na implements Comparator<Runnable> {
    public static int OooO00o(Runnable runnable) {
        if (runnable == null) {
            return Integer.MAX_VALUE;
        }
        if (runnable instanceof C1707oa) {
            AbstractC1923ub ubVar = (AbstractC1923ub) ((C1707oa) runnable).OooO00o();
            if (ubVar != null) {
                return ubVar.OooO0o;
            }
            return Integer.MAX_VALUE;
        } else if (runnable instanceof AbstractC1923ub) {
            return ((AbstractC1923ub) runnable).OooO0o;
        } else {
            C1779qa.OooO0OO(6, "PriorityComparator", "Unknown runnable class: " + runnable.getClass().getName());
            return Integer.MAX_VALUE;
        }
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Runnable runnable, Runnable runnable2) {
        int OooO00o = OooO00o(runnable);
        int OooO00o2 = OooO00o(runnable2);
        if (OooO00o < OooO00o2) {
            return -1;
        }
        return OooO00o > OooO00o2 ? 1 : 0;
    }
}
