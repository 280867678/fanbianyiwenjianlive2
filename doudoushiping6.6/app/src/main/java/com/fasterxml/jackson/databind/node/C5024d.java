package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.C4767a;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.fasterxml.jackson.databind.node.d */
/* loaded from: classes3.dex */
public class C5024d extends AbstractC5046v {

    /* renamed from: a */
    static final C5024d f14880a = new C5024d(new byte[0]);

    /* renamed from: b */
    protected final byte[] f14881b;

    public C5024d(byte[] bArr) {
        this.f14881b = bArr;
    }

    public C5024d(byte[] bArr, int i, int i2) {
        if (i == 0 && i2 == bArr.length) {
            this.f14881b = bArr;
            return;
        }
        this.f14881b = new byte[i2];
        System.arraycopy(bArr, i, this.f14881b, 0, i2);
    }

    /* renamed from: a */
    public static C5024d m53150a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f14880a;
        }
        return new C5024d(bArr);
    }

    /* renamed from: a */
    public static C5024d m53149a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return null;
        }
        if (i2 == 0) {
            return f14880a;
        }
        return new C5024d(bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.BINARY;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_EMBEDDED_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: E */
    public byte[] mo53038E() {
        return this.f14881b;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return C4767a.m54792a().encode(this.f14881b, false);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        Base64Variant base64Variant = lVar.getConfig().getBase64Variant();
        byte[] bArr = this.f14881b;
        jsonGenerator.mo52648a(base64Variant, bArr, 0, bArr.length);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C5024d)) {
            return Arrays.equals(((C5024d) obj).f14881b, this.f14881b);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        byte[] bArr = this.f14881b;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        return C4767a.m54792a().encode(this.f14881b, true);
    }
}
