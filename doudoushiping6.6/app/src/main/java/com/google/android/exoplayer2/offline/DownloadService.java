package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.util.Log;
import com.google.android.exoplayer2.offline.C6314d;
import com.google.android.exoplayer2.scheduler.AbstractC6349c;
import com.google.android.exoplayer2.scheduler.C6342a;
import com.google.android.exoplayer2.scheduler.C6344b;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6833p;
import java.util.HashMap;

/* loaded from: classes4.dex */
public abstract class DownloadService extends Service {

    /* renamed from: a */
    public static final String f19676a = "com.google.android.exoplayer.downloadService.action.INIT";

    /* renamed from: b */
    public static final String f19677b = "com.google.android.exoplayer.downloadService.action.ADD";

    /* renamed from: c */
    public static final String f19678c = "download_action";

    /* renamed from: d */
    public static final String f19679d = "foreground";

    /* renamed from: e */
    public static final long f19680e = 1000;

    /* renamed from: f */
    private static final String f19681f = "com.google.android.exoplayer.downloadService.action.RESTART";

    /* renamed from: g */
    private static final String f19682g = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS";

    /* renamed from: h */
    private static final String f19683h = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS";

    /* renamed from: i */
    private static final String f19684i = "DownloadService";

    /* renamed from: j */
    private static final boolean f19685j = false;

    /* renamed from: k */
    private static final HashMap<Class<? extends DownloadService>, C6305c> f19686k = new HashMap<>();

    /* renamed from: l */
    private final RunnableC6304b f19687l;
    @AbstractC0209ag

    /* renamed from: m */
    private final String f19688m;
    @AbstractC0220ap

    /* renamed from: n */
    private final int f19689n;

    /* renamed from: o */
    private C6314d f19690o;

    /* renamed from: p */
    private C6303a f19691p;

    /* renamed from: q */
    private int f19692q;

    /* renamed from: r */
    private boolean f19693r;

    /* renamed from: s */
    private boolean f19694s;

    /* renamed from: a */
    private void m49836a(String str) {
    }

    /* renamed from: a */
    protected abstract Notification m49835a(C6314d.C6324c[] cVarArr);

    /* renamed from: a */
    protected abstract C6314d m49841a();

    /* renamed from: a */
    protected void m49837a(C6314d.C6324c cVar) {
    }

    @AbstractC0209ag
    /* renamed from: b */
    protected abstract AbstractC6349c m49834b();

    @Override // android.app.Service
    @AbstractC0209ag
    public IBinder onBind(Intent intent) {
        return null;
    }

    protected DownloadService(int i) {
        this(i, 1000L);
    }

    protected DownloadService(int i, long j) {
        this(i, j, null, 0);
    }

    protected DownloadService(int i, long j, @AbstractC0209ag String str, @AbstractC0220ap int i2) {
        this.f19687l = new RunnableC6304b(i, j);
        this.f19688m = str;
        this.f19689n = i2;
    }

    /* renamed from: a */
    public static Intent m49839a(Context context, Class<? extends DownloadService> cls, AbstractC6307b bVar, boolean z) {
        return new Intent(context, cls).setAction(f19677b).putExtra(f19678c, bVar.m49815a()).putExtra(f19679d, z);
    }

    /* renamed from: b */
    public static void m49832b(Context context, Class<? extends DownloadService> cls, AbstractC6307b bVar, boolean z) {
        Intent a = m49839a(context, cls, bVar, z);
        if (z) {
            C6812ad.m47790a(context, a);
        } else {
            context.startService(a);
        }
    }

    /* renamed from: a */
    public static void m49840a(Context context, Class<? extends DownloadService> cls) {
        context.startService(new Intent(context, cls).setAction(f19676a));
    }

    /* renamed from: b */
    public static void m49833b(Context context, Class<? extends DownloadService> cls) {
        C6812ad.m47790a(context, new Intent(context, cls).setAction(f19676a).putExtra(f19679d, true));
    }

    @Override // android.app.Service
    public void onCreate() {
        m49836a("onCreate");
        String str = this.f19688m;
        if (str != null) {
            C6833p.m47630a(this, str, this.f19689n, 2);
        }
        this.f19690o = m49841a();
        this.f19691p = new C6303a();
        this.f19690o.m49806a(this.f19691p);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        if (r2.equals(com.google.android.exoplayer2.offline.DownloadService.f19676a) != false) goto L32;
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
        m49836a("onTaskRemoved rootIntent: " + intent);
        this.f19694s = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m49836a("onDestroy");
        this.f19687l.m49823b();
        this.f19690o.m49795b(this.f19691p);
        m49826e();
    }

