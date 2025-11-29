package com.niming.weipa.utils.g0;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* compiled from: CountDownTimer.java */
/* loaded from: classes2.dex */
public class a {
    private static final int j = 520;

    /* renamed from: a  reason: collision with root package name */
    private long f9301a;

    /* renamed from: c  reason: collision with root package name */
    private long f9303c;

    /* renamed from: d  reason: collision with root package name */
    private long f9304d;
    private long e;
    private d g;

    /* renamed from: b  reason: collision with root package name */
    private boolean f9302b = false;
    private boolean f = false;
    @SuppressLint({"HandlerLeak"})
    private Handler i = new HandlerC0350a();
    private boolean h = true;

    /* compiled from: CountDownTimer.java */
    /* renamed from: com.niming.weipa.utils.g0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class HandlerC0350a extends Handler {
        HandlerC0350a() {
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            synchronized (a.this) {
                if (!a.this.f9302b) {
                    long elapsedRealtime = a.this.f9304d - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        a.this.e = 0L;
                        if (a.this.g != null) {
                            a.this.g.onFinish();
                            c.a("onFinish → millisLeft = " + elapsedRealtime);
                        }
                    } else if (elapsedRealtime < a.this.f9303c) {
                        a.this.e = 0L;
                        c.a("handleMessage → millisLeft < mCountdownInterval !");
                        sendMessageDelayed(obtainMessage(a.j), elapsedRealtime);
                    } else {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        c.a("before onTick → lastTickStart = " + elapsedRealtime2);
                        c.a("before onTick → millisLeft = " + elapsedRealtime + ", seconds = " + (elapsedRealtime / 1000));
                        if (a.this.g != null) {
                            a.this.g.a(elapsedRealtime);
                            c.a("after onTick → elapsedRealtime = " + SystemClock.elapsedRealtime());
                        }
                        a.this.e = elapsedRealtime;
                        long elapsedRealtime3 = (elapsedRealtime2 + a.this.f9303c) - SystemClock.elapsedRealtime();
                        c.a("after onTick → delay1 = " + elapsedRealtime3);
                        boolean z = false;
                        while (elapsedRealtime3 < 0) {
                            elapsedRealtime3 += a.this.f9303c;
                            z = true;
                        }
                        if (z) {
                            c.a("after onTick执行超时 → delay2 = " + elapsedRealtime3);
                        }
                        sendMessageDelayed(obtainMessage(a.j), elapsedRealtime3);
                    }
                }
            }
        }
    }

    public a() {
    }

    public final synchronized void b() {
        if (this.i != null) {
            if (!this.f9302b) {
                if (this.e >= this.f9303c) {
                    if (!this.f) {
                        this.i.removeMessages(j);
                        this.f = true;
                    }
                }
            }
        }
    }

    public final synchronized void c() {
        if (this.f9301a <= 0 && this.f9303c <= 0) {
            throw new RuntimeException("you must set the millisInFuture > 0 or countdownInterval >0");
        }
        if (!this.f9302b) {
            if (this.e >= this.f9303c && this.f) {
                this.f9304d = SystemClock.elapsedRealtime() + this.e;
                this.i.sendMessage(this.i.obtainMessage(j));
                this.f = false;
            }
        }
    }

    public final synchronized void d() {
        if (this.f9301a <= 0 && this.f9303c <= 0) {
            throw new RuntimeException("you must set the millisInFuture > 0 or countdownInterval >0");
        }
        this.f9302b = false;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f9304d = this.f9301a + elapsedRealtime;
        c.a("start → mMillisInFuture = " + this.f9301a + ", seconds = " + (this.f9301a / 1000));
        c.a("start → elapsedRealtime = " + elapsedRealtime + ", → mStopTimeInFuture = " + this.f9304d);
        this.f = false;
        this.i.sendMessage(this.i.obtainMessage(j));
        if (this.g != null) {
            this.g.onStart();
        }
    }

    public final synchronized void a() {
        if (this.i != null) {
            this.f = false;
            this.i.removeMessages(j);
            this.f9302b = true;
        }
    }

    public a(long j2, long j3) {
        this.f9301a = j2 + 20;
        this.f9303c = j3;
    }

    public void a(long j2) {
        this.f9303c = j2;
    }

    public void a(d dVar) {
        this.g = dVar;
    }

    public void b(long j2) {
        this.f9301a = j2 + 20;
    }
}
