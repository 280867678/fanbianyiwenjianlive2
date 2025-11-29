package tencent.p735wt;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: tencent.wt.f */
/* loaded from: classes.dex */
public class HandlerPoster extends Handler implements Poster {

    /* renamed from: a */
    public final PendingPostQueue f23977a = new PendingPostQueue();

    /* renamed from: b */
    public final int f23978b;

    /* renamed from: c */
    public final C6308c f23979c;

    /* renamed from: d */
    public boolean f23980d;

    public HandlerPoster(C6308c cVar, Looper looper, int i) {
        super(looper);
        this.f23979c = cVar;
        this.f23978b = i;
    }

    @Override // tencent.p735wt.Poster
    /* renamed from: a */
    public void mo1708a(Subscription qVar, Object obj) {
        PendingPost a = PendingPost.m1711a(qVar, obj);
        synchronized (this) {
            this.f23977a.m1710a(a);
            if (!this.f23980d) {
                this.f23980d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean z = false;
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                PendingPost b = this.f23977a.m1709b();
                if (b == null) {
                    synchronized (this) {
                        b = this.f23977a.m1709b();
                        if (b == null) {
                            this.f23980d = z;
                            return;
                        }
                    }
                }
                this.f23979c.m1724c(b);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f23978b);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f23980d = z;
        }
    }
}
