package d.l.c;

import android.text.TextUtils;
import com.jg.bh.BH;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.c0;
import com.xiaomi.push.service.m;
import com.xiaomi.push.service.v;
import d.l.a.a.a.c;
import d.l.c.j3;
import d.l.c.s4;

/* loaded from: classes.dex */
public class q4 extends z4 {
    private Thread C;
    private m4 D;
    private n4 E;
    private byte[] F;

    public q4(XMPushService xMPushService, t4 t4Var) {
        super(xMPushService, t4Var);
    }

    private l4 b(boolean z) {
        p4 p4Var = new p4();
        if (z) {
            p4Var.a(BH.BH_TAG);
        }
        byte[] a2 = i6.m5743a();
        if (a2 != null) {
            j3.j jVar = new j3.j();
            jVar.a(a.a(a2));
            p4Var.a(jVar.m5686a(), (String) null);
        }
        return p4Var;
    }

    private void h() {
        try {
            this.D = new m4(this.u.getInputStream(), this);
            this.E = new n4(this.u.getOutputStream(), this);
            this.C = new r4(this, "Blob Reader (" + this.n + ")");
            this.C.start();
        } catch (Exception e2) {
            throw new d5("Error to init reader and writer", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.l.c.z4, d.l.c.s4
    /* renamed from: a */
    public synchronized void mo6007a() {
        h();
        this.E.a();
    }

    @Override // d.l.c.s4
    public synchronized void a(m.b bVar) {
        k4.a(bVar, c(), this);
    }

    @Override // d.l.c.s4
    @Deprecated
    public void a(k5 k5Var) {
        a(l4.a(k5Var, (String) null));
    }

    @Override // d.l.c.s4
    public void a(l4 l4Var) {
        n4 n4Var = this.E;
        if (n4Var != null) {
            try {
                int a2 = n4Var.a(l4Var);
                this.r = System.currentTimeMillis();
                String e2 = l4Var.e();
                if (!TextUtils.isEmpty(e2)) {
                    y5.a(this.p, e2, a2, false, true, System.currentTimeMillis());
                }
                for (s4.a aVar : this.f10824i.values()) {
                    aVar.a(l4Var);
                }
            } catch (Exception e3) {
                throw new d5(e3);
            }
        } else {
            throw new d5("the writer is null.");
        }
    }

    @Override // d.l.c.s4
    public synchronized void a(String str, String str2) {
        k4.a(str, str2, this);
    }

    @Override // d.l.c.z4, d.l.c.s4
    public void a(l4[] l4VarArr) {
        for (l4 l4Var : l4VarArr) {
            a(l4Var);
        }
    }

    @Override // d.l.c.z4, d.l.c.s4
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo6007a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // d.l.c.z4, d.l.c.s4
    /* renamed from: a */
    public synchronized byte[] mo6007a() {
        if (this.F == null && !TextUtils.isEmpty(this.f10826k)) {
            String a2 = c0.a();
            this.F = v.a(this.f10826k.getBytes(), (this.f10826k.substring(this.f10826k.length() / 2) + a2.substring(a2.length() / 2)).getBytes());
        }
        return this.F;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.l.c.z4
    public synchronized void b(int i2, Exception exc) {
        if (this.D != null) {
            this.D.b();
            this.D = null;
        }
        if (this.E != null) {
            try {
                this.E.b();
            } catch (Exception e2) {
                c.a(e2);
            }
            this.E = null;
        }
        this.F = null;
        super.b(i2, exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(k5 k5Var) {
        if (k5Var != null) {
            for (s4.a aVar : this.f10823h.values()) {
                aVar.a(k5Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(l4 l4Var) {
        if (l4Var != null) {
            if (l4Var.m5822a()) {
                c.m5604a("[Slim] RCV blob chid=" + l4Var.a() + "; id=" + l4Var.d() + "; errCode=" + l4Var.b() + "; err=" + l4Var.m5826c());
            }
            if (l4Var.a() == 0) {
                if ("PING".equals(l4Var.m5819a())) {
                    c.m5604a("[Slim] RCV ping id=" + l4Var.d());
                    g();
                } else if ("CLOSE".equals(l4Var.m5819a())) {
                    c(13, null);
                }
            }
            for (s4.a aVar : this.f10823h.values()) {
                aVar.a(l4Var);
            }
        }
    }

    @Override // d.l.c.z4
    /* renamed from: b  reason: collision with other method in class */
    protected void mo5882b(boolean z) {
        if (this.E != null) {
            l4 b2 = b(z);
            c.m5604a("[Slim] SND ping id=" + b2.d());
            a(b2);
            f();
            return;
        }
        throw new d5("The BlobWriter is null.");
    }
}
