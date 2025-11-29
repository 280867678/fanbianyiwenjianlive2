package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.d;
import androidx.work.impl.n.s;
import androidx.work.j;

/* compiled from: StopWorkRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class l implements Runnable {
    private static final String r0 = j.a("StopWorkRunnable");
    private final androidx.work.impl.j o0;
    private final String p0;
    private final boolean q0;

    public l(@NonNull androidx.work.impl.j jVar, @NonNull String str, boolean z) {
        this.o0 = jVar;
        this.p0 = str;
        this.q0 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        WorkDatabase k = this.o0.k();
        d i = this.o0.i();
        s g = k.g();
        k.beginTransaction();
        try {
            boolean d2 = i.d(this.p0);
            if (this.q0) {
                z = this.o0.i().g(this.p0);
            } else {
                if (!d2 && g.f(this.p0) == WorkInfo.State.RUNNING) {
                    g.a(WorkInfo.State.ENQUEUED, this.p0);
                }
                z = this.o0.i().h(this.p0);
            }
            j.a().a(r0, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.p0, Boolean.valueOf(z)), new Throwable[0]);
            k.setTransactionSuccessful();
        } finally {
            k.endTransaction();
        }
    }
}
