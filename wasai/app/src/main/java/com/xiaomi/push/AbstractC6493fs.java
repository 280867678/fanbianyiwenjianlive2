package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;

/* renamed from: com.xiaomi.push.fs */
/* loaded from: classes2.dex */
public abstract class AbstractC6493fs extends AbstractC6485fl {

    /* renamed from: a */
    protected Socket f24657a;

    /* renamed from: b */
    protected XMPushService f24658b;

    /* renamed from: c */
    private int f24659c;

    /* renamed from: d */
    private String f24661d;

    /* renamed from: a */
    protected Exception f24656a = null;

    /* renamed from: c */
    String f24660c = null;

    /* renamed from: e */
    protected volatile long f24662e = 0;

    /* renamed from: f */
    protected volatile long f24663f = 0;

    /* renamed from: g */
    protected volatile long f24664g = 0;

    public AbstractC6493fs(XMPushService xMPushService, C6487fm fmVar) {
        super(xMPushService, fmVar);
        this.f24658b = xMPushService;
    }

    /* renamed from: a */
    private void m1838a(C6487fm fmVar) {
        m1835a(fmVar.m1849c(), fmVar.mo554a());
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02fb  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m1835a(java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC6493fs.m1835a(java.lang.String, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public C6382co mo1836a(String str) {
        C6382co a = C6386cs.m2360a().m2348a(str, false);
        if (!a.mo2331b()) {
            C6521go.m1721a(new RunnableC6496fv(this, str));
        }
        return a;
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public String mo26338a() {
        return this.f24661d;
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a  reason: collision with other method in class */
    public Socket mo26338a() {
        return new Socket();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public synchronized void mo26338a() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void mo1839a(int i, Exception exc) {
        if (m1868b() != 2) {
            m1875a(2, i, exc);
            this.f24627a = "";
            try {
                this.f24657a.close();
            } catch (Throwable unused) {
            }
            this.f24662e = 0L;
            this.f24663f = 0L;
        }
    }

    /* renamed from: a */
    protected void m1837a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.f24664g < 300000) {
            if (C6337bg.m2563b(this.f24658b)) {
                this.f24659c++;
                if (this.f24659c >= 2) {
                    String a = mo26338a();
                    AbstractC6188c.m3173a("max short conn time reached, sink down current host:" + a);
                    m1834a(a, 0L, exc);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.f24659c = 0;
    }

    /* renamed from: a */
    protected void m1834a(String str, long j, Exception exc) {
        C6382co a = C6386cs.m2360a().m2348a(C6487fm.m1857a(), false);
        if (a != null) {
            a.m2374b(str, j, 0L, exc);
            C6386cs.m2360a().m2341c();
        }
    }

    /* renamed from: a */
    protected abstract void mo1833a(boolean z);

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public void mo1832a(C6469fa[] faVarArr) {
        throw new C6497fw("Don't support send Blob");
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: b */
    public void mo1831b(int i, Exception exc) {
        mo1839a(i, exc);
        if ((exc != null || i == 18) && this.f24664g != 0) {
            m1837a(exc);
        }
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: b */
    public void mo1830b(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        mo1833a(z);
        if (!z) {
            this.f24658b.m877a(new C6494ft(this, 13, currentTimeMillis), 10000L);
        }
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: c */
    public String mo1829c() {
        return this.f24627a;
    }

    /* renamed from: c */
    public void m1828c(int i, Exception exc) {
        this.f24658b.m878a(new C6495fu(this, 2, i, exc));
    }

    /* renamed from: e */
    public synchronized void m1827e() {
        try {
            if (!mo1829c() && !m1868b()) {
                m1875a(0, 0, (Exception) null);
                m1838a(this.f24624a);
                return;
            }
            AbstractC6188c.m3173a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new C6497fw(e);
        }
    }

    /* renamed from: f */
    public void m1826f() {
        this.f24662e = SystemClock.elapsedRealtime();
    }

    /* renamed from: g */
    public void m1825g() {
        this.f24663f = SystemClock.elapsedRealtime();
    }
}
