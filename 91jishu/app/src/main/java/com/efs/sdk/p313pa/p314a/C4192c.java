package com.efs.sdk.p313pa.p314a;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.p313pa.AbstractC4183PA;
import com.efs.sdk.p313pa.PAANRListener;
import com.efs.sdk.p313pa.PAMsgListener;
import com.efs.sdk.p313pa.p314a.C4189b;
import com.efs.sdk.p313pa.p314a.C4196g;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

/* renamed from: com.efs.sdk.pa.a.c */
/* loaded from: classes.dex */
public final class C4192c implements AbstractC4183PA {

    /* renamed from: a */
    private boolean f15505a;

    /* renamed from: c */
    private C4194e f15507c;

    /* renamed from: d */
    private C4195f f15508d;

    /* renamed from: e */
    private C4186a f15509e;

    /* renamed from: h */
    private boolean f15512h;

    /* renamed from: i */
    private boolean f15513i;

    /* renamed from: b */
    private Looper f15506b = Looper.myLooper();

    /* renamed from: f */
    private C4189b f15510f = new C4189b();

    /* renamed from: g */
    private C4196g f15511g = new C4196g();

    public C4192c(boolean z) {
        this.f15513i = z;
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void enableDumpToFile(String str) {
        FileOutputStream fileOutputStream;
        C4195f c4195f = this.f15508d;
        if (c4195f == null || str == null || str.trim().length() == 0) {
            return;
        }
        c4195f.f15522c = str;
        if (c4195f.f15523d != null) {
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
        } catch (Exception unused) {
        }
        try {
            c4195f.f15523d = new BufferedOutputStream(fileOutputStream);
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

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void enableLog(boolean z) {
        this.f15505a = z;
        this.f15510f.f15499b = z;
        this.f15511g.f15525b = z;
        C4195f c4195f = this.f15508d;
        if (c4195f != null) {
            c4195f.f15521b = z;
        }
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final int endCalFPS(String str) {
        if (!this.f15512h) {
            return -1;
        }
        C4189b c4189b = this.f15510f;
        int i = 0;
        if (str != null && str.trim().length() != 0) {
            C4189b.C4190a c4190a = c4189b.f15498a.get(str);
            if (c4190a == null) {
                return 0;
            }
            View view = c4190a.f15503d;
            if (view != null && c4190a.f15502c != null) {
                view.getViewTreeObserver().removeOnPreDrawListener(c4190a.f15502c);
            }
            c4189b.f15498a.remove(str);
            int currentTimeMillis = (int) (((float) c4190a.f15501b) / (((float) (System.currentTimeMillis() - c4190a.f15500a)) / 1000.0f));
            if (currentTimeMillis > 0) {
                i = currentTimeMillis;
            }
            if (c4189b.f15499b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",fps=" + i);
            }
        }
        return i;
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final long endCalTime(String str) {
        if (!this.f15512h) {
            return -1L;
        }
        C4196g c4196g = this.f15511g;
        long j = 0;
        if (str != null && str.trim().length() != 0) {
            C4196g.C4197a c4197a = c4196g.f15524a.get(str);
            if (c4197a == null) {
                return 0L;
            }
            c4196g.f15524a.remove(str);
            j = System.currentTimeMillis() - c4197a.f15526a;
            if (c4196g.f15525b) {
                Log.e("PerformanceAnalyze", "key=" + str + ",consumeTime=" + j);
            }
        }
        return j;
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener) {
        registerPAANRListener(context, pAANRListener, 2000L);
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j) {
        registerPAANRListener(context, pAANRListener, j, Looper.getMainLooper().getThread());
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void registerPAANRListener(Context context, PAANRListener pAANRListener, long j, Thread thread) {
        if (this.f15509e == null) {
            this.f15509e = thread != null ? new C4186a((Application) context.getApplicationContext(), j) : new C4186a((Application) context.getApplicationContext(), j, false);
        }
        this.f15509e.f15487h = pAANRListener;
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void registerPAMsgListener(PAMsgListener pAMsgListener) {
        if (this.f15507c == null) {
            this.f15507c = new C4194e();
        }
        this.f15506b.setMessageLogging(this.f15507c);
        if (this.f15508d == null) {
            this.f15508d = new C4195f();
        }
        C4195f c4195f = this.f15508d;
        c4195f.f15521b = this.f15505a;
        c4195f.f15520a = pAMsgListener;
        this.f15507c.f15514a.add(c4195f);
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void start() {
        if (this.f15513i || IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
            this.f15512h = true;
            C4194e c4194e = this.f15507c;
            if (c4194e != null) {
                this.f15506b.setMessageLogging(c4194e);
            }
            C4186a c4186a = this.f15509e;
            if (c4186a == null || !c4186a.f15485f) {
                return;
            }
            c4186a.f15485f = false;
            c4186a.f15486g.post(c4186a.f15492m);
            c4186a.f15489j = SystemClock.uptimeMillis();
        }
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void startCalFPS(String str, View view) {
        if (!this.f15512h) {
            return;
        }
        C4189b c4189b = this.f15510f;
        if (str == null || str.trim().length() == 0 || view == null || c4189b.f15498a.get(str) != null) {
            return;
        }
        final C4189b.C4190a c4190a = new C4189b.C4190a((byte) 0);
        c4190a.f15503d = view;
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.efs.sdk.pa.a.b.a.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                c4190a.f15501b++;
                return true;
            }
        };
        c4190a.f15502c = onPreDrawListener;
        c4190a.f15503d.getViewTreeObserver().addOnPreDrawListener(onPreDrawListener);
        c4190a.f15500a = System.currentTimeMillis();
        c4189b.f15498a.put(str, c4190a);
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void startCalTime(String str) {
        if (!this.f15512h) {
            return;
        }
        C4196g c4196g = this.f15511g;
        if (str == null || str.trim().length() == 0 || c4196g.f15524a.get(str) != null) {
            return;
        }
        C4196g.C4197a c4197a = new C4196g.C4197a((byte) 0);
        c4197a.f15526a = System.currentTimeMillis();
        c4196g.f15524a.put(str, c4197a);
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void stop() {
        this.f15512h = false;
        this.f15506b.setMessageLogging(null);
        C4186a c4186a = this.f15509e;
        if (c4186a != null) {
            c4186a.f15485f = true;
            c4186a.f15486g.removeCallbacksAndMessages(null);
            c4186a.f15480a = true;
        }
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void unRegisterPAMsgListener() {
        C4195f c4195f = this.f15508d;
        if (c4195f != null) {
            c4195f.f15520a = null;
        }
        C4194e c4194e = this.f15507c;
        if (c4194e != null) {
            c4194e.f15514a.remove(c4195f);
        }
    }

    @Override // com.efs.sdk.p313pa.AbstractC4183PA
    public final void unregisterPAANRListener() {
    }
}
