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
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16793an;
import com.xiaomi.push.C16911dx;

/* loaded from: classes5.dex */
public class XMJobService extends Service {

    /* renamed from: a */
    static Service f54463a;

    /* renamed from: b */
    private IBinder f54464b = null;

    @TargetApi(21)
    /* renamed from: com.xiaomi.push.service.XMJobService$a  reason: invalid class name */
    /* loaded from: classes5.dex */
    static class jobJobServiceC17100a extends JobService {

        /* renamed from: a */
        Binder f54465a;

        /* renamed from: b */
        private Handler f54466b;

        /* renamed from: com.xiaomi.push.service.XMJobService$a$a */
        /* loaded from: classes5.dex */
        private static class HandlerC17101a extends Handler {

            /* renamed from: a */
            JobService f54467a;

            HandlerC17101a(JobService jobService) {
                super(jobService.getMainLooper());
                this.f54467a = jobService;
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    JobParameters jobParameters = (JobParameters) message.obj;
                    AbstractC16662c.m22023a("Job finished " + jobParameters.getJobId());
                    this.f54467a.jobFinished(jobParameters, false);
                    if (jobParameters.getJobId() == 1) {
                        C16911dx.m20745a(false);
                    }
                }
            }
        }

        jobJobServiceC17100a(Service service) {
            this.f54465a = null;
            this.f54465a = (Binder) C16793an.m21382a((Object) this, "onBind", new Intent());
            C16793an.m21382a((Object) this, "attachBaseContext", service);
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            AbstractC16662c.m22023a("Job started " + jobParameters.getJobId());
            Intent intent = new Intent(this, XMPushService.class);
            intent.setAction("com.xiaomi.push.timer");
            intent.setPackage(getPackageName());
            startService(intent);
            if (this.f54466b == null) {
                this.f54466b = new HandlerC17101a(this);
            }
            Handler handler = this.f54466b;
            handler.sendMessage(Message.obtain(handler, 1, jobParameters));
            return true;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            AbstractC16662c.m22023a("Job stop " + jobParameters.getJobId());
            return false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder iBinder = this.f54464b;
        return iBinder != null ? iBinder : new Binder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 21) {
            this.f54464b = new jobJobServiceC17100a(this).f54465a;
        }
        f54463a = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f54463a = null;
    }
}
