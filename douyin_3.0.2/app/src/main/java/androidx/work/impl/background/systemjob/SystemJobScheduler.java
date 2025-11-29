package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p064b.SystemIdInfo;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.utils.IdGenerator;
import java.util.List;
import java.util.Locale;

@RequiresApi(23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemjob.b */
/* loaded from: classes.dex */
public class SystemJobScheduler implements Scheduler {

    /* renamed from: b */
    private static final String f8331b = Logger.m30898a("SystemJobScheduler");

    /* renamed from: c */
    private final JobScheduler f8332c;

    /* renamed from: d */
    private final WorkManagerImpl f8333d;

    /* renamed from: e */
    private final IdGenerator f8334e;

    /* renamed from: f */
    private final SystemJobInfoConverter f8335f;

    public SystemJobScheduler(@NonNull Context context, @NonNull WorkManagerImpl hVar) {
        this(context, hVar, (JobScheduler) context.getSystemService("jobscheduler"), new SystemJobInfoConverter(context));
    }

    @VisibleForTesting
    public SystemJobScheduler(Context context, WorkManagerImpl hVar, JobScheduler jobScheduler, SystemJobInfoConverter aVar) {
        this.f8333d = hVar;
        this.f8332c = jobScheduler;
        this.f8334e = new IdGenerator(context);
        this.f8335f = aVar;
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30681a(WorkSpec... jVarArr) {
        WorkDatabase h = this.f8333d.m30654h();
        for (WorkSpec jVar : jVarArr) {
            h.beginTransaction();
            try {
                WorkSpec b = h.mo30872d().mo30781b(jVar.f8172b);
                if (b == null) {
                    Logger.m30900a().mo30894d(f8331b, "Skipping scheduling " + jVar.f8172b + " because it's no longer in the DB", new Throwable[0]);
                } else if (b.f8173c != WorkInfo.State.ENQUEUED) {
                    Logger.m30900a().mo30894d(f8331b, "Skipping scheduling " + jVar.f8172b + " because it is no longer enqueued", new Throwable[0]);
                } else {
                    SystemIdInfo a = h.mo30866g().mo30808a(jVar.f8172b);
                    if (a == null || m30695a(this.f8332c, jVar.f8172b) == null) {
                        int a2 = a != null ? a.f8158b : this.f8334e.m30564a(this.f8333d.m30652i().m30982d(), this.f8333d.m30652i().m30981e());
                        if (a == null) {
                            this.f8333d.m30654h().mo30866g().mo30809a(new SystemIdInfo(jVar.f8172b, a2));
                        }
                        m30693a(jVar, a2);
                        if (Build.VERSION.SDK_INT == 23) {
                            m30693a(jVar, this.f8334e.m30564a(this.f8333d.m30652i().m30982d(), this.f8333d.m30652i().m30981e()));
                        }
                        h.setTransactionSuccessful();
                    } else {
                        Logger.m30900a().mo30896b(f8331b, String.format("Skipping scheduling %s because JobScheduler is aware of it already.", jVar.f8172b), new Throwable[0]);
                    }
                }
                h.endTransaction();
            } finally {
                h.endTransaction();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m30693a(WorkSpec jVar, int i) {
        int i2;
        JobInfo a = this.f8335f.m30696a(jVar, i);
        Logger.m30900a().mo30896b(f8331b, String.format("Scheduling work ID %s Job ID %s", jVar.f8172b, Integer.valueOf(i)), new Throwable[0]);
        try {
            this.f8332c.schedule(a);
        } catch (IllegalStateException e) {
            List<JobInfo> allPendingJobs = this.f8332c.getAllPendingJobs();
            if (allPendingJobs != null) {
                i2 = 0;
                for (JobInfo jobInfo : allPendingJobs) {
                    if (jobInfo.getExtras().getString("EXTRA_WORK_SPEC_ID") != null) {
                        i2++;
                    }
                }
            } else {
                i2 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(i2), Integer.valueOf(this.f8333d.m30654h().mo30872d().mo30775d().size()), Integer.valueOf(this.f8333d.m30652i().m30980f()));
            Logger.m30900a().mo30893e(f8331b, format, new Throwable[0]);
            throw new IllegalStateException(format, e);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo30682a(@NonNull String str) {
        List<JobInfo> allPendingJobs = this.f8332c.getAllPendingJobs();
        if (allPendingJobs != null) {
            for (JobInfo jobInfo : allPendingJobs) {
                if (str.equals(jobInfo.getExtras().getString("EXTRA_WORK_SPEC_ID"))) {
                    this.f8333d.m30654h().mo30866g().mo30807b(str);
                    this.f8332c.cancel(jobInfo.getId());
                    if (Build.VERSION.SDK_INT != 23) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m30694a(@NonNull Context context) {
        List<JobInfo> allPendingJobs;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (allPendingJobs = jobScheduler.getAllPendingJobs()) == null)) {
            for (JobInfo jobInfo : allPendingJobs) {
                if (jobInfo.getExtras().containsKey("EXTRA_WORK_SPEC_ID")) {
                    jobScheduler.cancel(jobInfo.getId());
                }
            }
        }
    }

    /* renamed from: a */
    private static JobInfo m30695a(@NonNull JobScheduler jobScheduler, @NonNull String str) {
        List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
        if (allPendingJobs == null) {
            return null;
        }
        for (JobInfo jobInfo : allPendingJobs) {
            PersistableBundle extras = jobInfo.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID") && str.equals(extras.getString("EXTRA_WORK_SPEC_ID"))) {
                return jobInfo;
            }
        }
        return null;
    }
}
