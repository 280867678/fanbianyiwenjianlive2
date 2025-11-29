package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.a;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.b0;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {
    private static final String A0 = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS";
    public static final String B0 = "download_action";
    public static final String C0 = "foreground";
    public static final long D0 = 1000;
    private static final String E0 = "DownloadService";
    private static final boolean F0 = false;
    private static final HashMap<Class<? extends DownloadService>, d> G0 = new HashMap<>();
    public static final String w0 = "com.google.android.exoplayer.downloadService.action.INIT";
    public static final String x0 = "com.google.android.exoplayer.downloadService.action.ADD";
    private static final String y0 = "com.google.android.exoplayer.downloadService.action.RESTART";
    private static final String z0 = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS";
    private final c o0;
    @Nullable
    private final String p0;
    @StringRes
    private final int q0;
    private DownloadManager r0;
    private b s0;
    private int t0;
    private boolean u0;
    private boolean v0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements Runnable {
        private final int o0;
        private final long p0;
        private final Handler q0 = new Handler(Looper.getMainLooper());
        private boolean r0;
        private boolean s0;

        public c(int i, long j) {
            this.o0 = i;
            this.p0 = j;
        }

        public void a() {
            if (!this.s0) {
                d();
            }
        }

        public void b() {
            this.r0 = true;
            d();
        }

        public void c() {
            this.r0 = false;
            this.q0.removeCallbacks(this);
        }

        public void d() {
            DownloadManager.TaskState[] a2 = DownloadService.this.r0.a();
            DownloadService downloadService = DownloadService.this;
            downloadService.startForeground(this.o0, downloadService.a(a2));
            this.s0 = true;
            if (this.r0) {
                this.q0.removeCallbacks(this);
                this.q0.postDelayed(this, this.p0);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d implements a.d {

        /* renamed from: a  reason: collision with root package name */
        private final Context f5001a;

        /* renamed from: b  reason: collision with root package name */
        private final Requirements f5002b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final com.google.android.exoplayer2.scheduler.b f5003c;

        /* renamed from: d  reason: collision with root package name */
        private final Class<? extends DownloadService> f5004d;
        private final com.google.android.exoplayer2.scheduler.a e;

        public void a() {
            this.e.b();
        }

        public void b() {
            this.e.c();
            com.google.android.exoplayer2.scheduler.b bVar = this.f5003c;
            if (bVar != null) {
                bVar.cancel();
            }
        }

        private d(Context context, Requirements requirements, @Nullable com.google.android.exoplayer2.scheduler.b bVar, Class<? extends DownloadService> cls) {
            this.f5001a = context;
            this.f5002b = requirements;
            this.f5003c = bVar;
            this.f5004d = cls;
            this.e = new com.google.android.exoplayer2.scheduler.a(context, this, requirements);
        }

        @Override // com.google.android.exoplayer2.scheduler.a.d
        public void a(com.google.android.exoplayer2.scheduler.a aVar) {
            a(DownloadService.z0);
            com.google.android.exoplayer2.scheduler.b bVar = this.f5003c;
            if (bVar != null) {
                bVar.cancel();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.a.d
        public void b(com.google.android.exoplayer2.scheduler.a aVar) {
            a(DownloadService.A0);
            if (this.f5003c != null) {
                if (!this.f5003c.a(this.f5002b, this.f5001a.getPackageName(), DownloadService.y0)) {
                    Log.e(DownloadService.E0, "Scheduling downloads failed.");
                }
            }
        }

        private void a(String str) {
            b0.a(this.f5001a, new Intent(this.f5001a, this.f5004d).setAction(str).putExtra(DownloadService.C0, true));
        }
    }

    protected DownloadService(int i) {
        this(i, 1000L);
    }

    private void a(String str) {
    }

    private void e() {
        d remove;
        if (this.r0.b() <= 0 && (remove = G0.remove(DownloadService.class)) != null) {
            remove.b();
            a("stopped watching requirements");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.o0.c();
        if (this.u0 && b0.f5637a >= 26) {
            this.o0.a();
        }
        if (b0.f5637a >= 28 || !this.v0) {
            boolean stopSelfResult = stopSelfResult(this.t0);
            a("stopSelf(" + this.t0 + ") result: " + stopSelfResult);
            return;
        }
        stopSelf();
        a("stopSelf()");
    }

    protected abstract Notification a(DownloadManager.TaskState[] taskStateArr);

    protected abstract DownloadManager a();

    protected void a(DownloadManager.TaskState taskState) {
    }

    @Nullable
    protected abstract com.google.android.exoplayer2.scheduler.b c();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        a("onCreate");
        String str = this.p0;
        if (str != null) {
            NotificationUtil.a(this, str, this.q0, 2);
        }
        this.r0 = a();
        this.s0 = new b();
        this.r0.a(this.s0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        a("onDestroy");
        this.o0.c();
        this.r0.b(this.s0);
        e();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        if (r2.equals(com.google.android.exoplayer2.offline.DownloadService.w0) != false) goto L_0x0082;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onStartCommand(android.content.Intent r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        a("onTaskRemoved rootIntent: " + intent);
        this.v0 = true;
    }

    protected DownloadService(int i, long j) {
        this(i, j, null, 0);
    }

    public static Intent a(Context context, Class<? extends DownloadService> cls, com.google.android.exoplayer2.offline.b bVar, boolean z) {
        return new Intent(context, cls).setAction(x0).putExtra(B0, bVar.a()).putExtra(C0, z);
    }

    public static void b(Context context, Class<? extends DownloadService> cls, com.google.android.exoplayer2.offline.b bVar, boolean z) {
        Intent a2 = a(context, cls, bVar, z);
        if (z) {
            b0.a(context, a2);
        } else {
            context.startService(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.r0.b() != 0 && G0.get(DownloadService.class) == null) {
            d dVar = new d(this, b(), c(), DownloadService.class);
            G0.put(DownloadService.class, dVar);
            dVar.a();
            a("started watching requirements");
        }
    }

    protected DownloadService(int i, long j, @Nullable String str, @StringRes int i2) {
        this.o0 = new c(i, j);
        this.p0 = str;
        this.q0 = i2;
    }

    /* loaded from: classes.dex */
    private final class b implements DownloadManager.d {
        private b() {
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.d
        public void a(DownloadManager downloadManager, DownloadManager.TaskState taskState) {
            DownloadService.this.a(taskState);
            if (taskState.f4998c == 1) {
                DownloadService.this.o0.b();
            } else {
                DownloadService.this.o0.d();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.d
        public void b(DownloadManager downloadManager) {
            DownloadService.this.d();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.d
        public final void a(DownloadManager downloadManager) {
            DownloadService.this.f();
        }
    }

    public static void b(Context context, Class<? extends DownloadService> cls) {
        b0.a(context, new Intent(context, cls).setAction(w0).putExtra(C0, true));
    }

    public static void a(Context context, Class<? extends DownloadService> cls) {
        context.startService(new Intent(context, cls).setAction(w0));
    }

    protected Requirements b() {
        return new Requirements(1, false, false);
    }
}
