package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.AbstractC4775c;
import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.util.f */
/* loaded from: classes4.dex */
public class C4835f extends JsonParser {

    /* renamed from: m */
    protected JsonParser f14471m;

    public C4835f(JsonParser jsonParser) {
        this.f14471m = jsonParser;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public Object mo53953c() {
        return this.f14471m.mo53953c();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo53963a(Object obj) {
        this.f14471m.mo53963a(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo52566a(AbstractC4811g gVar) {
        this.f14471m.mo52566a(gVar);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public AbstractC4811g mo52570a() {
        return this.f14471m.mo52570a();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public JsonParser mo53966a(JsonParser.Feature feature) {
        this.f14471m.mo53966a(feature);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public JsonParser mo53956b(JsonParser.Feature feature) {
        this.f14471m.mo53956b(feature);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public boolean mo53951c(JsonParser.Feature feature) {
        return this.f14471m.mo53951c(feature);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: l */
    public int mo53946l() {
        return this.f14471m.mo53946l();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    @Deprecated
    /* renamed from: a */
    public JsonParser mo53968a(int i) {
        this.f14471m.mo53968a(i);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public JsonParser mo53967a(int i, int i2) {
        this.f14471m.mo53967a(i, i2);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public JsonParser mo53958b(int i, int i2) {
        this.f14471m.mo53958b(i, i2);
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: d */
    public AbstractC4775c mo53949d() {
        return this.f14471m.mo53949d();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public void mo53964a(AbstractC4775c cVar) {
        this.f14471m.mo53964a(cVar);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public boolean mo53955b(AbstractC4775c cVar) {
        return this.f14471m.mo53955b(cVar);
    }

    @Override // com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return this.f14471m.version();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: r_ */
    public Object mo53944r_() {
        return this.f14471m.mo53944r_();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: e */
    public boolean mo53947e() {
        return this.f14471m.mo53947e();
    }

    @Override // com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f14471m.close();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: h */
    public boolean mo52552h() {
        return this.f14471m.mo52552h();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: u */
    public JsonToken mo53942u() {
        return this.f14471m.mo53942u();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: v */
    public int mo53941v() {
        return this.f14471m.mo53941v();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: w */
    public JsonToken mo53940w() {
        return this.f14471m.mo53940w();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: x */
    public int mo53939x() {
        return this.f14471m.mo53939x();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: y */
    public boolean mo53938y() {
        return this.f14471m.mo53938y();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public boolean mo53952c(int i) {
        return this.f14471m.mo53952c(i);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo53965a(JsonToken jsonToken) {
        return this.f14471m.mo53965a(jsonToken);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: E */
    public String mo52585E() throws IOException {
        return this.f14471m.mo52585E();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: k */
    public JsonLocation mo52549k() {
        return this.f14471m.mo52549k();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: i */
    public AbstractC4795e mo52551i() {
        return this.f14471m.mo52551i();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: z */
    public boolean mo53937z() {
        return this.f14471m.mo53937z();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: A */
    public boolean mo53977A() {
        return this.f14471m.mo53977A();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: B */
    public boolean mo52586B() throws IOException {
        return this.f14471m.mo52586B();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: C */
    public void mo53976C() {
        this.f14471m.mo53976C();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: D */
    public JsonToken mo53975D() {
        return this.f14471m.mo53975D();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public void mo52555b(String str) {
        this.f14471m.mo52555b(str);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: G */
    public String mo52584G() throws IOException {
        return this.f14471m.mo52584G();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: K */
    public boolean mo52580K() {
        return this.f14471m.mo52580K();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: H */
    public char[] mo52583H() throws IOException {
        return this.f14471m.mo52583H();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: I */
    public int mo52582I() throws IOException {
        return this.f14471m.mo52582I();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: J */
    public int mo52581J() throws IOException {
        return this.f14471m.mo52581J();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public int mo53954b(Writer writer) throws IOException, UnsupportedOperationException {
        return this.f14471m.mo53954b(writer);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: R */
    public BigInteger mo52575R() throws IOException {
        return this.f14471m.mo52575R();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: V */
    public boolean mo53972V() throws IOException {
        return this.f14471m.mo53972V();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: N */
    public byte mo53974N() throws IOException {
        return this.f14471m.mo53974N();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: O */
    public short mo53973O() throws IOException {
        return this.f14471m.mo53973O();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: U */
    public BigDecimal mo52572U() throws IOException {
        return this.f14471m.mo52572U();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: T */
    public double mo52573T() throws IOException {
        return this.f14471m.mo52573T();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: S */
    public float mo52574S() throws IOException {
        return this.f14471m.mo52574S();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: P */
    public int mo52577P() throws IOException {
        return this.f14471m.mo52577P();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Q */
    public long mo52576Q() throws IOException {
        return this.f14471m.mo52576Q();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: M */
    public JsonParser.NumberType mo52578M() throws IOException {
        return this.f14471m.mo52578M();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: L */
    public Number mo52579L() throws IOException {
        return this.f14471m.mo52579L();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Y */
    public int mo53971Y() throws IOException {
        return this.f14471m.mo53971Y();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: d */
    public int mo53948d(int i) throws IOException {
        return this.f14471m.mo53948d(i);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: Z */
    public long mo53970Z() throws IOException {
        return this.f14471m.mo53970Z();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: b */
    public long mo53957b(long j) throws IOException {
        return this.f14471m.mo53957b(j);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: aa */
    public double mo53961aa() throws IOException {
        return this.f14471m.mo53961aa();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public double mo53969a(double d) throws IOException {
        return this.f14471m.mo53969a(d);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ab */
    public boolean mo53960ab() throws IOException {
        return this.f14471m.mo53960ab();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public boolean mo53962a(boolean z) throws IOException {
        return this.f14471m.mo53962a(z);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ac */
    public String mo53959ac() throws IOException {
        return this.f14471m.mo53959ac();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: c */
    public String mo53950c(String str) throws IOException {
        return this.f14471m.mo53950c(str);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: W */
    public Object mo52571W() throws IOException {
        return this.f14471m.mo52571W();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public byte[] mo52569a(Base64Variant base64Variant) throws IOException {
        return this.f14471m.mo52569a(base64Variant);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: a */
    public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
        return this.f14471m.mo52568a(base64Variant, outputStream);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: j */
    public JsonLocation mo52550j() {
        return this.f14471m.mo52550j();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: n */
    public JsonToken mo52548n() throws IOException {
        return this.f14471m.mo52548n();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: o */
    public JsonToken mo53945o() throws IOException {
        return this.f14471m.mo53945o();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: t */
    public void mo53943t() throws IOException {
        this.f14471m.mo53943t();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: s */
    public JsonParser mo53025s() throws IOException {
        this.f14471m.mo53025s();
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ad */
    public boolean mo52564ad() {
        return this.f14471m.mo52564ad();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ae */
    public boolean mo52563ae() {
        return this.f14471m.mo52563ae();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: af */
    public Object mo52562af() throws IOException {
        return this.f14471m.mo52562af();
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    /* renamed from: ag */
    public Object mo52561ag() throws IOException {
        return this.f14471m.mo52561ag();
    }
}
