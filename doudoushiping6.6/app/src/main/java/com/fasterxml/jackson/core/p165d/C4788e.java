package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;

/* renamed from: com.fasterxml.jackson.core.d.e */
/* loaded from: classes3.dex */
public class C4788e extends AbstractC4795e {

    /* renamed from: f */
    public static final int f14166f = 0;

    /* renamed from: g */
    public static final int f14167g = 1;

    /* renamed from: h */
    public static final int f14168h = 2;

    /* renamed from: i */
    public static final int f14169i = 3;

    /* renamed from: j */
    public static final int f14170j = 4;

    /* renamed from: k */
    public static final int f14171k = 5;

    /* renamed from: l */
    protected final C4788e f14172l;

    /* renamed from: m */
    protected C4785b f14173m;

    /* renamed from: n */
    protected C4788e f14174n;

    /* renamed from: o */
    protected String f14175o;

    /* renamed from: p */
    protected Object f14176p;

    /* renamed from: q */
    protected boolean f14177q;

    protected C4788e(int i, C4788e eVar, C4785b bVar) {
        this.f14254d = i;
        this.f14172l = eVar;
        this.f14173m = bVar;
        this.f14255e = -1;
    }

    /* renamed from: a */
    protected C4788e m54525a(int i) {
        this.f14254d = i;
        this.f14255e = -1;
        this.f14175o = null;
        this.f14177q = false;
        this.f14176p = null;
        C4785b bVar = this.f14173m;
        if (bVar != null) {
            bVar.m54544b();
        }
        return this;
    }

    /* renamed from: a */
    public C4788e m54524a(C4785b bVar) {
        this.f14173m = bVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: m */
    public Object mo52520m() {
        return this.f14176p;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: a */
    public void mo52524a(Object obj) {
        this.f14176p = obj;
    }

    @Deprecated
    /* renamed from: o */
    public static C4788e m54520o() {
        return m54521b((C4785b) null);
    }

    /* renamed from: b */
    public static C4788e m54521b(C4785b bVar) {
        return new C4788e(0, null, bVar);
    }

    /* renamed from: p */
    public C4788e m54519p() {
        C4788e eVar = this.f14174n;
        if (eVar != null) {
            return eVar.m54525a(1);
        }
        C4785b bVar = this.f14173m;
        C4788e eVar2 = new C4788e(1, this, bVar == null ? null : bVar.m54548a());
        this.f14174n = eVar2;
        return eVar2;
    }

    /* renamed from: q */
    public C4788e m54518q() {
        C4788e eVar = this.f14174n;
        if (eVar != null) {
            return eVar.m54525a(2);
        }
        C4785b bVar = this.f14173m;
        C4788e eVar2 = new C4788e(2, this, bVar == null ? null : bVar.m54548a());
        this.f14174n = eVar2;
        return eVar2;
    }

    /* renamed from: r */
    public final C4788e mo52526a() {
        return this.f14172l;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: k */
    public final String mo52522k() {
        return this.f14175o;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4795e
    /* renamed from: l */
    public boolean mo52521l() {
        return this.f14175o != null;
    }

    /* renamed from: s */
    public C4788e m54516s() {
        this.f14176p = null;
        return this.f14172l;
    }

    /* renamed from: t */
    public C4785b m54515t() {
        return this.f14173m;
    }

    /* renamed from: a */
    public int m54522a(String str) throws JsonProcessingException {
        if (this.f14254d != 2 || this.f14177q) {
            return 4;
        }
        this.f14177q = true;
        this.f14175o = str;
        C4785b bVar = this.f14173m;
        if (bVar != null) {
            m54523a(bVar, str);
        }
        return this.f14255e < 0 ? 0 : 1;
    }

    /* renamed from: a */
    private final void m54523a(C4785b bVar, String str) throws JsonProcessingException {
        if (bVar.m54545a(str)) {
            Object d = bVar.m54542d();
            throw new JsonGenerationException("Duplicate field '" + str + "'", d instanceof JsonGenerator ? (JsonGenerator) d : null);
        }
    }

    /* renamed from: u */
    public int m54514u() {
        if (this.f14254d == 2) {
            if (!this.f14177q) {
                return 5;
            }
            this.f14177q = false;
            this.f14255e++;
            return 2;
        } else if (this.f14254d == 1) {
            int i = this.f14255e;
            this.f14255e++;
            return i < 0 ? 0 : 1;
        } else {
            this.f14255e++;
            return this.f14255e == 0 ? 0 : 3;
        }
    }
}
