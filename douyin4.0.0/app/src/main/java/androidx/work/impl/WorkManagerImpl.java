package androidx.work.impl;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.p004a.p005a.p008c.Function;
import androidx.work.C1290R;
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
import androidx.work.WorkQuery;
import androidx.work.WorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.p067a.GreedyScheduler;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.LiveDataUtils;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.PruneWorkRunnable;
import androidx.work.impl.utils.RawQueries;
import androidx.work.impl.utils.StartWorkRunnable;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.p068a.SettableFuture;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import androidx.work.impl.utils.p069b.WorkManagerTaskExecutor;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.j */
/* loaded from: classes.dex */
public class WorkManagerImpl extends WorkManager {

    /* renamed from: a */
    public static final int f9858a = 22;

    /* renamed from: b */
    public static final int f9859b = 23;

    /* renamed from: l */
    private static WorkManagerImpl f9860l;

    /* renamed from: m */
    private static WorkManagerImpl f9861m;

    /* renamed from: n */
    private static final Object f9862n = new Object();

    /* renamed from: c */
    private Context f9863c;

    /* renamed from: d */
    private Configuration f9864d;

    /* renamed from: e */
    private WorkDatabase f9865e;

    /* renamed from: f */
    private AbstractC1391a f9866f;

    /* renamed from: g */
    private List<Scheduler> f9867g;

    /* renamed from: h */
    private Processor f9868h;

    /* renamed from: i */
    private PreferenceUtils f9869i;

    /* renamed from: j */
    private boolean f9870j;

