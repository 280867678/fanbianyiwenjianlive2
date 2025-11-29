package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.impl.j;
import androidx.work.impl.n.r;
import java.util.List;
import java.util.UUID;

/* compiled from: StatusRunnable.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class k<T> implements Runnable {
    private final androidx.work.impl.utils.r.c<T> o0 = androidx.work.impl.utils.r.c.e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatusRunnable.java */
    /* loaded from: classes.dex */
    public class a extends k<List<WorkInfo>> {
        final /* synthetic */ j p0;
        final /* synthetic */ List q0;

        a(j jVar, List list) {
            this.p0 = jVar;
            this.q0 = list;
        }

        @Override // androidx.work.impl.utils.k
        public List<WorkInfo> b() {
            return r.t.a(this.p0.k().g().c(this.q0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatusRunnable.java */
    /* loaded from: classes.dex */
    public class b extends k<WorkInfo> {
        final /* synthetic */ j p0;
        final /* synthetic */ UUID q0;

        b(j jVar, UUID uuid) {
            this.p0 = jVar;
            this.q0 = uuid;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.work.impl.utils.k
        public WorkInfo b() {
            r.c e = this.p0.k().g().e(this.q0.toString());
            if (e != null) {
                return e.a();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatusRunnable.java */
    /* loaded from: classes.dex */
    public class c extends k<List<WorkInfo>> {
        final /* synthetic */ j p0;
        final /* synthetic */ String q0;

        c(j jVar, String str) {
            this.p0 = jVar;
            this.q0 = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.k
        public List<WorkInfo> b() {
            return r.t.a(this.p0.k().g().i(this.q0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatusRunnable.java */
    /* loaded from: classes.dex */
    public class d extends k<List<WorkInfo>> {
        final /* synthetic */ j p0;
        final /* synthetic */ String q0;

        d(j jVar, String str) {
            this.p0 = jVar;
            this.q0 = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.k
        public List<WorkInfo> b() {
            return r.t.a(this.p0.k().g().m(this.q0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StatusRunnable.java */
    /* loaded from: classes.dex */
    public class e extends k<List<WorkInfo>> {
        final /* synthetic */ j p0;
        final /* synthetic */ WorkQuery q0;

        e(j jVar, WorkQuery rVar) {
            this.p0 = jVar;
            this.q0 = rVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.impl.utils.k
        public List<WorkInfo> b() {
            return r.t.a(this.p0.k().c().a(h.a(this.q0)));
        }
    }

    @NonNull
    public static k<List<WorkInfo>> b(@NonNull j jVar, @NonNull String str) {
        return new d(jVar, str);
    }

    @NonNull
    public c.c.b.a.a.a<T> a() {
        return this.o0;
    }

    @WorkerThread
    abstract T b();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.o0.a((androidx.work.impl.utils.r.c<T>) b());
        } catch (Throwable th) {
            this.o0.a(th);
        }
    }

    @NonNull
    public static k<List<WorkInfo>> a(@NonNull j jVar, @NonNull List<String> list) {
        return new a(jVar, list);
    }

    @NonNull
    public static k<WorkInfo> a(@NonNull j jVar, @NonNull UUID uuid) {
        return new b(jVar, uuid);
    }

    @NonNull
    public static k<List<WorkInfo>> a(@NonNull j jVar, @NonNull String str) {
        return new c(jVar, str);
    }

    @NonNull
    public static k<List<WorkInfo>> a(@NonNull j jVar, @NonNull WorkQuery rVar) {
        return new e(jVar, rVar);
    }
}
