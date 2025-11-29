package com.niming.weipa.utils.p315a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;

/* renamed from: com.niming.weipa.utils.a.a */
/* loaded from: classes2.dex */
public class CountDownTimer {

    /* renamed from: e */
    private static final int f32600e = 520;

    /* renamed from: a */
    private long f32601a;

    /* renamed from: c */
    private long f32603c;

    /* renamed from: d */
    private long f32604d;

    /* renamed from: f */
    private long f32605f;

    /* renamed from: h */
    private TimerListener f32607h;

    /* renamed from: b */
    private boolean f32602b = false;

    /* renamed from: g */
    private boolean f32606g = false;
    @SuppressLint({"HandlerLeak"})

    /* renamed from: j */
    private Handler f32609j = new Handler() { // from class: com.niming.weipa.utils.a.a.1
        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            synchronized (CountDownTimer.this) {
                if (!CountDownTimer.this.f32602b) {
                    long elapsedRealtime = CountDownTimer.this.f32604d - SystemClock.elapsedRealtime();
                    if (elapsedRealtime <= 0) {
                        CountDownTimer.this.f32605f = 0L;
                        if (CountDownTimer.this.f32607h != null) {
                            CountDownTimer.this.f32607h.mo6637b();
                            CountTimeTools.m6641a("onFinish → millisLeft = " + elapsedRealtime);
                        }
                    } else if (elapsedRealtime < CountDownTimer.this.f32603c) {
                        CountDownTimer.this.f32605f = 0L;
                        CountTimeTools.m6641a("handleMessage → millisLeft < mCountdownInterval !");
                        sendMessageDelayed(obtainMessage(CountDownTimer.f32600e), elapsedRealtime);
                    } else {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        CountTimeTools.m6641a("before onTick → lastTickStart = " + elapsedRealtime2);
                        CountTimeTools.m6641a("before onTick → millisLeft = " + elapsedRealtime + ", seconds = " + (elapsedRealtime / 1000));
                        if (CountDownTimer.this.f32607h != null) {
                            CountDownTimer.this.f32607h.mo6638a(elapsedRealtime);
                            CountTimeTools.m6641a("after onTick → elapsedRealtime = " + SystemClock.elapsedRealtime());
                        }
                        CountDownTimer.this.f32605f = elapsedRealtime;
                        long elapsedRealtime3 = (elapsedRealtime2 + CountDownTimer.this.f32603c) - SystemClock.elapsedRealtime();
                        CountTimeTools.m6641a("after onTick → delay1 = " + elapsedRealtime3);
                        boolean z = false;
                        while (elapsedRealtime3 < 0) {
                            elapsedRealtime3 += CountDownTimer.this.f32603c;
                            z = true;
                        }
                        if (z) {
                            CountTimeTools.m6641a("after onTick执行超时 → delay2 = " + elapsedRealtime3);
                        }
                        sendMessageDelayed(obtainMessage(CountDownTimer.f32600e), elapsedRealtime3);
                    }
                }
            }
        }
    };

    /* renamed from: i */
    private boolean f32608i = true;

    public CountDownTimer() {
    }

    public CountDownTimer(long j, long j2) {
        this.f32601a = j + 20;
        this.f32603c = j2;
    }

    /* renamed from: a */
    public final synchronized void m6657a() {
        if (this.f32601a <= 0 && this.f32603c <= 0) {
            throw new RuntimeException("you must set the millisInFuture > 0 or countdownInterval >0");
        }
        this.f32602b = false;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f32604d = this.f32601a + elapsedRealtime;
        CountTimeTools.m6641a("start → mMillisInFuture = " + this.f32601a + ", seconds = " + (this.f32601a / 1000));
        CountTimeTools.m6641a("start → elapsedRealtime = " + elapsedRealtime + ", → mStopTimeInFuture = " + this.f32604d);
        this.f32606g = false;
        this.f32609j.sendMessage(this.f32609j.obtainMessage(f32600e));
        if (this.f32607h != null) {
            this.f32607h.mo6639a();
        }
    }

    /* renamed from: b */
    public final synchronized void m6652b() {
        if (this.f32609j != null) {
            this.f32606g = false;
            this.f32609j.removeMessages(f32600e);
            this.f32602b = true;
        }
    }

    /* renamed from: c */
    public final synchronized void m6649c() {
        if (this.f32609j != null) {
            if (!this.f32602b) {
                if (this.f32605f >= this.f32603c) {
                    if (!this.f32606g) {
                        this.f32609j.removeMessages(f32600e);
                        this.f32606g = true;
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final synchronized void m6647d() {
        if (this.f32601a <= 0 && this.f32603c <= 0) {
            throw new RuntimeException("you must set the millisInFuture > 0 or countdownInterval >0");
        }
        if (!this.f32602b) {
            if (this.f32605f >= this.f32603c && this.f32606g) {
                this.f32604d = SystemClock.elapsedRealtime() + this.f32605f;
                this.f32609j.sendMessage(this.f32609j.obtainMessage(f32600e));
                this.f32606g = false;
            }
        }
    }

    /* renamed from: a */
    public void m6656a(long j) {
        this.f32601a = j + 20;
    }

    /* renamed from: b */
    public void m6651b(long j) {
        this.f32603c = j;
    }

    /* renamed from: a */
    public void m6653a(TimerListener dVar) {
        this.f32607h = dVar;
    }
}
