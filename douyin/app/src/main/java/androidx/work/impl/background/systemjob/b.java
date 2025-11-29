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
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.e;
import androidx.work.impl.n.i;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.c;
import androidx.work.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: SystemJobScheduler.java */
@RequiresApi(23)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements e {
    private static final String s0 = j.a("SystemJobScheduler");
    private final Context o0;
    private final JobScheduler p0;
    private final androidx.work.impl.j q0;
    private final a r0;

    public b(@NonNull Context context, @NonNull androidx.work.impl.j jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new a(context));
    }

    public static void b(@NonNull Context context) {
        List<JobInfo> a2;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (a2 = a(context, jobScheduler)) == null || a2.isEmpty())) {
            for (JobInfo jobInfo : a2) {
                if (a(jobInfo) == null) {
                    a(jobScheduler, jobInfo.getId());
                }
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // androidx.work.impl.e
    public void a(@NonNull r... rVarArr) {
        int i;
        List<Integer> a2;
        int i2;
        WorkDatabase k = this.q0.k();
        c cVar = new c(k);
        for (r rVar : rVarArr) {
            k.beginTransaction();
            try {
                r g = k.g().g(rVar.f2308a);
                if (g == null) {
                    j.a().e(s0, "Skipping scheduling " + rVar.f2308a + " because it's no longer in the DB", new Throwable[0]);
                    k.setTransactionSuccessful();
                } else if (g.f2309b != WorkInfo.State.ENQUEUED) {
                    j.a().e(s0, "Skipping scheduling " + rVar.f2308a + " because it is no longer enqueued", new Throwable[0]);
                    k.setTransactionSuccessful();
                } else {
                    i a3 = k.d().a(rVar.f2308a);
                    if (a3 != null) {
                        i = a3.f2288b;
                    } else {
                        i = cVar.a(this.q0.g().e(), this.q0.g().c());
                    }
                    if (a3 == null) {
                        this.q0.k().d().a(new i(rVar.f2308a, i));
                    }
                    a(rVar, i);
                    if (Build.VERSION.SDK_INT == 23 && (a2 = a(this.o0, this.p0, rVar.f2308a)) != null) {
                        int indexOf = a2.indexOf(Integer.valueOf(i));
                        if (indexOf >= 0) {
                            a2.remove(indexOf);
                        }
                        if (!a2.isEmpty()) {
                            i2 = a2.get(0).intValue();
                        } else {
                            i2 = cVar.a(this.q0.g().e(), this.q0.g().c());
                        }
                        a(rVar, i2);
                    }
                    k.setTransactionSuccessful();
                }
                k.endTransaction();
            } catch (Throwable th) {
                k.endTransaction();
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.e
    public boolean a() {
        return true;
    }

    @VisibleForTesting
    public b(Context context, androidx.work.impl.j jVar, JobScheduler jobScheduler, a aVar) {
        this.o0 = context;
        this.q0 = jVar;
        this.p0 = jobScheduler;
        this.r0 = aVar;
    }

    @VisibleForTesting
    public void a(r rVar, int i) {
        JobInfo a2 = this.r0.a(rVar, i);
        j.a().a(s0, String.format("Scheduling work ID %s Job ID %s", rVar.f2308a, Integer.valueOf(i)), new Throwable[0]);
        try {
            this.p0.schedule(a2);
        } catch (IllegalStateException e) {
            List<JobInfo> a3 = a(this.o0, this.p0);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(a3 != null ? a3.size() : 0), Integer.valueOf(this.q0.k().g().c().size()), Integer.valueOf(this.q0.g().d()));
            j.a().b(s0, format, new Throwable[0]);
            throw new IllegalStateException(format, e);
        } catch (Throwable th) {
            j.a().b(s0, String.format("Unable to schedule %s", rVar), th);
        }
    }

    @Override // androidx.work.impl.e
    public void a(@NonNull String str) {
        List<Integer> a2 = a(this.o0, this.p0, str);
        if (!(a2 == null || a2.isEmpty())) {
            for (Integer num : a2) {
                a(this.p0, num.intValue());
            }
            this.q0.k().d().b(str);
        }
    }

    private static void a(@NonNull JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            j.a().b(s0, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static void a(@NonNull Context context) {
        List<JobInfo> a2;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (!(jobScheduler == null || (a2 = a(context, jobScheduler)) == null || a2.isEmpty())) {
            for (JobInfo jobInfo : a2) {
                a(jobScheduler, jobInfo.getId());
            }
        }
    }

    @Nullable
    private static List<JobInfo> a(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            j.a().b(s0, "getAllPendingJobs() is not reliable on this device.", th);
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
    private static List<Integer> a(@NonNull Context context, @NonNull JobScheduler jobScheduler, @NonNull String str) {
        List<JobInfo> a2 = a(context, jobScheduler);
        if (a2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : a2) {
            if (str.equals(a(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    @Nullable
    private static String a(@NonNull JobInfo jobInfo) {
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
