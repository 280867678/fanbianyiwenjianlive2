package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: com.umeng.commonsdk.utils.a */
/* loaded from: classes.dex */
public abstract class AbstractC6772a {

    /* renamed from: e */
    private static final int f25331e = 1;

    /* renamed from: a */
    private final long f25332a;

    /* renamed from: b */
    private final long f25333b;

    /* renamed from: c */
    private long f25334c;

    /* renamed from: f */
    private HandlerThread f25336f;

    /* renamed from: g */
    private Handler f25337g;

    /* renamed from: d */
    private boolean f25335d = false;

    /* renamed from: h */
    private Handler.Callback f25338h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (AbstractC6772a.this) {
                if (AbstractC6772a.this.f25335d) {
                    return true;
                }
                long elapsedRealtime = AbstractC6772a.this.f25334c - SystemClock.elapsedRealtime();
                if (elapsedRealtime <= 0) {
                    AbstractC6772a.this.mo24281c();
                    if (AbstractC6772a.this.f25336f != null) {
                        AbstractC6772a.this.f25336f.quit();
                    }
                } else if (elapsedRealtime < AbstractC6772a.this.f25333b) {
                    AbstractC6772a.this.f25337g.sendMessageDelayed(AbstractC6772a.this.f25337g.obtainMessage(1), elapsedRealtime);
                } else {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    AbstractC6772a.this.mo24279a(elapsedRealtime);
                    long elapsedRealtime3 = (elapsedRealtime2 + AbstractC6772a.this.f25333b) - SystemClock.elapsedRealtime();
                    while (elapsedRealtime3 < 0) {
                        elapsedRealtime3 += AbstractC6772a.this.f25333b;
                    }
                    AbstractC6772a.this.f25337g.sendMessageDelayed(AbstractC6772a.this.f25337g.obtainMessage(1), elapsedRealtime3);
                }
                return false;
            }
        }
    };

    public AbstractC6772a(long j, long j2) {
        Handler handler;
        this.f25332a = j;
        this.f25333b = j2;
        if (!m29507d()) {
            HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
            this.f25336f = handlerThread;
            handlerThread.start();
            handler = new Handler(this.f25336f.getLooper(), this.f25338h);
        } else {
            handler = new Handler(this.f25338h);
        }
        this.f25337g = handler;
    }

    /* renamed from: d */
    private boolean m29507d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    /* renamed from: a */
    public final synchronized void mo24278a() {
        this.f25335d = true;
        this.f25337g.removeMessages(1);
    }

    /* renamed from: a */
    public abstract void mo24279a(long j);

    /* renamed from: b */
    public final synchronized AbstractC6772a mo24280b() {
        this.f25335d = false;
        if (this.f25332a <= 0) {
            mo24281c();
            return this;
        }
        this.f25334c = SystemClock.elapsedRealtime() + this.f25332a;
        Handler handler = this.f25337g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }

    /* renamed from: c */
    public abstract void mo24281c();
}
