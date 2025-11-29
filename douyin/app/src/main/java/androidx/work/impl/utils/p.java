package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.n.o;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.r.c;
import androidx.work.j;
import androidx.work.n;
import java.util.UUID;

/* compiled from: WorkProgressUpdater.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class p implements n {

    /* renamed from: c  reason: collision with root package name */
    static final String f2375c = j.a("WorkProgressUpdater");

    /* renamed from: a  reason: collision with root package name */
    final WorkDatabase f2376a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.work.impl.utils.t.a f2377b;

    /* compiled from: WorkProgressUpdater.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ UUID o0;
        final /* synthetic */ d p0;
        final /* synthetic */ c q0;

        a(UUID uuid, d dVar, c cVar) {
            this.o0 = uuid;
            this.p0 = dVar;
            this.q0 = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            r g;
            String uuid = this.o0.toString();
            j.a().a(p.f2375c, String.format("Updating progress for %s (%s)", this.o0, this.p0), new Throwable[0]);
            p.this.f2376a.beginTransaction();
            try {
                g = p.this.f2376a.g().g(uuid);
            } finally {
                try {
                    return;
                } finally {
                }
            }
            if (g != null) {
                if (g.f2309b == WorkInfo.State.RUNNING) {
                    p.this.f2376a.f().a(new o(uuid, this.p0));
                } else {
                    j.a().e(p.f2375c, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid), new Throwable[0]);
                }
                this.q0.a((c) null);
                p.this.f2376a.setTransactionSuccessful();
                return;
            }
            throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
    }

    public p(@NonNull WorkDatabase workDatabase, @NonNull androidx.work.impl.utils.t.a aVar) {
        this.f2376a = workDatabase;
        this.f2377b = aVar;
    }

    @Override // androidx.work.n
    @NonNull
    public c.c.b.a.a.a<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull d dVar) {
        c e = c.e();
        this.f2377b.b(new a(uuid, dVar, e));
        return e;
    }
}
