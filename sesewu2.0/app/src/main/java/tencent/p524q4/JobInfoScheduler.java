package tencent.p524q4;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;
import tencent.p214g4.EnumC2096b;
import tencent.p307j4.TransportContext;
import tencent.p524q4.SchedulerConfig;
import tencent.p555r4.EventStore;
import tencent.p648u4.PriorityMapping;
import tencent.p676v1.C5708a;

/* renamed from: tencent.q4.r */
/* loaded from: classes.dex */
public class JobInfoScheduler implements WorkScheduler {

    /* renamed from: a */
    public final Context f17701a;

    /* renamed from: b */
    public final EventStore f17702b;

    /* renamed from: c */
    public final SchedulerConfig f17703c;

    public JobInfoScheduler(Context context, EventStore a0Var, SchedulerConfig sVar) {
        this.f17701a = context;
        this.f17702b = a0Var;
        this.f17703c = sVar;
    }

    @Override // tencent.p524q4.WorkScheduler
    /* renamed from: a */
    public void mo4722a(TransportContext pVar, int i) {
        mo4721b(pVar, i, false);
    }

    @Override // tencent.p524q4.WorkScheduler
    /* renamed from: b */
    public void mo4721b(TransportContext pVar, int i, boolean z) {
        boolean z2;
        ComponentName componentName = new ComponentName(this.f17701a, JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f17701a.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(this.f17701a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.mo7839b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(PriorityMapping.m3129a(pVar.mo7837d())).array());
        if (pVar.mo7838c() != null) {
            adler32.update(pVar.mo7838c());
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        z2 = true;
                    }
                }
            }
            z2 = false;
            if (z2) {
                C5708a.m2921M("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
                return;
            }
        }
        long K = this.f17702b.mo4436K(pVar);
        SchedulerConfig sVar = this.f17703c;
        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
        EnumC2096b d = pVar.mo7837d();
        builder.setMinimumLatency(sVar.m4732b(d, K, i));
        Set<SchedulerConfig.EnumC4475b> c = sVar.mo4731c().get(d).mo4728c();
        if (c.contains(SchedulerConfig.EnumC4475b.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (c.contains(SchedulerConfig.EnumC4475b.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (c.contains(SchedulerConfig.EnumC4475b.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", pVar.mo7839b());
        persistableBundle.putInt("priority", PriorityMapping.m3129a(pVar.mo7837d()));
        if (pVar.mo7838c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.mo7838c(), 0));
        }
        builder.setExtras(persistableBundle);
        C5708a.m2920N("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(value), Long.valueOf(this.f17703c.m4732b(pVar.mo7837d(), K, i)), Long.valueOf(K), Integer.valueOf(i));
        jobScheduler.schedule(builder.build());
    }
}
