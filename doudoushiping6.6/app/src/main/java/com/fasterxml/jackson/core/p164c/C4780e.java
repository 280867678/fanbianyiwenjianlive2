package com.fasterxml.jackson.core.p164c;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import java.io.IOException;
import kotlin.text.C19749ac;

/* renamed from: com.fasterxml.jackson.core.c.e */
/* loaded from: classes4.dex */
public class C4780e extends AbstractC4795e {

    /* renamed from: f */
    protected final C4780e f14054f;

    /* renamed from: g */
    protected C4780e f14055g;

    /* renamed from: h */
    protected String f14056h;

    /* renamed from: i */
    protected C4779d f14057i;

    /* renamed from: j */
    protected boolean f14058j;

    /* renamed from: k */
    protected boolean f14059k = false;

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public void mo52524a(Object obj) {
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: m */
    public Object mo52520m() {
        return null;
    }

    protected C4780e(int i, C4780e eVar, C4779d dVar, boolean z) {
        this.f14254d = i;
        this.f14054f = eVar;
        this.f14057i = dVar;
        this.f14255e = -1;
        this.f14058j = z;
    }

    /* renamed from: a */
    protected C4780e m54689a(int i, C4779d dVar, boolean z) {
        this.f14254d = i;
        this.f14057i = dVar;
        this.f14255e = -1;
        this.f14056h = null;
        this.f14058j = z;
        this.f14059k = false;
        return this;
    }

    /* renamed from: a */
    public static C4780e m54687a(C4779d dVar) {
        return new C4780e(0, null, dVar, true);
    }

    /* renamed from: a */
    public C4780e m54686a(C4779d dVar, boolean z) {
        C4780e eVar = this.f14055g;
        if (eVar != null) {
            return eVar.m54689a(1, dVar, z);
        }
        C4780e eVar2 = new C4780e(1, this, dVar, z);
        this.f14055g = eVar2;
        return eVar2;
    }

    /* renamed from: b */
    public C4780e m54680b(C4779d dVar, boolean z) {
        C4780e eVar = this.f14055g;
        if (eVar != null) {
            return eVar.m54689a(2, dVar, z);
        }
        C4780e eVar2 = new C4780e(2, this, dVar, z);
        this.f14055g = eVar2;
        return eVar2;
    }

    /* renamed from: a */
    public C4779d m54684a(String str) throws JsonProcessingException {
        this.f14056h = str;
        this.f14059k = true;
        return this.f14057i;
    }

    /* renamed from: b */
    public C4779d m54681b(C4779d dVar) {
        if (this.f14254d == 2) {
            return dVar;
        }
        int i = this.f14255e + 1;
        this.f14255e = i;
        if (this.f14254d == 1) {
            return dVar.mo54707a(i);
        }
        return dVar.m54698b(i);
    }

    /* renamed from: a */
    public void m54688a(JsonGenerator jsonGenerator) throws IOException {
        C4779d dVar = this.f14057i;
        if (dVar != null && dVar != C4779d.f14053b) {
            C4780e eVar = this.f14054f;
            if (eVar != null) {
                eVar.m54677e(jsonGenerator);
            }
            if (!this.f14058j) {
                this.f14058j = true;
                if (this.f14254d == 2) {
                    jsonGenerator.mo52593s();
                    jsonGenerator.mo52637a(this.f14056h);
                } else if (this.f14254d == 1) {
                    jsonGenerator.mo52595q();
                }
            } else if (this.f14059k) {
                jsonGenerator.mo52637a(this.f14056h);
            }
        }
    }

    /* renamed from: b */
    public void m54682b(JsonGenerator jsonGenerator) throws IOException {
        C4779d dVar = this.f14057i;
        if (dVar != null && dVar != C4779d.f14053b) {
            if (!this.f14058j) {
                this.f14058j = true;
                if (this.f14254d == 2) {
                    jsonGenerator.mo52593s();
                    if (this.f14059k) {
                        jsonGenerator.mo52637a(this.f14056h);
                    }
                } else if (this.f14254d == 1) {
                    jsonGenerator.mo52595q();
                }
            } else if (this.f14059k) {
                jsonGenerator.mo52637a(this.f14056h);
            }
        }
    }

    /* renamed from: e */
    private void m54677e(JsonGenerator jsonGenerator) throws IOException {
        C4779d dVar = this.f14057i;
        if (dVar != null && dVar != C4779d.f14053b) {
            C4780e eVar = this.f14054f;
            if (eVar != null) {
                eVar.m54677e(jsonGenerator);
            }
            if (!this.f14058j) {
                this.f14058j = true;
                if (this.f14254d == 2) {
                    jsonGenerator.mo52593s();
                    if (this.f14059k) {
                        this.f14059k = false;
                        jsonGenerator.mo52637a(this.f14056h);
                    }
                } else if (this.f14254d == 1) {
                    jsonGenerator.mo52595q();
                }
            } else if (this.f14059k) {
                this.f14059k = false;
                jsonGenerator.mo52637a(this.f14056h);
            }
        }
    }

    /* renamed from: c */
    public C4780e m54679c(JsonGenerator jsonGenerator) throws IOException {
        if (this.f14058j) {
            jsonGenerator.mo52594r();
        }
        C4779d dVar = this.f14057i;
        if (!(dVar == null || dVar == C4779d.f14053b)) {
            this.f14057i.m54693e();
        }
        return this.f14054f;
    }

    /* renamed from: d */
    public C4780e m54678d(JsonGenerator jsonGenerator) throws IOException {
        if (this.f14058j) {
            jsonGenerator.mo52592t();
        }
        C4779d dVar = this.f14057i;
        if (!(dVar == null || dVar == C4779d.f14053b)) {
            this.f14057i.m54694d();
        }
        return this.f14054f;
    }

    /* renamed from: o */
    public void m54676o() {
        this.f14057i = null;
        for (C4780e eVar = this.f14054f; eVar != null; eVar = eVar.f14054f) {
            this.f14054f.f14057i = null;
        }
    }

    /* renamed from: p */
    public final C4780e mo52526a() {
        return this.f14054f;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: k */
    public final String mo52522k() {
        return this.f14056h;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: l */
    public boolean mo52521l() {
        return this.f14056h != null;
    }

    /* renamed from: q */
    public C4779d m54674q() {
        return this.f14057i;
    }

    /* renamed from: r */
    public boolean m54673r() {
        return this.f14058j;
    }

    /* renamed from: s */
    public JsonToken m54672s() {
        if (!this.f14058j) {
            this.f14058j = true;
            if (this.f14254d == 2) {
                return JsonToken.START_OBJECT;
            }
            return JsonToken.START_ARRAY;
        } else if (!this.f14059k || this.f14254d != 2) {
            return null;
        } else {
            this.f14059k = false;
            return JsonToken.FIELD_NAME;
        }
    }

    /* renamed from: a */
    public C4780e m54685a(C4780e eVar) {
        C4780e eVar2 = this.f14054f;
        if (eVar2 == eVar) {
            return this;
        }
        while (eVar2 != null) {
            C4780e eVar3 = eVar2.f14054f;
            if (eVar3 == eVar) {
                return eVar2;
            }
            eVar2 = eVar3;
        }
        return null;
    }

    /* renamed from: a */
    protected void m54683a(StringBuilder sb) {
        C4780e eVar = this.f14054f;
        if (eVar != null) {
            eVar.m54683a(sb);
        }
        if (this.f14254d == 2) {
            sb.append('{');
            if (this.f14056h != null) {
                sb.append(C19749ac.f60351a);
                sb.append(this.f14056h);
                sb.append(C19749ac.f60351a);
            } else {
                sb.append('?');
            }
            sb.append('}');
        } else if (this.f14254d == 1) {
            sb.append('[');
            sb.append(m54237h());
            sb.append(']');
        } else {
            sb.append("/");
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        m54683a(sb);
        return sb.toString();
    }
}
