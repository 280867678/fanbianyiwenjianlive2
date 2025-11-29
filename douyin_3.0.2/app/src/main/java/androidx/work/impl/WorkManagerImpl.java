package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.p004a.p005a.p008c.Function;
import androidx.work.C1107R;
import androidx.work.Configuration;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.p065a.GreedyScheduler;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.LiveDataUtils;
import androidx.work.impl.utils.Preferences;
import androidx.work.impl.utils.PruneWorkRunnable;
import androidx.work.impl.utils.StartWorkRunnable;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.p066a.SettableFuture;
import androidx.work.impl.utils.p067b.AbstractC1201a;
import androidx.work.impl.utils.p067b.WorkManagerTaskExecutor;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.h */
/* loaded from: classes.dex */
public class WorkManagerImpl extends WorkManager {

    /* renamed from: a */
    public static final int f8377a = 22;

    /* renamed from: b */
    public static final int f8378b = 23;

    /* renamed from: m */
    private static WorkManagerImpl f8379m;

    /* renamed from: n */
    private static WorkManagerImpl f8380n;

    /* renamed from: o */
    private static final Object f8381o = new Object();

    /* renamed from: c */
    private Context f8382c;

    /* renamed from: d */
    private Configuration f8383d;

    /* renamed from: e */
    private WorkDatabase f8384e;

    /* renamed from: f */
    private AbstractC1201a f8385f;

    /* renamed from: g */
    private List<Scheduler> f8386g;

    /* renamed from: h */
    private Processor f8387h;

    /* renamed from: i */
    private Preferences f8388i;

    /* renamed from: j */
    private boolean f8389j;

    /* renamed from: k */
    private BroadcastReceiver.PendingResult f8390k;

