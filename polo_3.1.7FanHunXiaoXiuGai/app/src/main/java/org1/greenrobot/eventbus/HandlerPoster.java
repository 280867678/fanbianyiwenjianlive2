package org1.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: h.a.a.e */
/* loaded from: classes2.dex */
public class HandlerPoster extends Handler implements Poster {

    /* renamed from: b */
    public final PendingPostQueue f20966b = new PendingPostQueue();

    /* renamed from: c */
    public final int f20967c;

    /* renamed from: d */
    public final EventBus f20968d;

    /* renamed from: e */
    public boolean f20969e;

    public HandlerPoster(EventBus cVar, Looper looper, int i) {
        super(looper);
        this.f20968d = cVar;
        this.f20967c = i;
    }

    @Override // p522h.p523a.p524a.Poster
    /* renamed from: a */
    public void mo295a(Subscription pVar, Object obj) {
        PendingPost a = PendingPost.m299a(pVar, obj);
        synchronized (this) {
            this.f20966b.m296a(a);
            if (!this.f20969e) {
                this.f20969e = true;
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
                PendingPost a = this.f20966b.m298a();
                if (a == null) {
                    synchronized (this) {
                        a = this.f20966b.m298a();
                        if (a == null) {
                            this.f20969e = z;
                            return;
                        }
                    }
                }
                this.f20968d.m325a(a);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f20967c);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f20969e = z;
        }
    }
}
