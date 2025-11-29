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
import androidx.work.WorkerParameters;
import androidx.work.impl.b;
import androidx.work.j;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RequiresApi(23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements b {
    private static final String q0 = j.a("SystemJobService");
    private androidx.work.impl.j o0;
    private final Map<String, JobParameters> p0 = new HashMap();

    @Override // androidx.work.impl.b
    public void a(@NonNull String str, boolean z) {
        JobParameters remove;
        j.a().a(q0, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.p0) {
            remove = this.p0.remove(str);
        }
        if (remove != null) {
            jobFinished(remove, z);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            this.o0 = androidx.work.impl.j.a(getApplicationContext());
            this.o0.i().a(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                j.a().e(q0, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        androidx.work.impl.j jVar = this.o0;
        if (jVar != null) {
            jVar.i().b(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters jobParameters) {
        if (this.o0 == null) {
            j.a().a(q0, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String a2 = a(jobParameters);
        if (TextUtils.isEmpty(a2)) {
            j.a().b(q0, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.p0) {
            if (this.p0.containsKey(a2)) {
                j.a().a(q0, String.format("Job is already being executed by SystemJobService: %s", a2), new Throwable[0]);
                return false;
            }
            j.a().a(q0, String.format("onStartJob for %s", a2), new Throwable[0]);
            this.p0.put(a2, jobParameters);
            WorkerParameters.a aVar = null;
            if (Build.VERSION.SDK_INT >= 24) {
                aVar = new WorkerParameters.a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    aVar.f2162b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    aVar.f2161a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    aVar.f2163c = jobParameters.getNetwork();
                }
            }
            this.o0.a(a2, aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters jobParameters) {
        if (this.o0 == null) {
            j.a().a(q0, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String a2 = a(jobParameters);
        if (TextUtils.isEmpty(a2)) {
            j.a().b(q0, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        j.a().a(q0, String.format("onStopJob for %s", a2), new Throwable[0]);
        synchronized (this.p0) {
            this.p0.remove(a2);
        }
        this.o0.i(a2);
        return !this.o0.i().b(a2);
    }

    @Nullable
    private static String a(@NonNull JobParameters jobParameters) {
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
