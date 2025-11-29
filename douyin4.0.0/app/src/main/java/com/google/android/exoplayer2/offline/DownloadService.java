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
import com.google.android.exoplayer2.scheduler.AbstractC2630b;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.NotificationUtil;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* renamed from: a */
    public static final String f17615a = "com.google.android.exoplayer.downloadService.action.INIT";

    /* renamed from: b */
    public static final String f17616b = "com.google.android.exoplayer.downloadService.action.ADD";

    /* renamed from: c */
    public static final String f17617c = "download_action";

    /* renamed from: d */
    public static final String f17618d = "foreground";

    /* renamed from: e */
    public static final long f17619e = 1000;

    /* renamed from: f */
    private static final String f17620f = "com.google.android.exoplayer.downloadService.action.RESTART";

    /* renamed from: g */
    private static final String f17621g = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS";

    /* renamed from: h */
    private static final String f17622h = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS";

    /* renamed from: i */
    private static final String f17623i = "DownloadService";

    /* renamed from: j */
    private static final boolean f17624j = false;

    /* renamed from: k */
    private static final HashMap<Class<? extends DownloadService>, C2617c> f17625k = new HashMap<>();

    /* renamed from: l */
    private final RunnableC2616b f17626l;
    @Nullable

    /* renamed from: m */
    private final String f17627m;
    @StringRes

    /* renamed from: n */
    private final int f17628n;

    /* renamed from: o */
    private DownloadManager f17629o;

    /* renamed from: p */
    private C2615a f17630p;

    /* renamed from: q */
    private int f17631q;

    /* renamed from: r */
    private boolean f17632r;

    /* renamed from: s */
    private boolean f17633s;

    /* renamed from: a */
    private void m24938a(String str) {
    }

    /* renamed from: a */
    protected abstract Notification m24937a(DownloadManager.TaskState[] taskStateArr);

    /* renamed from: a */
    protected abstract DownloadManager m24943a();

    /* renamed from: a */
    protected void m24940a(DownloadManager.TaskState taskState) {
    }

    @Nullable
    /* renamed from: b */
    protected abstract AbstractC2630b m24936b();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    protected DownloadService(int i) {
        this(i, 1000L);
    }

    protected DownloadService(int i, long j) {
        this(i, j, null, 0);
    }

    protected DownloadService(int i, long j, @Nullable String str, @StringRes int i2) {
        this.f17626l = new RunnableC2616b(i, j);
        this.f17627m = str;
        this.f17628n = i2;
    }

    /* renamed from: a */
    public static Intent m24941a(Context context, Class<? extends DownloadService> cls, DownloadAction bVar, boolean z) {
        return new Intent(context, cls).setAction(f17616b).putExtra(f17617c, bVar.m24914a()).putExtra(f17618d, z);
    }

    /* renamed from: b */
    public static void m24934b(Context context, Class<? extends DownloadService> cls, DownloadAction bVar, boolean z) {
        Intent a = m24941a(context, cls, bVar, z);
        if (z) {
            C2855ab.m22967a(context, a);
        } else {
            context.startService(a);
        }
    }

    /* renamed from: a */
    public static void m24942a(Context context, Class<? extends DownloadService> cls) {
        context.startService(new Intent(context, cls).setAction(f17615a));
    }

    /* renamed from: b */
    public static void m24935b(Context context, Class<? extends DownloadService> cls) {
        C2855ab.m22967a(context, new Intent(context, cls).setAction(f17615a).putExtra(f17618d, true));
    }

    @Override // android.app.Service
    public void onCreate() {
        m24938a("onCreate");
        String str = this.f17627m;
        if (str != null) {
            NotificationUtil.m23001a(this, str, this.f17628n, 2);
        }
        this.f17629o = m24943a();
        this.f17630p = new C2615a();
        this.f17629o.m25003a(this.f17630p);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
        if (r1.equals(com.google.android.exoplayer2.offline.DownloadService.f17615a) != false) goto L_0x0082;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onStartCommand(android.content.Intent r5, int r6, int r7) {
        /*
            r4 = this;
            r4.f17631q = r7
            r6 = 0
            r4.f17633s = r6
            r0 = 1
            if (r5 == 0) goto L_0x0026
            java.lang.String r1 = r5.getAction()
            boolean r2 = r4.f17632r
            java.lang.String r3 = "foreground"
            boolean r3 = r5.getBooleanExtra(r3, r6)
            if (r3 != 0) goto L_0x0021
            java.lang.String r3 = "com.google.android.exoplayer.downloadService.action.RESTART"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r3 = 0
            goto L_0x0022
        L_0x0021:
            r3 = 1
        L_0x0022:
            r2 = r2 | r3
            r4.f17632r = r2
            goto L_0x0027
        L_0x0026:
            r1 = 0
        L_0x0027:
            if (r1 != 0) goto L_0x002b
            java.lang.String r1 = "com.google.android.exoplayer.downloadService.action.INIT"
        L_0x002b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "onStartCommand action: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r3 = " startId: "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r4.m24938a(r7)
            r7 = -1
            int r2 = r1.hashCode()
            switch(r2) {
                case -871181424: goto L_0x0077;
                case -382886238: goto L_0x006d;
                case -337334865: goto L_0x0063;
                case 1015676687: goto L_0x005a;
                case 1286088717: goto L_0x0050;
                default: goto L_0x004f;
            }
        L_0x004f:
            goto L_0x0081
        L_0x0050:
            java.lang.String r6 = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0081
            r6 = 3
            goto L_0x0082
        L_0x005a:
            java.lang.String r2 = "com.google.android.exoplayer.downloadService.action.INIT"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x0081
            goto L_0x0082
        L_0x0063:
            java.lang.String r6 = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0081
            r6 = 4
            goto L_0x0082
        L_0x006d:
            java.lang.String r6 = "com.google.android.exoplayer.downloadService.action.ADD"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0081
            r6 = 2
            goto L_0x0082
        L_0x0077:
            java.lang.String r6 = "com.google.android.exoplayer.downloadService.action.RESTART"
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0081
            r6 = 1
            goto L_0x0082
        L_0x0081:
            r6 = -1
        L_0x0082:
            switch(r6) {
                case 0: goto L_0x00c6;
                case 1: goto L_0x00c6;
                case 2: goto L_0x00a8;
                case 3: goto L_0x00a2;
                case 4: goto L_0x009c;
                default: goto L_0x0085;
            }
        L_0x0085:
            java.lang.String r5 = "DownloadService"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Ignoring unrecognized action: "
            r6.append(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            android.util.Log.e(r5, r6)
            goto L_0x00c6
        L_0x009c:
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f17629o
            r5.m25006a()
            goto L_0x00c6
        L_0x00a2:
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f17629o
            r5.m24994b()
            goto L_0x00c6
        L_0x00a8:
            java.lang.String r6 = "download_action"
            byte[] r5 = r5.getByteArrayExtra(r6)
            if (r5 != 0) goto L_0x00b8
            java.lang.String r5 = "DownloadService"
            java.lang.String r6 = "Ignoring ADD action with no action data"
            android.util.Log.e(r5, r6)
            goto L_0x00c6
        L_0x00b8:
            com.google.android.exoplayer2.offline.DownloadManager r6 = r4.f17629o     // Catch: IOException -> 0x00be
            r6.m24995a(r5)     // Catch: IOException -> 0x00be
            goto L_0x00c6
        L_0x00be:
            r5 = move-exception
            java.lang.String r6 = "DownloadService"
            java.lang.String r7 = "Failed to handle ADD action"
            android.util.Log.e(r6, r7, r5)
        L_0x00c6:
            r4.m24930d()
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f17629o
            boolean r5 = r5.m24978g()
            if (r5 == 0) goto L_0x00d4
            r4.m24927f()
        L_0x00d4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        m24938a("onTaskRemoved rootIntent: " + intent);
        this.f17633s = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m24938a("onDestroy");
        this.f17626l.m24922b();
        this.f17629o.m24992b(this.f17630p);
        m24928e();
    }

    /* renamed from: c */
    protected Requirements m24932c() {
        return new Requirements(1, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void m24930d() {
        if (this.f17629o.m24984d() != 0) {
            Class<?> cls = getClass();
            if (f17625k.get(cls) == null) {
                C2617c cVar = new C2617c(this, m24932c(), m24936b(), cls);
                f17625k.put(cls, cVar);
                cVar.m24919a();
                m24938a("started watching requirements");
            }
        }
    }

    /* renamed from: e */
    private void m24928e() {
        C2617c remove;
        if (this.f17629o.m24984d() <= 0 && (remove = f17625k.remove(getClass())) != null) {
            remove.m24917b();
            m24938a("stopped watching requirements");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m24927f() {
        this.f17626l.m24922b();
        if (this.f17632r && C2855ab.f20360a >= 26) {
            this.f17626l.m24920d();
        }
        if (C2855ab.f20360a >= 28 || !this.f17633s) {
            boolean stopSelfResult = stopSelfResult(this.f17631q);
            m24938a("stopSelf(" + this.f17631q + ") result: " + stopSelfResult);
            return;
        }
        stopSelf();
        m24938a("stopSelf()");
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$a */
    /* loaded from: classes.dex */
    private final class C2615a implements DownloadManager.AbstractC2613a {
        private C2615a() {
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2613a
        /* renamed from: a */
        public void mo24926a(DownloadManager downloadManager) {
            DownloadService.this.m24930d();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2613a
        /* renamed from: a */
        public void mo24925a(DownloadManager downloadManager, DownloadManager.TaskState taskState) {
            DownloadService.this.m24940a(taskState);
            if (taskState.f17611h == 1) {
                DownloadService.this.f17626l.m24923a();
            } else {
                DownloadService.this.f17626l.m24921c();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2613a
        /* renamed from: b */
        public final void mo24924b(DownloadManager downloadManager) {
            DownloadService.this.m24927f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$b */
    /* loaded from: classes.dex */
    public final class RunnableC2616b implements Runnable {

        /* renamed from: b */
        private final int f17636b;

        /* renamed from: c */
        private final long f17637c;

        /* renamed from: d */
        private final Handler f17638d = new Handler(Looper.getMainLooper());

        /* renamed from: e */
        private boolean f17639e;

        /* renamed from: f */
        private boolean f17640f;

        public RunnableC2616b(int i, long j) {
            this.f17636b = i;
            this.f17637c = j;
        }

        /* renamed from: a */
        public void m24923a() {
            this.f17639e = true;
            m24921c();
        }

        /* renamed from: b */
        public void m24922b() {
            this.f17639e = false;
            this.f17638d.removeCallbacks(this);
        }

        /* renamed from: c */
        public void m24921c() {
            DownloadManager.TaskState[] e = DownloadService.this.f17629o.m24982e();
            DownloadService downloadService = DownloadService.this;
            downloadService.startForeground(this.f17636b, downloadService.m24937a(e));
            this.f17640f = true;
            if (this.f17639e) {
                this.f17638d.removeCallbacks(this);
                this.f17638d.postDelayed(this, this.f17637c);
            }
        }

        /* renamed from: d */
        public void m24920d() {
            if (!this.f17640f) {
                m24921c();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m24921c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$c */
    /* loaded from: classes.dex */
    public static final class C2617c implements RequirementsWatcher.AbstractC2629c {

        /* renamed from: a */
        private final Context f17641a;

        /* renamed from: b */
        private final Requirements f17642b;
        @Nullable

        /* renamed from: c */
        private final AbstractC2630b f17643c;

        /* renamed from: d */
        private final Class<? extends DownloadService> f17644d;

        /* renamed from: e */
        private final RequirementsWatcher f17645e;

        private C2617c(Context context, Requirements requirements, @Nullable AbstractC2630b bVar, Class<? extends DownloadService> cls) {
            this.f17641a = context;
            this.f17642b = requirements;
            this.f17643c = bVar;
            this.f17644d = cls;
            this.f17645e = new RequirementsWatcher(context, this, requirements);
        }

        /* renamed from: a */
        public void m24919a() {
            this.f17645e.m24819a();
        }

        /* renamed from: b */
        public void m24917b() {
            this.f17645e.m24815b();
            AbstractC2630b bVar = this.f17643c;
            if (bVar != null) {
                bVar.mo24808a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.AbstractC2629c
        /* renamed from: a */
        public void mo24810a(RequirementsWatcher aVar) {
            m24918a(DownloadService.f17621g);
            AbstractC2630b bVar = this.f17643c;
            if (bVar != null) {
                bVar.mo24808a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.AbstractC2629c
        /* renamed from: b */
        public void mo24809b(RequirementsWatcher aVar) {
            m24918a(DownloadService.f17622h);
            if (this.f17643c != null) {
                if (!this.f17643c.mo24807a(this.f17642b, this.f17641a.getPackageName(), DownloadService.f17620f)) {
                    Log.e(DownloadService.f17623i, "Scheduling downloads failed.");
                }
            }
        }

        /* renamed from: a */
        private void m24918a(String str) {
            C2855ab.m22967a(this.f17641a, new Intent(this.f17641a, this.f17644d).setAction(str).putExtra(DownloadService.f17618d, true));
        }
    }
}
