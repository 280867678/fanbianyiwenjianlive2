package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.w */
/* loaded from: classes.dex */
public final class PlayerMessage {

    /* renamed from: a */
    private final AbstractC2520b f18643a;

    /* renamed from: b */
    private final AbstractC2519a f18644b;

    /* renamed from: c */
    private final Timeline f18645c;

    /* renamed from: d */
    private int f18646d;

    /* renamed from: e */
    private Object f18647e;

    /* renamed from: f */
    private Handler f18648f;

    /* renamed from: g */
    private int f18649g;

    /* renamed from: h */
    private long f18650h = C2061C.f13111b;

    /* renamed from: i */
    private boolean f18651i = true;

    /* renamed from: j */
    private boolean f18652j;

    /* renamed from: k */
    private boolean f18653k;

    /* renamed from: l */
    private boolean f18654l;

    /* renamed from: m */
    private boolean f18655m;

    /* compiled from: PlayerMessage.java */
    /* renamed from: com.google.android.exoplayer2.w$a */
    /* loaded from: classes.dex */
    public interface AbstractC2519a {
        /* renamed from: a */
        void mo19999a(PlayerMessage wVar);
    }

    /* compiled from: PlayerMessage.java */
    /* renamed from: com.google.android.exoplayer2.w$b */
    /* loaded from: classes.dex */
    public interface AbstractC2520b {
        /* renamed from: a */
        void mo19998a(int i, Object obj) throws ExoPlaybackException;
    }

    public PlayerMessage(AbstractC2519a aVar, AbstractC2520b bVar, Timeline acVar, int i, Handler handler) {
        this.f18644b = aVar;
        this.f18643a = bVar;
        this.f18645c = acVar;
        this.f18648f = handler;
        this.f18649g = i;
    }

    /* renamed from: a */
    public Timeline m20018a() {
        return this.f18645c;
    }

    /* renamed from: b */
    public AbstractC2520b m20011b() {
        return this.f18643a;
    }

    /* renamed from: a */
    public PlayerMessage m20017a(int i) {
        Assertions.m20400b(!this.f18652j);
        this.f18646d = i;
        return this;
    }

    /* renamed from: c */
    public int m20009c() {
        return this.f18646d;
    }

    /* renamed from: a */
    public PlayerMessage m20013a(@Nullable Object obj) {
        Assertions.m20400b(!this.f18652j);
        this.f18647e = obj;
        return this;
    }

    /* renamed from: d */
    public Object m20008d() {
        return this.f18647e;
    }

    /* renamed from: a */
    public PlayerMessage m20014a(Handler handler) {
        Assertions.m20400b(!this.f18652j);
        this.f18648f = handler;
        return this;
    }

    /* renamed from: e */
    public Handler m20007e() {
        return this.f18648f;
    }

    /* renamed from: a */
    public PlayerMessage m20015a(long j) {
        Assertions.m20400b(!this.f18652j);
        this.f18650h = j;
        return this;
    }

    /* renamed from: f */
    public long m20006f() {
        return this.f18650h;
    }

    /* renamed from: a */
    public PlayerMessage m20016a(int i, long j) {
        boolean z = true;
        Assertions.m20400b(!this.f18652j);
        if (j == C2061C.f13111b) {
            z = false;
        }
        Assertions.m20402a(z);
        if (i < 0 || (!this.f18645c.m23665a() && i >= this.f18645c.mo21559b())) {
            throw new IllegalSeekPositionException(this.f18645c, i, j);
        }
        this.f18649g = i;
        this.f18650h = j;
        return this;
    }

    /* renamed from: g */
    public int m20005g() {
        return this.f18649g;
    }

    /* renamed from: a */
    public PlayerMessage m20012a(boolean z) {
        Assertions.m20400b(!this.f18652j);
        this.f18651i = z;
        return this;
    }

    /* renamed from: h */
    public boolean m20004h() {
        return this.f18651i;
    }

    /* renamed from: i */
    public PlayerMessage m20003i() {
        Assertions.m20400b(!this.f18652j);
        if (this.f18650h == C2061C.f13111b) {
            Assertions.m20402a(this.f18651i);
        }
        this.f18652j = true;
        this.f18644b.mo19999a(this);
        return this;
    }

    /* renamed from: j */
    public synchronized PlayerMessage m20002j() {
        Assertions.m20400b(this.f18652j);
        this.f18655m = true;
        m20010b(false);
        return this;
    }

    /* renamed from: k */
    public synchronized boolean m20001k() {
        return this.f18655m;
    }

    /* renamed from: l */
    public synchronized boolean m20000l() throws InterruptedException {
        Assertions.m20400b(this.f18652j);
        Assertions.m20400b(this.f18648f.getLooper().getThread() != Thread.currentThread());
        while (!this.f18654l) {
            wait();
        }
        return this.f18653k;
    }

    /* renamed from: b */
    public synchronized void m20010b(boolean z) {
        this.f18653k = z | this.f18653k;
        this.f18654l = true;
        notifyAll();
    }
}
