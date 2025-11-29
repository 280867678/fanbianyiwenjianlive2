package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.node.AbstractC5026f;
import com.fasterxml.jackson.databind.util.C5119q;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.f */
/* loaded from: classes3.dex */
public abstract class AbstractC5026f<T extends AbstractC5026f<T>> extends AbstractC5022b implements AbstractC5031k {

    /* renamed from: a */
    protected final JsonNodeFactory f14885a;

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return "";
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public abstract JsonToken mo53024a();

    /* renamed from: aa */
    public abstract T mo53077aa();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: c */
    public abstract int mo53072c();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public abstract AbstractC4920e mo53023a(int i);

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public abstract AbstractC4920e mo53022a(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5026f(JsonNodeFactory jsonNodeFactory) {
        this.f14885a = jsonNodeFactory;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final C5021a arrayNode() {
        return this.f14885a.arrayNode();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final C5021a arrayNode(int i) {
        return this.f14885a.arrayNode(i);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final C5040q objectNode() {
        return this.f14885a.objectNode();
    }

    /* renamed from: ab */
    public final C5038o nullNode() {
        return this.f14885a.nullNode();
    }

    /* renamed from: c */
    public final C5025e booleanNode(boolean z) {
        return this.f14885a.booleanNode(z);
    }

    /* renamed from: a */
    public final AbstractC5039p numberNode(byte b) {
        return this.f14885a.numberNode(b);
    }

    /* renamed from: a */
    public final AbstractC5039p numberNode(short s) {
        return this.f14885a.numberNode(s);
    }

    /* renamed from: m */
    public final AbstractC5039p numberNode(int i) {
        return this.f14885a.numberNode(i);
    }

    /* renamed from: c */
    public final AbstractC5039p numberNode(long j) {
        return this.f14885a.numberNode(j);
    }

    /* renamed from: b */
    public final AbstractC5039p numberNode(float f) {
        return this.f14885a.numberNode(f);
    }

    /* renamed from: c */
    public final AbstractC5039p numberNode(double d) {
        return this.f14885a.numberNode(d);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(BigInteger bigInteger) {
        return this.f14885a.numberNode(bigInteger);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(BigDecimal bigDecimal) {
        return this.f14885a.numberNode(bigDecimal);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Byte b) {
        return this.f14885a.numberNode(b);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Short sh) {
        return this.f14885a.numberNode(sh);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Integer num) {
        return this.f14885a.numberNode(num);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Long l) {
        return this.f14885a.numberNode(l);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Float f) {
        return this.f14885a.numberNode(f);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v numberNode(Double d) {
        return this.f14885a.numberNode(d);
    }

    /* renamed from: t */
    public final C5043t textNode(String str) {
        return this.f14885a.textNode(str);
    }

    /* renamed from: b */
    public final C5024d binaryNode(byte[] bArr) {
        return this.f14885a.binaryNode(bArr);
    }

    /* renamed from: a */
    public final C5024d binaryNode(byte[] bArr, int i, int i2) {
        return this.f14885a.binaryNode(bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v pojoNode(Object obj) {
        return this.f14885a.pojoNode(obj);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public final AbstractC5046v rawValueNode(C5119q qVar) {
        return this.f14885a.rawValueNode(qVar);
    }
}
