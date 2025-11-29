package com.tencent.open.p413a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.a.a */
/* loaded from: classes.dex */
public class C4186a extends AbstractC4198i implements Handler.Callback {

    /* renamed from: a */
    private C4187b f18858a;

    /* renamed from: b */
    private FileWriter f18859b;

    /* renamed from: c */
    private File f18860c;

    /* renamed from: d */
    private char[] f18861d;

    /* renamed from: e */
    private volatile C4196g f18862e;

    /* renamed from: f */
    private volatile C4196g f18863f;

    /* renamed from: g */
    private volatile C4196g f18864g;

    /* renamed from: h */
    private volatile C4196g f18865h;

    /* renamed from: i */
    private volatile boolean f18866i;

    /* renamed from: j */
    private HandlerThread f18867j;

    /* renamed from: k */
    private Handler f18868k;

    public C4186a(C4187b bVar) {
        this(C4188c.f18880b, true, C4197h.f18903a, bVar);
    }

    public C4186a(int i, boolean z, C4197h hVar, C4187b bVar) {
        super(i, z, hVar);
        this.f18866i = false;
        m5635a(bVar);
        this.f18862e = new C4196g();
        this.f18863f = new C4196g();
        this.f18864g = this.f18862e;
        this.f18865h = this.f18863f;
        this.f18861d = new char[bVar.m5615d()];
        m5631g();
        this.f18867j = new HandlerThread(bVar.m5619c(), bVar.m5611f());
        HandlerThread handlerThread = this.f18867j;
        if (handlerThread != null) {
            handlerThread.start();
        }
        if (this.f18867j.isAlive() && this.f18867j.getLooper() != null) {
            this.f18868k = new Handler(this.f18867j.getLooper(), this);
        }
    }

    public void a() {
        if (this.f18868k.hasMessages(1024)) {
            this.f18868k.removeMessages(1024);
        }
        this.f18868k.sendEmptyMessage(1024);
    }

    /* renamed from: b */
    public void m5634b() {
        m5630h();
        this.f18867j.quit();
    }

    @Override // com.tencent.open.p413a.AbstractC4198i
    /* renamed from: a */
    protected void mo5580a(int i, Thread thread, long j, String str, String str2, Throwable th) {
        a(m5575e().m5582a(i, thread, j, str, str2, th));
    }

    protected void a(String str) {
        this.f18864g.m5585a(str);
        if (this.f18864g.m5587a() >= m5633c().m5615d()) {
            a();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1024) {
            return true;
        }
        m5632f();
        return true;
    }

    /* renamed from: f */
    private void m5632f() {
        if (Thread.currentThread() == this.f18867j && !this.f18866i) {
            this.f18866i = true;
            m5629i();
            try {
                this.f18865h.m5586a(m5631g(), this.f18861d);
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.f18865h.m5584b();
                throw th;
            }
            this.f18865h.m5584b();
            this.f18866i = false;
        }
    }

    /* renamed from: g */
    private Writer m5631g() {
        File a = m5633c().m5628a();
        if ((a != null && !a.equals(this.f18860c)) || (this.f18859b == null && a != null)) {
            this.f18860c = a;
            m5630h();
            try {
                this.f18859b = new FileWriter(this.f18860c, true);
            } catch (IOException unused) {
                return null;
            }
        }
        return this.f18859b;
    }

    /* renamed from: h */
    private void m5630h() {
        try {
            if (this.f18859b != null) {
                this.f18859b.flush();
                this.f18859b.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    private void m5629i() {
        synchronized (this) {
            if (this.f18864g == this.f18862e) {
                this.f18864g = this.f18863f;
                this.f18865h = this.f18862e;
            } else {
                this.f18864g = this.f18862e;
                this.f18865h = this.f18863f;
            }
        }
    }

    /* renamed from: c */
    public C4187b m5633c() {
        return this.f18858a;
    }

    /* renamed from: a */
    public void m5635a(C4187b bVar) {
        this.f18858a = bVar;
    }
}
