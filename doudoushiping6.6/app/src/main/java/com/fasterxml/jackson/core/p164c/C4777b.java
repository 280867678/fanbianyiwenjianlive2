package com.fasterxml.jackson.core.p164c;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.util.C4835f;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.c.b */
/* loaded from: classes4.dex */
public class C4777b extends C4835f {

    /* renamed from: c */
    protected C4779d f14042c;

    /* renamed from: d */
    protected boolean f14043d;

    /* renamed from: e */
    protected boolean f14044e;
    @Deprecated

    /* renamed from: f */
    protected boolean f14045f;

    /* renamed from: g */
    protected JsonToken f14046g;

    /* renamed from: h */
    protected JsonToken f14047h;

    /* renamed from: i */
    protected C4780e f14048i;

    /* renamed from: j */
    protected C4780e f14049j;

    /* renamed from: k */
    protected C4779d f14050k;

    /* renamed from: l */
    protected int f14051l;

    public C4777b(JsonParser jsonParser, C4779d dVar, boolean z, boolean z2) {
        super(jsonParser);
        this.f14042c = dVar;
        this.f14050k = dVar;
        this.f14048i = C4780e.m54687a(dVar);
        this.f14044e = z;
        this.f14043d = z2;
    }

    /* renamed from: ak */
    public C4779d m54716ak() {
        return this.f14042c;
    }

