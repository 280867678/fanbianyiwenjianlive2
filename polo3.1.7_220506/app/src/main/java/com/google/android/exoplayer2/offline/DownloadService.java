package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import java.io.IOException;
import java.util.HashMap;
import p067e.p170j.p171a.p172a.p194p0.DownloadManager;
import p067e.p170j.p171a.p172a.p195q0.Requirements;
import p067e.p170j.p171a.p172a.p195q0.RequirementsWatcher;
import p067e.p170j.p171a.p172a.p195q0.Scheduler;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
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
    */
    public int onStartCommand(Intent intent, int i, int i2) {
        String str;
        this.f3509g = i2;
        char c = 0;
        this.f3511i = false;
        if (intent != null) {
            str = intent.getAction();
            this.f3510h |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(str);
        } else {
            str = null;
        }
        if (str == null) {
            str = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        m19102a("onStartCommand action: " + str + " startId: " + i2);
        switch (str.hashCode()) {
            case -871181424:
                if (str.equals("com.google.android.exoplayer.downloadService.action.RESTART")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -608867945:
                if (str.equals("com.google.android.exoplayer.downloadService.action.RELOAD_REQUIREMENTS")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -382886238:
                if (str.equals("com.google.android.exoplayer.downloadService.action.ADD")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1015676687:
                break;
            default:
                c = 65535;
                break;
        }
        if (!(c == 0 || c == 1)) {
            if (c == 2) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("download_action");
                if (byteArrayExtra == null) {
                    C4646o.m6185b("DownloadService", "Ignoring ADD action with no action data");
                } else {
                    try {
                        this.f3507e.m7711a(byteArrayExtra);
                        throw null;
                    } catch (IOException e) {
                        C4646o.m6187a("DownloadService", "Failed to handle ADD action", e);
                    }
                }
            } else if (c != 3) {
                C4646o.m6185b("DownloadService", "Ignoring unrecognized action: " + str);
            } else {
                m19100c();
            }
        }
        if (m19101b().m7679d(this)) {
            this.f3507e.m7713a();
            throw null;
        }
        this.f3507e.m7710b();
        throw null;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        m19102a("onTaskRemoved rootIntent: " + intent);
        this.f3511i = true;
    }
}
