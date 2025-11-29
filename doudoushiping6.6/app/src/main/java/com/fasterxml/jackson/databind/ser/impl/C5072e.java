package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.ser.impl.e */
/* loaded from: classes2.dex */
public final class C5072e {

    /* renamed from: a */
    public final ObjectIdGenerator<?> f14980a;

    /* renamed from: b */
    public Object f14981b;

    /* renamed from: c */
    protected boolean f14982c = false;

    public C5072e(ObjectIdGenerator<?> objectIdGenerator) {
        this.f14980a = objectIdGenerator;
    }

    /* renamed from: a */
    public boolean m52921a(JsonGenerator jsonGenerator, AbstractC5020l lVar, C5061a aVar) throws IOException {
        if (this.f14981b == null) {
            return false;
        }
        if (!this.f14982c && !aVar.f14954e) {
            return false;
        }
        if (jsonGenerator.mo52598l()) {
            jsonGenerator.mo53985e((Object) String.valueOf(this.f14981b));
            return true;
        }
        aVar.f14953d.serialize(this.f14981b, jsonGenerator, lVar);
        return true;
    }

    /* renamed from: a */
    public Object m52920a(Object obj) {
        if (this.f14981b == null) {
            this.f14981b = this.f14980a.generateId(obj);
        }
        return this.f14981b;
    }

    /* renamed from: b */
    public void m52919b(JsonGenerator jsonGenerator, AbstractC5020l lVar, C5061a aVar) throws IOException {
        this.f14982c = true;
        if (jsonGenerator.mo52598l()) {
            jsonGenerator.mo52605d((Object) String.valueOf(this.f14981b));
            return;
        }
        AbstractC4813i iVar = aVar.f14951b;
        if (iVar != null) {
            jsonGenerator.mo52621b(iVar);
            aVar.f14953d.serialize(this.f14981b, jsonGenerator, lVar);
        }
    }
}
