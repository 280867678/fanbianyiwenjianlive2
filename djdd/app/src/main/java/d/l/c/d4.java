package d.l.c;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.push.service.XMJobService;
import d.l.a.a.a.c;
import d.l.c.b4;

@TargetApi(21)
/* loaded from: classes.dex */
public class d4 implements b4.a {

    /* renamed from: a  reason: collision with root package name */
    Context f10143a;

    /* renamed from: b  reason: collision with root package name */
    JobScheduler f10144b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f10145c = false;

    d4(Context context) {
        this.f10143a = context;
        this.f10144b = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // d.l.c.b4.a
    /* renamed from: a */
    public void mo5679a() {
        this.f10145c = false;
        this.f10144b.cancel(1);
    }

    void a(long j2) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f10143a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j2);
        builder.setOverrideDeadline(j2);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        JobInfo build = builder.build();
        c.c("schedule Job = " + build.getId() + " in " + j2);
        this.f10144b.schedule(builder.build());
    }

    @Override // d.l.c.b4.a
    public void a(boolean z) {
        if (z || this.f10145c) {
            long b2 = y4.b();
            if (z) {
                mo5679a();
                b2 -= SystemClock.elapsedRealtime() % b2;
            }
            this.f10145c = true;
            a(b2);
        }
    }

    @Override // d.l.c.b4.a
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo5679a() {
        return this.f10145c;
    }
}
