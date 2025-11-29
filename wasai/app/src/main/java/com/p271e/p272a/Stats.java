package com.p271e.p272a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.e.a.aa */
/* loaded from: classes.dex */
public class Stats {

    /* renamed from: b */
    final AbstractC2975d f14583b;

    /* renamed from: d */
    long f14585d;

    /* renamed from: e */
    long f14586e;

    /* renamed from: f */
    long f14587f;

    /* renamed from: g */
    long f14588g;

    /* renamed from: h */
    long f14589h;

    /* renamed from: i */
    long f14590i;

    /* renamed from: j */
    long f14591j;

    /* renamed from: k */
    long f14592k;

    /* renamed from: l */
    int f14593l;

    /* renamed from: m */
    int f14594m;

    /* renamed from: n */
    int f14595n;

    /* renamed from: a */
    final HandlerThread f14582a = new HandlerThread("Picasso-Stats", 10);

    /* renamed from: c */
    final Handler f14584c = new HandlerC2957a(this.f14582a.getLooper(), this);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Stats(AbstractC2975d dVar) {
        this.f14583b = dVar;
        this.f14582a.start();
        C2962ae.m10203a(this.f14582a.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10226a(Bitmap bitmap) {
        m10225a(bitmap, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10221b(Bitmap bitmap) {
        m10225a(bitmap, 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10227a(long j) {
        Handler handler = this.f14584c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10229a() {
        this.f14584c.sendEmptyMessage(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10223b() {
        this.f14584c.sendEmptyMessage(1);
    }

    /* renamed from: c */
    void m10220c() {
        this.f14585d++;
    }

    /* renamed from: d */
    void m10218d() {
        this.f14586e++;
    }

    /* renamed from: a */
    void m10224a(Long l) {
        this.f14593l++;
        this.f14587f += l.longValue();
        this.f14590i = m10228a(this.f14593l, this.f14587f);
    }

    /* renamed from: b */
    void m10222b(long j) {
        this.f14594m++;
        this.f14588g += j;
        this.f14591j = m10228a(this.f14594m, this.f14588g);
    }

    /* renamed from: c */
    void m10219c(long j) {
        this.f14595n++;
        this.f14589h += j;
        this.f14592k = m10228a(this.f14594m, this.f14589h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public StatsSnapshot m10217e() {
        return new StatsSnapshot(this.f14583b.mo10115b(), this.f14583b.mo10119a(), this.f14585d, this.f14586e, this.f14587f, this.f14588g, this.f14589h, this.f14590i, this.f14591j, this.f14592k, this.f14593l, this.f14594m, this.f14595n, System.currentTimeMillis());
    }

    /* renamed from: a */
    private void m10225a(Bitmap bitmap, int i) {
        int a = C2962ae.m10204a(bitmap);
        Handler handler = this.f14584c;
        handler.sendMessage(handler.obtainMessage(i, a, 0));
    }

    /* renamed from: a */
    private static long m10228a(int i, long j) {
        return j / i;
    }

    /* compiled from: Stats.java */
    /* renamed from: com.e.a.aa$a */
    /* loaded from: classes.dex */
    private static class HandlerC2957a extends Handler {

        /* renamed from: a */
        private final Stats f14596a;

        public HandlerC2957a(Looper looper, Stats aaVar) {
            super(looper);
            this.f14596a = aaVar;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            switch (message.what) {
                case 0:
                    this.f14596a.m10220c();
                    return;
                case 1:
                    this.f14596a.m10218d();
                    return;
                case 2:
                    this.f14596a.m10222b(message.arg1);
                    return;
                case 3:
                    this.f14596a.m10219c(message.arg1);
                    return;
                case 4:
                    this.f14596a.m10224a((Long) message.obj);
                    return;
                default:
                    Picasso.f14714a.post(new Runnable() { // from class: com.e.a.aa.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unhandled stats message." + message.what);
                        }
                    });
                    return;
            }
        }
    }
}
