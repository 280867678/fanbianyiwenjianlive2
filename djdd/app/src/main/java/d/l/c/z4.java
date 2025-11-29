package d.l.c;

import android.os.SystemClock;
import com.ali.auth.third.core.model.Constants;
import com.xiaomi.push.service.XMPushService;
import d.l.a.a.a.c;
import java.io.IOException;
import java.net.Socket;

/* loaded from: classes.dex */
public abstract class z4 extends s4 {
    private int B;
    protected Socket u;
    private String w;
    protected XMPushService x;
    protected Exception t = null;
    String v = null;
    protected volatile long y = 0;
    protected volatile long z = 0;
    protected volatile long A = 0;

    public z4(XMPushService xMPushService, t4 t4Var) {
        super(xMPushService, t4Var);
        this.x = xMPushService;
    }

    private void a(t4 t4Var) {
        a(t4Var.c(), t4Var.m5938a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0277, code lost:
        if (android.text.TextUtils.equals(r5, d.l.c.t.m5930a((android.content.Context) r24.x)) == false) goto L_0x027e;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0287 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0288  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(java.lang.String r25, int r26) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.z4.a(java.lang.String, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // d.l.c.s4
    public t1 a(String str) {
        t1 a2 = x1.a().a(str, false);
        if (!a2.b()) {
            w5.a(new c5(this, str));
        }
        return a2;
    }

    @Override // d.l.c.s4
    /* renamed from: a */
    public String mo6007a() {
        return this.w;
    }

    @Override // d.l.c.s4
    /* renamed from: a  reason: collision with other method in class */
    public Socket mo6007a() {
        return new Socket();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.l.c.s4
    /* renamed from: a */
    public synchronized void mo6007a() {
    }

    @Override // d.l.c.s4
    public void a(int i2, Exception exc) {
        b(i2, exc);
        if ((exc != null || i2 == 18) && this.A != 0) {
            a(exc);
        }
    }

    protected void a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.A < 300000) {
            if (t.b(this.x)) {
                this.B++;
                if (this.B >= 2) {
                    String a2 = mo6007a();
                    c.m5604a("max short conn time reached, sink down current host:" + a2);
                    a(a2, 0L, exc);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.B = 0;
    }

    protected void a(String str, long j2, Exception exc) {
        t1 a2 = x1.a().a(t4.a(), false);
        if (a2 != null) {
            a2.b(str, j2, 0L, exc);
            x1.a().m5976c();
        }
    }

    @Override // d.l.c.s4
    public void a(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        mo5882b(z);
        if (!z) {
            this.x.a(new a5(this, 13, currentTimeMillis), (long) Constants.mBusyControlThreshold);
        }
    }

    @Override // d.l.c.s4
    public void a(l4[] l4VarArr) {
        throw new d5("Don't support send Blob");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void b(int i2, Exception exc) {
        if (b() != 2) {
            a(2, i2, exc);
            this.f10826k = "";
            try {
                this.u.close();
            } catch (Throwable unused) {
            }
            this.y = 0L;
            this.z = 0L;
        }
    }

    /* renamed from: b */
    protected abstract void mo5882b(boolean z);

    @Override // d.l.c.s4
    public String c() {
        return this.f10826k;
    }

    public void c(int i2, Exception exc) {
        this.x.a(new b5(this, 2, i2, exc));
    }

    @Override // d.l.c.s4
    public synchronized void e() {
        try {
            if (!m5903c() && !m5902b()) {
                a(0, 0, (Exception) null);
                a(this.o);
                return;
            }
            c.m5604a("WARNING: current xmpp has connected");
        } catch (IOException e2) {
            throw new d5(e2);
        }
    }

    public void f() {
        this.y = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.z = SystemClock.elapsedRealtime();
    }
}
