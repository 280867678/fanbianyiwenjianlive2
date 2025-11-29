package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.util.q */
/* loaded from: classes3.dex */
public class C5119q implements AbstractC4924f {

    /* renamed from: a */
    protected Object f15096a;

    public C5119q(String str) {
        this.f15096a = str;
    }

    public C5119q(AbstractC4813i iVar) {
        this.f15096a = iVar;
    }

    public C5119q(AbstractC4924f fVar) {
        this.f15096a = fVar;
    }

    protected C5119q(Object obj, boolean z) {
        this.f15096a = obj;
    }

    /* renamed from: a */
    public Object m52693a() {
        return this.f15096a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Object obj = this.f15096a;
        if (obj instanceof AbstractC4924f) {
            ((AbstractC4924f) obj).serialize(jsonGenerator, lVar);
        } else {
            m52691b(jsonGenerator);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        Object obj = this.f15096a;
        if (obj instanceof AbstractC4924f) {
            ((AbstractC4924f) obj).serializeWithType(jsonGenerator, lVar, eVar);
        } else if (obj instanceof AbstractC4813i) {
            serialize(jsonGenerator, lVar);
        }
    }

    /* renamed from: a */
    public void m52692a(JsonGenerator jsonGenerator) throws IOException {
        Object obj = this.f15096a;
        if (obj instanceof AbstractC4924f) {
            jsonGenerator.mo52599g(obj);
        } else {
            m52691b(jsonGenerator);
        }
    }

    /* renamed from: b */
    protected void m52691b(JsonGenerator jsonGenerator) throws IOException {
        Object obj = this.f15096a;
        if (obj instanceof AbstractC4813i) {
            jsonGenerator.mo54385e((AbstractC4813i) obj);
        } else {
            jsonGenerator.mo52604d(String.valueOf(obj));
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5119q)) {
            return false;
        }
        Object obj2 = this.f15096a;
        Object obj3 = ((C5119q) obj).f15096a;
        if (obj2 == obj3) {
            return true;
        }
        return obj2 != null && obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.f15096a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return String.format("[RawValue of type %s]", C5105g.m52770d(this.f15096a));
    }
}
