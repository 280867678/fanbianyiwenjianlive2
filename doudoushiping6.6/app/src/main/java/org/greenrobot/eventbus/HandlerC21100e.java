package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: org.greenrobot.eventbus.e */
/* loaded from: classes3.dex */
public class HandlerC21100e extends Handler implements AbstractC21110k {

    /* renamed from: a */
    private final C21109j f65529a = new C21109j();

    /* renamed from: b */
    private final int f65530b;

    /* renamed from: c */
    private final C21094c f65531c;

    /* renamed from: d */
    private boolean f65532d;

    /* JADX INFO: Access modifiers changed from: protected */
    public HandlerC21100e(C21094c cVar, Looper looper, int i) {
        super(looper);
        this.f65531c = cVar;
        this.f65530b = i;
    }

    @Override // org.greenrobot.eventbus.AbstractC21110k
    /* renamed from: a */
    public void mo2849a(C21116p pVar, Object obj) {
        C21108i a = C21108i.m2853a(pVar, obj);
        synchronized (this) {
            this.f65529a.m2850a(a);
            if (!this.f65532d) {
                this.f65532d = true;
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
                C21108i a = this.f65529a.m2852a();
                if (a == null) {
                    synchronized (this) {
                        a = this.f65529a.m2852a();
                        if (a == null) {
                            this.f65532d = z;
                            return;
                        }
                    }
                }
                this.f65531c.m2899a(a);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f65530b);
            if (sendMessage(obtainMessage())) {
                z = true;
                return;
            }
            throw new EventBusException("Could not send handler message");
        } finally {
            this.f65532d = z;
        }
    }
}
