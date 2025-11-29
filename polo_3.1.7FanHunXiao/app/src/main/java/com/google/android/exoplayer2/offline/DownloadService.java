package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import java.util.HashMap;
import p067e.p170j.p171a.p172a.p194p0.DownloadManager;
import p067e.p170j.p171a.p172a.p195q0.Requirements;
import p067e.p170j.p171a.p172a.p195q0.RequirementsWatcher;
import p067e.p170j.p171a.p172a.p195q0.Scheduler;
import p067e.p170j.p171a.p172a.p219w0.NotificationUtil;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* renamed from: j */
    public static final HashMap<Class<? extends DownloadService>, C1475d> f3502j = new HashMap<>();

    /* renamed from: k */
    public static final Requirements f3503k = new Requirements(1, false, false);
    @Nullable

    /* renamed from: b */
    public final RunnableC1474c f3504b;
    @Nullable

    /* renamed from: c */
    public final String f3505c;
    @StringRes

    /* renamed from: d */
    public final int f3506d;

    /* renamed from: e */
    public DownloadManager f3507e;

    /* renamed from: f */
    public C1473b f3508f;

    /* renamed from: g */
    public int f3509g;

    /* renamed from: h */
    public boolean f3510h;

    /* renamed from: i */
    public boolean f3511i;

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$b */
    /* loaded from: classes.dex */
    public final class C1473b implements DownloadManager.AbstractC4480a {
        public C1473b(DownloadService downloadService) {
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$c */
    /* loaded from: classes.dex */
    public final class RunnableC1474c implements Runnable {
        /* renamed from: a */
        public void m19099a() {
            throw null;
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$d */
    /* loaded from: classes.dex */
    public static final class C1475d implements RequirementsWatcher.AbstractC4481a {
        @Nullable

        /* renamed from: a */
        public final Scheduler f3512a;

        /* renamed from: b */
        public final RequirementsWatcher f3513b;

        /* renamed from: a */
        public void m19098a() {
            this.f3513b.m7678a();
            Scheduler cVar = this.f3512a;
            if (cVar != null) {
                cVar.cancel();
            }
        }
    }

    /* renamed from: a */
    public abstract DownloadManager m19103a();

    /* renamed from: a */
    public final void m19102a(String str) {
    }

    /* renamed from: b */
    public Requirements m19101b() {
        return f3503k;
    }

    /* renamed from: c */
    public final void m19100c() {
        C1475d remove = f3502j.remove(DownloadService.class);
        if (remove != null) {
            remove.m19098a();
            m19102a("stopped watching requirements");
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        m19102a("onCreate");
        String str = this.f3505c;
        if (str != null) {
            NotificationUtil.m6150a(this, str, this.f3506d, 2);
        }
        this.f3507e = m19103a();
        this.f3508f = new C1473b();
        this.f3507e.m7712a(this.f3508f);
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m19102a("onDestroy");
        RunnableC1474c cVar = this.f3504b;
        if (cVar != null) {
            cVar.m19099a();
            throw null;
        } else {
            this.f3507e.m7709b(this.f3508f);
            throw null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
        if (r3.equals("com.google.android.exoplayer.downloadService.action.INIT") != false) goto L_0x0078;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onStartCommand(android.content.Intent r9, int r10, int r11) {
        /*
            r8 = this;
            r8.f3509g = r11
            r10 = 0
            r8.f3511i = r10
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.RESTART"
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L_0x0027
            java.lang.String r3 = r9.getAction()
            boolean r4 = r8.f3510h
            java.lang.String r5 = "foreground"
            boolean r5 = r9.getBooleanExtra(r5, r10)
            if (r5 != 0) goto L_0x0022
            boolean r5 = r0.equals(r3)
            if (r5 == 0) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r5 = 0
            goto L_0x0023
        L_0x0022:
            r5 = 1
        L_0x0023:
            r4 = r4 | r5
            r8.f3510h = r4
            goto L_0x0028
        L_0x0027:
            r3 = r2
        L_0x0028:
            java.lang.String r4 = "com.google.android.exoplayer.downloadService.action.INIT"
            if (r3 != 0) goto L_0x002d
            r3 = r4
        L_0x002d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "onStartCommand action: "
            r5.append(r6)
            r5.append(r3)
            java.lang.String r6 = " startId: "
            r5.append(r6)
            r5.append(r11)
            java.lang.String r11 = r5.toString()
            r8.m19102a(r11)
            r11 = -1
            int r5 = r3.hashCode()
            r6 = 3
            r7 = 2
            switch(r5) {
                case -871181424: goto L_0x006f;
                case -608867945: goto L_0x0065;
                case -382886238: goto L_0x005b;
                case 1015676687: goto L_0x0054;
                default: goto L_0x0053;
            }
        L_0x0053:
            goto L_0x0077
        L_0x0054:
            boolean r0 = r3.equals(r4)
            if (r0 == 0) goto L_0x0077
            goto L_0x0078
        L_0x005b:
            java.lang.String r10 = "com.google.android.exoplayer.downloadService.action.ADD"
            boolean r10 = r3.equals(r10)
            if (r10 == 0) goto L_0x0077
            r10 = 2
            goto L_0x0078
        L_0x0065:
            java.lang.String r10 = "com.google.android.exoplayer.downloadService.action.RELOAD_REQUIREMENTS"
            boolean r10 = r3.equals(r10)
            if (r10 == 0) goto L_0x0077
            r10 = 3
            goto L_0x0078
        L_0x006f:
            boolean r10 = r3.equals(r0)
            if (r10 == 0) goto L_0x0077
            r10 = 1
            goto L_0x0078
        L_0x0077:
            r10 = -1
        L_0x0078:
            if (r10 == 0) goto L_0x00b5
            if (r10 == r1) goto L_0x00b5
            java.lang.String r11 = "DownloadService"
            if (r10 == r7) goto L_0x009b
            if (r10 == r6) goto L_0x0097
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "Ignoring unrecognized action: "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6185b(r11, r9)
            goto L_0x00b5
        L_0x0097:
            r8.m19100c()
            goto L_0x00b5
        L_0x009b:
            java.lang.String r10 = "download_action"
            byte[] r9 = r9.getByteArrayExtra(r10)
            if (r9 != 0) goto L_0x00a9
            java.lang.String r9 = "Ignoring ADD action with no action data"
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6185b(r11, r9)
            goto L_0x00b5
        L_0x00a9:
            e.j.a.a.p0.a r10 = r8.f3507e     // Catch: IOException -> 0x00af
            r10.m7711a(r9)     // Catch: IOException -> 0x00af
            throw r2
        L_0x00af:
            r9 = move-exception
            java.lang.String r10 = "Failed to handle ADD action"
            p067e.p170j.p171a.p172a.p219w0.C4646o.m6187a(r11, r10, r9)
        L_0x00b5:
            e.j.a.a.q0.a r9 = r8.m19101b()
            boolean r9 = r9.m7679d(r8)
            if (r9 == 0) goto L_0x00c5
            e.j.a.a.p0.a r9 = r8.f3507e
            r9.m7713a()
            throw r2
        L_0x00c5:
            e.j.a.a.p0.a r9 = r8.f3507e
            r9.m7710b()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        m19102a("onTaskRemoved rootIntent: " + intent);
        this.f3511i = true;
    }
}
