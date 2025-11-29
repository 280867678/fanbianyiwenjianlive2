package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.AbstractC4775c;
import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4812h;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.AbstractC4825k;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.util.e */
/* loaded from: classes4.dex */
public class C4834e extends JsonGenerator {

    /* renamed from: i */
    protected JsonGenerator f14469i;

    /* renamed from: j */
    protected boolean f14470j;

    public C4834e(JsonGenerator jsonGenerator) {
        this(jsonGenerator, true);
    }

    public C4834e(JsonGenerator jsonGenerator, boolean z) {
        this.f14469i = jsonGenerator;
        this.f14470j = z;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: k */
    public Object mo53979k() {
        return this.f14469i.mo53979k();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53995a(Object obj) {
        this.f14469i.mo53995a(obj);
    }

    /* renamed from: G */
    public JsonGenerator m54002G() {
        return this.f14469i;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public AbstractC4811g mo52655a() {
        return this.f14469i.mo52655a();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52640a(AbstractC4811g gVar) {
        this.f14469i.mo52640a(gVar);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo54000a(AbstractC4775c cVar) {
        this.f14469i.mo54000a(cVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public AbstractC4775c mo53987d() {
        return this.f14469i.mo53987d();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return this.f14469i.version();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: i */
    public Object mo53982i() {
        return this.f14469i.mo53982i();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: j */
    public int mo53980j() {
        return this.f14469i.mo53980j();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public boolean mo53989b(AbstractC4775c cVar) {
        return this.f14469i.mo53989b(cVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: m */
    public boolean mo52597m() {
        return this.f14469i.mo52597m();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: l */
    public boolean mo52598l() {
        return this.f14469i.mo52598l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: n */
    public boolean mo52596n() {
        return this.f14469i.mo52596n();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: o */
    public boolean mo53978o() {
        return this.f14469i.mo53978o();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52647a(JsonGenerator.Feature feature) {
        this.f14469i.mo52647a(feature);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo52626b(JsonGenerator.Feature feature) {
        this.f14469i.mo52626b(feature);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public boolean mo52614c(JsonGenerator.Feature feature) {
        return this.f14469i.mo52614c(feature);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public int mo52628b() {
        return this.f14469i.mo52628b();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    @Deprecated
    /* renamed from: a */
    public JsonGenerator mo52651a(int i) {
        this.f14469i.mo52651a(i);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52650a(int i, int i2) {
        this.f14469i.mo52650a(i, i2);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo53990b(int i, int i2) {
        this.f14469i.mo53990b(i, i2);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo53999a(AbstractC4812h hVar) {
        this.f14469i.mo53999a(hVar);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public AbstractC4812h mo53986e() {
        return this.f14469i.mo53986e();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public JsonGenerator mo52601f() {
        this.f14469i.mo52601f();
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo53991b(int i) {
        this.f14469i.mo53991b(i);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: g */
    public int mo53984g() {
        return this.f14469i.mo53984g();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: h */
    public CharacterEscapes mo53983h() {
        return this.f14469i.mo53983h();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo53997a(CharacterEscapes characterEscapes) {
        this.f14469i.mo53997a(characterEscapes);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo53998a(AbstractC4813i iVar) {
        this.f14469i.mo53998a(iVar);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: q */
    public void mo52595q() throws IOException {
        this.f14469i.mo52595q();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo53988c(int i) throws IOException {
        this.f14469i.mo53988c(i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: r */
    public void mo52594r() throws IOException {
        this.f14469i.mo52594r();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: s */
    public void mo52593s() throws IOException {
        this.f14469i.mo52593s();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        this.f14469i.mo52620b(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: t */
    public void mo52592t() throws IOException {
        this.f14469i.mo52592t();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52637a(String str) throws IOException {
        this.f14469i.mo52637a(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        this.f14469i.mo52621b(iVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo54001a(long j) throws IOException {
        this.f14469i.mo54001a(j);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53993a(int[] iArr, int i, int i2) throws IOException {
        this.f14469i.mo53993a(iArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53992a(long[] jArr, int i, int i2) throws IOException {
        this.f14469i.mo53992a(jArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53994a(double[] dArr, int i, int i2) throws IOException {
        this.f14469i.mo53994a(dArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52619b(String str) throws IOException {
        this.f14469i.mo52619b(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53996a(Reader reader, int i) throws IOException {
        this.f14469i.mo53996a(reader, i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52629a(char[] cArr, int i, int i2) throws IOException {
        this.f14469i.mo52629a(cArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52612c(AbstractC4813i iVar) throws IOException {
        this.f14469i.mo52612c(iVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52630a(byte[] bArr, int i, int i2) throws IOException {
        this.f14469i.mo52630a(bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52616b(byte[] bArr, int i, int i2) throws IOException {
        this.f14469i.mo52616b(bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52610c(String str) throws IOException {
        this.f14469i.mo52610c(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52636a(String str, int i, int i2) throws IOException {
        this.f14469i.mo52636a(str, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        this.f14469i.mo52606d(iVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52615b(char[] cArr, int i, int i2) throws IOException {
        this.f14469i.mo52615b(cArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52654a(char c) throws IOException {
        this.f14469i.mo52654a(c);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52604d(String str) throws IOException {
        this.f14469i.mo52604d(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52618b(String str, int i, int i2) throws IOException {
        this.f14469i.mo52618b(str, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52609c(char[] cArr, int i, int i2) throws IOException {
        this.f14469i.mo52609c(cArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException {
        this.f14469i.mo52648a(base64Variant, bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException {
        return this.f14469i.mo52649a(base64Variant, inputStream, i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52632a(short s) throws IOException {
        this.f14469i.mo52632a(s);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52608d(int i) throws IOException {
        this.f14469i.mo52608d(i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52627b(long j) throws IOException {
        this.f14469i.mo52627b(j);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52633a(BigInteger bigInteger) throws IOException {
        this.f14469i.mo52633a(bigInteger);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52653a(double d) throws IOException {
        this.f14469i.mo52653a(d);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52652a(float f) throws IOException {
        this.f14469i.mo52652a(f);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52634a(BigDecimal bigDecimal) throws IOException {
        this.f14469i.mo52634a(bigDecimal);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo52602e(String str) throws IOException, UnsupportedOperationException {
        this.f14469i.mo52602e(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52631a(boolean z) throws IOException {
        this.f14469i.mo52631a(z);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: u */
    public void mo52591u() throws IOException {
        this.f14469i.mo52591u();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: i */
    public void mo53981i(String str) throws IOException {
        this.f14469i.mo53981i(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52605d(Object obj) throws IOException {
        this.f14469i.mo52605d(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo53985e(Object obj) throws IOException {
        this.f14469i.mo53985e(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public void mo52600f(Object obj) throws IOException {
        this.f14469i.mo52600f(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52611c(Object obj) throws IOException {
        this.f14469i.mo52611c(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: g */
    public void mo52599g(Object obj) throws IOException {
        if (this.f14470j) {
            this.f14469i.mo52599g(obj);
        } else if (obj == null) {
            mo52591u();
        } else {
            AbstractC4811g a = mo52655a();
            if (a != null) {
                a.writeValue(this, obj);
            } else {
                m54814h(obj);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52639a(AbstractC4825k kVar) throws IOException {
        if (this.f14470j) {
            this.f14469i.mo52639a(kVar);
        } else if (kVar == null) {
            mo52591u();
        } else {
            AbstractC4811g a = mo52655a();
            if (a != null) {
                a.writeTree(this, kVar);
                return;
            }
            throw new IllegalStateException("No ObjectCodec defined");
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52645a(JsonParser jsonParser) throws IOException {
        if (this.f14470j) {
            this.f14469i.mo52645a(jsonParser);
        } else {
            super.mo52645a(jsonParser);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52625b(JsonParser jsonParser) throws IOException {
        if (this.f14470j) {
            this.f14469i.mo52625b(jsonParser);
        } else {
            super.mo52625b(jsonParser);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: v */
    public AbstractC4795e mo52590v() {
        return this.f14469i.mo52590v();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        this.f14469i.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14469i.close();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: w */
    public boolean mo52589w() {
        return this.f14469i.mo52589w();
    }
}
