package tencent.p679v4;

import android.os.Looper;
import android.util.Log;
import java.util.concurrent.TimeoutException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.SystemHandlerWrapper;

/* renamed from: tencent.v4.p1 */
/* loaded from: classes.dex */
public final class PlayerMessage {

    /* renamed from: a */
    public final AbstractC5758b f21992a;

    /* renamed from: b */
    public final AbstractC5757a f21993b;

    /* renamed from: c */
    public final AbstractC6953h f21994c;

    /* renamed from: d */
    public final Timeline f21995d;

    /* renamed from: e */
    public int f21996e;

    /* renamed from: f */
    public Object f21997f;

    /* renamed from: g */
    public Looper f21998g;

    /* renamed from: h */
    public int f21999h;

    /* renamed from: i */
    public boolean f22000i;

    /* renamed from: j */
    public boolean f22001j;

    /* renamed from: k */
    public boolean f22002k;

    /* compiled from: PlayerMessage.java */
    /* renamed from: tencent.v4.p1$a */
    /* loaded from: classes.dex */
    public interface AbstractC5757a {
    }

    /* compiled from: PlayerMessage.java */
    /* renamed from: tencent.v4.p1$b */
    /* loaded from: classes.dex */
    public interface AbstractC5758b {
        /* renamed from: m */
        void mo135m(int i, Object obj);
    }

    public PlayerMessage(AbstractC5757a aVar, AbstractC5758b bVar, Timeline z1Var, int i, AbstractC6953h hVar, Looper looper) {
        this.f21993b = aVar;
        this.f21992a = bVar;
        this.f21995d = z1Var;
        this.f21998g = looper;
        this.f21994c = hVar;
        this.f21999h = i;
    }

    /* renamed from: a */
    public synchronized boolean m2757a(long j) {
        boolean z;
        C5817h0.m2426r(this.f22000i);
        C5817h0.m2426r(this.f21998g.getThread() != Thread.currentThread());
        long d = this.f21994c.mo675d() + j;
        while (true) {
            z = this.f22002k;
            if (z || j <= 0) {
                break;
            }
            this.f21994c.mo676c();
            wait(j);
            j = d - this.f21994c.mo675d();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
        return this.f22001j;
    }

    /* renamed from: b */
    public synchronized boolean m2756b() {
        return false;
    }

    /* renamed from: c */
    public synchronized void m2755c(boolean z) {
        this.f22001j = z | this.f22001j;
        this.f22002k = true;
        notifyAll();
    }

    /* renamed from: d */
    public PlayerMessage m2754d() {
        C5817h0.m2426r(!this.f22000i);
        C5817h0.m2460f(true);
        this.f22000i = true;
        C5768v0 v0Var = (C5768v0) this.f21993b;
        synchronized (v0Var) {
            if (!v0Var.f22094y && v0Var.f22077h.isAlive()) {
                ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) v0Var.f22076g).m671c(14, this)).m667b();
            }
            Log.w("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            m2755c(false);
        }
        return this;
    }

    /* renamed from: e */
    public PlayerMessage m2753e(Object obj) {
        C5817h0.m2426r(!this.f22000i);
        this.f21997f = obj;
        return this;
    }

    /* renamed from: f */
    public PlayerMessage m2752f(int i) {
        C5817h0.m2426r(!this.f22000i);
        this.f21996e = i;
        return this;
    }
}
