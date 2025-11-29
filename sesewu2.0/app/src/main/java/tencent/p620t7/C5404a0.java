package tencent.p620t7;

import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.a0 */
/* loaded from: classes.dex */
public final class C5404a0<TResult> {

    /* renamed from: a */
    public final Object f20520a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b */
    public Queue<AbstractC5433z<TResult>> f20521b;
    @GuardedBy("mLock")

    /* renamed from: c */
    public boolean f20522c;

    /* renamed from: a */
    public final void m3387a(AbstractC5433z<TResult> zVar) {
        synchronized (this.f20520a) {
            if (this.f20521b == null) {
                this.f20521b = new ArrayDeque();
            }
            this.f20521b.add(zVar);
        }
    }

    /* renamed from: b */
    public final void m3386b(AbstractC5415h<TResult> hVar) {
        AbstractC5433z<TResult> poll;
        synchronized (this.f20520a) {
            if (this.f20521b != null && !this.f20522c) {
                this.f20522c = true;
                while (true) {
                    synchronized (this.f20520a) {
                        poll = this.f20521b.poll();
                        if (poll == null) {
                            this.f20522c = false;
                            return;
                        }
                    }
                    poll.mo3362b(hVar);
                }
            }
        }
    }
}
