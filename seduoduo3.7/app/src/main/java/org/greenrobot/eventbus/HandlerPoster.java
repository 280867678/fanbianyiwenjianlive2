package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes3.dex */
public class HandlerPoster extends Handler implements Poster {

    /* renamed from: a */
    public final PendingPostQueue f44272a = new PendingPostQueue();

    /* renamed from: b */
    public final int f44273b;

    /* renamed from: c */
    public final EventBus f44274c;

    /* renamed from: d */
    public boolean f44275d;

    public HandlerPoster(EventBus eventBus, Looper looper, int i) {
        super(looper);
        this.f44274c = eventBus;
        this.f44273b = i;
    }

    @Override // org.greenrobot.eventbus.Poster
    /* renamed from: a */
    public void mo388a(Subscription subscription, Object obj) {
        PendingPost a = PendingPost.m392a(subscription, obj);
        synchronized (this) {
            this.f44272a.m389a(a);
            if (!this.f44275d) {
                this.f44275d = true;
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
                PendingPost a = this.f44272a.m391a();
                if (a == null) {
                    synchronized (this) {
                        a = this.f44272a.m391a();
                        if (a == null) {
                            this.f44275d = z;
                            return;
                        }
                    }
                }
                this.f44274c.m412a(a);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f44273b);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f44275d = z;
        }
    }
}
