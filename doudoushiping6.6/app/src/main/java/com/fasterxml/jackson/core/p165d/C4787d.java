package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;

/* renamed from: com.fasterxml.jackson.core.d.d */
/* loaded from: classes3.dex */
public final class C4787d extends AbstractC4795e {

    /* renamed from: f */
    protected final C4787d f14159f;

    /* renamed from: g */
    protected C4785b f14160g;

    /* renamed from: h */
    protected C4787d f14161h;

    /* renamed from: i */
    protected String f14162i;

    /* renamed from: j */
    protected Object f14163j;

    /* renamed from: k */
    protected int f14164k;

    /* renamed from: l */
    protected int f14165l;

    public C4787d(C4787d dVar, C4785b bVar, int i, int i2, int i3) {
        this.f14159f = dVar;
        this.f14160g = bVar;
        this.f14254d = i;
        this.f14164k = i2;
        this.f14165l = i3;
        this.f14255e = -1;
    }

    /* renamed from: a */
    protected void m54536a(int i, int i2, int i3) {
        this.f14254d = i;
        this.f14255e = -1;
        this.f14164k = i2;
        this.f14165l = i3;
        this.f14162i = null;
        this.f14163j = null;
        C4785b bVar = this.f14160g;
        if (bVar != null) {
            bVar.m54544b();
        }
    }

    /* renamed from: a */
    public C4787d m54534a(C4785b bVar) {
        this.f14160g = bVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: m */
    public Object mo52520m() {
        return this.f14163j;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public void mo52524a(Object obj) {
        this.f14163j = obj;
    }

    /* renamed from: a */
    public static C4787d m54535a(int i, int i2, C4785b bVar) {
        return new C4787d(null, bVar, 0, i, i2);
    }

    /* renamed from: b */
    public static C4787d m54530b(C4785b bVar) {
        return new C4787d(null, bVar, 0, 1, 0);
    }

    /* renamed from: a */
    public C4787d m54537a(int i, int i2) {
        C4787d dVar = this.f14161h;
        if (dVar == null) {
            C4785b bVar = this.f14160g;
            dVar = new C4787d(this, bVar == null ? null : bVar.m54548a(), 1, i, i2);
            this.f14161h = dVar;
        } else {
            dVar.m54536a(1, i, i2);
        }
        return dVar;
    }

    /* renamed from: b */
    public C4787d m54531b(int i, int i2) {
        C4787d dVar = this.f14161h;
        if (dVar == null) {
            C4785b bVar = this.f14160g;
            C4787d dVar2 = new C4787d(this, bVar == null ? null : bVar.m54548a(), 2, i, i2);
            this.f14161h = dVar2;
            return dVar2;
        }
        dVar.m54536a(2, i, i2);
        return dVar;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: k */
    public String mo52522k() {
        return this.f14162i;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: l */
    public boolean mo52521l() {
        return this.f14162i != null;
    }

    /* renamed from: o */
    public C4787d mo52526a() {
        return this.f14159f;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: b */
    public JsonLocation mo54243b(Object obj) {
        return new JsonLocation(obj, -1L, this.f14164k, this.f14165l);
    }

    /* renamed from: p */
    public C4787d m54528p() {
        this.f14163j = null;
        return this.f14159f;
    }

    /* renamed from: q */
    public C4785b m54527q() {
        return this.f14160g;
    }

    /* renamed from: r */
    public boolean m54526r() {
        int i = this.f14255e + 1;
        this.f14255e = i;
        return this.f14254d != 0 && i > 0;
    }

    /* renamed from: a */
    public void m54532a(String str) throws JsonProcessingException {
        this.f14162i = str;
        C4785b bVar = this.f14160g;
        if (bVar != null) {
            m54533a(bVar, str);
        }
    }

    /* renamed from: a */
    private void m54533a(C4785b bVar, String str) throws JsonProcessingException {
        if (bVar.m54545a(str)) {
            Object d = bVar.m54542d();
            JsonParser jsonParser = d instanceof JsonParser ? (JsonParser) d : null;
            throw new JsonParseException(jsonParser, "Duplicate field '" + str + "'");
        }
    }
}
