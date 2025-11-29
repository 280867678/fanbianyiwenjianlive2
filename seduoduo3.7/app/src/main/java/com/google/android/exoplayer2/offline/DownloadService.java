package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* renamed from: a */
    public static final HashMap<Class<? extends DownloadService>, DownloadManagerHelper> f16425a = new HashMap<>();
    @Nullable

    /* renamed from: b */
    public final ForegroundNotificationUpdater f16426b;
    @Nullable

    /* renamed from: c */
    public final String f16427c;
    @StringRes

    /* renamed from: d */
    public final int f16428d;
    @StringRes

    /* renamed from: e */
    public final int f16429e;

    /* renamed from: f */
    public DownloadManager f16430f;

    /* renamed from: g */
    public int f16431g;

    /* renamed from: h */
    public boolean f16432h;

    /* renamed from: i */
    public boolean f16433i;

    /* renamed from: j */
    public boolean f16434j;

    /* renamed from: k */
    public boolean f16435k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DownloadManagerHelper implements DownloadManager.Listener {

        /* renamed from: a */
        public final Context f16436a;

        /* renamed from: b */
        public final DownloadManager f16437b;

        /* renamed from: c */
        public final boolean f16438c;
        @Nullable

        /* renamed from: d */
        public final Scheduler f16439d;

        /* renamed from: e */
        public final Class<? extends DownloadService> f16440e;
        @Nullable

        /* renamed from: f */
        public DownloadService f16441f;

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* renamed from: a */
        public /* synthetic */ void mo28343a(DownloadManager downloadManager, Requirements requirements, int i) {
            p013c.p017b.p018a.p019a.p038h.DownloadManager.m35952a(this, downloadManager, requirements, i);
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* renamed from: b */
        public /* synthetic */ void mo28338b(DownloadManager downloadManager, boolean z) {
            p013c.p017b.p018a.p019a.p038h.DownloadManager.m35951a(this, downloadManager, z);
        }

        /* renamed from: b */
        public void m28337b(DownloadService downloadService) {
            Assertions.m25710b(this.f16441f == downloadService);
            this.f16441f = null;
            if (this.f16439d != null && !this.f16437b.m28403f()) {
                this.f16439d.cancel();
            }
        }

        /* renamed from: c */
        public /* synthetic */ void m28335c(DownloadService downloadService) {
            downloadService.m28347b(this.f16437b.m28416a());
        }

        public DownloadManagerHelper(Context context, DownloadManager downloadManager, boolean z, @Nullable Scheduler scheduler, Class<? extends DownloadService> cls) {
            this.f16436a = context;
            this.f16437b = downloadManager;
            this.f16438c = z;
            this.f16439d = scheduler;
            this.f16440e = cls;
            downloadManager.m28414a(this);
            m28336c();
        }

        /* renamed from: a */
        public void m28340a(final DownloadService downloadService) {
            Assertions.m25710b(this.f16441f == null);
            this.f16441f = downloadService;
            if (this.f16437b.m28404e()) {
                Util.m25308b().postAtFrontOfQueue(new Runnable() { // from class: c.b.a.a.h.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        DownloadService.DownloadManagerHelper.this.m28335c(downloadService);
                    }
                });
            }
        }

        /* renamed from: c */
        public final void m28336c() {
            if (this.f16439d != null) {
                if (this.f16437b.m28403f()) {
                    String packageName = this.f16436a.getPackageName();
                    if (!this.f16439d.mo28275a(this.f16437b.m28406c(), packageName, "com.google.android.exoplayer.downloadService.action.RESTART")) {
                        Log.m25596b("DownloadService", "Scheduling downloads failed.");
                        return;
                    }
                    return;
                }
                this.f16439d.cancel();
            }
        }

        /* renamed from: b */
        public final boolean m28339b() {
            DownloadService downloadService = this.f16441f;
            return downloadService == null || downloadService.m28346c();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.Listener
        /* renamed from: a */
        public void mo28342a(DownloadManager downloadManager, boolean z) {
            if (!z && !downloadManager.m28407b() && m28339b()) {
                List<Download> a = downloadManager.m28416a();
                int i = 0;
                while (true) {
                    if (i >= a.size()) {
                        break;
                    } else if (a.get(i).f16353b == 0) {
                        m28344a();
                        break;
                    } else {
                        i++;
                    }
                }
            }
            m28336c();
        }

        /* renamed from: a */
        public final void m28344a() {
            if (this.f16438c) {
                Util.m25355a(this.f16436a, DownloadService.m28349b(this.f16436a, this.f16440e, "com.google.android.exoplayer.downloadService.action.RESTART"));
                return;
            }
            try {
                this.f16436a.startService(DownloadService.m28349b(this.f16436a, this.f16440e, "com.google.android.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused) {
                Log.m25592d("DownloadService", "Failed to restart DownloadService (process is idle).");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ForegroundNotificationUpdater {

        /* renamed from: a */
        public final int f16442a;

        /* renamed from: b */
        public final long f16443b;

        /* renamed from: c */
        public final Handler f16444c;

        /* renamed from: d */
        public boolean f16445d;

        /* renamed from: e */
        public boolean f16446e;
        public final /* synthetic */ DownloadService this$0;

        /* renamed from: a */
        public void m28334a() {
            if (!this.f16446e) {
                m28331d();
            }
        }

        /* renamed from: b */
        public void m28333b() {
            this.f16445d = true;
            m28331d();
        }

        /* renamed from: c */
        public void m28332c() {
            this.f16445d = false;
            this.f16444c.removeCallbacksAndMessages(null);
        }

        /* renamed from: d */
        public final void m28331d() {
            DownloadManager downloadManager = this.this$0.f16430f;
            Assertions.m25717a(downloadManager);
            List<Download> a = downloadManager.m28416a();
            DownloadService downloadService = this.this$0;
            downloadService.startForeground(this.f16442a, downloadService.m28351a(a));
            this.f16446e = true;
            if (this.f16445d) {
                this.f16444c.removeCallbacksAndMessages(null);
                this.f16444c.postDelayed(new Runnable() { // from class: c.b.a.a.h.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        DownloadService.ForegroundNotificationUpdater.this.m28331d();
                    }
                }, this.f16443b);
            }
        }
    }

    /* renamed from: a */
    public static boolean m28355a(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    /* renamed from: a */
    public abstract Notification m28351a(List<Download> list);

    /* renamed from: a */
    public abstract DownloadManager m28356a();

    @Nullable
    /* renamed from: b */
    public abstract Scheduler m28350b();

    /* renamed from: c */
    public final boolean m28346c() {
        return this.f16434j;
    }

    /* renamed from: d */
    public final void m28345d() {
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f16426b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m28332c();
        }
        if (Util.f19577a >= 28 || !this.f16433i) {
            this.f16434j |= stopSelfResult(this.f16431g);
            return;
        }
        stopSelf();
        this.f16434j = true;
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f16427c;
        if (str != null) {
            NotificationUtil.m25540a(this, str, this.f16428d, this.f16429e, 2);
        }
        DownloadManagerHelper downloadManagerHelper = f16425a.get(DownloadService.class);
        if (downloadManagerHelper == null) {
            boolean z = this.f16426b != null;
            Scheduler b = z ? m28350b() : null;
            this.f16430f = m28356a();
            this.f16430f.m28399j();
            downloadManagerHelper = new DownloadManagerHelper(getApplicationContext(), this.f16430f, z, b, DownloadService.class);
            f16425a.put(DownloadService.class, downloadManagerHelper);
        } else {
            this.f16430f = downloadManagerHelper.f16437b;
        }
        downloadManagerHelper.m28340a(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f16435k = true;
        DownloadManagerHelper downloadManagerHelper = f16425a.get(DownloadService.class);
        Assertions.m25717a(downloadManagerHelper);
        downloadManagerHelper.m28337b(this);
        ForegroundNotificationUpdater foregroundNotificationUpdater = this.f16426b;
        if (foregroundNotificationUpdater != null) {
            foregroundNotificationUpdater.m28332c();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        String str;
        char c;
        ForegroundNotificationUpdater foregroundNotificationUpdater;
        this.f16431g = i2;
        this.f16433i = false;
        String str2 = null;
        if (intent != null) {
            str2 = intent.getAction();
            str = intent.getStringExtra("content_id");
            this.f16432h |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(str2);
        } else {
            str = null;
        }
        if (str2 == null) {
            str2 = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        DownloadManager downloadManager = this.f16430f;
        Assertions.m25717a(downloadManager);
        DownloadManager downloadManager2 = downloadManager;
        switch (str2.hashCode()) {
            case -1931239035:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -932047176:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -871181424:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.RESTART")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -650547439:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -119057172:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 191112771:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 671523141:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.SET_STOP_REASON")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1015676687:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.INIT")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1547520644:
                if (str2.equals("com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                break;
            case 2:
                Assertions.m25717a(intent);
                DownloadRequest downloadRequest = (DownloadRequest) intent.getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    downloadManager2.m28413a(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.m25596b("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
            case 3:
                if (str != null) {
                    downloadManager2.m28410a(str);
                    break;
                } else {
                    Log.m25596b("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
            case 4:
                downloadManager2.m28400i();
                break;
            case 5:
                downloadManager2.m28399j();
                break;
            case 6:
                downloadManager2.m28401h();
                break;
            case 7:
                Assertions.m25717a(intent);
                if (intent.hasExtra("stop_reason")) {
                    downloadManager2.m28409a(str, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    Log.m25596b("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                }
            case '\b':
                Assertions.m25717a(intent);
                Requirements requirements = (Requirements) intent.getParcelableExtra("requirements");
                if (requirements != null) {
                    Scheduler b = m28350b();
                    if (b != null) {
                        Requirements a = b.mo28276a(requirements);
                        if (!a.equals(requirements)) {
                            StringBuilder sb = new StringBuilder(65);
                            sb.append("Ignoring requirements not supported by the Scheduler: ");
                            sb.append(requirements.m28305a() ^ a.m28305a());
                            Log.m25592d("DownloadService", sb.toString());
                            requirements = a;
                        }
                    }
                    downloadManager2.m28412a(requirements);
                    break;
                } else {
                    Log.m25596b("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
            default:
                String valueOf = String.valueOf(str2);
                Log.m25596b("DownloadService", valueOf.length() != 0 ? "Ignored unrecognized action: ".concat(valueOf) : new String("Ignored unrecognized action: "));
                break;
        }
        if (Util.f19577a >= 26 && this.f16432h && (foregroundNotificationUpdater = this.f16426b) != null) {
            foregroundNotificationUpdater.m28334a();
        }
        this.f16434j = false;
        if (downloadManager2.m28405d()) {
            m28345d();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.f16433i = true;
    }

    /* renamed from: b */
    public final void m28347b(List<Download> list) {
        if (this.f16426b != null) {
            for (int i = 0; i < list.size(); i++) {
                if (m28355a(list.get(i).f16353b)) {
                    this.f16426b.m28333b();
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public static Intent m28349b(Context context, Class<? extends DownloadService> cls, String str) {
        return new Intent(context, cls).setAction(str);
    }
}
