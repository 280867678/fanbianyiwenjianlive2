package com.efs.sdk.p314pa.p315a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.p314pa.AbstractC4161PA;
import com.efs.sdk.p314pa.PAANRListener;
import com.efs.sdk.p314pa.PAMsgListener;
import com.efs.sdk.p314pa.p315a.C4167b;
import com.efs.sdk.p314pa.p315a.C4174g;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

/* renamed from: com.efs.sdk.pa.a.c */
/* loaded from: classes.dex */
public final class C4170c implements AbstractC4161PA {

    /* renamed from: a */
    private boolean f15493a;

    /* renamed from: c */
    private C4172e f15495c;

    /* renamed from: d */
    private C4173f f15496d;

    /* renamed from: e */
    private C4164a f15497e;

    /* renamed from: h */
    private boolean f15500h;

    /* renamed from: i */
    private boolean f15501i;

    /* renamed from: b */
    private Looper f15494b = Looper.myLooper();

    /* renamed from: f */
    private C4167b f15498f = new C4167b();

    /* renamed from: g */
    private C4174g f15499g = new C4174g();

    public C4170c(boolean z) {
        this.f15501i = z;
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void enableDumpToFile(String str) {
        FileOutputStream fileOutputStream;
        C4173f c4173f = this.f15496d;
        if (c4173f == null || str == null || str.trim().length() == 0) {
            return;
        }
        c4173f.f15510c = str;
        if (c4173f.f15511d != null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (Exception unused) {
        }
        try {
            c4173f.f15511d = new BufferedOutputStream(fileOutputStream);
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

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void enableLog(boolean z) {
        this.f15493a = z;
        this.f15498f.f15487b = z;
        this.f15499g.f15513b = z;
        C4173f c4173f = this.f15496d;
        if (c4173f != null) {
            c4173f.f15509b = z;
        }
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final int endCalFPS(String str) {
        if (!this.f15500h) {
            return -1;
        }
        C4167b c4167b = this.f15498f;
        int i = 0;
        if (str != null && str.trim().length() != 0) {
            C4167b.C4168a c4168a = c4167b.f15486a.get(str);
            if (c4168a == null) {
                return 0;
            }
            View view = c4168a.f15491d;
            if (view != null && c4168a.f15490c != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(c4168a.f15490c);
            }
            c4167b.f15486a.remove(str);
            int currentTimeMillis = (int) (((float) c4168a.f15489b) / (((float) (System.currentTimeMillis() - c4168a.f15488a)) / 1000.0f));
            if (currentTimeMillis > 0) {
                i = currentTimeMillis;
            }
            if (c4167b.f15487b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i);
            }
        }
        return i;
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final long endCalTime(String str) {
        if (!this.f15500h) {
            return -1L;
        }
        C4174g c4174g = this.f15499g;
        long j = 0;
        if (str != null && str.trim().length() != 0) {
            C4174g.C4175a c4175a = c4174g.f15512a.get(str);
            if (c4175a == null) {
                return 0L;
            }
            c4174g.f15512a.remove(str);
            j = System.currentTimeMillis() - c4175a.f15514a;
            if (c4174g.f15513b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + j);
            }
        }
        return j;
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, 2000L);
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j) {
        registerPAANRListener(context, pAANRListener, j, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j, Thread thread) {
        if (this.f15497e == null) {
            this.f15497e = thread != null ? new C4164a((Application) context.getApplicationContext(), j) : new C4164a((Application) context.getApplicationContext(), j, false);
        }
        this.f15497e.f15475h = pAANRListener;
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.f15495c == null) {
            this.f15495c = new C4172e();
        }
        this.f15494b.setMessageLogging(this.f15495c);
        if (this.f15496d == null) {
            this.f15496d = new C4173f();
        }
        C4173f c4173f = this.f15496d;
        c4173f.f15509b = this.f15493a;
        c4173f.f15508a = pAMsgListener;
        this.f15495c.f15502a.add(c4173f);
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void start() {
        if (this.f15501i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.f15500h = true;
            C4172e c4172e = this.f15495c;
            if (c4172e != null) {
                this.f15494b.setMessageLogging(c4172e);
            }
            C4164a c4164a = this.f15497e;
            if (c4164a == null || !c4164a.f15473f) {
                return;
            }
            c4164a.f15473f = false;
            c4164a.f15474g.post(c4164a.f15480m);
            c4164a.f15477j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void startCalFPS(String str, View view) {
        if (!this.f15500h) {
            return;
        }
        C4167b c4167b = this.f15498f;
        if (str == null || str.trim().length() == 0 || view == null || c4167b.f15486a.get(str) != null) {
            return;
        }
        final C4167b.C4168a c4168a = new C4167b.C4168a((byte) 0);
        c4168a.f15491d = view;
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                c4168a.f15489b++;
                return true;
            }
        };
        c4168a.f15490c = onPreDrawListener;
        c4168a.f15491d.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        c4168a.f15488a = System.currentTimeMillis();
        c4167b.f15486a.put(str, c4168a);
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void startCalTime(String str) {
        if (!this.f15500h) {
            return;
        }
        C4174g c4174g = this.f15499g;
        if (str == null || str.trim().length() == 0 || c4174g.f15512a.get(str) != null) {
            return;
        }
        C4174g.C4175a c4175a = new C4174g.C4175a((byte) 0);
        c4175a.f15514a = System.currentTimeMillis();
        c4174g.f15512a.put(str, c4175a);
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void stop() {
        this.f15500h = false;
        this.f15494b.setMessageLogging(null);
        C4164a c4164a = this.f15497e;
        if (c4164a != null) {
            c4164a.f15473f = true;
            c4164a.f15474g.removeCallbacksAndMessages(null);
            c4164a.f15468a = true;
        }
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void unRegisterPAMsgListener() {
        C4173f c4173f = this.f15496d;
        if (c4173f != null) {
            c4173f.f15508a = null;
        }
        C4172e c4172e = this.f15495c;
        if (c4172e != null) {
            c4172e.f15502a.remove(c4173f);
        }
    }

    @Override // com.efs.sdk.p314pa.AbstractC4161PA
    public final void unregisterPAANRListener() {
    }
}