    /* renamed from: k */
    private BroadcastReceiver.PendingResult f9871k;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public static void m34571a(@Nullable WorkManagerImpl jVar) {
        synchronized (f9862n) {
            f9860l = jVar;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Deprecated
    /* renamed from: f */
    public static WorkManagerImpl m34565f() {
        synchronized (f9862n) {
            if (f9860l != null) {
                return f9860l;
            }
            return f9861m;
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static WorkManagerImpl m34569b(@NonNull Context context) {
        WorkManagerImpl f;
        synchronized (f9862n) {
            f = m34565f();
            if (f == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Configuration.AbstractC1297b) {
                    m34568b(applicationContext, ((Configuration.AbstractC1297b) applicationContext).m34945a());
                    f = m34569b(applicationContext);
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            }
        }
        return f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: b */
    public static void m34568b(@NonNull Context context, @NonNull Configuration aVar) {
        synchronized (f9862n) {
            if (!(f9860l == null || f9861m == null)) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (f9860l == null) {
                Context applicationContext = context.getApplicationContext();
                if (f9861m == null) {
                    f9861m = new WorkManagerImpl(applicationContext, aVar, new WorkManagerTaskExecutor(aVar.m34964b()));
                }
                f9860l = f9861m;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(C1290R.bool.workmanager_test_configuration));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, boolean z) {
        this(context, aVar, aVar2, WorkDatabase.m34856a(context.getApplicationContext(), aVar2.mo34479b(), z));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        Logger.m34418a(new Logger.C1411a(aVar.m34960f()));
        List<Scheduler> a = m34573a(applicationContext, aVar, aVar2);
        m34572a(context, aVar, aVar2, workDatabase, a, new Processor(context, aVar, aVar2, workDatabase, a));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public WorkManagerImpl(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<Scheduler> list, @NonNull Processor dVar) {
        m34572a(context, aVar, aVar2, workDatabase, list, dVar);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public Context m34564g() {
        return this.f9863c;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public WorkDatabase m34562h() {
        return this.f9865e;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public Configuration m34560i() {
        return this.f9864d;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: j */
    public List<Scheduler> m34558j() {
        return this.f9867g;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: k */
    public Processor m34557k() {
        return this.f9868h;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: l */
    public AbstractC1391a m34556l() {
        return this.f9866f;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: m */
    public PreferenceUtils m34555m() {
        return this.f9869i;
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo34381a(@NonNull List<? extends WorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, list).mo34393c();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public WorkContinuation mo34374b(@NonNull List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, list);
        }
        throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public WorkContinuation mo34382a(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list) {
        if (!list.isEmpty()) {
            return new WorkContinuationImpl(this, str, existingWorkPolicy, list);
        }
        throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo34375b(@NonNull String str, @NonNull ExistingWorkPolicy existingWorkPolicy, @NonNull List<OneTimeWorkRequest> list) {
        return new WorkContinuationImpl(this, str, existingWorkPolicy, list).mo34393c();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo34384a(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest mVar) {
        return m34567b(str, existingPeriodicWorkPolicy, mVar).mo34393c();
    }

    /* renamed from: b */
    private WorkContinuationImpl m34567b(@NonNull String str, @NonNull ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, @NonNull PeriodicWorkRequest mVar) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new WorkContinuationImpl(this, str, existingWorkPolicy, Collections.singletonList(mVar));
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo34380a(@NonNull UUID uuid) {
        CancelWorkRunnable a = CancelWorkRunnable.m34520a(uuid, this);
        this.f9866f.mo34478b(a);
        return a.m34526a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public Operation mo34385a(@NonNull String str) {
        CancelWorkRunnable a = CancelWorkRunnable.m34522a(str, this);
        this.f9866f.mo34478b(a);
        return a.m34526a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo34377b(@NonNull String str) {
        CancelWorkRunnable a = CancelWorkRunnable.m34521a(str, this, true);
        this.f9866f.mo34478b(a);
        return a.m34526a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public Operation mo34379b() {
        CancelWorkRunnable b = CancelWorkRunnable.m34519b(this);
        this.f9866f.mo34478b(b);
        return b.m34526a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public PendingIntent mo34373b(@NonNull UUID uuid) {
        return PendingIntent.getService(this.f9863c, 0, SystemForegroundDispatcher.m34607a(this.f9863c, uuid.toString()), 134217728);
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: d */
    public LiveData<Long> mo34369d() {
        return this.f9869i.m34464b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: e */
    public ListenableFuture<Long> mo34366e() {
        final SettableFuture e = SettableFuture.m34490e();
        final PreferenceUtils fVar = this.f9869i;
        this.f9866f.mo34478b(new Runnable() { // from class: androidx.work.impl.j.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.mo34492a((SettableFuture) Long.valueOf(fVar.m34468a()));
                } catch (Throwable th) {
                    e.mo34491a(th);
                }
            }
        });
        return e;
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public Operation mo34372c() {
        PruneWorkRunnable gVar = new PruneWorkRunnable(this);
        this.f9866f.mo34478b(gVar);
        return gVar.m34460a();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public LiveData<WorkInfo> mo34370c(@NonNull UUID uuid) {
        return LiveDataUtils.m34472a(this.f9865e.mo34846d().mo34722c(Collections.singletonList(uuid.toString())), new Function<List<WorkSpec.C1326b>, WorkInfo>() { // from class: androidx.work.impl.j.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public WorkInfo mo34461a(List<WorkSpec.C1326b> list) {
                if (list == null || list.size() <= 0) {
                    return null;
                }
                return list.get(0).m34743a();
            }
        }, this.f9866f);
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: d */
    public ListenableFuture<WorkInfo> mo34367d(@NonNull UUID uuid) {
        StatusRunnable<WorkInfo> a = StatusRunnable.m34451a(this, uuid);
        this.f9866f.mo34479b().execute(a);
        return a.m34450b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: c */
    public LiveData<List<WorkInfo>> mo34371c(@NonNull String str) {
        return LiveDataUtils.m34472a(this.f9865e.mo34846d().mo34712i(str), WorkSpec.f9585s, this.f9866f);
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: d */
    public ListenableFuture<List<WorkInfo>> mo34368d(@NonNull String str) {
        StatusRunnable<List<WorkInfo>> a = StatusRunnable.m34453a(this, str);
        this.f9866f.mo34479b().execute(a);
        return a.m34450b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: e */
    public LiveData<List<WorkInfo>> mo34365e(@NonNull String str) {
        return LiveDataUtils.m34472a(this.f9865e.mo34846d().mo34710k(str), WorkSpec.f9585s, this.f9866f);
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: f */
    public ListenableFuture<List<WorkInfo>> mo34364f(@NonNull String str) {
        StatusRunnable<List<WorkInfo>> b = StatusRunnable.m34449b(this, str);
        this.f9866f.mo34479b().execute(b);
        return b.m34450b();
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: a */
    public LiveData<List<WorkInfo>> mo34387a(@NonNull WorkQuery sVar) {
        return LiveDataUtils.m34472a(this.f9865e.mo34833k().mo34768b(RawQueries.m34459a(sVar)), WorkSpec.f9585s, this.f9866f);
    }

    @Override // androidx.work.WorkManager
    @NonNull
    /* renamed from: b */
    public ListenableFuture<List<WorkInfo>> mo34378b(@NonNull WorkQuery sVar) {
        StatusRunnable<List<WorkInfo>> a = StatusRunnable.m34454a(this, sVar);
        this.f9866f.mo34479b().execute(a);
        return a.m34450b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public LiveData<List<WorkInfo>> m34566c(@NonNull List<String> list) {
        return LiveDataUtils.m34472a(this.f9865e.mo34846d().mo34722c(list), WorkSpec.f9585s, this.f9866f);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: g */
    public void m34563g(@NonNull String str) {
        m34570a(str, (WorkerParameters.C1295a) null);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34570a(@NonNull String str, @Nullable WorkerParameters.C1295a aVar) {
        this.f9866f.mo34478b(new StartWorkRunnable(this, str, aVar));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: h */
    public void m34561h(@NonNull String str) {
        this.f9866f.mo34478b(new StopWorkRunnable(this, str, false));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: i */
    public void m34559i(@NonNull String str) {
        this.f9866f.mo34478b(new StopWorkRunnable(this, str, true));
    }

    /* renamed from: n */
    public void m34554n() {
        if (Build.VERSION.SDK_INT >= 23) {
            SystemJobScheduler.m34638a(m34564g());
        }
        m34562h().mo34846d().mo34724c();
        Schedulers.m34614a(m34560i(), m34562h(), m34558j());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: o */
    public void m34553o() {
        synchronized (f9862n) {
            this.f9870j = true;
            if (this.f9871k != null) {
                this.f9871k.finish();
                this.f9871k = null;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m34574a(@NonNull BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f9862n) {
            this.f9871k = pendingResult;
            if (this.f9870j) {
                this.f9871k.finish();
                this.f9871k = null;
            }
        }
    }

    /* renamed from: a */
    private void m34572a(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull WorkDatabase workDatabase, @NonNull List<Scheduler> list, @NonNull Processor dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f9863c = applicationContext;
        this.f9864d = aVar;
        this.f9866f = aVar2;
        this.f9865e = workDatabase;
        this.f9867g = list;
        this.f9868h = dVar;
        this.f9869i = new PreferenceUtils(workDatabase);
        this.f9870j = false;
        if (Build.VERSION.SDK_INT < 24 || !applicationContext.isDeviceProtectedStorage()) {
            this.f9866f.mo34478b(new ForceStopRunnable(applicationContext, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public List<Scheduler> m34573a(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2) {
        return Arrays.asList(Schedulers.m34615a(context, this), new GreedyScheduler(context, aVar, aVar2, this));
    }
}
