package com.one.cucumber.p278c.p279a;

import android.os.Handler;
import android.os.Message;

/* renamed from: com.one.cucumber.c.a.b */
/* loaded from: classes4.dex */
public abstract class AbstractRunnableC8874b implements Handler.Callback, Runnable {

    /* renamed from: a */
    public static final int f28836a = 91836;

    /* renamed from: b */
    private Handler f28837b = new Handler(this);

    /* renamed from: a */
    public abstract void mo41462a();

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 91836) {
            return false;
        }
        mo41462a();
        return false;
    }

    /* renamed from: a */
    public void m41463a(Message message) {
        message.what = f28836a;
        this.f28837b.sendMessage(message);
    }
}
