package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: org.greenrobot.eventbus.f */
/* loaded from: classes2.dex */
public class HandlerC7765f extends Handler implements AbstractC7774l {

    /* renamed from: a */
    private final C7773k f27924a = new C7773k();

    /* renamed from: b */
    private final int f27925b;

    /* renamed from: c */
    private final C7759c f27926c;

    /* renamed from: d */
    private boolean f27927d;

    public HandlerC7765f(C7759c c7759c, Looper looper, int i) {
        super(looper);
        this.f27926c = c7759c;
        this.f27925b = i;
    }

    @Override // org.greenrobot.eventbus.AbstractC7774l
    /* renamed from: a */
    public void mo26417a(C7780q c7780q, Object obj) {
        C7772j m32715a = C7772j.m32715a(c7780q, obj);
        synchronized (this) {
            this.f27924a.mo26438a(m32715a);
            if (!this.f27927d) {
                this.f27927d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new C7764e("Could not send handler message");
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
                C7772j mo26439b = this.f27924a.mo26439b();
                if (mo26439b == null) {
                    synchronized (this) {
                        mo26439b = this.f27924a.mo26439b();
                        if (mo26439b == null) {
                            this.f27927d = z;
                            return;
                        }
                    }
                }
                this.f27926c.mo26422g(mo26439b);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f27925b);
            if (!sendMessage(obtainMessage())) {
                throw new C7764e("Could not send handler message");
            }
            z = true;
        } finally {
            this.f27927d = z;
        }
    }
}
