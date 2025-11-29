package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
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
    private static final String f8323a = Logger.m30898a("SystemJobService");

    /* renamed from: b */
    private WorkManagerImpl f8324b;

    /* renamed from: c */
    private final Map<String, JobParameters> f8325c = new HashMap();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f8324b = WorkManagerImpl.m30657f();
        WorkManagerImpl hVar = this.f8324b;
        if (hVar != null) {
            hVar.m30650k().m30691a(this);
        } else if (Application.class.equals(getApplication().getClass())) {
            Logger.m30900a().mo30894d(f8323a, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        } else {
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        WorkManagerImpl hVar = this.f8324b;
        if (hVar != null) {
            hVar.m30650k().m30687b(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f8324b == null) {
            Logger.m30900a().mo30896b(f8323a, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String string = jobParameters.getExtras().getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            Logger.m30900a().mo30893e(f8323a, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f8325c) {
            if (this.f8325c.containsKey(string)) {
                Logger.m30900a().mo30896b(f8323a, String.format("Job is already being executed by SystemJobService: %s", string), new Throwable[0]);
                return false;
            }
            Logger.m30900a().mo30896b(f8323a, String.format("onStartJob for %s", string), new Throwable[0]);
            this.f8325c.put(string, jobParameters);
            WorkerParameters.C1112a aVar = null;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar = new WorkerParameters.C1112a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f8050b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f8049a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    aVar.f8051c = jobParameters.getNetwork();
                }
            }
            this.f8324b.m30661a(string, aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f8324b == null) {
            Logger.m30900a().mo30896b(f8323a, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String string = jobParameters.getExtras().getString("EXTRA_WORK_SPEC_ID");
        if (TextUtils.isEmpty(string)) {
            Logger.m30900a().mo30893e(f8323a, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        Logger.m30900a().mo30896b(f8323a, String.format("onStopJob for %s", string), new Throwable[0]);
        synchronized (this.f8325c) {
            this.f8325c.remove(string);
        }
        this.f8324b.m30653h(string);
        return !this.f8324b.m30650k().m30684d(string);
    }

    @Override // androidx.work.impl.ExecutionListener
    /* renamed from: a */
    public void mo30688a(@NonNull String str, boolean z) {
        JobParameters remove;
        Logger.m30900a().mo30896b(f8323a, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f8325c) {
            remove = this.f8325c.remove(str);
        }
        if (remove != null) {
            jobFinished(remove, z);
        }
    }
}
