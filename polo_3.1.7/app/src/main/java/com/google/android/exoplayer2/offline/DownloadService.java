package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import e.j.a.a.p0.a;
import e.j.a.a.q0.b;
import e.j.a.a.w0.t;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {
    public static final HashMap<Class<? extends DownloadService>, d> j = new HashMap<>();
    public static final e.j.a.a.q0.a k = new e.j.a.a.q0.a(1, false, false);
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final c f2508b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f2509c;
    @StringRes

    /* renamed from: d  reason: collision with root package name */
    public final int f2510d;

    /* renamed from: e  reason: collision with root package name */
    public e.j.a.a.p0.a f2511e;

    /* renamed from: f  reason: collision with root package name */
    public b f2512f;

    /* renamed from: g  reason: collision with root package name */
    public int f2513g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2514h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2515i;

    /* loaded from: classes.dex */
    public final class b implements a.AbstractC0097a {
        public b(DownloadService downloadService) {
        }
    }

    /* loaded from: classes.dex */
    public final class c implements Runnable {
        public void a() {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public static final class d implements b.a {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final e.j.a.a.q0.c f2516a;

        /* renamed from: b  reason: collision with root package name */
        public final e.j.a.a.q0.b f2517b;

        public void a() {
            this.f2517b.a();
            e.j.a.a.q0.c cVar = this.f2516a;
            if (cVar != null) {
                cVar.cancel();
            }
        }
    }

    public abstract e.j.a.a.p0.a a();

    public final void a(String str) {
    }

    public e.j.a.a.q0.a b() {
        return k;
    }

    public final void c() {
        d remove = j.remove(DownloadService.class);
        if (remove != null) {
            remove.a();
            a("stopped watching requirements");
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        a("onCreate");
        String str = this.f2509c;
        if (str != null) {
            t.a(this, str, this.f2510d, 2);
        }
        this.f2511e = a();
        this.f2512f = new b();
        this.f2511e.a(this.f2512f);
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        a("onDestroy");
        c cVar = this.f2508b;
        if (cVar != null) {
            cVar.a();
            throw null;
        } else {
            this.f2511e.b(this.f2512f);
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
            r8.f2513g = r11
            r10 = 0
            r8.f2515i = r10
            java.lang.String r0 = "com.google.android.exoplayer.downloadService.action.RESTART"
            r1 = 1
            r2 = 0
            if (r9 == 0) goto L_0x0027
            java.lang.String r3 = r9.getAction()
            boolean r4 = r8.f2514h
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
            r8.f2514h = r4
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
            r8.a(r11)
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
            e.j.a.a.w0.o.b(r11, r9)
            goto L_0x00b5
        L_0x0097:
            r8.c()
            goto L_0x00b5
        L_0x009b:
            java.lang.String r10 = "download_action"
            byte[] r9 = r9.getByteArrayExtra(r10)
            if (r9 != 0) goto L_0x00a9
            java.lang.String r9 = "Ignoring ADD action with no action data"
            e.j.a.a.w0.o.b(r11, r9)
            goto L_0x00b5
        L_0x00a9:
            e.j.a.a.p0.a r10 = r8.f2511e     // Catch: IOException -> 0x00af
            r10.a(r9)     // Catch: IOException -> 0x00af
            throw r2
        L_0x00af:
            r9 = move-exception
            java.lang.String r10 = "Failed to handle ADD action"
            e.j.a.a.w0.o.a(r11, r10, r9)
        L_0x00b5:
            e.j.a.a.q0.a r9 = r8.b()
            boolean r9 = r9.d(r8)
            if (r9 == 0) goto L_0x00c5
            e.j.a.a.p0.a r9 = r8.f2511e
            r9.a()
            throw r2
        L_0x00c5:
            e.j.a.a.p0.a r9 = r8.f2511e
            r9.b()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.offline.DownloadService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        a("onTaskRemoved rootIntent: " + intent);
        this.f2515i = true;
    }
}