    /* renamed from: al */
    public int m54715al() {
        return this.f14051l;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: w */
    public JsonToken mo53940w() {
        return this.f14046g;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: u */
    public JsonToken mo53942u() {
        return this.f14046g;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: x */
    public final int mo53939x() {
        JsonToken jsonToken = this.f14046g;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m54793id();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: v */
    public final int mo53941v() {
        JsonToken jsonToken = this.f14046g;
        if (jsonToken == null) {
            return 0;
        }
        return jsonToken.m54793id();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: y */
    public boolean mo53938y() {
        return this.f14046g != null;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public boolean mo53952c(int i) {
        JsonToken jsonToken = this.f14046g;
        return jsonToken == null ? i == 0 : jsonToken.m54793id() == i;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public final boolean mo53965a(JsonToken jsonToken) {
        return this.f14046g == jsonToken;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: z */
    public boolean mo53937z() {
        return this.f14046g == JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: A */
    public boolean mo53977A() {
        return this.f14046g == JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return this.f14471m.mo52549k();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: i */
    public AbstractC4795e mo52551i() {
        return m54713an();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: E */
    public String mo52585E() throws IOException {
        AbstractC4795e an = m54713an();
        if (this.f14046g != JsonToken.START_OBJECT && this.f14046g != JsonToken.START_ARRAY) {
            return an.mo52522k();
        }
        AbstractC4795e a = an.mo52526a();
        if (a == null) {
            return null;
        }
        return a.mo52522k();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: C */
    public void mo53976C() {
        JsonToken jsonToken = this.f14046g;
        if (jsonToken != null) {
            this.f14047h = jsonToken;
            this.f14046g = null;
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: D */
    public JsonToken mo53975D() {
        return this.f14047h;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public void mo52555b(String str) {
        throw new UnsupportedOperationException("Can not currently override name during filtering read");
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        JsonToken a;
        JsonToken a2;
        JsonToken a3;
        C4779d b;
        JsonToken jsonToken;
        if (this.f14043d || (jsonToken = this.f14046g) == null || this.f14049j != null || !jsonToken.isScalarValue() || this.f14048i.m54673r() || this.f14044e || this.f14050k != C4779d.f14053b) {
            C4780e eVar = this.f14049j;
            if (eVar != null) {
                do {
                    JsonToken s = eVar.m54672s();
                    if (s != null) {
                        this.f14046g = s;
                        return s;
                    }
                    C4780e eVar2 = this.f14048i;
                    if (eVar == eVar2) {
                        this.f14049j = null;
                        if (eVar.m54244b()) {
                            JsonToken w = this.f14471m.mo53940w();
                            this.f14046g = w;
                            return w;
                        }
                    } else {
                        eVar = eVar2.m54685a(eVar);
                        this.f14049j = eVar;
                    }
                } while (eVar != null);
                throw m54795d("Unexpected problem: chain of filtered context broken");
            }
            JsonToken n = this.f14471m.mo52548n();
            if (n == null) {
                this.f14046g = n;
                return n;
            }
            int id = n.m54793id();
            if (id != 1) {
                if (id != 2) {
                    if (id == 3) {
                        C4779d dVar = this.f14050k;
                        if (dVar == C4779d.f14053b) {
                            this.f14048i = this.f14048i.m54686a(dVar, true);
                            this.f14046g = n;
                            return n;
                        } else if (dVar == null) {
                            this.f14471m.mo53025s();
                        } else {
                            C4779d b2 = this.f14048i.m54681b(dVar);
                            if (b2 == null) {
                                this.f14471m.mo53025s();
                            } else {
                                if (b2 != C4779d.f14053b) {
                                    b2 = b2.mo54710a();
                                }
                                this.f14050k = b2;
                                if (b2 == C4779d.f14053b) {
                                    this.f14048i = this.f14048i.m54686a(b2, true);
                                    this.f14046g = n;
                                    return n;
                                }
                                this.f14048i = this.f14048i.m54686a(b2, false);
                                if (this.f14044e && (a2 = m54717a(this.f14048i)) != null) {
                                    this.f14046g = a2;
                                    return a2;
                                }
                            }
                        }
                    } else if (id != 4) {
                        if (id != 5) {
                            C4779d dVar2 = this.f14050k;
                            if (dVar2 == C4779d.f14053b) {
                                this.f14046g = n;
                                return n;
                            } else if (dVar2 != null && (((b = this.f14048i.m54681b(dVar2)) == C4779d.f14053b || (b != null && b.m54705a(this.f14471m))) && m54712ao())) {
                                this.f14046g = n;
                                return n;
                            }
                        } else {
                            String E = this.f14471m.mo52585E();
                            C4779d a4 = this.f14048i.m54684a(E);
                            if (a4 == C4779d.f14053b) {
                                this.f14050k = a4;
                                if (!this.f14044e && this.f14045f && !this.f14048i.m54673r()) {
                                    n = this.f14048i.m54672s();
                                    this.f14049j = this.f14048i;
                                }
                                this.f14046g = n;
                                return n;
                            } else if (a4 == null) {
                                this.f14471m.mo52548n();
                                this.f14471m.mo53025s();
                            } else {
                                C4779d a5 = a4.mo54703a(E);
                                if (a5 == null) {
                                    this.f14471m.mo52548n();
                                    this.f14471m.mo53025s();
                                } else {
                                    this.f14050k = a5;
                                    if (a5 == C4779d.f14053b) {
                                        if (!m54712ao()) {
                                            this.f14471m.mo52548n();
                                            this.f14471m.mo53025s();
                                        } else if (this.f14044e) {
                                            this.f14046g = n;
                                            return n;
                                        }
                                    }
                                    if (this.f14044e && (a3 = m54717a(this.f14048i)) != null) {
                                        this.f14046g = a3;
                                        return a3;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean r = this.f14048i.m54673r();
                C4779d q = this.f14048i.m54674q();
                if (!(q == null || q == C4779d.f14053b)) {
                    q.m54693e();
                }
                this.f14048i = this.f14048i.mo52526a();
                this.f14050k = this.f14048i.m54674q();
                if (r) {
                    this.f14046g = n;
                    return n;
                }
            } else {
                C4779d dVar3 = this.f14050k;
                if (dVar3 == C4779d.f14053b) {
                    this.f14048i = this.f14048i.m54680b(dVar3, true);
                    this.f14046g = n;
                    return n;
                } else if (dVar3 == null) {
                    this.f14471m.mo53025s();
                } else {
                    C4779d b3 = this.f14048i.m54681b(dVar3);
                    if (b3 == null) {
                        this.f14471m.mo53025s();
                    } else {
                        if (b3 != C4779d.f14053b) {
                            b3 = b3.mo54699b();
                        }
                        this.f14050k = b3;
                        if (b3 == C4779d.f14053b) {
                            this.f14048i = this.f14048i.m54680b(b3, true);
                            this.f14046g = n;
                            return n;
                        }
                        this.f14048i = this.f14048i.m54680b(b3, false);
                        if (this.f14044e && (a = m54717a(this.f14048i)) != null) {
                            this.f14046g = a;
                            return a;
                        }
                    }
                }
            }
            return m54714am();
        }
        this.f14046g = null;
        return null;
    }

    /* renamed from: am */
    protected final JsonToken m54714am() throws IOException {
        C4779d b;
        JsonToken a;
        JsonToken a2;
        JsonToken a3;
        while (true) {
            JsonToken n = this.f14471m.mo52548n();
            if (n == null) {
                this.f14046g = n;
                return n;
            }
            int id = n.m54793id();
            if (id != 1) {
                if (id != 2) {
                    if (id == 3) {
                        C4779d dVar = this.f14050k;
                        if (dVar == C4779d.f14053b) {
                            this.f14048i = this.f14048i.m54686a(dVar, true);
                            this.f14046g = n;
                            return n;
                        } else if (dVar == null) {
                            this.f14471m.mo53025s();
                        } else {
                            C4779d b2 = this.f14048i.m54681b(dVar);
                            if (b2 == null) {
                                this.f14471m.mo53025s();
                            } else {
                                if (b2 != C4779d.f14053b) {
                                    b2 = b2.mo54710a();
                                }
                                this.f14050k = b2;
                                if (b2 == C4779d.f14053b) {
                                    this.f14048i = this.f14048i.m54686a(b2, true);
                                    this.f14046g = n;
                                    return n;
                                }
                                this.f14048i = this.f14048i.m54686a(b2, false);
                                if (this.f14044e && (a2 = m54717a(this.f14048i)) != null) {
                                    this.f14046g = a2;
                                    return a2;
                                }
                            }
                        }
                    } else if (id != 4) {
                        if (id != 5) {
                            C4779d dVar2 = this.f14050k;
                            if (dVar2 == C4779d.f14053b) {
                                this.f14046g = n;
                                return n;
                            } else if (dVar2 != null && ((b = this.f14048i.m54681b(dVar2)) == C4779d.f14053b || (b != null && b.m54705a(this.f14471m)))) {
                                if (m54712ao()) {
                                    this.f14046g = n;
                                    return n;
                                }
                            }
                        } else {
                            String E = this.f14471m.mo52585E();
                            C4779d a4 = this.f14048i.m54684a(E);
                            if (a4 == C4779d.f14053b) {
                                this.f14050k = a4;
                                this.f14046g = n;
                                return n;
                            } else if (a4 == null) {
                                this.f14471m.mo52548n();
                                this.f14471m.mo53025s();
                            } else {
                                C4779d a5 = a4.mo54703a(E);
                                if (a5 == null) {
                                    this.f14471m.mo52548n();
                                    this.f14471m.mo53025s();
                                } else {
                                    this.f14050k = a5;
                                    if (a5 == C4779d.f14053b) {
                                        if (m54712ao() && this.f14044e) {
                                            this.f14046g = n;
                                            return n;
                                        }
                                    } else if (this.f14044e && (a = m54717a(this.f14048i)) != null) {
                                        this.f14046g = a;
                                        return a;
                                    }
                                }
                            }
                        }
                    }
                }
                boolean r = this.f14048i.m54673r();
                C4779d q = this.f14048i.m54674q();
                if (!(q == null || q == C4779d.f14053b)) {
                    q.m54693e();
                }
                this.f14048i = this.f14048i.mo52526a();
                this.f14050k = this.f14048i.m54674q();
                if (r) {
                    this.f14046g = n;
                    return n;
                }
            } else {
                C4779d dVar3 = this.f14050k;
                if (dVar3 == C4779d.f14053b) {
                    this.f14048i = this.f14048i.m54680b(dVar3, true);
                    this.f14046g = n;
                    return n;
                } else if (dVar3 == null) {
                    this.f14471m.mo53025s();
                } else {
                    C4779d b3 = this.f14048i.m54681b(dVar3);
                    if (b3 == null) {
                        this.f14471m.mo53025s();
                    } else {
                        if (b3 != C4779d.f14053b) {
                            b3 = b3.mo54699b();
                        }
                        this.f14050k = b3;
                        if (b3 == C4779d.f14053b) {
                            this.f14048i = this.f14048i.m54680b(b3, true);
                            this.f14046g = n;
                            return n;
                        }
                        this.f14048i = this.f14048i.m54680b(b3, false);
                        if (this.f14044e && (a3 = m54717a(this.f14048i)) != null) {
                            this.f14046g = a3;
                            return a3;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected final JsonToken m54717a(C4780e eVar) throws IOException {
        C4779d b;
        while (true) {
            JsonToken n = this.f14471m.mo52548n();
            if (n == null) {
                return n;
            }
            int id = n.m54793id();
            boolean z = false;
            if (id != 1) {
                if (id != 2) {
                    if (id == 3) {
                        C4779d b2 = this.f14048i.m54681b(this.f14050k);
                        if (b2 == null) {
                            this.f14471m.mo53025s();
                        } else {
                            if (b2 != C4779d.f14053b) {
                                b2 = b2.mo54710a();
                            }
                            this.f14050k = b2;
                            if (b2 == C4779d.f14053b) {
                                this.f14048i = this.f14048i.m54686a(b2, true);
                                return m54711b(eVar);
                            }
                            this.f14048i = this.f14048i.m54686a(b2, false);
                        }
                    } else if (id != 4) {
                        if (id != 5) {
                            C4779d dVar = this.f14050k;
                            if (dVar == C4779d.f14053b) {
                                return m54711b(eVar);
                            }
                            if (dVar != null && ((b = this.f14048i.m54681b(dVar)) == C4779d.f14053b || (b != null && b.m54705a(this.f14471m)))) {
                                if (m54712ao()) {
                                    return m54711b(eVar);
                                }
                            }
                        } else {
                            String E = this.f14471m.mo52585E();
                            C4779d a = this.f14048i.m54684a(E);
                            if (a == C4779d.f14053b) {
                                this.f14050k = a;
                                return m54711b(eVar);
                            } else if (a == null) {
                                this.f14471m.mo52548n();
                                this.f14471m.mo53025s();
                            } else {
                                C4779d a2 = a.mo54703a(E);
                                if (a2 == null) {
                                    this.f14471m.mo52548n();
                                    this.f14471m.mo53025s();
                                } else {
                                    this.f14050k = a2;
                                    if (a2 != C4779d.f14053b) {
                                        continue;
                                    } else if (m54712ao()) {
                                        return m54711b(eVar);
                                    } else {
                                        this.f14050k = this.f14048i.m54684a(E);
                                    }
                                }
                            }
                        }
                    }
                }
                C4779d q = this.f14048i.m54674q();
                if (!(q == null || q == C4779d.f14053b)) {
                    q.m54693e();
                }
                if ((this.f14048i == eVar) && this.f14048i.m54673r()) {
                    z = true;
                }
                this.f14048i = this.f14048i.mo52526a();
                this.f14050k = this.f14048i.m54674q();
                if (z) {
                    return n;
                }
            } else {
                C4779d dVar2 = this.f14050k;
                if (dVar2 == C4779d.f14053b) {
                    this.f14048i = this.f14048i.m54680b(dVar2, true);
                    return n;
                } else if (dVar2 == null) {
                    this.f14471m.mo53025s();
                } else {
                    C4779d b3 = this.f14048i.m54681b(dVar2);
                    if (b3 == null) {
                        this.f14471m.mo53025s();
                    } else {
                        if (b3 != C4779d.f14053b) {
                            b3 = b3.mo54699b();
                        }
                        this.f14050k = b3;
                        if (b3 == C4779d.f14053b) {
                            this.f14048i = this.f14048i.m54680b(b3, true);
                            return m54711b(eVar);
                        }
                        this.f14048i = this.f14048i.m54680b(b3, false);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    private JsonToken m54711b(C4780e eVar) throws IOException {
        this.f14049j = eVar;
        JsonToken s = eVar.m54672s();
        if (s != null) {
            return s;
        }
        while (eVar != this.f14048i) {
            eVar = this.f14049j.m54685a(eVar);
            this.f14049j = eVar;
            if (eVar != null) {
                JsonToken s2 = this.f14049j.m54672s();
                if (s2 != null) {
                    return s2;
                }
            } else {
                throw m54795d("Unexpected problem: chain of filtered context broken");
            }
        }
        throw m54795d("Internal error: failed to locate expected buffered tokens");
    }

    /* renamed from: ao */
    private final boolean m54712ao() throws IOException {
        if (this.f14051l != 0 && !this.f14043d) {
            return false;
        }
        this.f14051l++;
        return true;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: o */
    public JsonToken mo53945o() throws IOException {
        JsonToken n = mo52548n();
        return n == JsonToken.FIELD_NAME ? mo52548n() : n;
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: s */
    public JsonParser mo53025s() throws IOException {
        if (this.f14046g != JsonToken.START_OBJECT && this.f14046g != JsonToken.START_ARRAY) {
            return this;
        }
        int i = 1;
        while (true) {
            JsonToken n = mo52548n();
            if (n == null) {
                return this;
            }
            if (n.isStructStart()) {
                i++;
            } else if (n.isStructEnd() && i - 1 == 0) {
                return this;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() throws IOException {
        return this.f14471m.mo52584G();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public boolean mo52580K() {
        return this.f14471m.mo52580K();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public char[] mo52583H() throws IOException {
        return this.f14471m.mo52583H();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: I */
    public int mo52582I() throws IOException {
        return this.f14471m.mo52582I();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    public int mo52581J() throws IOException {
        return this.f14471m.mo52581J();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: R */
    public BigInteger mo52575R() throws IOException {
        return this.f14471m.mo52575R();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: V */
    public boolean mo53972V() throws IOException {
        return this.f14471m.mo53972V();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: N */
    public byte mo53974N() throws IOException {
        return this.f14471m.mo53974N();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: O */
    public short mo53973O() throws IOException {
        return this.f14471m.mo53973O();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: U */
    public BigDecimal mo52572U() throws IOException {
        return this.f14471m.mo52572U();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: T */
    public double mo52573T() throws IOException {
        return this.f14471m.mo52573T();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: S */
    public float mo52574S() throws IOException {
        return this.f14471m.mo52574S();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: P */
    public int mo52577P() throws IOException {
        return this.f14471m.mo52577P();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: Q */
    public long mo52576Q() throws IOException {
        return this.f14471m.mo52576Q();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: M */
    public JsonParser.NumberType mo52578M() throws IOException {
        return this.f14471m.mo52578M();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: L */
    public Number mo52579L() throws IOException {
        return this.f14471m.mo52579L();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: Y */
    public int mo53971Y() throws IOException {
        return this.f14471m.mo53971Y();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: d */
    public int mo53948d(int i) throws IOException {
        return this.f14471m.mo53948d(i);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: Z */
    public long mo53970Z() throws IOException {
        return this.f14471m.mo53970Z();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public long mo53957b(long j) throws IOException {
        return this.f14471m.mo53957b(j);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: aa */
    public double mo53961aa() throws IOException {
        return this.f14471m.mo53961aa();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public double mo53969a(double d) throws IOException {
        return this.f14471m.mo53969a(d);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: ab */
    public boolean mo53960ab() throws IOException {
        return this.f14471m.mo53960ab();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo53962a(boolean z) throws IOException {
        return this.f14471m.mo53962a(z);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: ac */
    public String mo53959ac() throws IOException {
        return this.f14471m.mo53959ac();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public String mo53950c(String str) throws IOException {
        return this.f14471m.mo53950c(str);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: W */
    public Object mo52571W() throws IOException {
        return this.f14471m.mo52571W();
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        return this.f14471m.mo52569a(base64Variant);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        return this.f14471m.mo52568a(base64Variant, outputStream);
    }

    @Override // com.fasterxml.jackson.core.util.C4835f, com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return this.f14471m.mo52550j();
    }

    /* renamed from: an */
    protected AbstractC4795e m54713an() {
        C4780e eVar = this.f14049j;
        return eVar != null ? eVar : this.f14048i;
    }
}
