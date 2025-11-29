package com.flurry.sdk;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class cv implements Comparator<Runnable> {
    public static int a(Runnable runnable) {
        if (runnable == null) {
            return Integer.MAX_VALUE;
        }
        if (runnable instanceof cw) {
            ec ecVar = (ec) ((cw) runnable).a();
            if (ecVar != null) {
                return ecVar.p;
            }
            return Integer.MAX_VALUE;
        } else if (runnable instanceof ec) {
            return ((ec) runnable).p;
        } else {
            cy.a(6, "PriorityComparator", "Unknown runnable class: " + runnable.getClass().getName());
            return Integer.MAX_VALUE;
        }
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Runnable runnable, Runnable runnable2) {
        int a2 = a(runnable);
        int a3 = a(runnable2);
        if (a2 < a3) {
            return -1;
        }
        return a2 > a3 ? 1 : 0;
    }
}
