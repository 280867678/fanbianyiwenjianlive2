package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.w */
/* loaded from: classes.dex */
public final class PlayerMessage {

    /* renamed from: a */
    private final AbstractC2883b f20669a;

    /* renamed from: b */
    private final AbstractC2882a f20670b;

    /* renamed from: c */
    private final Timeline f20671c;

    /* renamed from: d */
    private int f20672d;

    /* renamed from: e */
    private Object f20673e;

    /* renamed from: f */
    private Handler f20674f;

    /* renamed from: g */
    private int f20675g;

    /* renamed from: h */
    private long f20676h = C2423C.f15137b;

    /* renamed from: i */
    private boolean f20677i = true;

    /* renamed from: j */
    private boolean f20678j;

    /* renamed from: k */
    private boolean f20679k;

    /* renamed from: l */
    private boolean f20680l;

    /* renamed from: m */
    private boolean f20681m;

    /* compiled from: PlayerMessage.java */
    /* renamed from: com.google.android.exoplayer2.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC2882a {
        /* renamed from: a */
        void mo22584a(PlayerMessage wVar);
    }

    /* compiled from: PlayerMessage.java */
    /* renamed from: com.google.android.exoplayer2.w$b */
    /* loaded from: classes.dex */
    public interface AbstractC2883b {
        /* renamed from: a */
        void mo22583a(int i, Object obj) throws ExoPlaybackException;
    }

    public PlayerMessage(AbstractC2882a aVar, AbstractC2883b bVar, Timeline acVar, int i, Handler handler) {
        this.f20670b = aVar;
        this.f20669a = bVar;
        this.f20671c = acVar;
        this.f20674f = handler;
        this.f20675g = i;
    }

    /* renamed from: a */
    public Timeline m22603a() {
        return this.f20671c;
    }

    /* renamed from: b */
    public AbstractC2883b m22596b() {
        return this.f20669a;
    }

    /* renamed from: a */
    public PlayerMessage m22602a(int i) {
        Assertions.m22985b(!this.f20678j);
        this.f20672d = i;
        return this;
    }

    /* renamed from: c */
    public int m22594c() {
        return this.f20672d;
    }

    /* renamed from: a */
    public PlayerMessage m22598a(@Nullable Object obj) {
        Assertions.m22985b(!this.f20678j);
        this.f20673e = obj;
        return this;
    }

    /* renamed from: d */
    public Object m22593d() {
        return this.f20673e;
    }

    /* renamed from: a */
    public PlayerMessage m22599a(Handler handler) {
        Assertions.m22985b(!this.f20678j);
        this.f20674f = handler;
        return this;
    }

    /* renamed from: e */
    public Handler m22592e() {
        return this.f20674f;
    }

    /* renamed from: a */
    public PlayerMessage m22600a(long j) {
        Assertions.m22985b(!this.f20678j);
        this.f20676h = j;
        return this;
    }

    /* renamed from: f */
    public long m22591f() {
        return this.f20676h;
    }

    /* renamed from: a */
    public PlayerMessage m22601a(int i, long j) {
        boolean z = true;
        Assertions.m22985b(!this.f20678j);
        if (j == C2423C.f15137b) {
            z = false;
        }
        Assertions.m22987a(z);
        if (i < 0 || (!this.f20671c.m26250a() && i >= this.f20671c.mo24144b())) {
            throw new IllegalSeekPositionException(this.f20671c, i, j);
        }
        this.f20675g = i;
        this.f20676h = j;
        return this;
    }

    /* renamed from: g */
    public int m22590g() {
        return this.f20675g;
    }

    /* renamed from: a */
    public PlayerMessage m22597a(boolean z) {
        Assertions.m22985b(!this.f20678j);
        this.f20677i = z;
        return this;
    }

    /* renamed from: h */
    public boolean m22589h() {
        return this.f20677i;
    }

    /* renamed from: i */
    public PlayerMessage m22588i() {
        Assertions.m22985b(!this.f20678j);
        if (this.f20676h == C2423C.f15137b) {
            Assertions.m22987a(this.f20677i);
        }
        this.f20678j = true;
        this.f20670b.mo22584a(this);
        return this;
    }

    /* renamed from: j */
    public synchronized PlayerMessage m22587j() {
        Assertions.m22985b(this.f20678j);
        this.f20681m = true;
        m22595b(false);
        return this;
    }

    /* renamed from: k */
    public synchronized boolean m22586k() {
        return this.f20681m;
    }

    /* renamed from: l */
    public synchronized boolean m22585l() throws InterruptedException {
        Assertions.m22985b(this.f20678j);
        Assertions.m22985b(this.f20674f.getLooper().getThread() != Thread.currentThread());
        while (!this.f20680l) {
            wait();
        }
        return this.f20679k;
    }

    /* renamed from: b */
    public synchronized void m22595b(boolean z) {
        this.f20679k = z | this.f20679k;
        this.f20680l = true;
        notifyAll();
    }
}
