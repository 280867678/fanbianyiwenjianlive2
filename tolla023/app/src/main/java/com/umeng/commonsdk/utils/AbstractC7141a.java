package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: com.umeng.commonsdk.utils.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7141a {

    /* renamed from: e */
    private static final int f28938e = 1;

    /* renamed from: a */
    private final long f28939a;

    /* renamed from: b */
    private final long f28940b;

    /* renamed from: c */
    private long f28941c;

    /* renamed from: f */
    private HandlerThread f28943f;

    /* renamed from: g */
    private Handler f28944g;

    /* renamed from: d */
    private boolean f28942d = false;

    /* renamed from: h */
    private Handler.Callback f28945h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (AbstractC7141a.this) {
                if (AbstractC7141a.this.f28942d) {
                    return true;
                }
                long elapsedRealtime = AbstractC7141a.this.f28941c - SystemClock.elapsedRealtime();
                if (elapsedRealtime <= 0) {
                    AbstractC7141a.this.m2938c();
                    if (AbstractC7141a.this.f28943f != null) {
                        AbstractC7141a.this.f28943f.quit();
                    }
                } else if (elapsedRealtime < AbstractC7141a.this.f28940b) {
                    AbstractC7141a.this.f28944g.sendMessageDelayed(AbstractC7141a.this.f28944g.obtainMessage(1), elapsedRealtime);
                } else {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    AbstractC7141a.this.m2942a(elapsedRealtime);
                    long elapsedRealtime3 = (elapsedRealtime2 + AbstractC7141a.this.f28940b) - SystemClock.elapsedRealtime();
                    while (elapsedRealtime3 < 0) {
                        elapsedRealtime3 += AbstractC7141a.this.f28940b;
                    }
                    AbstractC7141a.this.f28944g.sendMessageDelayed(AbstractC7141a.this.f28944g.obtainMessage(1), elapsedRealtime3);
                }
                return false;
            }
        }
    };

    public AbstractC7141a(long j, long j2) {
        Handler handler;
        this.f28939a = j;
        this.f28940b = j2;
        if (!m2936d()) {
            HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
            this.f28943f = handlerThread;
            handlerThread.start();
            handler = new Handler(this.f28943f.getLooper(), this.f28945h);
        } else {
            handler = new Handler(this.f28945h);
        }
        this.f28944g = handler;
    }

    /* renamed from: d */
    private boolean m2936d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    /* renamed from: a */
    public final synchronized void m2943a() {
        this.f28942d = true;
        this.f28944g.removeMessages(1);
    }

    /* renamed from: a */
    public abstract void m2942a(long j);

    /* renamed from: b */
    public final synchronized AbstractC7141a m2940b() {
        this.f28942d = false;
        if (this.f28939a <= 0) {
            m2938c();
            return this;
        }
        this.f28941c = SystemClock.elapsedRealtime() + this.f28939a;
        Handler handler = this.f28944g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* renamed from: c */
    public abstract void m2938c();
}
