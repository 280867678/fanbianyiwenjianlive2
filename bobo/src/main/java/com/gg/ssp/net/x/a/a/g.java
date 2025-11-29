package com.gg.ssp.net.x.a.a;

import java.util.Comparator;

/* compiled from: PriorityExecutor */
final class g implements Comparator<Runnable> {
    g() {
    }

    /* renamed from: a */
    public int compare(Runnable runnable, Runnable runnable2) {
        if (!(runnable instanceof h) || !(runnable2 instanceof h)) {
            return 0;
        }
        h hVar = (h) runnable;
        h hVar2 = (h) runnable2;
        int ordinal = hVar.b.ordinal() - hVar2.b.ordinal();
        return ordinal == 0 ? (int) (hVar2.a - hVar.a) : ordinal;
    }
}
