package tencent.p740x3;

import java.util.Comparator;

/* renamed from: tencent.x3.i1 */
/* loaded from: classes.dex */
public final class C6446i1 implements Comparator<Runnable> {
    /* renamed from: a */
    public static int m1593a(Runnable runnable) {
        if (runnable != null) {
            if (runnable instanceof C6461j1) {
                AbstractC6493m2 m2Var = (AbstractC6493m2) ((C6461j1) runnable).f24343a.get();
                if (m2Var != null) {
                    return m2Var.f24408a;
                }
            } else if (runnable instanceof AbstractC6493m2) {
                return ((AbstractC6493m2) runnable).f24408a;
            } else {
                runnable.getClass().getName();
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Runnable runnable, Runnable runnable2) {
        int a = m1593a(runnable);
        int a2 = m1593a(runnable2);
        if (a < a2) {
            return -1;
        }
        return a > a2 ? 1 : 0;
    }
}
