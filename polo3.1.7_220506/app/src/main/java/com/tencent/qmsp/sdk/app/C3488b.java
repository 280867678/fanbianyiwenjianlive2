package com.tencent.qmsp.sdk.app;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.qmsp.sdk.p045f.C3573k;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* renamed from: com.tencent.qmsp.sdk.app.b */
/* loaded from: classes2.dex */
public class C3488b {

    /* renamed from: d */
    public static final byte[] f10387d = {20, 96, -116, 77, 47, 50, 121};

    /* renamed from: e */
    public static final byte[] f10388e = {20, 96, -116, 100, PublicSuffixDatabase.EXCEPTION_MARKER, 44, 121, -15, 42, 113, -73};

    /* renamed from: f */
    public static C3488b f10389f;

    /* renamed from: a */
    public List<HandlerThread> f10390a = new ArrayList();

    /* renamed from: b */
    public Handler f10391b;

    /* renamed from: c */
    public Handler f10392c;

    public C3488b() {
        this.f10391b = null;
        this.f10392c = null;
        this.f10391b = m12366a(C3573k.m12111a(f10387d));
        this.f10392c = m12366a(C3573k.m12111a(f10388e));
    }

    /* renamed from: a */
    private Handler m12366a(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f10390a.add(handlerThread);
        return handler;
    }

    /* renamed from: e */
    public static C3488b m12362e() {
        if (f10389f == null) {
            synchronized (C3488b.class) {
                if (f10389f == null) {
                    f10389f = new C3488b();
                }
            }
        }
        return f10389f;
    }

    /* renamed from: a */
    public void m12367a(Runnable runnable) {
        this.f10391b.post(runnable);
    }

    /* renamed from: a */
    public boolean m12368a() {
        for (HandlerThread handlerThread : this.f10390a) {
            if (handlerThread.getName().equalsIgnoreCase(C3573k.m12111a(f10387d))) {
                return handlerThread.isAlive();
            }
        }
        return false;
    }

    /* renamed from: b */
    public Looper m12365b() {
        return this.f10392c.getLooper();
    }

    /* renamed from: c */
    public Looper m12364c() {
        return this.f10391b.getLooper();
    }

    /* renamed from: d */
    public void m12363d() {
        Handler handler = this.f10391b;
        if (handler != null) {
            handler.getLooper().quit();
            this.f10391b = null;
        }
        Handler handler2 = this.f10392c;
        if (handler2 != null) {
            handler2.getLooper().quit();
            this.f10392c = null;
        }
        if (f10389f != null) {
            f10389f = null;
        }
    }
}
