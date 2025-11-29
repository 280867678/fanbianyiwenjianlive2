package com.google.android.exoplayer2;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.y */
/* loaded from: classes4.dex */
public final class C6881y {

    /* renamed from: a */
    private final AbstractC6883b f22812a;

    /* renamed from: b */
    private final AbstractC6882a f22813b;

    /* renamed from: c */
    private final AbstractC5959af f22814c;

    /* renamed from: d */
    private int f22815d;

    /* renamed from: e */
    private Object f22816e;

    /* renamed from: f */
    private Handler f22817f;

    /* renamed from: g */
    private int f22818g;

    /* renamed from: h */
    private long f22819h = C6011c.f17743b;

    /* renamed from: i */
    private boolean f22820i = true;

    /* renamed from: j */
    private boolean f22821j;

    /* renamed from: k */
    private boolean f22822k;

    /* renamed from: l */
    private boolean f22823l;

    /* renamed from: m */
    private boolean f22824m;

    /* renamed from: com.google.android.exoplayer2.y$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6882a {
        /* renamed from: a */
        void mo47360a(C6881y yVar);
    }

    /* renamed from: com.google.android.exoplayer2.y$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6883b {
        /* renamed from: a */
        void mo47359a(int i, Object obj) throws ExoPlaybackException;
    }

    public C6881y(AbstractC6882a aVar, AbstractC6883b bVar, AbstractC5959af afVar, int i, Handler handler) {
        this.f22813b = aVar;
        this.f22812a = bVar;
        this.f22814c = afVar;
        this.f22817f = handler;
        this.f22818g = i;
    }

    /* renamed from: a */
    public AbstractC5959af m47379a() {
        return this.f22814c;
    }

    /* renamed from: b */
    public AbstractC6883b m47372b() {
        return this.f22812a;
    }

    /* renamed from: a */
    public C6881y m47378a(int i) {
        C6808a.m47822b(!this.f22821j);
        this.f22815d = i;
        return this;
    }

    /* renamed from: c */
    public int m47370c() {
        return this.f22815d;
    }

    /* renamed from: a */
    public C6881y m47374a(@AbstractC0209ag Object obj) {
        C6808a.m47822b(!this.f22821j);
        this.f22816e = obj;
        return this;
    }

    /* renamed from: d */
    public Object m47369d() {
        return this.f22816e;
    }

    /* renamed from: a */
    public C6881y m47375a(Handler handler) {
        C6808a.m47822b(!this.f22821j);
        this.f22817f = handler;
        return this;
    }

    /* renamed from: e */
    public Handler m47368e() {
        return this.f22817f;
    }

    /* renamed from: a */
    public C6881y m47376a(long j) {
        C6808a.m47822b(!this.f22821j);
        this.f22819h = j;
        return this;
    }

    /* renamed from: f */
    public long m47367f() {
        return this.f22819h;
    }

    /* renamed from: a */
    public C6881y m47377a(int i, long j) {
        boolean z = true;
        C6808a.m47822b(!this.f22821j);
        if (j == C6011c.f17743b) {
            z = false;
        }
        C6808a.m47824a(z);
        if (i < 0 || (!this.f22814c.m51031a() && i >= this.f22814c.mo48984b())) {
            throw new IllegalSeekPositionException(this.f22814c, i, j);
        }
        this.f22818g = i;
        this.f22819h = j;
        return this;
    }

    /* renamed from: g */
    public int m47366g() {
        return this.f22818g;
    }

    /* renamed from: a */
    public C6881y m47373a(boolean z) {
        C6808a.m47822b(!this.f22821j);
        this.f22820i = z;
        return this;
    }

    /* renamed from: h */
    public boolean m47365h() {
        return this.f22820i;
    }

    /* renamed from: i */
    public C6881y m47364i() {
        C6808a.m47822b(!this.f22821j);
        if (this.f22819h == C6011c.f17743b) {
            C6808a.m47824a(this.f22820i);
        }
        this.f22821j = true;
        this.f22813b.mo47360a(this);
        return this;
    }

    /* renamed from: j */
    public synchronized C6881y m47363j() {
        C6808a.m47822b(this.f22821j);
        this.f22824m = true;
        m47371b(false);
        return this;
    }

    /* renamed from: k */
    public synchronized boolean m47362k() {
        return this.f22824m;
    }

    /* renamed from: l */
    public synchronized boolean m47361l() throws InterruptedException {
        C6808a.m47822b(this.f22821j);
        C6808a.m47822b(this.f22817f.getLooper().getThread() != Thread.currentThread());
        while (!this.f22823l) {
            wait();
        }
        return this.f22822k;
    }

    /* renamed from: b */
    public synchronized void m47371b(boolean z) {
        this.f22822k = z | this.f22822k;
        this.f22823l = true;
        notifyAll();
    }
}
