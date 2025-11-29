package com.tencent.qmsp.sdk.app;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.qmsp.sdk.f.k;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* loaded from: classes2.dex */
public class b {

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f6411d = {20, 96, -116, 77, 47, 50, 121};

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f6412e = {20, 96, -116, 100, PublicSuffixDatabase.EXCEPTION_MARKER, 44, 121, -15, 42, 113, -73};

    /* renamed from: f  reason: collision with root package name */
    public static b f6413f;

    /* renamed from: a  reason: collision with root package name */
    public List<HandlerThread> f6414a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    public Handler f6415b;

    /* renamed from: c  reason: collision with root package name */
    public Handler f6416c;

    public b() {
        this.f6415b = null;
        this.f6416c = null;
        this.f6415b = a(k.a(f6411d));
        this.f6416c = a(k.a(f6412e));
    }

    private Handler a(String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f6414a.add(handlerThread);
        return handler;
    }

    public static b e() {
        if (f6413f == null) {
            synchronized (b.class) {
                if (f6413f == null) {
                    f6413f = new b();
                }
            }
        }
        return f6413f;
    }

    public void a(Runnable runnable) {
        this.f6415b.post(runnable);
    }

    public boolean a() {
        for (HandlerThread handlerThread : this.f6414a) {
            if (handlerThread.getName().equalsIgnoreCase(k.a(f6411d))) {
                return handlerThread.isAlive();
            }
        }
        return false;
    }

    public Looper b() {
        return this.f6416c.getLooper();
    }

    public Looper c() {
        return this.f6415b.getLooper();
    }

    public void d() {
        Handler handler = this.f6415b;
        if (handler != null) {
            handler.getLooper().quit();
            this.f6415b = null;
        }
        Handler handler2 = this.f6416c;
        if (handler2 != null) {
            handler2.getLooper().quit();
            this.f6416c = null;
        }
        if (f6413f != null) {
            f6413f = null;
        }
    }
}
