package com.one.cucumber.p292ui.p293a;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.one.cucumber.ui.a.b */
/* loaded from: classes4.dex */
public class C9362b {

    /* renamed from: a */
    public static final int f31090a = 101010;

    /* renamed from: d */
    private static final int f31091d = -101011010;

    /* renamed from: b */
    private long f31092b = 1000;

    /* renamed from: c */
    private long f31093c = 1000;

    /* renamed from: e */
    private int f31094e = f31091d;

    /* renamed from: f */
    private C9361a f31095f;

    /* renamed from: g */
    private Handler f31096g;

    /* renamed from: h */
    private Context f31097h;

    /* renamed from: i */
    private C9363a f31098i;

    public C9362b(Context context, C9361a aVar, Handler handler) {
        this.f31097h = context;
        this.f31095f = aVar;
        this.f31096g = handler;
    }

    /* renamed from: a */
    public C9362b m40285a(long j) {
        this.f31092b = j;
        return this;
    }

    /* renamed from: b */
    public C9362b m40283b(long j) {
        this.f31093c = j;
        return this;
    }

    /* renamed from: a */
    public C9362b m40286a(int i) {
        this.f31094e = i;
        return this;
    }

    /* renamed from: a */
    public void m40287a() {
        Timer timer = new Timer();
        this.f31098i = new C9363a(this.f31097h, this.f31095f, this.f31096g, this.f31094e);
        timer.schedule(this.f31098i, this.f31092b, this.f31093c);
    }

    /* renamed from: b */
    public void m40284b() {
        C9363a aVar = this.f31098i;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    /* renamed from: com.one.cucumber.ui.a.b$a */
    /* loaded from: classes4.dex */
    private static class C9363a extends TimerTask {

        /* renamed from: a */
        private int f31099a;

        /* renamed from: b */
        private C9361a f31100b;

        /* renamed from: c */
        private Handler f31101c;

        /* renamed from: d */
        private Context f31102d;

        public C9363a(Context context, C9361a aVar, Handler handler, int i) {
            this.f31102d = context;
            this.f31101c = handler;
            this.f31100b = aVar;
            this.f31099a = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Handler handler;
            if (this.f31100b != null && (handler = this.f31101c) != null) {
                Message obtainMessage = handler.obtainMessage();
                int i = this.f31099a;
                if (i != C9362b.f31091d) {
                    obtainMessage.what = i;
                } else {
                    obtainMessage.what = C9362b.f31090a;
                }
                obtainMessage.obj = this.f31100b.m40289a(this.f31102d.getApplicationInfo().uid);
                this.f31101c.sendMessage(obtainMessage);
            }
        }
    }
}
