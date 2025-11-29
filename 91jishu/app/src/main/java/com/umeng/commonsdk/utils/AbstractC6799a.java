package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: com.umeng.commonsdk.utils.a */
/* loaded from: classes.dex */
public abstract class AbstractC6799a {

    /* renamed from: e */
    private static final int f28180e = 1;

    /* renamed from: a */
    private final long f28181a;

    /* renamed from: b */
    private final long f28182b;

    /* renamed from: c */
    private long f28183c;

    /* renamed from: f */
    private HandlerThread f28185f;

    /* renamed from: g */
    private Handler f28186g;

    /* renamed from: d */
    private boolean f28184d = false;

    /* renamed from: h */
    private Handler.Callback f28187h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (AbstractC6799a.this) {
                if (AbstractC6799a.this.f28184d) {
                    return true;
                }
                long elapsedRealtime = AbstractC6799a.this.f28183c - SystemClock.elapsedRealtime();
                if (elapsedRealtime <= 0) {
                    AbstractC6799a.this.m2809c();
                    if (AbstractC6799a.this.f28185f != null) {
                        AbstractC6799a.this.f28185f.quit();
                    }
                } else if (elapsedRealtime < AbstractC6799a.this.f28182b) {
                    AbstractC6799a.this.f28186g.sendMessageDelayed(AbstractC6799a.this.f28186g.obtainMessage(1), elapsedRealtime);
                } else {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    AbstractC6799a.this.m2813a(elapsedRealtime);
                    long elapsedRealtime3 = (elapsedRealtime2 + AbstractC6799a.this.f28182b) - SystemClock.elapsedRealtime();
                    while (elapsedRealtime3 < 0) {
                        elapsedRealtime3 += AbstractC6799a.this.f28182b;
                    }
                    AbstractC6799a.this.f28186g.sendMessageDelayed(AbstractC6799a.this.f28186g.obtainMessage(1), elapsedRealtime3);
                }
                return false;
            }
        }
    };

    public AbstractC6799a(long j, long j2) {
        Handler handler;
        this.f28181a = j;
        this.f28182b = j2;
        if (!m2807d()) {
            HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
            this.f28185f = handlerThread;
            handlerThread.start();
            handler = new Handler(this.f28185f.getLooper(), this.f28187h);
        } else {
            handler = new Handler(this.f28187h);
        }
        this.f28186g = handler;
    }

    /* renamed from: d */
    private boolean m2807d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    /* renamed from: a */
    public final synchronized void m2814a() {
        this.f28184d = true;
        this.f28186g.removeMessages(1);
    }

    /* renamed from: a */
    public abstract void m2813a(long j);

    /* renamed from: b */
    public final synchronized AbstractC6799a m2811b() {
        this.f28184d = false;
        if (this.f28181a <= 0) {
            m2809c();
            return this;
        }
        this.f28183c = SystemClock.elapsedRealtime() + this.f28181a;
        Handler handler = this.f28186g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* renamed from: c */
    public abstract void m2809c();
}
