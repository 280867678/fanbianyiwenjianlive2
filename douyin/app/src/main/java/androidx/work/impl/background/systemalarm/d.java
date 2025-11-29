package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.b;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.impl.m.c;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.n;
import androidx.work.impl.utils.q;
import androidx.work.j;
import java.util.Collections;
import java.util.List;

/* compiled from: DelayMetCommandHandler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class d implements c, b, q.b {
    private static final int A0 = 2;
    private static final String x0 = j.a("DelayMetCommandHandler");
    private static final int y0 = 0;
    private static final int z0 = 1;
    private final Context o0;
    private final int p0;
    private final String q0;
    private final e r0;
    private final androidx.work.impl.m.d s0;
    @Nullable
    private PowerManager.WakeLock v0;
    private boolean w0 = false;
    private int u0 = 0;
    private final Object t0 = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(@NonNull Context context, int i, @NonNull String str, @NonNull e eVar) {
        this.o0 = context;
        this.p0 = i;
        this.r0 = eVar;
        this.q0 = str;
        this.s0 = new androidx.work.impl.m.d(this.o0, eVar.c(), this);
    }

    private void c() {
        synchronized (this.t0) {
            if (this.u0 < 2) {
                this.u0 = 2;
                j.a().a(x0, String.format("Stopping work for WorkSpec %s", this.q0), new Throwable[0]);
                this.r0.a(new e.b(this.r0, b.c(this.o0, this.q0), this.p0));
                if (this.r0.b().c(this.q0)) {
                    j.a().a(x0, String.format("WorkSpec %s needs to be rescheduled", this.q0), new Throwable[0]);
                    this.r0.a(new e.b(this.r0, b.b(this.o0, this.q0), this.p0));
                } else {
                    j.a().a(x0, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.q0), new Throwable[0]);
                }
            } else {
                j.a().a(x0, String.format("Already stopped work for %s", this.q0), new Throwable[0]);
            }
        }
    }

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        j.a().a(x0, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        b();
        if (z) {
            Intent b2 = b.b(this.o0, this.q0);
            e eVar = this.r0;
            eVar.a(new e.b(eVar, b2, this.p0));
        }
        if (this.w0) {
            Intent a2 = b.a(this.o0);
            e eVar2 = this.r0;
            eVar2.a(new e.b(eVar2, a2, this.p0));
        }
    }

    @Override // androidx.work.impl.m.c
    public void b(@NonNull List<String> list) {
        if (list.contains(this.q0)) {
            synchronized (this.t0) {
                if (this.u0 == 0) {
                    this.u0 = 1;
                    j.a().a(x0, String.format("onAllConstraintsMet for %s", this.q0), new Throwable[0]);
                    if (this.r0.b().e(this.q0)) {
                        this.r0.e().a(this.q0, 600000L, this);
                    } else {
                        b();
                    }
                } else {
                    j.a().a(x0, String.format("Already started work for %s", this.q0), new Throwable[0]);
                }
            }
        }
    }

    @Override // androidx.work.impl.utils.q.b
    public void a(@NonNull String str) {
        j.a().a(x0, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        c();
    }

    private void b() {
        synchronized (this.t0) {
            this.s0.a();
            this.r0.e().a(this.q0);
            if (this.v0 != null && this.v0.isHeld()) {
                j.a().a(x0, String.format("Releasing wakelock %s for WorkSpec %s", this.v0, this.q0), new Throwable[0]);
                this.v0.release();
            }
        }
    }

    @Override // androidx.work.impl.m.c
    public void a(@NonNull List<String> list) {
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public void a() {
        this.v0 = n.a(this.o0, String.format("%s (%s)", this.q0, Integer.valueOf(this.p0)));
        j.a().a(x0, String.format("Acquiring wakelock %s for WorkSpec %s", this.v0, this.q0), new Throwable[0]);
        this.v0.acquire();
        r g = this.r0.d().k().g().g(this.q0);
        if (g == null) {
            c();
            return;
        }
        this.w0 = g.b();
        if (!this.w0) {
            j.a().a(x0, String.format("No constraints for %s", this.q0), new Throwable[0]);
            b(Collections.singletonList(this.q0));
            return;
        }
        this.s0.a((Iterable<r>) Collections.singletonList(g));
    }
}
