package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkManagerImpl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RequiresApi(23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements ExecutionListener {

    /* renamed from: a */
    private static final String f9742a = Logger.m34417a("SystemJobService");

    /* renamed from: b */
    private WorkManagerImpl f9743b;

    /* renamed from: c */
    private final Map<String, JobParameters> f9744c = new HashMap();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            this.f9743b = WorkManagerImpl.m34569b(getApplicationContext());
            this.f9743b.m34557k().m34631a(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                Logger.m34419a().mo34413d(f9742a, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        WorkManagerImpl jVar = this.f9743b;
        if (jVar != null) {
            jVar.m34557k().m34626b(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        if (this.f9743b == null) {
            Logger.m34419a().mo34415b(f9742a, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String a = m34644a(jobParameters);
        if (TextUtils.isEmpty(a)) {
            Logger.m34419a().mo34412e(f9742a, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f9744c) {
            if (this.f9744c.containsKey(a)) {
                Logger.m34419a().mo34415b(f9742a, String.format("Job is already being executed by SystemJobService: %s", a), new Throwable[0]);
                return false;
            }
            Logger.m34419a().mo34415b(f9742a, String.format("onStartJob for %s", a), new Throwable[0]);
            this.f9744c.put(a, jobParameters);
            WorkerParameters.C1295a aVar = null;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar = new WorkerParameters.C1295a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f9441b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f9440a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    aVar.f9442c = jobParameters.getNetwork();
                }
            }
            this.f9743b.m34570a(a, aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        if (this.f9743b == null) {
            Logger.m34419a().mo34415b(f9742a, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String a = m34644a(jobParameters);
        if (TextUtils.isEmpty(a)) {
            Logger.m34419a().mo34412e(f9742a, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        Logger.m34419a().mo34415b(f9742a, String.format("onStopJob for %s", a), new Throwable[0]);
        synchronized (this.f9744c) {
            this.f9744c.remove(a);
        }
        this.f9743b.m34561h(a);
        return !this.f9743b.m34557k().m34622f(a);
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        JobParameters remove;
        Logger.m34419a().mo34415b(f9742a, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f9744c) {
            remove = this.f9744c.remove(str);
        }
        if (remove != null) {
            jobFinished(remove, z);
        }
    }

    @Nullable
    /* renamed from: a */
    private static String m34644a(@NonNull JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }
}
