package e.j.a.a.r0;

import android.support.v7.widget.RecyclerView;

/* compiled from: CompositeSequenceableLoader.java */
/* loaded from: classes.dex */
public class q implements e0 {

    /* renamed from: b  reason: collision with root package name */
    public final e0[] f10320b;

    public q(e0[] e0VarArr) {
        this.f10320b = e0VarArr;
    }

    @Override // e.j.a.a.r0.e0
    public final long b() {
        long j = Long.MAX_VALUE;
        for (e0 e0Var : this.f10320b) {
            long b2 = e0Var.b();
            if (b2 != Long.MIN_VALUE) {
                j = Math.min(j, b2);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // e.j.a.a.r0.e0
    public final void c(long j) {
        for (e0 e0Var : this.f10320b) {
            e0Var.c(j);
        }
    }

    @Override // e.j.a.a.r0.e0
    public final long f() {
        long j = Long.MAX_VALUE;
        for (e0 e0Var : this.f10320b) {
            long f2 = e0Var.f();
            if (f2 != Long.MIN_VALUE) {
                j = Math.min(j, f2);
            }
        }
        if (j == RecyclerView.FOREVER_NS) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // e.j.a.a.r0.e0
    public boolean b(long j) {
        e0[] e0VarArr;
        boolean z;
        boolean z2 = false;
        do {
            long b2 = b();
            if (b2 == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (e0 e0Var : this.f10320b) {
                long b3 = e0Var.b();
                boolean z3 = b3 != Long.MIN_VALUE && b3 <= j;
                if (b3 == b2 || z3) {
                    z |= e0Var.b(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }
}
