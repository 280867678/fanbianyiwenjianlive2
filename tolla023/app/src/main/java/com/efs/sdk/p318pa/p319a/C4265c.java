package com.efs.sdk.p318pa.p319a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.p318pa.AbstractC4256PA;
import com.efs.sdk.p318pa.PAANRListener;
import com.efs.sdk.p318pa.PAMsgListener;
import com.efs.sdk.p318pa.p319a.C4262b;
import com.efs.sdk.p318pa.p319a.C4269g;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

/* renamed from: com.efs.sdk.pa.a.c */
/* loaded from: classes.dex */
public final class C4265c implements AbstractC4256PA {

    /* renamed from: a */
    private boolean f15678a;

    /* renamed from: c */
    private C4267e f15680c;

    /* renamed from: d */
    private C4268f f15681d;

    /* renamed from: e */
    private C4259a f15682e;

    /* renamed from: h */
    private boolean f15685h;

    /* renamed from: i */
    private boolean f15686i;

    /* renamed from: b */
    private Looper f15679b = Looper.myLooper();

    /* renamed from: f */
    private C4262b f15683f = new C4262b();

    /* renamed from: g */
    private C4269g f15684g = new C4269g();

    public C4265c(boolean z) {
        this.f15686i = z;
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void enableDumpToFile(String str) {
        FileOutputStream fileOutputStream;
        C4268f c4268f = this.f15681d;
        if (c4268f == null || str == null || str.trim().length() == 0) {
            return;
        }
        c4268f.f15695c = str;
        if (c4268f.f15696d != null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (Exception unused) {
        }
        try {
            c4268f.f15696d = new BufferedOutputStream(fileOutputStream);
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

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void enableLog(boolean z) {
        this.f15678a = z;
        this.f15683f.f15672b = z;
        this.f15684g.f15698b = z;
        C4268f c4268f = this.f15681d;
        if (c4268f != null) {
            c4268f.f15694b = z;
        }
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final int endCalFPS(String str) {
        if (!this.f15685h) {
            return -1;
        }
        C4262b c4262b = this.f15683f;
        int i = 0;
        if (str != null && str.trim().length() != 0) {
            C4262b.C4263a c4263a = c4262b.f15671a.get(str);
            if (c4263a == null) {
                return 0;
            }
            View view = c4263a.f15676d;
            if (view != null && c4263a.f15675c != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(c4263a.f15675c);
            }
            c4262b.f15671a.remove(str);
            int currentTimeMillis = (int) (((float) c4263a.f15674b) / (((float) (System.currentTimeMillis() - c4263a.f15673a)) / 1000.0f));
            if (currentTimeMillis > 0) {
                i = currentTimeMillis;
            }
            if (c4262b.f15672b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i);
            }
        }
        return i;
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final long endCalTime(String str) {
        if (!this.f15685h) {
            return -1L;
        }
        C4269g c4269g = this.f15684g;
        long j = 0;
        if (str != null && str.trim().length() != 0) {
            C4269g.C4270a c4270a = c4269g.f15697a.get(str);
            if (c4270a == null) {
                return 0L;
            }
            c4269g.f15697a.remove(str);
            j = System.currentTimeMillis() - c4270a.f15699a;
            if (c4269g.f15698b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + j);
            }
        }
        return j;
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, 2000L);
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j) {
        registerPAANRListener(context, pAANRListener, j, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j, Thread thread) {
        if (this.f15682e == null) {
            this.f15682e = thread != null ? new C4259a((Application) context.getApplicationContext(), j) : new C4259a((Application) context.getApplicationContext(), j, false);
        }
        this.f15682e.f15660h = pAANRListener;
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.f15680c == null) {
            this.f15680c = new C4267e();
        }
        this.f15679b.setMessageLogging(this.f15680c);
        if (this.f15681d == null) {
            this.f15681d = new C4268f();
        }
        C4268f c4268f = this.f15681d;
        c4268f.f15694b = this.f15678a;
        c4268f.f15693a = pAMsgListener;
        this.f15680c.f15687a.add(c4268f);
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void start() {
        if (this.f15686i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.f15685h = true;
            C4267e c4267e = this.f15680c;
            if (c4267e != null) {
                this.f15679b.setMessageLogging(c4267e);
            }
            C4259a c4259a = this.f15682e;
            if (c4259a == null || !c4259a.f15658f) {
                return;
            }
            c4259a.f15658f = false;
            c4259a.f15659g.post(c4259a.f15665m);
            c4259a.f15662j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void startCalFPS(String str, View view) {
        if (!this.f15685h) {
            return;
        }
        C4262b c4262b = this.f15683f;
        if (str == null || str.trim().length() == 0 || view == null || c4262b.f15671a.get(str) != null) {
            return;
        }
        final C4262b.C4263a c4263a = new C4262b.C4263a((byte) 0);
        c4263a.f15676d = view;
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                c4263a.f15674b++;
                return true;
            }
        };
        c4263a.f15675c = onPreDrawListener;
        c4263a.f15676d.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        c4263a.f15673a = System.currentTimeMillis();
        c4262b.f15671a.put(str, c4263a);
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void startCalTime(String str) {
        if (!this.f15685h) {
            return;
        }
        C4269g c4269g = this.f15684g;
        if (str == null || str.trim().length() == 0 || c4269g.f15697a.get(str) != null) {
            return;
        }
        C4269g.C4270a c4270a = new C4269g.C4270a((byte) 0);
        c4270a.f15699a = System.currentTimeMillis();
        c4269g.f15697a.put(str, c4270a);
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void stop() {
        this.f15685h = false;
        this.f15679b.setMessageLogging(null);
        C4259a c4259a = this.f15682e;
        if (c4259a != null) {
            c4259a.f15658f = true;
            c4259a.f15659g.removeCallbacksAndMessages(null);
            c4259a.f15653a = true;
        }
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void unRegisterPAMsgListener() {
        C4268f c4268f = this.f15681d;
        if (c4268f != null) {
            c4268f.f15693a = null;
        }
        C4267e c4267e = this.f15680c;
        if (c4267e != null) {
            c4267e.f15687a.remove(c4268f);
        }
    }

    @Override // com.efs.sdk.p318pa.AbstractC4256PA
    public final void unregisterPAANRListener() {
    }
}