    /* renamed from: c */
    protected C6342a m49830c() {
        return new C6342a(1, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void m49828d() {
        if (this.f19690o.m49787d() != 0) {
            Class<?> cls = getClass();
            if (f19686k.get(cls) == null) {
                C6305c cVar = new C6305c(this, m49830c(), m49834b(), cls);
                f19686k.put(cls, cVar);
                cVar.m49820a();
                m49836a("started watching requirements");
            }
        }
    }

    /* renamed from: e */
    private void m49826e() {
        C6305c remove;
        if (this.f19690o.m49787d() <= 0 && (remove = f19686k.remove(getClass())) != null) {
            remove.m49818b();
            m49836a("stopped watching requirements");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m49825f() {
        this.f19687l.m49823b();
        if (this.f19693r && C6812ad.f22479a >= 26) {
            this.f19687l.m49821d();
        }
        if (C6812ad.f22479a >= 28 || !this.f19694s) {
            boolean stopSelfResult = stopSelfResult(this.f19692q);
            m49836a("stopSelf(" + this.f19692q + ") result: " + stopSelfResult);
            return;
        }
        stopSelf();
        m49836a("stopSelf()");
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$a */
    /* loaded from: classes4.dex */
    private final class C6303a implements C6314d.AbstractC6319a {
        private C6303a() {
        }

        @Override // com.google.android.exoplayer2.offline.C6314d.AbstractC6319a
        /* renamed from: a */
        public void mo49772a(C6314d dVar) {
            DownloadService.this.m49828d();
        }

        @Override // com.google.android.exoplayer2.offline.C6314d.AbstractC6319a
        /* renamed from: a */
        public void mo49771a(C6314d dVar, C6314d.C6324c cVar) {
            DownloadService.this.m49837a(cVar);
            if (cVar.f19770h == 1) {
                DownloadService.this.f19687l.m49824a();
            } else {
                DownloadService.this.f19687l.m49822c();
            }
        }

        @Override // com.google.android.exoplayer2.offline.C6314d.AbstractC6319a
        /* renamed from: b */
        public final void mo49770b(C6314d dVar) {
            DownloadService.this.m49825f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$b */
    /* loaded from: classes4.dex */
    public final class RunnableC6304b implements Runnable {

        /* renamed from: b */
        private final int f19697b;

        /* renamed from: c */
        private final long f19698c;

        /* renamed from: d */
        private final Handler f19699d = new Handler(Looper.getMainLooper());

        /* renamed from: e */
        private boolean f19700e;

        /* renamed from: f */
        private boolean f19701f;

        public RunnableC6304b(int i, long j) {
            this.f19697b = i;
            this.f19698c = j;
        }

        /* renamed from: a */
        public void m49824a() {
            this.f19700e = true;
            m49822c();
        }

        /* renamed from: b */
        public void m49823b() {
            this.f19700e = false;
            this.f19699d.removeCallbacks(this);
        }

        /* renamed from: c */
        public void m49822c() {
            C6314d.C6324c[] e = DownloadService.this.f19690o.m49785e();
            DownloadService downloadService = DownloadService.this;
            downloadService.startForeground(this.f19697b, downloadService.m49835a(e));
            this.f19701f = true;
            if (this.f19700e) {
                this.f19699d.removeCallbacks(this);
                this.f19699d.postDelayed(this, this.f19698c);
            }
        }

        /* renamed from: d */
        public void m49821d() {
            if (!this.f19701f) {
                m49822c();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m49822c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$c */
    /* loaded from: classes4.dex */
    public static final class C6305c implements C6344b.AbstractC6348c {

        /* renamed from: a */
        private final Context f19702a;

        /* renamed from: b */
        private final C6342a f19703b;
        @AbstractC0209ag

        /* renamed from: c */
        private final AbstractC6349c f19704c;

        /* renamed from: d */
        private final Class<? extends DownloadService> f19705d;

        /* renamed from: e */
        private final C6344b f19706e;

        private C6305c(Context context, C6342a aVar, @AbstractC0209ag AbstractC6349c cVar, Class<? extends DownloadService> cls) {
            this.f19702a = context;
            this.f19703b = aVar;
            this.f19704c = cVar;
            this.f19705d = cls;
            this.f19706e = new C6344b(context, this, aVar);
        }

        /* renamed from: a */
        public void m49820a() {
            this.f19706e.m49658a();
        }

        /* renamed from: b */
        public void m49818b() {
            this.f19706e.m49654b();
            AbstractC6349c cVar = this.f19704c;
            if (cVar != null) {
                cVar.mo49647a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.C6344b.AbstractC6348c
        /* renamed from: a */
        public void mo49649a(C6344b bVar) {
            m49819a(DownloadService.f19682g);
            AbstractC6349c cVar = this.f19704c;
            if (cVar != null) {
                cVar.mo49647a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.C6344b.AbstractC6348c
        /* renamed from: b */
        public void mo49648b(C6344b bVar) {
            m49819a(DownloadService.f19683h);
            if (this.f19704c != null) {
                if (!this.f19704c.mo49646a(this.f19703b, this.f19702a.getPackageName(), DownloadService.f19681f)) {
                    Log.e(DownloadService.f19684i, "Scheduling downloads failed.");
                }
            }
        }

        /* renamed from: a */
        private void m49819a(String str) {
            C6812ad.m47790a(this.f19702a, new Intent(this.f19702a, this.f19705d).setAction(str).putExtra(DownloadService.f19679d, true));
        }
    }
}
