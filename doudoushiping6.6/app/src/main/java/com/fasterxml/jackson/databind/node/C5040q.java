package com.fasterxml.jackson.databind.node;

import com.alipay.sdk.util.C2794j;
import com.fasterxml.jackson.core.C4781d;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.util.C5119q;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.node.q */
/* loaded from: classes3.dex */
public class C5040q extends AbstractC5026f<C5040q> {

    /* renamed from: b */
    protected final Map<String, AbstractC4920e> f14911b;

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public AbstractC4920e mo53023a(int i) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: h */
    public final boolean mo53067h() {
        return true;
    }

    public C5040q(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
        this.f14911b = new LinkedHashMap();
    }

    public C5040q(JsonNodeFactory jsonNodeFactory, Map<String, AbstractC4920e> map) {
        super(jsonNodeFactory);
        this.f14911b = map;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    protected AbstractC4920e mo53016c(C4781d dVar) {
        return mo53022a(dVar.m54661b());
    }

    /* renamed from: V */
    public C5040q mo53006k() {
        C5040q qVar = new C5040q(this.f14885a);
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            qVar.f14911b.put(entry.getKey(), entry.getValue().mo53006k());
        }
        return qVar;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f.AbstractC4925a
    /* renamed from: a */
    public boolean mo53102a(AbstractC5020l lVar) {
        return this.f14911b.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.START_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: c */
    public int mo53072c() {
        return this.f14911b.size();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: T */
    public Iterator<AbstractC4920e> mo53106T() {
        return this.f14911b.values().iterator();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public AbstractC4920e mo53022a(String str) {
        return this.f14911b.get(str);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: i */
    public Iterator<String> mo53066i() {
        return this.f14911b.keySet().iterator();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public AbstractC4920e mo53020b(int i) {
        return C5033m.m53121V();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public AbstractC4920e mo53019b(String str) {
        AbstractC4920e eVar = this.f14911b.get(str);
        return eVar != null ? eVar : C5033m.m53121V();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: U */
    public Iterator<Map.Entry<String, AbstractC4920e>> mo53105U() {
        return this.f14911b.entrySet().iterator();
    }

    /* renamed from: r */
    public C5040q mo53065p(String str) {
        AbstractC4920e eVar = this.f14911b.get(str);
        if (eVar == null) {
            C5040q objectNode = objectNode();
            this.f14911b.put(str, objectNode);
            return objectNode;
        } else if (eVar instanceof C5040q) {
            return (C5040q) eVar;
        } else {
            throw new UnsupportedOperationException("Property '" + str + "' has value that is not of type ObjectNode (but " + eVar.getClass().getName() + ")");
        }
    }

    /* renamed from: s */
    public C5021a mo53064q(String str) {
        AbstractC4920e eVar = this.f14911b.get(str);
        if (eVar == null) {
            C5021a arrayNode = arrayNode();
            this.f14911b.put(str, arrayNode);
            return arrayNode;
        } else if (eVar instanceof C5021a) {
            return (C5021a) eVar;
        } else {
            throw new UnsupportedOperationException("Property '" + str + "' has value that is not of type ArrayNode (but " + eVar.getClass().getName() + ")");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo53080a(java.util.Comparator<com.fasterxml.jackson.databind.AbstractC4920e> r5, com.fasterxml.jackson.databind.AbstractC4920e r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.fasterxml.jackson.databind.node.C5040q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.fasterxml.jackson.databind.node.q r6 = (com.fasterxml.jackson.databind.node.C5040q) r6
            java.util.Map<java.lang.String, com.fasterxml.jackson.databind.e> r0 = r4.f14911b
            java.util.Map<java.lang.String, com.fasterxml.jackson.databind.e> r6 = r6.f14911b
            int r2 = r0.size()
            int r3 = r6.size()
            if (r3 == r2) goto L17
            return r1
        L17:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L44
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r3 = r6.get(r3)
            com.fasterxml.jackson.databind.e r3 = (com.fasterxml.jackson.databind.AbstractC4920e) r3
            if (r3 == 0) goto L43
            java.lang.Object r2 = r2.getValue()
            com.fasterxml.jackson.databind.e r2 = (com.fasterxml.jackson.databind.AbstractC4920e) r2
            boolean r2 = r2.mo53080a(r5, r3)
            if (r2 != 0) goto L1f
        L43:
            return r1
        L44:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.node.C5040q.mo53080a(java.util.Comparator, com.fasterxml.jackson.databind.e):boolean");
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: j */
    public AbstractC4920e mo53007j(String str) {
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (str.equals(entry.getKey())) {
                return entry.getValue();
            }
            AbstractC4920e j = entry.getValue().mo53007j(str);
            if (j != null) {
                return j;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public List<AbstractC4920e> mo53021a(String str, List<AbstractC4920e> list) {
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(entry.getValue());
            } else {
                list = entry.getValue().mo53021a(str, list);
            }
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: b */
    public List<String> mo53018b(String str, List<String> list) {
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(entry.getValue().mo53037O());
            } else {
                list = entry.getValue().mo53018b(str, list);
            }
        }
        return list;
    }

    /* renamed from: u */
    public C5040q mo53005n(String str) {
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (str.equals(entry.getKey())) {
                return this;
            }
            AbstractC4920e n = entry.getValue().mo53005n(str);
            if (n != null) {
                return (C5040q) n;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public List<AbstractC4920e> mo53015c(String str, List<AbstractC4920e> list) {
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (str.equals(entry.getKey())) {
                if (list == null) {
                    list = new ArrayList<>();
                }
                list.add(this);
            } else {
                list = entry.getValue().mo53015c(str, list);
            }
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        boolean z = lVar != null && !lVar.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS);
        jsonGenerator.mo52620b(this);
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            AbstractC5022b bVar = (AbstractC5022b) entry.getValue();
            if (!z || !bVar.mo53163g() || !bVar.mo53102a(lVar)) {
                jsonGenerator.mo52637a(entry.getKey());
                bVar.serialize(jsonGenerator, lVar);
            }
        }
        jsonGenerator.mo52592t();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        boolean z = lVar != null && !lVar.isEnabled(SerializationFeature.WRITE_EMPTY_JSON_ARRAYS);
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(this, JsonToken.START_OBJECT));
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            AbstractC5022b bVar = (AbstractC5022b) entry.getValue();
            if (!z || !bVar.mo53163g() || !bVar.mo53102a(lVar)) {
                jsonGenerator.mo52637a(entry.getKey());
                bVar.serialize(jsonGenerator, lVar);
            }
        }
        eVar.mo52896b(jsonGenerator, a);
    }

    /* renamed from: a */
    public AbstractC4920e m53096a(String str, AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        this.f14911b.put(str, eVar);
        return this;
    }

    /* renamed from: a */
    public AbstractC4920e m53079a(Map<String, ? extends AbstractC4920e> map) {
        for (Map.Entry<String, ? extends AbstractC4920e> entry : map.entrySet()) {
            AbstractC4920e value = entry.getValue();
            if (value == null) {
                value = nullNode();
            }
            this.f14911b.put(entry.getKey(), value);
        }
        return this;
    }

    /* renamed from: a */
    public AbstractC4920e m53101a(C5040q qVar) {
        this.f14911b.putAll(qVar.f14911b);
        return this;
    }

    /* renamed from: b */
    public AbstractC4920e m53075b(String str, AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        return this.f14911b.put(str, eVar);
    }

    /* renamed from: v */
    public AbstractC4920e m53060v(String str) {
        this.f14911b.remove(str);
        return this;
    }

    /* renamed from: a */
    public C5040q m53081a(Collection<String> collection) {
        this.f14911b.keySet().removeAll(collection);
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public AbstractC4920e m53070c(String str, AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        return this.f14911b.put(str, eVar);
    }

    /* renamed from: w */
    public AbstractC4920e m53059w(String str) {
        return this.f14911b.remove(str);
    }

    /* renamed from: b */
    public C5040q m53074b(Collection<String> collection) {
        this.f14911b.keySet().removeAll(collection);
        return this;
    }

    /* renamed from: W */
    public C5040q mo53077aa() {
        this.f14911b.clear();
        return this;
    }

    @Deprecated
    /* renamed from: b */
    public AbstractC4920e m53073b(Map<String, ? extends AbstractC4920e> map) {
        return m53079a(map);
    }

    @Deprecated
    /* renamed from: b */
    public AbstractC4920e m53076b(C5040q qVar) {
        return m53101a(qVar);
    }

    /* renamed from: c */
    public C5040q m53069c(Collection<String> collection) {
        this.f14911b.keySet().retainAll(collection);
        return this;
    }

    /* renamed from: a */
    public C5040q m53078a(String... strArr) {
        return m53069c(Arrays.asList(strArr));
    }

    /* renamed from: x */
    public C5021a m53058x(String str) {
        C5021a arrayNode = arrayNode();
        m53068d(str, arrayNode);
        return arrayNode;
    }

    /* renamed from: y */
    public C5040q m53057y(String str) {
        C5040q objectNode = objectNode();
        m53068d(str, objectNode);
        return objectNode;
    }

    /* renamed from: a */
    public C5040q m53089a(String str, Object obj) {
        return m53068d(str, pojoNode(obj));
    }

    /* renamed from: a */
    public C5040q m53095a(String str, C5119q qVar) {
        return m53068d(str, rawValueNode(qVar));
    }

    /* renamed from: z */
    public C5040q m53056z(String str) {
        this.f14911b.put(str, nullNode());
        return this;
    }

    /* renamed from: a */
    public C5040q m53084a(String str, short s) {
        return m53068d(str, numberNode(s));
    }

    /* renamed from: a */
    public C5040q m53088a(String str, Short sh) {
        AbstractC4920e eVar;
        if (sh == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(sh.shortValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53098a(String str, int i) {
        return m53068d(str, numberNode(i));
    }

    /* renamed from: a */
    public C5040q m53091a(String str, Integer num) {
        AbstractC4920e eVar;
        if (num == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(num.intValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53097a(String str, long j) {
        return m53068d(str, numberNode(j));
    }

    /* renamed from: a */
    public C5040q m53090a(String str, Long l) {
        AbstractC4920e eVar;
        if (l == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(l.longValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53099a(String str, float f) {
        return m53068d(str, numberNode(f));
    }

    /* renamed from: a */
    public C5040q m53092a(String str, Float f) {
        AbstractC4920e eVar;
        if (f == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(f.floatValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53100a(String str, double d) {
        return m53068d(str, numberNode(d));
    }

    /* renamed from: a */
    public C5040q m53093a(String str, Double d) {
        AbstractC4920e eVar;
        if (d == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(d.doubleValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53086a(String str, BigDecimal bigDecimal) {
        AbstractC4920e eVar;
        if (bigDecimal == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(bigDecimal);
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53085a(String str, BigInteger bigInteger) {
        AbstractC4920e eVar;
        if (bigInteger == null) {
            eVar = nullNode();
        } else {
            eVar = numberNode(bigInteger);
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53087a(String str, String str2) {
        AbstractC4920e eVar;
        if (str2 == null) {
            eVar = nullNode();
        } else {
            eVar = textNode(str2);
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53083a(String str, boolean z) {
        return m53068d(str, booleanNode(z));
    }

    /* renamed from: a */
    public C5040q m53094a(String str, Boolean bool) {
        AbstractC4920e eVar;
        if (bool == null) {
            eVar = nullNode();
        } else {
            eVar = booleanNode(bool.booleanValue());
        }
        return m53068d(str, eVar);
    }

    /* renamed from: a */
    public C5040q m53082a(String str, byte[] bArr) {
        AbstractC4920e eVar;
        if (bArr == null) {
            eVar = nullNode();
        } else {
            eVar = binaryNode(bArr);
        }
        return m53068d(str, eVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C5040q)) {
            return m53071c((C5040q) obj);
        }
        return false;
    }

    /* renamed from: c */
    protected boolean m53071c(C5040q qVar) {
        return this.f14911b.equals(qVar.f14911b);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14911b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        StringBuilder sb = new StringBuilder((mo53072c() << 4) + 32);
        sb.append("{");
        int i = 0;
        for (Map.Entry<String, AbstractC4920e> entry : this.f14911b.entrySet()) {
            if (i > 0) {
                sb.append(C16737c.f52602r);
            }
            i++;
            C5043t.m53033a(sb, entry.getKey());
            sb.append(':');
            sb.append(entry.getValue().toString());
        }
        sb.append(C2794j.f5766d);
        return sb.toString();
    }

    /* renamed from: d */
    protected C5040q m53068d(String str, AbstractC4920e eVar) {
        this.f14911b.put(str, eVar);
        return this;
    }
}
