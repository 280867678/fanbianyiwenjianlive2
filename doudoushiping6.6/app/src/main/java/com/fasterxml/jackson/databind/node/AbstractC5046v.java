package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.C4781d;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.node.v */
/* loaded from: classes3.dex */
public abstract class AbstractC5046v extends AbstractC5022b {
    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public abstract JsonToken mo53024a();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public final List<AbstractC4920e> mo53021a(String str, List<AbstractC4920e> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: b */
    public final List<String> mo53018b(String str, List<String> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public final AbstractC4920e mo53023a(int i) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public final List<AbstractC4920e> mo53015c(String str, List<AbstractC4920e> list) {
        return list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public final AbstractC4920e mo53022a(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: f */
    public final boolean mo53011f(int i) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: g */
    public final boolean mo53010g(int i) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: h */
    public final boolean mo53009h(String str) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: i */
    public final boolean mo53008i(String str) {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: j */
    public final AbstractC4920e mo53007j(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: k */
    public <T extends AbstractC4920e> T mo53006k() {
        return this;
    }

    /* renamed from: s */
    public final C5040q mo53005n(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    protected AbstractC4920e mo53016c(C4781d dVar) {
        return C5033m.m53121V();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(this, mo53024a()));
        serialize(jsonGenerator, lVar);
        eVar.mo52896b(jsonGenerator, a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        return mo53037O();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public final AbstractC4920e mo53020b(int i) {
        return C5033m.m53121V();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public final AbstractC4920e mo53019b(String str) {
        return C5033m.m53121V();
    }
}
