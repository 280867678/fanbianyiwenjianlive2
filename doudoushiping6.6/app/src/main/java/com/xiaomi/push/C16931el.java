package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16936ep;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.service.C17128ag;
import com.xiaomi.push.service.C17132ak;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.el */
/* loaded from: classes5.dex */
public class C16931el extends AbstractC16949fa {

    /* renamed from: v */
    private Thread f53174v;

    /* renamed from: w */
    private C16922eg f53175w;

    /* renamed from: x */
    private C16923eh f53176x;

    /* renamed from: y */
    private byte[] f53177y;

    public C16931el(XMPushService xMPushService, C16938eq eqVar) {
        super(xMPushService, eqVar);
    }

    /* renamed from: c */
    private C16920ee m20675c(boolean z) {
        C16930ek ekVar = new C16930ek();
        if (z) {
            ekVar.m20723a("1");
        }
        byte[] c = C16991gh.m20406c();
        if (c != null) {
            C16876da.C16886j jVar = new C16876da.C16886j();
            jVar.m20899a(C16774a.m21467a(c));
            ekVar.m20720a(jVar.m20841z(), (String) null);
        }
        return ekVar;
    }

    /* renamed from: u */
    private void m20674u() {
        try {
            this.f53175w = new C16922eg(this.f53327p.getInputStream(), this);
            this.f53176x = new C16923eh(this.f53327p.getOutputStream(), this);
            this.f53174v = new C16932em(this, "Blob Reader (" + this.f53201k + ")");
            this.f53174v.start();
        } catch (Exception e) {
            throw new C16973fw("Error to init reader and writer", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.AbstractC16949fa
    /* renamed from: a */
    public synchronized void mo20585a(int i, Exception exc) {
        if (this.f53175w != null) {
            this.f53175w.m20701b();
            this.f53175w = null;
        }
        if (this.f53176x != null) {
            try {
                this.f53176x.m20695b();
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
            this.f53176x = null;
        }
        this.f53177y = null;
        super.mo20585a(i, exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20678a(C16920ee eeVar) {
        if (eeVar != null) {
            if (eeVar.m20714d()) {
                AbstractC16662c.m22023a("[Slim] RCV blob chid=" + eeVar.m20716c() + "; id=" + eeVar.m20709h() + "; errCode=" + eeVar.m20712e() + "; err=" + eeVar.m20711f());
            }
            if (eeVar.m20716c() == 0) {
                if ("PING".equals(eeVar.m20727a())) {
                    AbstractC16662c.m22023a("[Slim] RCV ping id=" + eeVar.m20709h());
                    m20568t();
                } else if ("CLOSE".equals(eeVar.m20727a())) {
                    m20574c(13, null);
                }
            }
            for (AbstractC16936ep.C16937a aVar : this.f53196f.values()) {
                aVar.m20644a(eeVar);
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    @Deprecated
    /* renamed from: a */
    public void mo20664a(AbstractC16959fj fjVar) {
        mo20658b(C16920ee.m20724a(fjVar, (String) null));
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: a */
    public synchronized void mo20663a(C17145av.C17147b bVar) {
        C16917eb.m20732a(bVar, m20572p(), this);
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: a */
    public synchronized void mo20661a(String str, String str2) {
        C16917eb.m20731a(str, str2, this);
    }

    @Override // com.xiaomi.push.AbstractC16949fa
    /* renamed from: a */
    protected void mo20580a(boolean z) {
        if (this.f53176x != null) {
            C16920ee c = m20675c(z);
            AbstractC16662c.m22023a("[Slim] SND ping id=" + c.m20709h());
            mo20658b(c);
            m20569s();
            return;
        }
        throw new C16973fw("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.AbstractC16949fa, com.xiaomi.push.AbstractC16936ep
    /* renamed from: a */
    public void mo20579a(C16920ee[] eeVarArr) {
        for (C16920ee eeVar : eeVarArr) {
            mo20658b(eeVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized byte[] m20679a() {
        if (this.f53177y == null && !TextUtils.isEmpty(this.f53199i)) {
            String e = C17132ak.m19441e();
            this.f53177y = C17128ag.m19458a(this.f53199i.getBytes(), (this.f53199i.substring(this.f53199i.length() / 2) + e.substring(e.length() / 2)).getBytes());
        }
        return this.f53177y;
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: b */
    public void mo20658b(C16920ee eeVar) {
        C16923eh ehVar = this.f53176x;
        if (ehVar != null) {
            try {
                int a = ehVar.m20696a(eeVar);
                this.f53204n = System.currentTimeMillis();
                String i = eeVar.m20708i();
                if (!TextUtils.isEmpty(i)) {
                    C16974fx.m20475a(this.f53203m, i, a, false, true, System.currentTimeMillis());
                }
                for (AbstractC16936ep.C16937a aVar : this.f53197g.values()) {
                    aVar.m20644a(eeVar);
                }
            } catch (Exception e) {
                throw new C16973fw(e);
            }
        } else {
            throw new C16973fw("the writer is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m20676b(AbstractC16959fj fjVar) {
        if (fjVar != null) {
            for (AbstractC16936ep.C16937a aVar : this.f53196f.values()) {
                aVar.m20643a(fjVar);
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC16936ep
    /* renamed from: b */
    public boolean mo20660b() {
        return true;
    }

    @Override // com.xiaomi.push.AbstractC16949fa
    /* renamed from: c */
    protected synchronized void mo20575c() {
        m20674u();
        this.f53176x.m20697a();
    }
}
