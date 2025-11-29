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
import com.google.android.exoplayer2.scheduler.AbstractC2268b;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.NotificationUtil;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* renamed from: a */
    public static final String f15589a = "com.google.android.exoplayer.downloadService.action.INIT";

    /* renamed from: b */
    public static final String f15590b = "com.google.android.exoplayer.downloadService.action.ADD";

    /* renamed from: c */
    public static final String f15591c = "download_action";

    /* renamed from: d */
    public static final String f15592d = "foreground";

    /* renamed from: e */
    public static final long f15593e = 1000;

    /* renamed from: f */
    private static final String f15594f = "com.google.android.exoplayer.downloadService.action.RESTART";

    /* renamed from: g */
    private static final String f15595g = "com.google.android.exoplayer.downloadService.action.START_DOWNLOADS";

    /* renamed from: h */
    private static final String f15596h = "com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS";

    /* renamed from: i */
    private static final String f15597i = "DownloadService";

    /* renamed from: j */
    private static final boolean f15598j = false;

    /* renamed from: k */
    private static final HashMap<Class<? extends DownloadService>, C2255c> f15599k = new HashMap<>();

    /* renamed from: l */
    private final RunnableC2254b f15600l;
    @Nullable

    /* renamed from: m */
    private final String f15601m;
    @StringRes

    /* renamed from: n */
    private final int f15602n;

    /* renamed from: o */
    private DownloadManager f15603o;

    /* renamed from: p */
    private C2253a f15604p;

    /* renamed from: q */
    private int f15605q;

    /* renamed from: r */
    private boolean f15606r;

    /* renamed from: s */
    private boolean f15607s;

    /* renamed from: a */
    private void m22353a(String str) {
    }

    /* renamed from: a */
    protected abstract Notification m22352a(DownloadManager.TaskState[] taskStateArr);

    /* renamed from: a */
    protected abstract DownloadManager m22358a();

    /* renamed from: a */
    protected void m22355a(DownloadManager.TaskState taskState) {
    }

    @Nullable
    /* renamed from: b */
    protected abstract AbstractC2268b m22351b();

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
        this.f15600l = new RunnableC2254b(i, j);
        this.f15601m = str;
        this.f15602n = i2;
    }

    /* renamed from: a */
    public static Intent m22356a(Context context, Class<? extends DownloadService> cls, DownloadAction bVar, boolean z) {
        return new Intent(context, cls).setAction(f15590b).putExtra(f15591c, bVar.m22329a()).putExtra(f15592d, z);
    }

    /* renamed from: b */
    public static void m22349b(Context context, Class<? extends DownloadService> cls, DownloadAction bVar, boolean z) {
        Intent a = m22356a(context, cls, bVar, z);
        if (z) {
            C2493ab.m20382a(context, a);
        } else {
            context.startService(a);
        }
    }

    /* renamed from: a */
    public static void m22357a(Context context, Class<? extends DownloadService> cls) {
        context.startService(new Intent(context, cls).setAction(f15589a));
    }

    /* renamed from: b */
    public static void m22350b(Context context, Class<? extends DownloadService> cls) {
        C2493ab.m20382a(context, new Intent(context, cls).setAction(f15589a).putExtra(f15592d, true));
    }

    @Override // android.app.Service
    public void onCreate() {
        m22353a("onCreate");
        String str = this.f15601m;
        if (str != null) {
            NotificationUtil.m20416a(this, str, this.f15602n, 2);
        }
        this.f15603o = m22358a();
        this.f15604p = new C2253a();
        this.f15603o.m22418a(this.f15604p);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
        if (r1.equals(com.google.android.exoplayer2.offline.DownloadService.f15589a) != false) goto L_0x0082;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onStartCommand(android.content.Intent r5, int r6, int r7) {
        /*
            r4 = this;
            r4.f15605q = r7
            r6 = 0
            r4.f15607s = r6
            r0 = 1
            if (r5 == 0) goto L_0x0026
            java.lang.String r1 = r5.getAction()
            boolean r2 = r4.f15606r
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
            r4.f15606r = r2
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
            r4.m22353a(r7)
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
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f15603o
            r5.m22421a()
            goto L_0x00c6
        L_0x00a2:
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f15603o
            r5.m22409b()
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
            com.google.android.exoplayer2.offline.DownloadManager r6 = r4.f15603o     // Catch: IOException -> 0x00be
            r6.m22410a(r5)     // Catch: IOException -> 0x00be
            goto L_0x00c6
        L_0x00be:
            r5 = move-exception
            java.lang.String r6 = "DownloadService"
            java.lang.String r7 = "Failed to handle ADD action"
            android.util.Log.e(r6, r7, r5)
        L_0x00c6:
            r4.m22345d()
            com.google.android.exoplayer2.offline.DownloadManager r5 = r4.f15603o
            boolean r5 = r5.m22393g()
            if (r5 == 0) goto L_0x00d4
            r4.m22342f()
        L_0x00d4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        m22353a("onTaskRemoved rootIntent: " + intent);
        this.f15607s = true;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m22353a("onDestroy");
        this.f15600l.m22337b();
        this.f15603o.m22407b(this.f15604p);
        m22343e();
    }

    /* renamed from: c */
    protected Requirements m22347c() {
        return new Requirements(1, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public void m22345d() {
        if (this.f15603o.m22399d() != 0) {
            Class<?> cls = getClass();
            if (f15599k.get(cls) == null) {
                C2255c cVar = new C2255c(this, m22347c(), m22351b(), cls);
                f15599k.put(cls, cVar);
                cVar.m22334a();
                m22353a("started watching requirements");
            }
        }
    }

    /* renamed from: e */
    private void m22343e() {
        C2255c remove;
        if (this.f15603o.m22399d() <= 0 && (remove = f15599k.remove(getClass())) != null) {
            remove.m22332b();
            m22353a("stopped watching requirements");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m22342f() {
        this.f15600l.m22337b();
        if (this.f15606r && C2493ab.f18334a >= 26) {
            this.f15600l.m22335d();
        }
        if (C2493ab.f18334a >= 28 || !this.f15607s) {
            boolean stopSelfResult = stopSelfResult(this.f15605q);
            m22353a("stopSelf(" + this.f15605q + ") result: " + stopSelfResult);
            return;
        }
        stopSelf();
        m22353a("stopSelf()");
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$a */
    /* loaded from: classes.dex */
    private final class C2253a implements DownloadManager.AbstractC2251a {
        private C2253a() {
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2251a
        /* renamed from: a */
        public void mo22341a(DownloadManager downloadManager) {
            DownloadService.this.m22345d();
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2251a
        /* renamed from: a */
        public void mo22340a(DownloadManager downloadManager, DownloadManager.TaskState taskState) {
            DownloadService.this.m22355a(taskState);
            if (taskState.f15585h == 1) {
                DownloadService.this.f15600l.m22338a();
            } else {
                DownloadService.this.f15600l.m22336c();
            }
        }

        @Override // com.google.android.exoplayer2.offline.DownloadManager.AbstractC2251a
        /* renamed from: b */
        public final void mo22339b(DownloadManager downloadManager) {
            DownloadService.this.m22342f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$b */
    /* loaded from: classes.dex */
    public final class RunnableC2254b implements Runnable {

        /* renamed from: b */
        private final int f15610b;

        /* renamed from: c */
        private final long f15611c;

        /* renamed from: d */
        private final Handler f15612d = new Handler(Looper.getMainLooper());

        /* renamed from: e */
        private boolean f15613e;

        /* renamed from: f */
        private boolean f15614f;

        public RunnableC2254b(int i, long j) {
            this.f15610b = i;
            this.f15611c = j;
        }

        /* renamed from: a */
        public void m22338a() {
            this.f15613e = true;
            m22336c();
        }

        /* renamed from: b */
        public void m22337b() {
            this.f15613e = false;
            this.f15612d.removeCallbacks(this);
        }

        /* renamed from: c */
        public void m22336c() {
            DownloadManager.TaskState[] e = DownloadService.this.f15603o.m22397e();
            DownloadService downloadService = DownloadService.this;
            downloadService.startForeground(this.f15610b, downloadService.m22352a(e));
            this.f15614f = true;
            if (this.f15613e) {
                this.f15612d.removeCallbacks(this);
                this.f15612d.postDelayed(this, this.f15611c);
            }
        }

        /* renamed from: d */
        public void m22335d() {
            if (!this.f15614f) {
                m22336c();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m22336c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$c */
    /* loaded from: classes.dex */
    public static final class C2255c implements RequirementsWatcher.AbstractC2267c {

        /* renamed from: a */
        private final Context f15615a;

        /* renamed from: b */
        private final Requirements f15616b;
        @Nullable

        /* renamed from: c */
        private final AbstractC2268b f15617c;

        /* renamed from: d */
        private final Class<? extends DownloadService> f15618d;

        /* renamed from: e */
        private final RequirementsWatcher f15619e;

        private C2255c(Context context, Requirements requirements, @Nullable AbstractC2268b bVar, Class<? extends DownloadService> cls) {
            this.f15615a = context;
            this.f15616b = requirements;
            this.f15617c = bVar;
            this.f15618d = cls;
            this.f15619e = new RequirementsWatcher(context, this, requirements);
        }

        /* renamed from: a */
        public void m22334a() {
            this.f15619e.m22234a();
        }

        /* renamed from: b */
        public void m22332b() {
            this.f15619e.m22230b();
            AbstractC2268b bVar = this.f15617c;
            if (bVar != null) {
                bVar.mo22223a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.AbstractC2267c
        /* renamed from: a */
        public void mo22225a(RequirementsWatcher aVar) {
            m22333a(DownloadService.f15595g);
            AbstractC2268b bVar = this.f15617c;
            if (bVar != null) {
                bVar.mo22223a();
            }
        }

        @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.AbstractC2267c
        /* renamed from: b */
        public void mo22224b(RequirementsWatcher aVar) {
            m22333a(DownloadService.f15596h);
            if (this.f15617c != null) {
                if (!this.f15617c.mo22222a(this.f15616b, this.f15615a.getPackageName(), DownloadService.f15594f)) {
                    Log.e(DownloadService.f15597i, "Scheduling downloads failed.");
                }
            }
        }

        /* renamed from: a */
        private void m22333a(String str) {
            C2493ab.m20382a(this.f15615a, new Intent(this.f15615a, this.f15618d).setAction(str).putExtra(DownloadService.f15592d, true));
        }
    }
}
