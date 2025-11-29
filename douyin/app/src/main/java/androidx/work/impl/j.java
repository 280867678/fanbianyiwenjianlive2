package androidx.work.impl;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.R;
import androidx.work.WorkInfo;
import androidx.work.WorkQuery;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.d;
import androidx.work.impl.utils.f;
import androidx.work.impl.utils.g;
import androidx.work.impl.utils.h;
import androidx.work.impl.utils.k;
import androidx.work.impl.utils.r.c;
import androidx.work.j;
import androidx.work.l;
import androidx.work.m;
import androidx.work.p;
import androidx.work.q;
import androidx.work.s;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: WorkManagerImpl.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class j extends q {
    public static final int j = 22;
    public static final int k = 23;
    private static j l;
    private static j m;
    private static final Object n = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Context f2236a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.work.a f2237b;

    /* renamed from: c  reason: collision with root package name */
    private WorkDatabase f2238c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.work.impl.utils.t.a f2239d;
    private List<e> e;
    private d f;
    private f g;
    private boolean h;
    private BroadcastReceiver.PendingResult i;

    /* compiled from: WorkManagerImpl.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ c o0;
        final /* synthetic */ f p0;

        a(c cVar, f fVar) {
            this.o0 = cVar;
            this.p0 = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.o0.a((c) Long.valueOf(this.p0.a()));
            } catch (Throwable th) {
                this.o0.a(th);
            }
        }
    }

    /* compiled from: WorkManagerImpl.java */
    /* loaded from: classes.dex */
    class b implements b.a.a.d.a<List<r.c>, WorkInfo> {
        b() {
        }

        public WorkInfo a(List<r.c> list) {
            if (list == null || list.size() <= 0) {
                return null;
            }
            return list.get(0).a();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(R.bool.workmanager_test_configuration));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void a(@Nullable j jVar) {
        synchronized (n) {
            l = jVar;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated
    public static j e() {
        synchronized (n) {
            if (l != null) {
                return l;
            }
            return m;
        }
    }

    @Override // androidx.work.q
    @NonNull
    public l b(@NonNull List<? extends s> list) {
        if (!list.isEmpty()) {
            return new g(this, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // androidx.work.q
    @NonNull
    public LiveData<Long> c() {
        return this.g.b();
    }

    @Override // androidx.work.q
    @NonNull
    public l d() {
        g gVar = new g(this);
        this.f2239d.b(gVar);
        return gVar.a();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Context f() {
        return this.f2236a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.work.a g() {
        return this.f2237b;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public f h() {
        return this.g;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public d i() {
        return this.f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public List<e> j() {
        return this.e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkDatabase k() {
        return this.f2238c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public androidx.work.impl.utils.t.a l() {
        return this.f2239d;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void m() {
        synchronized (n) {
            this.h = true;
            if (this.i != null) {
                this.i.finish();
                this.i = null;
            }
        }
    }

    public void n() {
        if (Build.VERSION.SDK_INT >= 23) {
            androidx.work.impl.background.systemjob.b.a(f());
        }
        k().g().g();
        f.a(g(), k(), j());
    }

    @Override // androidx.work.q
    @NonNull
    public c.c.b.a.a.a<WorkInfo> c(@NonNull UUID uuid) {
        k<WorkInfo> a2 = k.a(this, uuid);
        this.f2239d.b().execute(a2);
        return a2.a();
    }

    @Override // androidx.work.q
    @NonNull
    public LiveData<List<WorkInfo>> f(@NonNull String str) {
        return d.a(this.f2238c.g().b(str), r.t, this.f2239d);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void g(@NonNull String str) {
        a(str, (WorkerParameters.a) null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void h(@NonNull String str) {
        this.f2239d.b(new androidx.work.impl.utils.l(this, str, true));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void i(@NonNull String str) {
        this.f2239d.b(new androidx.work.impl.utils.l(this, str, false));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, boolean z) {
        this(context, aVar, aVar2, WorkDatabase.a(context.getApplicationContext(), aVar2.b(), z));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static j a(@NonNull Context context) {
        j e;
        synchronized (n) {
            e = e();
            if (e == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof a.b) {
                    a(applicationContext, ((a.b) applicationContext).a());
                    e = a(applicationContext);
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            }
        }
        return e;
    }

    @Override // androidx.work.q
    @NonNull
    public l b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<androidx.work.k> list) {
        return new g(this, str, existingWorkPolicy, list).a();
    }

    @Override // androidx.work.q
    @NonNull
    public LiveData<WorkInfo> d(@NonNull UUID uuid) {
        return d.a(this.f2238c.g().b(Collections.singletonList(uuid.toString())), new b(), this.f2239d);
    }

    private g b(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new g(this, str, existingWorkPolicy, Collections.singletonList(mVar));
    }

    @Override // androidx.work.q
    @NonNull
    public c.c.b.a.a.a<List<WorkInfo>> c(@NonNull String str) {
        k<List<WorkInfo>> a2 = k.a(this, str);
        this.f2239d.b().execute(a2);
        return a2.a();
    }

    @Override // androidx.work.q
    @NonNull
    public c.c.b.a.a.a<List<WorkInfo>> e(@NonNull String str) {
        k<List<WorkInfo>> b2 = k.b(this, str);
        this.f2239d.b().execute(b2);
        return b2.a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        androidx.work.j.a(new j.a(aVar.f()));
        List<e> a2 = a(applicationContext, aVar, aVar2);
        a(context, aVar, aVar2, workDatabase, a2, new d(context, aVar, aVar2, workDatabase, a2));
    }

    @Override // androidx.work.q
    @NonNull
    public LiveData<List<WorkInfo>> d(@NonNull String str) {
        return d.a(this.f2238c.g().c(str), r.t, this.f2239d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<List<WorkInfo>> c(@NonNull List<String> list) {
        return d.a(this.f2238c.g().b(list), r.t, this.f2239d);
    }

    @Override // androidx.work.q
    @NonNull
    public l b(@NonNull String str) {
        androidx.work.impl.utils.a a2 = androidx.work.impl.utils.a.a(str, this, true);
        this.f2239d.b(a2);
        return a2.a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public j(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<e> list, @NonNull d dVar) {
        a(context, aVar, aVar2, workDatabase, list, dVar);
    }

    @Override // androidx.work.q
    @NonNull
    public PendingIntent b(@NonNull UUID uuid) {
        return PendingIntent.getService(this.f2236a, 0, androidx.work.impl.foreground.b.a(this.f2236a, uuid.toString()), 134217728);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void a(@NonNull Context context, @NonNull androidx.work.a aVar) {
        synchronized (n) {
            if (!(l == null || m == null)) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (l == null) {
                Context applicationContext = context.getApplicationContext();
                if (m == null) {
                    m = new j(applicationContext, aVar, new androidx.work.impl.utils.t.b(aVar.h()));
                }
                l = m;
            }
        }
    }

    @Override // androidx.work.q
    @NonNull
    public c.c.b.a.a.a<Long> b() {
        c e = c.e();
        this.f2239d.b(new a(e, this.g));
        return e;
    }

    @Override // androidx.work.q
    @NonNull
    public LiveData<List<WorkInfo>> b(@NonNull WorkQuery rVar) {
        return d.a(this.f2238c.c().b(h.a(rVar)), r.t, this.f2239d);
    }

    @Override // androidx.work.q
    @NonNull
    public p a(@NonNull List<androidx.work.k> list) {
        if (!list.isEmpty()) {
            return new g(this, list);
        }
        throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.q
    @NonNull
    public p a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<androidx.work.k> list) {
        if (!list.isEmpty()) {
            return new g(this, str, existingWorkPolicy, list);
        }
        throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.q
    @NonNull
    public l a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull m mVar) {
        return b(str, existingPeriodicWorkPolicy, mVar).a();
    }

    @Override // androidx.work.q
    @NonNull
    public l a(@NonNull UUID uuid) {
        androidx.work.impl.utils.a a2 = androidx.work.impl.utils.a.a(uuid, this);
        this.f2239d.b(a2);
        return a2.a();
    }

    @Override // androidx.work.q
    @NonNull
    public l a(@NonNull String str) {
        androidx.work.impl.utils.a a2 = androidx.work.impl.utils.a.a(str, this);
        this.f2239d.b(a2);
        return a2.a();
    }

    @Override // androidx.work.q
    @NonNull
    public l a() {
        androidx.work.impl.utils.a b2 = androidx.work.impl.utils.a.b(this);
        this.f2239d.b(b2);
        return b2.a();
    }

    @Override // androidx.work.q
    @NonNull
    public c.c.b.a.a.a<List<WorkInfo>> a(@NonNull WorkQuery rVar) {
        k<List<WorkInfo>> a2 = k.a(this, rVar);
        this.f2239d.b().execute(a2);
        return a2.a();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@NonNull String str, @Nullable WorkerParameters.a aVar) {
        this.f2239d.b(new androidx.work.impl.utils.j(this, str, aVar));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (n) {
            this.i = pendingResult;
            if (this.h) {
                this.i.finish();
                this.i = null;
            }
        }
    }

    private void a(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<e> list, @NonNull d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f2236a = applicationContext;
        this.f2237b = aVar;
        this.f2239d = aVar2;
        this.f2238c = workDatabase;
        this.e = list;
        this.f = dVar;
        this.g = new f(workDatabase);
        this.h = false;
        if (Build.VERSION.SDK_INT < 24 || !applicationContext.isDeviceProtectedStorage()) {
            this.f2239d.b(new ForceStopRunnable(applicationContext, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public List<e> a(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2) {
        return Arrays.asList(f.a(context, this), new androidx.work.impl.l.a.b(context, aVar, aVar2, this));
    }
}
