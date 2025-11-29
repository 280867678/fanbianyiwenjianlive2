package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.p165d.C4787d;

/* renamed from: com.fasterxml.jackson.databind.util.u */
/* loaded from: classes3.dex */
public class C5126u extends AbstractC4795e {

    /* renamed from: f */
    protected final AbstractC4795e f15136f;

    /* renamed from: g */
    protected final JsonLocation f15137g;

    /* renamed from: h */
    protected String f15138h;

    /* renamed from: i */
    protected Object f15139i;

    protected C5126u(AbstractC4795e eVar, Object obj) {
        super(eVar);
        this.f15136f = eVar.mo52526a();
        this.f15138h = eVar.mo52522k();
        this.f15139i = eVar.mo52520m();
        if (eVar instanceof C4787d) {
            this.f15137g = ((C4787d) eVar).mo54243b(obj);
        } else {
            this.f15137g = JsonLocation.f13921NA;
        }
    }

    protected C5126u(AbstractC4795e eVar, JsonLocation jsonLocation) {
        super(eVar);
        this.f15136f = eVar.mo52526a();
        this.f15138h = eVar.mo52522k();
        this.f15139i = eVar.mo52520m();
        this.f15137g = jsonLocation;
    }

    protected C5126u() {
        super(0, -1);
        this.f15136f = null;
        this.f15137g = JsonLocation.f13921NA;
    }

    protected C5126u(C5126u uVar, int i, int i2) {
        super(i, i2);
        this.f15136f = uVar;
        this.f15137g = uVar.f15137g;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: m */
    public Object mo52520m() {
        return this.f15139i;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public void mo52524a(Object obj) {
        this.f15139i = obj;
    }

    /* renamed from: a */
    public static C5126u m52525a(AbstractC4795e eVar) {
        if (eVar == null) {
            return new C5126u();
        }
        return new C5126u(eVar, (JsonLocation) null);
    }

    /* renamed from: o */
    public C5126u m52519o() {
        return new C5126u(this, 1, -1);
    }

    /* renamed from: p */
    public C5126u m52518p() {
        return new C5126u(this, 2, -1);
    }

    /* renamed from: q */
    public C5126u m52517q() {
        AbstractC4795e eVar = this.f15136f;
        if (eVar instanceof C5126u) {
            return (C5126u) eVar;
        }
        if (eVar == null) {
            return new C5126u();
        }
        return new C5126u(eVar, this.f15137g);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: k */
    public String mo52522k() {
        return this.f15138h;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: l */
    public boolean mo52521l() {
        return this.f15138h != null;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public AbstractC4795e mo52526a() {
        return this.f15136f;
    }

    /* renamed from: a */
    public void m52523a(String str) throws JsonProcessingException {
        this.f15138h = str;
    }
}
