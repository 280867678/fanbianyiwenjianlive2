package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.databind.util.C5119q;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes3.dex */
public class JsonNodeFactory implements AbstractC5031k, Serializable {

    /* renamed from: a */
    private static final JsonNodeFactory f14871a = new JsonNodeFactory(false);

    /* renamed from: b */
    private static final JsonNodeFactory f14872b = new JsonNodeFactory(true);
    public static final JsonNodeFactory instance = f14871a;
    private static final long serialVersionUID = 1;
    private final boolean _cfgBigDecimalExact;

    protected boolean _inIntRange(long j) {
        return ((long) ((int) j)) == j;
    }

    public JsonNodeFactory(boolean z) {
        this._cfgBigDecimalExact = z;
    }

    protected JsonNodeFactory() {
        this(false);
    }

    public static JsonNodeFactory withExactBigDecimals(boolean z) {
        return z ? f14872b : f14871a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5025e booleanNode(boolean z) {
        return z ? C5025e.m53146V() : C5025e.m53145W();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5038o nullNode() {
        return C5038o.m53111V();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(byte b) {
        return C5030j.m53125h(b);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Byte b) {
        return b == null ? nullNode() : C5030j.m53125h(b.intValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(short s) {
        return C5042s.m53043a(s);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Short sh) {
        return sh == null ? nullNode() : C5042s.m53043a(sh.shortValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(int i) {
        return C5030j.m53125h(i);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Integer num) {
        return num == null ? nullNode() : C5030j.m53125h(num.intValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(long j) {
        return C5032l.m53123b(j);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Long l) {
        if (l == null) {
            return nullNode();
        }
        return C5032l.m53123b(l.longValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(BigInteger bigInteger) {
        if (bigInteger == null) {
            return nullNode();
        }
        return C5023c.m53152a(bigInteger);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(float f) {
        return C5029i.m53128a(f);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Float f) {
        return f == null ? nullNode() : C5029i.m53128a(f.floatValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5039p numberNode(double d) {
        return C5028h.m53130b(d);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(Double d) {
        return d == null ? nullNode() : C5028h.m53130b(d.doubleValue());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v numberNode(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return nullNode();
        }
        if (this._cfgBigDecimalExact) {
            return C5027g.m53132a(bigDecimal);
        }
        return bigDecimal.compareTo(BigDecimal.ZERO) == 0 ? C5027g.f14886a : C5027g.m53132a(bigDecimal.stripTrailingZeros());
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5043t textNode(String str) {
        return C5043t.m53028r(str);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5024d binaryNode(byte[] bArr) {
        return C5024d.m53150a(bArr);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5024d binaryNode(byte[] bArr, int i, int i2) {
        return C5024d.m53149a(bArr, i, i2);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5021a arrayNode() {
        return new C5021a(this);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5021a arrayNode(int i) {
        return new C5021a(this, i);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public C5040q objectNode() {
        return new C5040q(this);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v pojoNode(Object obj) {
        return new C5041r(obj);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5031k
    public AbstractC5046v rawValueNode(C5119q qVar) {
        return new C5041r(qVar);
    }
}
