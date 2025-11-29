package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.util.PriorityMapping;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* loaded from: classes.dex */
public class JobInfoScheduler implements WorkScheduler {

    /* renamed from: a */
    public final Context f13571a;

    /* renamed from: b */
    public final EventStore f13572b;

    /* renamed from: c */
    public final SchedulerConfig f13573c;

    public JobInfoScheduler(Context context, EventStore eventStore, SchedulerConfig schedulerConfig) {
        this.f13571a = context;
        this.f13572b = eventStore;
        this.f13573c = schedulerConfig;
    }

    @VisibleForTesting
    /* renamed from: a */
    public int m30975a(TransportContext transportContext) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f13571a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(transportContext.mo31046b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(PriorityMapping.m30821a(transportContext.mo31044d())).array());
        if (transportContext.mo31045c() != null) {
            adler32.update(transportContext.mo31045c());
        }
        return (int) adler32.getValue();
    }

    /* renamed from: a */
    public final boolean m30976a(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                return i3 >= i2;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkScheduler
    /* renamed from: a */
    public void mo30932a(TransportContext transportContext, int i) {
        ComponentName componentName = new ComponentName(this.f13571a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f13571a.getSystemService("jobscheduler");
        int a = m30975a(transportContext);
        if (m30976a(jobScheduler, a, i)) {
            Logging.m30997a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", transportContext);
            return;
        }
        long a2 = this.f13572b.mo30895a(transportContext);
        JobInfo.Builder a3 = this.f13573c.m30970a(new JobInfo.Builder(a, componentName), transportContext.mo31044d(), a2, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", transportContext.mo31046b());
        persistableBundle.putInt("priority", PriorityMapping.m30821a(transportContext.mo31044d()));
        if (transportContext.mo31045c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(transportContext.mo31045c(), 0));
        }
        a3.setExtras(persistableBundle);
        Logging.m30995a("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", transportContext, Integer.valueOf(a), Long.valueOf(this.f13573c.m30968a(transportContext.mo31044d(), a2, i)), Long.valueOf(a2), Integer.valueOf(i));
        jobScheduler.schedule(a3.build());
    }
}
