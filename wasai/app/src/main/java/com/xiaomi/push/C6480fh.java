package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6485fl;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.C6689be;
import com.xiaomi.push.service.C6693bi;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.fh */
/* loaded from: classes2.dex */
public class C6480fh extends AbstractC6493fs {

    /* renamed from: a */
    private C6471fc f24604a;

    /* renamed from: a */
    private C6472fd f24605a;

    /* renamed from: a */
    private Thread f24606a;

    /* renamed from: a */
    private byte[] f24607a;

    public C6480fh(XMPushService xMPushService, C6487fm fmVar) {
        super(xMPushService, fmVar);
    }

    /* renamed from: a */
    private C6469fa m1889a(boolean z) {
        C6479fg fgVar = new C6479fg();
        if (z) {
            fgVar.m1931a("1");
        }
        byte[] a = C6535gz.m1678a();
        if (a != null) {
            C6422du.C6432j jVar = new C6422du.C6432j();
            jVar.m2127a(C6293a.m2707a(a));
            fgVar.m1926a(jVar.mo26326a(), (String) null);
        }
        return fgVar;
    }

    /* renamed from: h */
    private void m1887h() {
        try {
            this.f24604a = new C6471fc(this.f24657a.getInputStream(), this);
            this.f24605a = new C6472fd(this.f24657a.getOutputStream(), this);
            this.f24606a = new C6481fi(this, "Blob Reader (" + this.f24631b + ")");
            this.f24606a.start();
        } catch (Exception e) {
            throw new C6497fw("Error to init reader and writer", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.AbstractC6493fs, com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public synchronized void mo26338a() {
        m1887h();
        this.f24605a.m1909a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xiaomi.push.AbstractC6493fs
    /* renamed from: a */
    public synchronized void mo1839a(int i, Exception exc) {
        if (this.f24604a != null) {
            this.f24604a.m1911b();
            this.f24604a = null;
        }
        if (this.f24605a != null) {
            try {
                this.f24605a.m1907b();
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
            this.f24605a = null;
        }
        this.f24607a = null;
        super.mo1839a(i, exc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1891a(C6469fa faVar) {
        if (faVar != null) {
            if (faVar.m1936a()) {
                AbstractC6188c.m3173a("[Slim] RCV blob chid=" + faVar.m1939a() + "; id=" + faVar.m1919e() + "; errCode=" + faVar.m1925b() + "; err=" + faVar.m1922c());
            }
            if (faVar.m1939a() == 0) {
                if ("PING".equals(faVar.m1938a())) {
                    AbstractC6188c.m3173a("[Slim] RCV ping id=" + faVar.m1919e());
                    m1825g();
                } else if ("CLOSE".equals(faVar.m1938a())) {
                    m1828c(13, null);
                }
            }
            for (AbstractC6485fl.C6486a aVar : this.f24630a.values()) {
                aVar.m1859a(faVar);
            }
        }
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    @Deprecated
    /* renamed from: a */
    public void mo1871a(AbstractC6506gc gcVar) {
        mo1864b(C6469fa.m1932a(gcVar, (String) null));
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public synchronized void mo1870a(C6671av.C6673b bVar) {
        C6467ez.m1944a(bVar, mo1829c(), this);
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public synchronized void mo1869a(String str, String str2) {
        C6467ez.m1943a(str, str2, this);
    }

    @Override // com.xiaomi.push.AbstractC6493fs
    /* renamed from: a */
    protected void mo1833a(boolean z) {
        if (this.f24605a != null) {
            C6469fa a = m1889a(z);
            AbstractC6188c.m3173a("[Slim] SND ping id=" + a.m1919e());
            mo1864b(a);
            m1826f();
            return;
        }
        throw new C6497fw("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.AbstractC6493fs, com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public void mo1832a(C6469fa[] faVarArr) {
        for (C6469fa faVar : faVarArr) {
            mo1864b(faVar);
        }
    }

    @Override // com.xiaomi.push.AbstractC6493fs, com.xiaomi.push.AbstractC6485fl
    /* renamed from: a  reason: collision with other method in class */
    public boolean mo26338a() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.AbstractC6493fs, com.xiaomi.push.AbstractC6485fl
    /* renamed from: a */
    public synchronized byte[] mo26338a() {
        if (this.f24607a == null && !TextUtils.isEmpty(this.f24627a)) {
            String a = C6693bi.m595a();
            this.f24607a = C6689be.m603a(this.f24627a.getBytes(), (this.f24627a.substring(this.f24627a.length() / 2) + a.substring(a.length() / 2)).getBytes());
        }
        return this.f24607a;
    }

    @Override // com.xiaomi.push.AbstractC6485fl
    /* renamed from: b */
    public void mo1864b(C6469fa faVar) {
        C6472fd fdVar = this.f24605a;
        if (fdVar != null) {
            try {
                int a = fdVar.m1908a(faVar);
                this.f24637d = System.currentTimeMillis();
                String f = faVar.m1918f();
                if (!TextUtils.isEmpty(f)) {
                    C6523gq.m1712a(this.f24626a, f, a, false, true, System.currentTimeMillis());
                }
                for (AbstractC6485fl.C6486a aVar : this.f24634b.values()) {
                    aVar.m1859a(faVar);
                }
            } catch (Exception e) {
                throw new C6497fw(e);
            }
        } else {
            throw new C6497fw("the writer is null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1888b(AbstractC6506gc gcVar) {
        if (gcVar != null) {
            for (AbstractC6485fl.C6486a aVar : this.f24630a.values()) {
                aVar.m1858a(gcVar);
            }
        }
    }
}
