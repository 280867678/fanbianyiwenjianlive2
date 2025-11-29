package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p066b.SystemIdInfo;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.IdGenerator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@RequiresApi(23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.systemjob.b */
/* loaded from: classes.dex */
public class SystemJobScheduler implements Scheduler {

    /* renamed from: b */
    private static final String f9750b = Logger.m34417a("SystemJobScheduler");

    /* renamed from: c */
    private final Context f9751c;

    /* renamed from: d */
    private final JobScheduler f9752d;

    /* renamed from: e */
    private final WorkManagerImpl f9753e;

    /* renamed from: f */
    private final SystemJobInfoConverter f9754f;

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public boolean mo34619a() {
        return true;
    }

    public SystemJobScheduler(@NonNull Context context, @NonNull WorkManagerImpl jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new SystemJobInfoConverter(context));
    }

    @VisibleForTesting
    public SystemJobScheduler(Context context, WorkManagerImpl jVar, JobScheduler jobScheduler, SystemJobInfoConverter aVar) {
        this.f9751c = context;
        this.f9753e = jVar;
        this.f9752d = jobScheduler;
        this.f9754f = aVar;
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34617a(@NonNull WorkSpec... rVarArr) {
        List<Integer> a;
        int i;
        WorkDatabase h = this.f9753e.m34562h();
        IdGenerator cVar = new IdGenerator(h);
        for (WorkSpec rVar : rVarArr) {
            h.beginTransaction();
            try {
                WorkSpec b = h.mo34846d().mo34727b(rVar.f9587b);
                if (b == null) {
                    Logger.m34419a().mo34413d(f9750b, "Skipping scheduling " + rVar.f9587b + " because it's no longer in the DB", new Throwable[0]);
                    h.setTransactionSuccessful();
                    h.endTransaction();
                } else if (b.f9588c != WorkInfo.State.ENQUEUED) {
                    Logger.m34419a().mo34413d(f9750b, "Skipping scheduling " + rVar.f9587b + " because it is no longer enqueued", new Throwable[0]);
                    h.setTransactionSuccessful();
                    h.endTransaction();
                } else {
                    SystemIdInfo a2 = h.mo34840g().mo34764a(rVar.f9587b);
                    int a3 = a2 != null ? a2.f9564b : cVar.m34476a(this.f9753e.m34560i().m34959g(), this.f9753e.m34560i().m34958h());
                    if (a2 == null) {
                        this.f9753e.m34562h().mo34840g().mo34765a(new SystemIdInfo(rVar.f9587b, a3));
                    }
                    m34635a(rVar, a3);
                    if (Build.VERSION.SDK_INT == 23 && (a = m34636a(this.f9751c, this.f9752d, rVar.f9587b)) != null) {
                        int indexOf = a.indexOf(Integer.valueOf(a3));
                        if (indexOf >= 0) {
                            a.remove(indexOf);
                        }
                        if (!a.isEmpty()) {
                            i = a.get(0).intValue();
                        } else {
                            i = cVar.m34476a(this.f9753e.m34560i().m34959g(), this.f9753e.m34560i().m34958h());
                        }
                        m34635a(rVar, i);
                    }
                    h.setTransactionSuccessful();
                }
            } finally {
                h.endTransaction();
            }
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public void m34635a(WorkSpec rVar, int i) {
        JobInfo a = this.f9754f.m34641a(rVar, i);
        Logger.m34419a().mo34415b(f9750b, String.format("Scheduling work ID %s Job ID %s", rVar.f9587b, Integer.valueOf(i)), new Throwable[0]);
        try {
            this.f9752d.schedule(a);
        } catch (IllegalStateException e) {
            List<JobInfo> a2 = m34637a(this.f9751c, this.f9752d);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(a2 != null ? a2.size() : 0), Integer.valueOf(this.f9753e.m34562h().mo34846d().mo34719e().size()), Integer.valueOf(this.f9753e.m34560i().m34957i()));
            Logger.m34419a().mo34412e(f9750b, format, new Throwable[0]);
            throw new IllegalStateException(format, e);
        } catch (Throwable th) {
            Logger.m34419a().mo34412e(f9750b, String.format("Unable to schedule %s", rVar), th);
        }
    }

    @Override // androidx.work.impl.Scheduler
    /* renamed from: a */
    public void mo34618a(@NonNull String str) {
        List<Integer> a = m34636a(this.f9751c, this.f9752d, str);
        if (!(a == null || a.isEmpty())) {
            for (Integer num : a) {
                m34639a(this.f9752d, num.intValue());
            }
            this.f9753e.m34562h().mo34840g().mo34763b(str);
        }
    }

    /* renamed from: a */
    private static void m34639a(@NonNull JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            Logger.m34419a().mo34412e(f9750b, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    /* renamed from: a */
    public static void m34638a(@NonNull Context context) {
        List<JobInfo> a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (a = m34637a(context, jobScheduler)) == null || a.isEmpty())) {
            for (JobInfo jobInfo : a) {
                m34639a(jobScheduler, jobInfo.getId());
            }
        }
    }

    /* renamed from: b */
    public static void m34634b(@NonNull Context context) {
        List<JobInfo> a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (a = m34637a(context, jobScheduler)) == null || a.isEmpty())) {
            for (JobInfo jobInfo : a) {
                if (m34640a(jobInfo) == null) {
                    m34639a(jobScheduler, jobInfo.getId());
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    private static List<JobInfo> m34637a(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            Logger.m34419a().mo34412e(f9750b, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: a */
    private static List<Integer> m34636a(@NonNull Context context, @NonNull JobScheduler jobScheduler, @NonNull String str) {
        List<JobInfo> a = m34637a(context, jobScheduler);
        if (a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : a) {
            if (str.equals(m34640a(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: a */
    private static String m34640a(@NonNull JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }
}
