package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.C4767a;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4819f;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.tencent.bugly.Bugly;
import java.io.IOException;
import kotlin.text.C19749ac;

/* renamed from: com.fasterxml.jackson.databind.node.t */
/* loaded from: classes3.dex */
public class C5043t extends AbstractC5046v {

    /* renamed from: a */
    static final C5043t f14914a = new C5043t("");

    /* renamed from: b */
    protected final String f14915b;

    public C5043t(String str) {
        this.f14915b = str;
    }

    /* renamed from: r */
    public static C5043t m53028r(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return f14914a;
        }
        return new C5043t(str);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.STRING;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_STRING;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: D */
    public String mo53039D() {
        return this.f14915b;
    }

    /* renamed from: a */
    public byte[] m53034a(Base64Variant base64Variant) throws IOException {
        String trim = this.f14915b.trim();
        C4832c cVar = new C4832c(((trim.length() * 3) << 2) + 4);
        try {
            base64Variant.decode(trim, cVar);
            return cVar.m54011d();
        } catch (IllegalArgumentException e) {
            throw InvalidFormatException.from(null, String.format("Cannot access contents of TextNode as binary due to broken Base64 encoding: %s", e.getMessage()), trim, byte[].class);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: E */
    public byte[] mo53038E() throws IOException {
        return m53034a(C4767a.m54792a());
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return this.f14915b;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: g */
    public String mo53030g(String str) {
        String str2 = this.f14915b;
        return str2 == null ? str : str2;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        String str = this.f14915b;
        if (str == null) {
            return z;
        }
        String trim = str.trim();
        if ("true".equals(trim)) {
            return true;
        }
        if (Bugly.SDK_IS_DEV.equals(trim)) {
            return false;
        }
        return z;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public int mo53031e(int i) {
        return C4819f.m54080a(this.f14915b, i);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public long mo53035a(long j) {
        return C4819f.m54079a(this.f14915b, j);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public double mo53036a(double d) {
        return C4819f.m54081a(this.f14915b, d);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        String str = this.f14915b;
        if (str == null) {
            jsonGenerator.mo52591u();
        } else {
            jsonGenerator.mo52619b(str);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C5043t)) {
            return ((C5043t) obj).f14915b.equals(this.f14915b);
        }
        return false;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14915b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        int length = this.f14915b.length();
        StringBuilder sb = new StringBuilder(length + 2 + (length >> 4));
        m53033a(sb, this.f14915b);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m53033a(StringBuilder sb, String str) {
        sb.append(C19749ac.f60351a);
        C4814a.m54128a(sb, str);
        sb.append(C19749ac.f60351a);
    }
}
