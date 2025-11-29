package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: org.greenrobot.eventbus.f */
/* loaded from: classes2.dex */
public class HandlerC7792f extends Handler implements AbstractC7801l {

    /* renamed from: a */
    private final C7800k f30773a = new C7800k();

    /* renamed from: b */
    private final int f30774b;

    /* renamed from: c */
    private final C7786c f30775c;

    /* renamed from: d */
    private boolean f30776d;

    public HandlerC7792f(C7786c c7786c, Looper looper, int i) {
        super(looper);
        this.f30775c = c7786c;
        this.f30774b = i;
    }

    @Override // org.greenrobot.eventbus.AbstractC7801l
    /* renamed from: a */
    public void mo147a(C7807q c7807q, Object obj) {
        C7799j m152a = C7799j.m152a(c7807q, obj);
        synchronized (this) {
            this.f30773a.m150a(m152a);
            if (!this.f30776d) {
                this.f30776d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new C7791e("Could not send handler message");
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
                C7799j m149b = this.f30773a.m149b();
                if (m149b == null) {
                    synchronized (this) {
                        m149b = this.f30773a.m149b();
                        if (m149b == null) {
                            this.f30776d = z;
                            return;
                        }
                    }
                }
                this.f30775c.m173g(m149b);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f30774b);
            if (!sendMessage(obtainMessage())) {
                throw new C7791e("Could not send handler message");
            }
            z = true;
        } finally {
            this.f30776d = z;
        }
    }
}
