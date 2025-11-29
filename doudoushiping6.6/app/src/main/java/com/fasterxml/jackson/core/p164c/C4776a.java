package com.fasterxml.jackson.core.p164c;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.util.C4834e;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.c.a */
/* loaded from: classes4.dex */
public class C4776a extends C4834e {

    /* renamed from: b */
    protected C4779d f14035b;

    /* renamed from: c */
    protected boolean f14036c;

    /* renamed from: d */
    protected boolean f14037d;
    @Deprecated

    /* renamed from: e */
    protected boolean f14038e;

    /* renamed from: f */
    protected C4780e f14039f;

    /* renamed from: g */
    protected C4779d f14040g;

    /* renamed from: h */
    protected int f14041h;

    public C4776a(JsonGenerator jsonGenerator, C4779d dVar, boolean z, boolean z2) {
        super(jsonGenerator, false);
        this.f14035b = dVar;
        this.f14040g = dVar;
        this.f14039f = C4780e.m54687a(dVar);
        this.f14037d = z;
        this.f14036c = z2;
    }

    /* renamed from: z */
    public C4779d m54718z() {
        return this.f14035b;
    }

    /* renamed from: A */
    public AbstractC4795e m54724A() {
        return this.f14039f;
    }

    /* renamed from: B */
    public int m54723B() {
        return this.f14041h;
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: v */
    public AbstractC4795e mo52590v() {
        return this.f14039f;
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: q */
    public void mo52595q() throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            this.f14039f = this.f14039f.m54686a(null, false);
        } else if (dVar == C4779d.f14053b) {
            this.f14039f = this.f14039f.m54686a(this.f14040g, true);
            this.f14469i.mo52595q();
        } else {
            this.f14040g = this.f14039f.m54681b(this.f14040g);
            C4779d dVar2 = this.f14040g;
            if (dVar2 == null) {
                this.f14039f = this.f14039f.m54686a(null, false);
                return;
            }
            if (dVar2 != C4779d.f14053b) {
                this.f14040g = this.f14040g.mo54710a();
            }
            if (this.f14040g == C4779d.f14053b) {
                m54722C();
                this.f14039f = this.f14039f.m54686a(this.f14040g, true);
                this.f14469i.mo52595q();
                return;
            }
            this.f14039f = this.f14039f.m54686a(this.f14040g, false);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo53988c(int i) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            this.f14039f = this.f14039f.m54686a(null, false);
        } else if (dVar == C4779d.f14053b) {
            this.f14039f = this.f14039f.m54686a(this.f14040g, true);
            this.f14469i.mo53988c(i);
        } else {
            this.f14040g = this.f14039f.m54681b(this.f14040g);
            C4779d dVar2 = this.f14040g;
            if (dVar2 == null) {
                this.f14039f = this.f14039f.m54686a(null, false);
                return;
            }
            if (dVar2 != C4779d.f14053b) {
                this.f14040g = this.f14040g.mo54710a();
            }
            if (this.f14040g == C4779d.f14053b) {
                m54722C();
                this.f14039f = this.f14039f.m54686a(this.f14040g, true);
                this.f14469i.mo53988c(i);
                return;
            }
            this.f14039f = this.f14039f.m54686a(this.f14040g, false);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: r */
    public void mo52594r() throws IOException {
        this.f14039f = this.f14039f.m54679c(this.f14469i);
        C4780e eVar = this.f14039f;
        if (eVar != null) {
            this.f14040g = eVar.m54674q();
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: s */
    public void mo52593s() throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            this.f14039f = this.f14039f.m54680b(dVar, false);
        } else if (dVar == C4779d.f14053b) {
            this.f14039f = this.f14039f.m54680b(this.f14040g, true);
            this.f14469i.mo52593s();
        } else {
            C4779d b = this.f14039f.m54681b(this.f14040g);
            if (b != null) {
                if (b != C4779d.f14053b) {
                    b = b.mo54699b();
                }
                if (b == C4779d.f14053b) {
                    m54722C();
                    this.f14039f = this.f14039f.m54680b(b, true);
                    this.f14469i.mo52593s();
                    return;
                }
                this.f14039f = this.f14039f.m54680b(b, false);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            this.f14039f = this.f14039f.m54680b(dVar, false);
        } else if (dVar == C4779d.f14053b) {
            this.f14039f = this.f14039f.m54680b(this.f14040g, true);
            this.f14469i.mo52620b(obj);
        } else {
            C4779d b = this.f14039f.m54681b(this.f14040g);
            if (b != null) {
                if (b != C4779d.f14053b) {
                    b = b.mo54699b();
                }
                if (b == C4779d.f14053b) {
                    m54722C();
                    this.f14039f = this.f14039f.m54680b(b, true);
                    this.f14469i.mo52620b(obj);
                    return;
                }
                this.f14039f = this.f14039f.m54680b(b, false);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: t */
    public void mo52592t() throws IOException {
        this.f14039f = this.f14039f.m54678d(this.f14469i);
        C4780e eVar = this.f14039f;
        if (eVar != null) {
            this.f14040g = eVar.m54674q();
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52637a(String str) throws IOException {
        C4779d a = this.f14039f.m54684a(str);
        if (a == null) {
            this.f14040g = null;
        } else if (a == C4779d.f14053b) {
            this.f14040g = a;
            this.f14469i.mo52637a(str);
        } else {
            C4779d a2 = a.mo54703a(str);
            this.f14040g = a2;
            if (a2 == C4779d.f14053b) {
                m54721D();
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        C4779d a = this.f14039f.m54684a(iVar.getValue());
        if (a == null) {
            this.f14040g = null;
        } else if (a == C4779d.f14053b) {
            this.f14040g = a;
            this.f14469i.mo52621b(iVar);
        } else {
            C4779d a2 = a.mo54703a(iVar.getValue());
            this.f14040g = a2;
            if (a2 == C4779d.f14053b) {
                m54721D();
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52619b(String str) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54697b(str)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52619b(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52629a(char[] cArr, int i, int i2) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                String str = new String(cArr, i, i2);
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54697b(str)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52629a(cArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52612c(AbstractC4813i iVar) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54697b(iVar.getValue())) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52612c(iVar);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52630a(byte[] bArr, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52630a(bArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52616b(byte[] bArr, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52616b(bArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52610c(String str) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52610c(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52636a(String str, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52610c(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52606d(iVar);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52615b(char[] cArr, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52615b(cArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52654a(char c) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52654a(c);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52604d(String str) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52610c(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52618b(String str, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52636a(str, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52609c(char[] cArr, int i, int i2) throws IOException {
        if (m54719F()) {
            this.f14469i.mo52615b(cArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException {
        if (m54720E()) {
            this.f14469i.mo52648a(base64Variant, bArr, i, i2);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException {
        if (m54720E()) {
            return this.f14469i.mo52649a(base64Variant, inputStream, i);
        }
        return -1;
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52632a(short s) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54695c(s)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52632a(s);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52608d(int i) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54695c(i)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52608d(i);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52627b(long j) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54706a(j)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52627b(j);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52633a(BigInteger bigInteger) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54701a(bigInteger)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52633a(bigInteger);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52653a(double d) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54709a(d)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52653a(d);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52652a(float f) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54708a(f)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52652a(f);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52634a(BigDecimal bigDecimal) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54702a(bigDecimal)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52634a(bigDecimal);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo52602e(String str) throws IOException, UnsupportedOperationException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54690h()) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52602e(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52631a(boolean z) throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54700a(z)) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52631a(z);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: u */
    public void mo52591u() throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar != null) {
            if (dVar != C4779d.f14053b) {
                C4779d b = this.f14039f.m54681b(this.f14040g);
                if (b != null) {
                    if (b == C4779d.f14053b || b.m54692f()) {
                        m54722C();
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f14469i.mo52591u();
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: i */
    public void mo53981i(String str) throws IOException {
        if (this.f14040g != null) {
            this.f14469i.mo53981i(str);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52605d(Object obj) throws IOException {
        if (this.f14040g != null) {
            this.f14469i.mo52605d(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo53985e(Object obj) throws IOException {
        if (this.f14040g != null) {
            this.f14469i.mo53985e(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4834e, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public void mo52600f(Object obj) throws IOException {
        if (this.f14040g != null) {
            this.f14469i.mo52600f(obj);
        }
    }

    /* renamed from: C */
    protected void m54722C() throws IOException {
        this.f14041h++;
        if (this.f14037d) {
            this.f14039f.m54688a(this.f14469i);
        }
        if (!this.f14036c) {
            this.f14039f.m54676o();
        }
    }

    /* renamed from: D */
    protected void m54721D() throws IOException {
        this.f14041h++;
        if (this.f14037d) {
            this.f14039f.m54688a(this.f14469i);
        } else if (this.f14038e) {
            this.f14039f.m54682b(this.f14469i);
        }
        if (!this.f14036c) {
            this.f14039f.m54676o();
        }
    }

    /* renamed from: E */
    protected boolean m54720E() throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            return false;
        }
        if (dVar == C4779d.f14053b) {
            return true;
        }
        if (!this.f14040g.m54691g()) {
            return false;
        }
        m54722C();
        return true;
    }

    /* renamed from: F */
    protected boolean m54719F() throws IOException {
        C4779d dVar = this.f14040g;
        if (dVar == null) {
            return false;
        }
        if (dVar == C4779d.f14053b) {
            return true;
        }
        if (!this.f14040g.m54690h()) {
            return false;
        }
        m54722C();
        return true;
    }
}
