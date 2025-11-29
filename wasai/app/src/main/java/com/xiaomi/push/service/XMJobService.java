package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6340bh;
import com.xiaomi.push.C6458er;

/* loaded from: classes2.dex */
public class XMJobService extends Service {

    /* renamed from: a */
    static Service f25766a;

    /* renamed from: a */
    private IBinder f25767a = null;

    @TargetApi(21)
    /* renamed from: com.xiaomi.push.service.XMJobService$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    static class jobJobServiceC6622a extends JobService {

        /* renamed from: a */
        Binder f25768a;

        /* renamed from: a */
        private Handler f25769a;

        /* renamed from: com.xiaomi.push.service.XMJobService$a$a */
        /* loaded from: classes2.dex */
        private static class HandlerC6623a extends Handler {

            /* renamed from: a */
            JobService f25770a;

            HandlerC6623a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f25770a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    JobParameters jobParameters = (JobParameters) message.obj;
                    AbstractC6188c.m3173a("Job finished " + jobParameters.getJobId());
                    this.f25770a.jobFinished(jobParameters, false);
                    if (jobParameters.getJobId() == 1) {
                        C6458er.m1989a(false);
                    }
                }
            }
        }

        jobJobServiceC6622a(Service service) {
            this.f25768a = null;
            this.f25768a = (Binder) C6340bh.m2549a((Object) this, "onBind", new Intent());
            C6340bh.m2549a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            AbstractC6188c.m3173a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f25769a == null) {
                this.f25769a = new HandlerC6623a(this);
            }
            Handler handler = this.f25769a;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            AbstractC6188c.m3173a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f25767a;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f25767a = new jobJobServiceC6622a(this).f25768a;
        }
        f25766a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f25766a = null;
    }
}
