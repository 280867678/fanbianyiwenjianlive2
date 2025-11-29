package com.flurry.sdk;

import java.util.Comparator;

/* renamed from: com.flurry.sdk.cv */
/* loaded from: classes.dex */
public final class C1142cv implements Comparator<Runnable> {
    /* renamed from: a */
    public static int m19618a(Runnable runnable) {
        if (runnable == null) {
            return Integer.MAX_VALUE;
        }
        if (runnable instanceof C1143cw) {
            AbstractC1205ec ecVar = (AbstractC1205ec) ((C1143cw) runnable).m19617a();
            if (ecVar != null) {
                return ecVar.f2760p;
            }
            return Integer.MAX_VALUE;
        } else if (runnable instanceof AbstractC1205ec) {
            return ((AbstractC1205ec) runnable).f2760p;
        } else {
            C1150cy.m19609a(6, "PriorityComparator", "Unknown runnable class: " + runnable.getClass().getName());
            return Integer.MAX_VALUE;
        }
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Runnable runnable, Runnable runnable2) {
        int a = m19618a(runnable);
        int a2 = m19618a(runnable2);
        if (a < a2) {
            return -1;
        }
        return a > a2 ? 1 : 0;
    }
}
