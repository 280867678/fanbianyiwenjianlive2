package com.xiaomi.push;

import android.os.SystemClock;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;

/* renamed from: com.xiaomi.push.fa */
/* loaded from: classes5.dex */
public abstract class AbstractC16949fa extends AbstractC16936ep {

    /* renamed from: p */
    protected Socket f53327p;

    /* renamed from: r */
    protected XMPushService f53329r;

    /* renamed from: v */
    private String f53333v;

    /* renamed from: w */
    private int f53334w;

    /* renamed from: o */
    protected Exception f53326o = null;

    /* renamed from: q */
    String f53328q = null;

    /* renamed from: s */
    protected volatile long f53330s = 0;

    /* renamed from: t */
    protected volatile long f53331t = 0;

    /* renamed from: u */
    protected volatile long f53332u = 0;

    public AbstractC16949fa(XMPushService xMPushService, C16938eq eqVar) {
        super(xMPushService, eqVar);
        this.f53329r = xMPushService;
    }

    /* renamed from: a */
    private void m20584a(C16938eq eqVar) {
        m20582a(eqVar.m20634e(), eqVar.m20635d());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m20582a(java.lang.String r30, int r31) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.AbstractC16949fa.m20582a(java.lang.String, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void mo20585a(int i, Exception exc) {
        if (m20647m() != 2) {
            m20668a(2, i, exc);
            this.f53199i = "";
            try {
                this.f53327p.close();
            } catch (Throwable unused) {
            }
            this.f53330s = 0L;
            this.f53331t = 0L;
        }
    }

    /* renamed from: a */
    protected void m20583a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.f53332u < C16737c.f52584N) {
            if (C16790am.m21398c(this.f53329r)) {
                this.f53334w++;
                if (this.f53334w >= 2) {
                    String e = mo20573e();
                    AbstractC16662c.m22023a("max short conn time reached, sink down current host:" + e);
                    m20581a(e, 0L, exc);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.f53334w = 0;
    }

    /* renamed from: a */
    protected void m20581a(String str, long j, Exception exc) {
        C16834bu a = C16838by.m21236a().m21230a(C16938eq.m20642a(), false);
        if (a != null) {
            a.m21254b(str, j, 0L, exc);
            C16838by.m21236a().m21215i();
        }
    }

    /* renamed from: a */
    protected abstract void mo20580a(boolean z);

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: a */
    public void mo20579a(C16920ee[] eeVarArr) {
        throw new C16973fw("Don't support send Blob");
    }

    /* renamed from: b */
    C16834bu m20577b(String str) {
        C16834bu a = C16838by.m21236a().m21230a(str, false);
        if (!a.mo21158b()) {
            C16971fu.m20481a(new RunnableC16952fd(this, str));
        }
        return a;
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: b */
    public void mo20578b(int i, Exception exc) {
        mo20585a(i, exc);
        if ((exc != null || i == 18) && this.f53332u != 0) {
            m20583a(exc);
        }
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: b */
    public void mo20576b(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        mo20580a(z);
        if (!z) {
            this.f53329r.m19572a(new C16950fb(this, 13, currentTimeMillis), 10000L);
        }
    }

    /* renamed from: c */
    protected synchronized void mo20575c() {
    }

    /* renamed from: c */
    public void m20574c(int i, Exception exc) {
        this.f53329r.m19573a(new C16951fc(this, 2, i, exc));
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: e */
    public String mo20573e() {
        return this.f53333v;
    }

    /* renamed from: p */
    public String m20572p() {
        return this.f53199i;
    }

    /* renamed from: q */
    public synchronized void m20571q() {
        try {
            if (!m20649k() && !m20650j()) {
                m20668a(0, 0, (Exception) null);
                m20584a(this.f53202l);
                return;
            }
            AbstractC16662c.m22023a("WARNING: current xmpp has connected");
        } catch (IOException e) {
            throw new C16973fw(e);
        }
    }

    /* renamed from: r */
    public Socket m20570r() {
        return new Socket();
    }

    /* renamed from: s */
    public void m20569s() {
        this.f53330s = SystemClock.elapsedRealtime();
    }

    /* renamed from: t */
    public void m20568t() {
        this.f53331t = SystemClock.elapsedRealtime();
    }
}