    /* renamed from: l */
    private final WorkManagerLiveDataTracker f8391l;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m30662a(WorkManagerImpl hVar) {
        synchronized (f8381o) {
            f8379m = hVar;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: f */
    public static WorkManagerImpl m30657f() {
        synchronized (f8381o) {
            if (f8379m != null) {
                return f8379m;
            }
            return f8380n;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static void m30660b(@NonNull Context context, @NonNull Configuration aVar) {
        synchronized (f8381o) {
            if (!(f8379m == null || f8380n == null)) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class levelJavadoc for more information.");
            }
            if (f8379m == null) {
                Context applicationContext = context.getApplicationContext();
                if (f8380n == null) {
                    f8380n = new WorkManagerImpl(applicationContext, aVar, new WorkManagerTaskExecutor());
                }
                f8379m = f8380n;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1201a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(C1107R.bool.workmanager_test_configuration));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1201a aVar2, boolean z) {
        this.f8391l = new WorkManagerLiveDataTracker();
        Context applicationContext = context.getApplicationContext();
        WorkDatabase a = WorkDatabase.m30881a(applicationContext, z);
        Logger.m30899a(new Logger.C1117a(aVar.m30983c()));
        List<Scheduler> a2 = m30664a(applicationContext);
        m30663a(context, aVar, aVar2, a, a2, new Processor(context, aVar, aVar2, a, a2));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1201a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<Scheduler> list, @NonNull Processor cVar) {
        this.f8391l = new WorkManagerLiveDataTracker();
        m30663a(context, aVar, aVar2, workDatabase, list, cVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public Context m30656g() {
        return this.f8382c;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public WorkDatabase m30654h() {
        return this.f8384e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public Configuration m30652i() {
        return this.f8383d;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: j */
    public List<Scheduler> m30651j() {
        return this.f8386g;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: k */
    public Processor m30650k() {
        return this.f8387h;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public AbstractC1201a m30649l() {
        return this.f8385f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public Preferences m30648m() {
        return this.f8388i;
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo30510a(@NonNull List<? extends WorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, list).mo30520c();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public WorkContinuation mo30504b(@NonNull List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, list);
        }
        throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public WorkContinuation mo30511a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, str, existingWorkPolicy, list);
        }
        throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo30505b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list) {
        return new WorkContinuationImpl(this, str, existingWorkPolicy, list).mo30520c();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo30513a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest iVar) {
        return m30659b(str, existingPeriodicWorkPolicy, iVar).mo30520c();
    }

    /* renamed from: b */
    private WorkContinuationImpl m30659b(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest iVar) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new WorkContinuationImpl(this, str, existingWorkPolicy, Collections.singletonList(iVar));
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo30509a(@NonNull UUID uuid) {
        CancelWorkRunnable a = CancelWorkRunnable.m30609a(uuid, this);
        this.f8385f.mo30567b(a);
        return a.m30615a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo30514a(@NonNull String str) {
        CancelWorkRunnable a = CancelWorkRunnable.m30611a(str, this);
        this.f8385f.mo30567b(a);
        return a.m30615a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo30507b(@NonNull String str) {
        CancelWorkRunnable a = CancelWorkRunnable.m30610a(str, this, true);
        this.f8385f.mo30567b(a);
        return a.m30615a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo30508b() {
        CancelWorkRunnable b = CancelWorkRunnable.m30608b(this);
        this.f8385f.mo30567b(b);
        return b.m30615a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: d */
    public LiveData<Long> mo30499d() {
        return this.f8388i.m30552b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: e */
    public ListenableFuture<Long> mo30497e() {
        final SettableFuture e = SettableFuture.m30579e();
        final Preferences fVar = this.f8388i;
        this.f8385f.mo30567b(new Runnable() { // from class: androidx.work.impl.h.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.mo30581a((SettableFuture) Long.valueOf(fVar.m30555a()));
                } catch (Throwable th) {
                    e.mo30580a(th);
                }
            }
        });
        return e;
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public Operation mo30502c() {
        PruneWorkRunnable gVar = new PruneWorkRunnable(this);
        this.f8385f.mo30567b(gVar);
        return gVar.m30547a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public LiveData<WorkInfo> mo30503b(@NonNull UUID uuid) {
        return this.f8391l.m30643a(LiveDataUtils.m30560a(this.f8384e.mo30872d().mo30776c(Collections.singletonList(uuid.toString())), new Function<List<WorkSpec.C1140b>, WorkInfo>() { // from class: androidx.work.impl.h.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public WorkInfo mo30645a(List<WorkSpec.C1140b> list) {
                if (list == null || list.size() <= 0) {
                    return null;
                }
                return list.get(0).m30794a();
            }
        }, this.f8385f));
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public ListenableFuture<WorkInfo> mo30500c(@NonNull UUID uuid) {
        StatusRunnable<WorkInfo> a = StatusRunnable.m30544a(this, uuid);
        this.f8385f.mo30566c().execute(a);
        return a.m30543b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public LiveData<List<WorkInfo>> mo30501c(@NonNull String str) {
        return this.f8391l.m30643a(LiveDataUtils.m30560a(this.f8384e.mo30872d().mo30767i(str), WorkSpec.f8170r, this.f8385f));
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: d */
    public ListenableFuture<List<WorkInfo>> mo30498d(@NonNull String str) {
        StatusRunnable<List<WorkInfo>> a = StatusRunnable.m30546a(this, str);
        this.f8385f.mo30566c().execute(a);
        return a.m30543b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: e */
    public LiveData<List<WorkInfo>> mo30496e(@NonNull String str) {
        return this.f8391l.m30643a(LiveDataUtils.m30560a(this.f8384e.mo30872d().mo30765k(str), WorkSpec.f8170r, this.f8385f));
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: f */
    public ListenableFuture<List<WorkInfo>> mo30495f(@NonNull String str) {
        StatusRunnable<List<WorkInfo>> b = StatusRunnable.m30542b(this, str);
        this.f8385f.mo30566c().execute(b);
        return b.m30543b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public LiveData<List<WorkInfo>> m30658c(@NonNull List<String> list) {
        return this.f8391l.m30643a(LiveDataUtils.m30560a(this.f8384e.mo30872d().mo30776c(list), WorkSpec.f8170r, this.f8385f));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void m30655g(String str) {
        m30661a(str, (WorkerParameters.C1112a) null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30661a(String str, WorkerParameters.C1112a aVar) {
        this.f8385f.mo30567b(new StartWorkRunnable(this, str, aVar));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public void m30653h(String str) {
        this.f8385f.mo30567b(new StopWorkRunnable(this, str));
    }

    /* renamed from: n */
    public void m30647n() {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler.m30694a(m30656g());
        }
        m30654h().mo30872d().mo30778c();
        Schedulers.m30678a(m30652i(), m30654h(), m30651j());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: o */
    public void m30646o() {
        synchronized (f8381o) {
            this.f8389j = true;
            if (this.f8390k != null) {
                this.f8390k.finish();
                this.f8390k = null;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30665a(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f8381o) {
            this.f8390k = pendingResult;
            if (this.f8389j) {
                this.f8390k.finish();
                this.f8390k = null;
            }
        }
    }

    /* renamed from: a */
    private void m30663a(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1201a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<Scheduler> list, @NonNull Processor cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f8382c = applicationContext;
        this.f8383d = aVar;
        this.f8385f = aVar2;
        this.f8384e = workDatabase;
        this.f8386g = list;
        this.f8387h = cVar;
        this.f8388i = new Preferences(this.f8382c);
        this.f8389j = false;
        this.f8385f.mo30567b(new ForceStopRunnable(applicationContext, this));
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public List<Scheduler> m30664a(Context context) {
        return Arrays.asList(Schedulers.m30679a(context, this), new GreedyScheduler(context, this));
    }
}
