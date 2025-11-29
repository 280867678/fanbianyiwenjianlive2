package com.xiaomi.push;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.SystemClock;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16911dx;
import com.xiaomi.push.service.XMJobService;

@TargetApi(21)
/* renamed from: com.xiaomi.push.dz */
/* loaded from: classes5.dex */
public class C16914dz implements C16911dx.AbstractC16912a {

    /* renamed from: a */
    Context f53118a;

    /* renamed from: b */
    JobScheduler f53119b;

    /* renamed from: c */
    private boolean f53120c = false;

    C16914dz(Context context) {
        this.f53118a = context;
        this.f53119b = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: a */
    public void mo20741a() {
        this.f53120c = false;
        this.f53119b.cancel(1);
    }

    /* renamed from: a */
    void m20740a(long j) {
        JobInfo.Builder builder = new JobInfo.Builder(1, new ComponentName(this.f53118a.getPackageName(), XMJobService.class.getName()));
        builder.setMinimumLatency(j);
        builder.setOverrideDeadline(j);
        builder.setRequiredNetworkType(1);
        builder.setPersisted(false);
        JobInfo build = builder.build();
        AbstractC16662c.m22015c("schedule Job = " + build.getId() + " in " + j);
        this.f53119b.schedule(builder.build());
    }

    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: a */
    public void mo20739a(boolean z) {
        if (z || this.f53120c) {
            long c = C16947ez.m20589c();
            if (z) {
                mo20741a();
                c -= SystemClock.elapsedRealtime() % c;
            }
            this.f53120c = true;
            m20740a(c);
        }
    }

    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: b */
    public boolean mo20738b() {
        return this.f53120c;
    }
}
