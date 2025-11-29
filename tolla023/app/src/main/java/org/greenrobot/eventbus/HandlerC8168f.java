package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* renamed from: org.greenrobot.eventbus.f */
/* loaded from: classes2.dex */
public class HandlerC8168f extends Handler implements AbstractC8177l {

    /* renamed from: a */
    private final C8176k f31671a = new C8176k();

    /* renamed from: b */
    private final int f31672b;

    /* renamed from: c */
    private final C8162c f31673c;

    /* renamed from: d */
    private boolean f31674d;

    public HandlerC8168f(C8162c c8162c, Looper looper, int i) {
        super(looper);
        this.f31673c = c8162c;
        this.f31672b = i;
    }

    @Override // org.greenrobot.eventbus.AbstractC8177l
    /* renamed from: a */
    public void mo147a(C8183q c8183q, Object obj) {
        C8175j m152a = C8175j.m152a(c8183q, obj);
        synchronized (this) {
            this.f31671a.m150a(m152a);
            if (!this.f31674d) {
                this.f31674d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new C8167e("Could not send handler message");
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
                C8175j m149b = this.f31671a.m149b();
                if (m149b == null) {
                    synchronized (this) {
                        m149b = this.f31671a.m149b();
                        if (m149b == null) {
                            this.f31674d = z;
                            return;
                        }
                    }
                }
                this.f31673c.m173g(m149b);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f31672b);
            if (!sendMessage(obtainMessage())) {
                throw new C8167e("Could not send handler message");
            }
            z = true;
        } finally {
            this.f31674d = z;
        }
    }
}
