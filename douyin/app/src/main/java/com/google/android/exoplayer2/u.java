package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;

/* compiled from: PlayerMessage.java */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final b f5472a;

    /* renamed from: b  reason: collision with root package name */
    private final a f5473b;

    /* renamed from: c  reason: collision with root package name */
    private final a0 f5474c;

    /* renamed from: d  reason: collision with root package name */
    private int f5475d;
    private Object e;
    private Handler f;
    private int g;
    private long h = C.f4435b;
    private boolean i = true;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(u uVar);
    }

    /* compiled from: PlayerMessage.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i, Object obj) throws ExoPlaybackException;
    }

    public u(a aVar, b bVar, a0 a0Var, int i, Handler handler) {
        this.f5473b = aVar;
        this.f5472a = bVar;
        this.f5474c = a0Var;
        this.f = handler;
        this.g = i;
    }

    public u a(int i) {
        com.google.android.exoplayer2.util.a.b(!this.j);
        this.f5475d = i;
        return this;
    }

    public u b(boolean z) {
        com.google.android.exoplayer2.util.a.b(!this.j);
        this.i = z;
        return this;
    }

    public boolean c() {
        return this.i;
    }

    public Handler d() {
        return this.f;
    }

    public Object e() {
        return this.e;
    }

    public long f() {
        return this.h;
    }

    public b g() {
        return this.f5472a;
    }

    public a0 h() {
        return this.f5474c;
    }

    public int i() {
        return this.f5475d;
    }

    public int j() {
        return this.g;
    }

    public synchronized boolean k() {
        return this.m;
    }

    public u l() {
        com.google.android.exoplayer2.util.a.b(!this.j);
        if (this.h == C.f4435b) {
            com.google.android.exoplayer2.util.a.a(this.i);
        }
        this.j = true;
        this.f5473b.a(this);
        return this;
    }

    public u a(@Nullable Object obj) {
        com.google.android.exoplayer2.util.a.b(!this.j);
        this.e = obj;
        return this;
    }

    public synchronized u b() {
        com.google.android.exoplayer2.util.a.b(this.j);
        this.m = true;
        a(false);
        return this;
    }

    public u a(Handler handler) {
        com.google.android.exoplayer2.util.a.b(!this.j);
        this.f = handler;
        return this;
    }

    public u a(long j) {
        com.google.android.exoplayer2.util.a.b(!this.j);
        this.h = j;
        return this;
    }

    public u a(int i, long j) {
        boolean z = true;
        com.google.android.exoplayer2.util.a.b(!this.j);
        if (j == C.f4435b) {
            z = false;
        }
        com.google.android.exoplayer2.util.a.a(z);
        if (i < 0 || (!this.f5474c.c() && i >= this.f5474c.b())) {
            throw new IllegalSeekPositionException(this.f5474c, i, j);
        }
        this.g = i;
        this.h = j;
        return this;
    }

    public synchronized boolean a() throws InterruptedException {
        com.google.android.exoplayer2.util.a.b(this.j);
        com.google.android.exoplayer2.util.a.b(this.f.getLooper().getThread() != Thread.currentThread());
        while (!this.l) {
            wait();
        }
        return this.k;
    }

    public synchronized void a(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }
}
