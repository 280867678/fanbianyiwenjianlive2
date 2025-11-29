package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class PlayerMessage {

    /* renamed from: a */
    public final Target f14207a;

    /* renamed from: b */
    public final Sender f14208b;

    /* renamed from: c */
    public final Clock f14209c;

    /* renamed from: d */
    public final Timeline f14210d;

    /* renamed from: e */
    public int f14211e;
    @Nullable

    /* renamed from: f */
    public Object f14212f;

    /* renamed from: g */
    public Looper f14213g;

    /* renamed from: h */
    public int f14214h;

    /* renamed from: i */
    public long f14215i = -9223372036854775807L;

    /* renamed from: j */
    public boolean f14216j = true;

    /* renamed from: k */
    public boolean f14217k;

    /* renamed from: l */
    public boolean f14218l;

    /* renamed from: m */
    public boolean f14219m;

    /* renamed from: n */
    public boolean f14220n;

    /* loaded from: classes.dex */
    public interface Sender {
        /* renamed from: a */
        void mo30255a(PlayerMessage playerMessage);
    }

    /* loaded from: classes.dex */
    public interface Target {
        /* renamed from: a */
        void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException;
    }

    public PlayerMessage(Sender sender, Target target, Timeline timeline, int i, Clock clock, Looper looper) {
        this.f14208b = sender;
        this.f14207a = target;
        this.f14210d = timeline;
        this.f14213g = looper;
        this.f14209c = clock;
        this.f14214h = i;
    }

    /* renamed from: a */
    public PlayerMessage m30268a(int i) {
        Assertions.m25710b(!this.f14217k);
        this.f14211e = i;
        return this;
    }

    /* renamed from: b */
    public Looper m30264b() {
        return this.f14213g;
    }

    @Nullable
    /* renamed from: c */
    public Object m30263c() {
        return this.f14212f;
    }

    /* renamed from: d */
    public long m30262d() {
        return this.f14215i;
    }

    /* renamed from: e */
    public Target m30261e() {
        return this.f14207a;
    }

    /* renamed from: f */
    public Timeline m30260f() {
        return this.f14210d;
    }

    /* renamed from: g */
    public int m30259g() {
        return this.f14211e;
    }

    /* renamed from: h */
    public int m30258h() {
        return this.f14214h;
    }

    /* renamed from: i */
    public synchronized boolean m30257i() {
        return this.f14220n;
    }

    /* renamed from: j */
    public PlayerMessage m30256j() {
        Assertions.m25710b(!this.f14217k);
        if (this.f14215i == -9223372036854775807L) {
            Assertions.m25714a(this.f14216j);
        }
        this.f14217k = true;
        this.f14208b.mo30255a(this);
        return this;
    }

    /* renamed from: a */
    public PlayerMessage m30266a(@Nullable Object obj) {
        Assertions.m25710b(!this.f14217k);
        this.f14212f = obj;
        return this;
    }

    /* renamed from: a */
    public boolean m30269a() {
        return this.f14216j;
    }

    /* renamed from: a */
    public synchronized void m30265a(boolean z) {
        this.f14218l = z | this.f14218l;
        this.f14219m = true;
        notifyAll();
    }

    /* renamed from: a */
    public synchronized boolean m30267a(long j) throws InterruptedException, TimeoutException {
        Assertions.m25710b(this.f14217k);
        Assertions.m25710b(this.f14213g.getThread() != Thread.currentThread());
        long a = this.f14209c.mo25418a() + j;
        while (!this.f14219m && j > 0) {
            this.f14209c.mo25415c();
            wait(j);
            j = a - this.f14209c.mo25418a();
        }
        if (!this.f14219m) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f14218l;
    }
}
