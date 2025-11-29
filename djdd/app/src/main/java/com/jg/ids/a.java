package com.jg.ids;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;

/* loaded from: classes.dex */
public abstract class a extends f {

    /* renamed from: b  reason: collision with root package name */
    private static Handler f5429b = new Handler();

    /* renamed from: c  reason: collision with root package name */
    private Handler f5430c;

    /* renamed from: d  reason: collision with root package name */
    private HandlerThread f5431d;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void a(Message message);

    protected abstract void b();

    public a(Context context, String str) {
        super(context);
        this.f5430c = null;
        this.f5431d = null;
        try {
            this.f5431d = new HandlerThread(str);
            this.f5431d.start();
            this.f5430c = new b(this, this.f5431d.getLooper());
            if (c() && d(context)) {
                b();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(Message message) {
        this.f5430c.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Message a() {
        return this.f5430c.obtainMessage();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(Runnable runnable) {
        f5429b.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i2, String str) {
        switch (i2) {
            case 0:
                a(new c(this, str));
                return;
            case 1:
                a(new d(this, str));
                return;
            case 2:
                a(new e(this, str));
                return;
            default:
                return;
        }
    }
}
