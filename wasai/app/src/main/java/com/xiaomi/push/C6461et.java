package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6458er;
import com.xiaomi.push.service.XMJobService;

@TargetApi(21)
/* renamed from: com.xiaomi.push.et */
/* loaded from: classes2.dex */
public class C6461et implements C6458er.AbstractC6459a {

    /* renamed from: a */
    JobScheduler f24463a;

    /* renamed from: a */
    Context f24464a;

    /* renamed from: a */
    private boolean f24465a = false;

    C6461et(Context context) {
        this.f24464a = context;
        this.f24463a = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a */
    public void mo26335a() {
        this.f24465a = false;
        this.f24463a.cancel(1);
    }

    /* renamed from: a */
    void m1985a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f24464a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        JobInfo build = builder.build();
        AbstractC6188c.m3165c("schedule Job = " + build.getId() + " in " + j);
        this.f24463a.schedule(builder.build());
    }

    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a */
    public void mo1984a(boolean z) {
        if (z || this.f24465a) {
            long b = C6492fr.m1841b();
            if (z) {
                mo26335a();
                b -= SystemClock.elapsedRealtime() % b;
            }
            this.f24465a = true;
            m1985a(b);
        }
    }

    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26335a() {
        return this.f24465a;
    }
}
