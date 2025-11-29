package com.efs.sdk.pa.a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.pa.PA;
import com.efs.sdk.pa.PAANRListener;
import com.efs.sdk.pa.PAMsgListener;
import com.efs.sdk.pa.a.b;
import com.efs.sdk.pa.a.g;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

/* loaded from: classes7.dex */
public final class c implements PA {

    /* renamed from: a  reason: collision with root package name */
    private boolean f1311a;
    private e c;
    private f d;
    private a e;
    private boolean h;
    private boolean i;

    /* renamed from: b  reason: collision with root package name */
    private Looper f1312b = Looper.myLooper();
    private b f = new b();
    private g g = new g();

    @Override // com.efs.sdk.pa.PA
    public final void unregisterPAANRListener() {
    }

    public c(boolean z) {
        this.i = z;
    }

    @Override // com.efs.sdk.pa.PA
    public final void start() {
        if (this.i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.h = true;
            e eVar = this.c;
            if (eVar != null) {
                this.f1312b.setMessageLogging(eVar);
            }
            a aVar = this.e;
            if (aVar == null || !aVar.f) {
                return;
            }
            aVar.f = false;
            aVar.g.post(aVar.m);
            aVar.j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.pa.PA
    public final void stop() {
        this.h = false;
        this.f1312b.setMessageLogging(null);
        a aVar = this.e;
        if (aVar != null) {
            aVar.f = true;
            aVar.g.removeCallbacksAndMessages(null);
            aVar.f1302a = true;
        }
    }

    @Override // com.efs.sdk.pa.PA
    public final void startCalFPS(String str, View view) {
        if (!this.h) {
            return;
        }
        b bVar = this.f;
        if (str == null || str.trim().length() == 0 || view == null || bVar.f1306a.get(str) != null) {
            return;
        }
        final b.a aVar = new b.a((byte) 0);
        if (view != null) {
            aVar.d = view;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    aVar.f1309b++;
                    return true;
                }
            };
            aVar.c = onPreDrawListener;
            aVar.d.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
            aVar.f1308a = System.currentTimeMillis();
        }
        bVar.f1306a.put(str, aVar);
    }

    @Override // com.efs.sdk.pa.PA
    public final int endCalFPS(String str) {
        if (!this.h) {
            return -1;
        }
        b bVar = this.f;
        int i = 0;
        if (str != null && str.trim().length() != 0) {
            b.a aVar = bVar.f1306a.get(str);
            if (aVar == null) {
                return 0;
            }
            if (aVar.d != null && aVar.c != null) {
                aVar.d.getViewTreeObserver().removeOnPreDrawListener(aVar.c);
            }
            bVar.f1306a.remove(str);
            int currentTimeMillis = (int) (((float) aVar.f1309b) / (((float) (System.currentTimeMillis() - aVar.f1308a)) / 1000.0f));
            if (currentTimeMillis > 0) {
                i = currentTimeMillis;
            }
            if (bVar.f1307b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i);
            }
        }
        return i;
    }

    @Override // com.efs.sdk.pa.PA
    public final void startCalTime(String str) {
        if (!this.h) {
            return;
        }
        g gVar = this.g;
        if (str == null || str.trim().length() == 0 || gVar.f1317a.get(str) != null) {
            return;
        }
        g.a aVar = new g.a((byte) 0);
        aVar.f1319a = System.currentTimeMillis();
        gVar.f1317a.put(str, aVar);
    }

    @Override // com.efs.sdk.pa.PA
    public final long endCalTime(String str) {
        if (!this.h) {
            return -1L;
        }
        g gVar = this.g;
        long j = 0;
        if (str != null && str.trim().length() != 0) {
            g.a aVar = gVar.f1317a.get(str);
            if (aVar == null) {
                return 0L;
            }
            gVar.f1317a.remove(str);
            j = System.currentTimeMillis() - aVar.f1319a;
            if (gVar.f1318b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + j);
            }
        }
        return j;
    }

    @Override // com.efs.sdk.pa.PA
    public final void enableLog(boolean z) {
        this.f1311a = z;
        this.f.f1307b = z;
        this.g.f1318b = z;
        f fVar = this.d;
        if (fVar != null) {
            fVar.f1316b = z;
        }
    }

    @Override // com.efs.sdk.pa.PA
    public final void enableDumpToFile(String str) {
        FileOutputStream fileOutputStream;
        f fVar = this.d;
        if (fVar == null || str == null || str.trim().length() == 0) {
            return;
        }
        fVar.c = str;
        if (fVar.d != null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (Exception unused) {
        }
        try {
            fVar.d = new BufferedOutputStream(fileOutputStream);
        } catch (Exception unused2) {
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 == null) {
                return;
            }
            try {
                fileOutputStream2.close();
            } catch (Exception unused3) {
            }
        }
    }

    @Override // com.efs.sdk.pa.PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.c == null) {
            this.c = new e();
        }
        this.f1312b.setMessageLogging(this.c);
        if (this.d == null) {
            this.d = new f();
        }
        this.d.f1316b = this.f1311a;
        this.d.f1315a = pAMsgListener;
        e eVar = this.c;
        eVar.f1313a.add(this.d);
    }

    @Override // com.efs.sdk.pa.PA
    public final void unRegisterPAMsgListener() {
        f fVar = this.d;
        if (fVar != null) {
            fVar.f1315a = null;
        }
        e eVar = this.c;
        if (eVar != null) {
            eVar.f1313a.remove(this.d);
        }
    }

    @Override // com.efs.sdk.pa.PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, 2000L);
    }

    @Override // com.efs.sdk.pa.PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j) {
        registerPAANRListener(context, pAANRListener, j, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.pa.PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j, Thread thread) {
        if (this.e == null) {
            if (thread != null) {
                this.e = new a((Application) context.getApplicationContext(), j);
            } else {
                this.e = new a((Application) context.getApplicationContext(), j, false);
            }
        }
        this.e.h = pAANRListener;
    }
}
