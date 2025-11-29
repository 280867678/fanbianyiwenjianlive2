package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.efs.sdk.memoryinfo.d */
/* loaded from: classes.dex */
public final class C4156d implements UMMemoryMonitorApi {

    /* renamed from: A */
    private boolean f15375A;

    /* renamed from: u */
    private boolean f15376u;

    /* renamed from: v */
    private boolean f15377v = true;

    /* renamed from: w */
    private C4150b f15378w;

    /* renamed from: x */
    private WeakReference<Activity> f15379x;

    /* renamed from: y */
    private boolean f15380y;

    /* renamed from: z */
    private int f15381z;

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final String getCurrentActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f15379x;
        return (weakReference == null || (activity = weakReference.get()) == null) ? "" : activity.getClass().getName();
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isEnable() {
        C4150b c4150b;
        return this.f15377v && (c4150b = this.f15378w) != null && c4150b.f15352b;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isForeground() {
        return this.f15380y;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityResumed(Activity activity) {
        if (!this.f15377v) {
            return;
        }
        this.f15379x = new WeakReference<>(activity);
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStarted(Activity activity) {
        if (this.f15377v && activity != null) {
            if (this.f15375A) {
                this.f15375A = false;
                return;
            }
            int i = this.f15381z + 1;
            this.f15381z = i;
            if (i != 1) {
                return;
            }
            this.f15380y = true;
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStopped(Activity activity) {
        if (this.f15377v && activity != null) {
            if (activity.isChangingConfigurations()) {
                this.f15375A = true;
                return;
            }
            int i = this.f15381z - 1;
            this.f15381z = i;
            if (i != 0) {
                return;
            }
            this.f15380y = false;
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void setEnable(boolean z) {
        this.f15377v = z;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void start(Context context, EfsReporter efsReporter) {
        if ((this.f15377v || IntegrationTestingUtil.isIntegrationTestingInPeriod()) && !this.f15376u) {
            this.f15376u = true;
            final C4150b c4150b = new C4150b(context, efsReporter);
            this.f15378w = c4150b;
            c4150b.f15351a.getAllSdkConfig(new String[]{"apm_memperf_sampling_rate", "apm_memperf_collect_interval", "apm_memperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.efs.sdk.memoryinfo.b.1
                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    Object obj;
                    boolean z;
                    Object obj2;
                    Object obj3;
                    try {
                        if (c4150b.f15352b || (obj = map.get("apm_memperf_sampling_rate")) == null) {
                            return;
                        }
                        int parseInt = Integer.parseInt(obj.toString());
                        if (parseInt == 0 || (parseInt != 100 && new Random().nextInt(100) > parseInt)) {
                            z = false;
                            if ((z && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) || (obj2 = map.get("apm_memperf_collect_interval")) == null || (obj3 = map.get("apm_memperf_collect_max_period_sec")) == null) {
                                return;
                            }
                            final int parseInt2 = Integer.parseInt(obj2.toString());
                            final int parseInt3 = Integer.parseInt(obj3.toString());
                            final HandlerThread handlerThread = new HandlerThread("mem-info");
                            handlerThread.start();
                            final Handler handler = new Handler(handlerThread.getLooper()) { // from class: com.efs.sdk.memoryinfo.b.1.1
                                {
                                    C41511.this = this;
                                }

                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    super.handleMessage(message);
                                    if (message.what == 1) {
                                        try {
                                            handlerThread.quit();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                }
                            };
                            handler.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.1.2
                                {
                                    C41511.this = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        String uuid = UUID.randomUUID().toString();
                                        int myPid = Process.myPid();
                                        final String lowerCase = UMUtils.MD5(myPid + uuid).toLowerCase();
                                        final C4150b c4150b2 = c4150b;
                                        final Handler handler2 = handler;
                                        final int i = parseInt2;
                                        final int i2 = parseInt3;
                                        final C4157e c4157e = new C4157e(c4150b2.mContext, c4150b2.f15351a);
                                        final long elapsedRealtime = SystemClock.elapsedRealtime();
                                        handler2.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (SystemClock.elapsedRealtime() - elapsedRealtime > i2 * IjkMediaCodecInfo.RANK_MAX) {
                                                    handler2.sendEmptyMessage(1);
                                                    return;
                                                }
                                                try {
                                                    C4150b.m12489a(c4150b2, c4157e, lowerCase);
                                                } catch (Throwable th) {
                                                    C4159f.m12481a("collect ", th);
                                                }
                                                handler2.postDelayed(this, i * IjkMediaCodecInfo.RANK_MAX);
                                            }
                                        });
                                    } catch (Throwable unused) {
                                        handler.sendEmptyMessage(1);
                                    }
                                }
                            });
                            c4150b.f15352b = true;
                        }
                        z = true;
                        if (z) {
                        }
                        final int parseInt22 = Integer.parseInt(obj2.toString());
                        final int parseInt32 = Integer.parseInt(obj3.toString());
                        final HandlerThread handlerThread2 = new HandlerThread("mem-info");
                        handlerThread2.start();
                        final Handler handler2 = new Handler(handlerThread2.getLooper()) { // from class: com.efs.sdk.memoryinfo.b.1.1
                            {
                                C41511.this = this;
                            }

                            @Override // android.os.Handler
                            public final void handleMessage(Message message) {
                                super.handleMessage(message);
                                if (message.what == 1) {
                                    try {
                                        handlerThread2.quit();
                                    } catch (Throwable unused) {
                                    }
                                }
                            }
                        };
                        handler2.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.1.2
                            {
                                C41511.this = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    String uuid = UUID.randomUUID().toString();
                                    int myPid = Process.myPid();
                                    final String lowerCase = UMUtils.MD5(myPid + uuid).toLowerCase();
                                    final C4150b c4150b2 = c4150b;
                                    final Handler handler22 = handler2;
                                    final int i = parseInt22;
                                    final int i2 = parseInt32;
                                    final C4157e c4157e = new C4157e(c4150b2.mContext, c4150b2.f15351a);
                                    final long elapsedRealtime = SystemClock.elapsedRealtime();
                                    handler22.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (SystemClock.elapsedRealtime() - elapsedRealtime > i2 * IjkMediaCodecInfo.RANK_MAX) {
                                                handler22.sendEmptyMessage(1);
                                                return;
                                            }
                                            try {
                                                C4150b.m12489a(c4150b2, c4157e, lowerCase);
                                            } catch (Throwable th) {
                                                C4159f.m12481a("collect ", th);
                                            }
                                            handler22.postDelayed(this, i * IjkMediaCodecInfo.RANK_MAX);
                                        }
                                    });
                                } catch (Throwable unused) {
                                    handler2.sendEmptyMessage(1);
                                }
                            }
                        });
                        c4150b.f15352b = true;
                    } catch (Throwable th) {
                        C4159f.m12481a("collect ", th);
                    }
                }
            });
        }
    }
}
