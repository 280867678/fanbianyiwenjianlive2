package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.util.Log;
import com.google.android.exoplayer2.offline.a;
import com.google.android.exoplayer2.util.m;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class DownloadService extends Service {
    private static final HashMap<Class<? extends DownloadService>, Object> i = new HashMap<>();
    private final c a;
    @Nullable
    private final String b;
    @StringRes
    private final int c;
    private com.google.android.exoplayer2.offline.a d;
    private b e;
    private int f;
    private boolean g;
    private boolean h;

    /* loaded from: classes.dex */
    private final class b implements a.AbstractC0060a {
        private b(DownloadService downloadService) {
        }
    }

    /* loaded from: classes.dex */
    private final class c implements Runnable {
        public void a() {
            throw null;
        }
    }

    private void a(String str) {
    }

    private void b() {
        this.d.a();
        throw null;
    }

    protected abstract com.google.android.exoplayer2.offline.a a();

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        a("onCreate");
        String str = this.b;
        if (str != null) {
            m.a(this, str, this.c, 2);
        }
        this.d = a();
        this.e = new b();
        this.d.a(this.e);
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        a("onDestroy");
        this.a.a();
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        if (r3.equals("com.google.android.exoplayer.downloadService.action.INIT") != false) goto L32;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int onStartCommand(Intent intent, int i2, int i3) {
        String str;
        this.f = i3;
        char c2 = 0;
        this.h = false;
        if (intent != null) {
            str = intent.getAction();
            this.g |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(str);
        } else {
            str = null;
        }
        if (str == null) {
            str = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        a("onStartCommand action: " + str + " startId: " + i3);
        switch (str.hashCode()) {
            case -871181424:
                if (str.equals("com.google.android.exoplayer.downloadService.action.RESTART")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -382886238:
                if (str.equals("com.google.android.exoplayer.downloadService.action.ADD")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -337334865:
                if (str.equals("com.google.android.exoplayer.downloadService.action.START_DOWNLOADS")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1015676687:
                break;
            case 1286088717:
                if (str.equals("com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (!(c2 == 0 || c2 == 1)) {
            if (c2 == 2) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("download_action");
                if (byteArrayExtra == null) {
                    Log.e("DownloadService", "Ignoring ADD action with no action data");
                } else {
                    try {
                        this.d.a(byteArrayExtra);
                        throw null;
                    } catch (IOException e) {
                        Log.e("DownloadService", "Failed to handle ADD action", e);
                    }
                }
            } else if (c2 == 3) {
                this.d.c();
                throw null;
            } else if (c2 != 4) {
                Log.e("DownloadService", "Ignoring unrecognized action: " + str);
            } else {
                this.d.b();
                throw null;
            }
        }
        b();
        throw null;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        a("onTaskRemoved rootIntent: " + intent);
        this.h = true;
    }
}
