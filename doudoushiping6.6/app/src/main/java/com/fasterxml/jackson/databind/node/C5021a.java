package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.C4781d;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.util.C5119q;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.fasterxml.jackson.databind.node.a */
/* loaded from: classes3.dex */
public class C5021a extends AbstractC5026f<C5021a> {

    /* renamed from: b */
    private final List<AbstractC4920e> f14874b;

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public AbstractC4920e mo53022a(String str) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: g */
    public boolean mo53163g() {
        return true;
    }

    public C5021a(JsonNodeFactory jsonNodeFactory) {
        super(jsonNodeFactory);
        this.f14874b = new ArrayList();
    }

    public C5021a(JsonNodeFactory jsonNodeFactory, int i) {
        super(jsonNodeFactory);
        this.f14874b = new ArrayList(i);
    }

    public C5021a(JsonNodeFactory jsonNodeFactory, List<AbstractC4920e> list) {
        super(jsonNodeFactory);
        this.f14874b = list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    protected AbstractC4920e mo53016c(C4781d dVar) {
        return mo53023a(dVar.m54658c());
    }

    /* renamed from: V */
    public C5021a mo53006k() {
        C5021a aVar = new C5021a(this.f14885a);
        for (AbstractC4920e eVar : this.f14874b) {
            aVar.f14874b.add(eVar.mo53006k());
        }
        return aVar;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f.AbstractC4925a
    /* renamed from: a */
    public boolean mo53102a(AbstractC5020l lVar) {
        return this.f14874b.isEmpty();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.ARRAY;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.START_ARRAY;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: c */
    public int mo53072c() {
        return this.f14874b.size();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: T */
    public Iterator<AbstractC4920e> mo53106T() {
        return this.f14874b.iterator();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5026f, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public AbstractC4920e mo53023a(int i) {
        if (i < 0 || i >= this.f14874b.size()) {
            return null;
        }
        return this.f14874b.get(i);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public AbstractC4920e mo53019b(String str) {
        return C5033m.m53121V();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: d */
    public AbstractC4920e mo53020b(int i) {
        if (i < 0 || i >= this.f14874b.size()) {
            return C5033m.m53121V();
        }
        return this.f14874b.get(i);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53080a(Comparator<AbstractC4920e> comparator, AbstractC4920e eVar) {
        if (!(eVar instanceof C5021a)) {
            return false;
        }
        C5021a aVar = (C5021a) eVar;
        int size = this.f14874b.size();
        if (aVar.mo53072c() != size) {
            return false;
        }
        List<AbstractC4920e> list = this.f14874b;
        List<AbstractC4920e> list2 = aVar.f14874b;
        for (int i = 0; i < size; i++) {
            if (!list.get(i).mo53080a(comparator, list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        List<AbstractC4920e> list = this.f14874b;
        int size = list.size();
        jsonGenerator.mo53988c(size);
        for (int i = 0; i < size; i++) {
            ((AbstractC5022b) list.get(i)).serialize(jsonGenerator, lVar);
        }
        jsonGenerator.mo52594r();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(this, JsonToken.START_ARRAY));
        Iterator<AbstractC4920e> it2 = this.f14874b.iterator();
        while (it2.hasNext()) {
            ((AbstractC5022b) it2.next()).serialize(jsonGenerator, lVar);
        }
        eVar.mo52896b(jsonGenerator, a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: j */
    public AbstractC4920e mo53007j(String str) {
        for (AbstractC4920e eVar : this.f14874b) {
            AbstractC4920e j = eVar.mo53007j(str);
            if (j != null) {
                return j;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public List<AbstractC4920e> mo53021a(String str, List<AbstractC4920e> list) {
        for (AbstractC4920e eVar : this.f14874b) {
            list = eVar.mo53021a(str, list);
        }
        return list;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: b */
    public List<String> mo53018b(String str, List<String> list) {
        for (AbstractC4920e eVar : this.f14874b) {
            list = eVar.mo53018b(str, list);
        }
        return list;
    }

    /* renamed from: r */
    public C5040q mo53005n(String str) {
        for (AbstractC4920e eVar : this.f14874b) {
            AbstractC4920e n = eVar.mo53005n(str);
            if (n != null) {
                return (C5040q) n;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: c */
    public List<AbstractC4920e> mo53015c(String str, List<AbstractC4920e> list) {
        for (AbstractC4920e eVar : this.f14874b) {
            list = eVar.mo53015c(str, list);
        }
        return list;
    }

    /* renamed from: a */
    public AbstractC4920e m53195a(int i, AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        if (i >= 0 && i < this.f14874b.size()) {
            return this.f14874b.set(i, eVar);
        }
        throw new IndexOutOfBoundsException("Illegal index " + i + ", array size " + mo53072c());
    }

    /* renamed from: a */
    public C5021a m53183a(AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        m53167b(eVar);
        return this;
    }

    /* renamed from: a */
    public C5021a m53182a(C5021a aVar) {
        this.f14874b.addAll(aVar.f14874b);
        return this;
    }

    /* renamed from: a */
    public C5021a m53172a(Collection<? extends AbstractC4920e> collection) {
        this.f14874b.addAll(collection);
        return this;
    }

    /* renamed from: b */
    public C5021a m53169b(int i, AbstractC4920e eVar) {
        if (eVar == null) {
            eVar = nullNode();
        }
        m53164c(i, eVar);
        return this;
    }

    /* renamed from: h */
    public AbstractC4920e m53162h(int i) {
        if (i < 0 || i >= this.f14874b.size()) {
            return null;
        }
        return this.f14874b.remove(i);
    }

    /* renamed from: W */
    public C5021a mo53077aa() {
        this.f14874b.clear();
        return this;
    }

    /* renamed from: X */
    public C5021a m53203X() {
        C5021a arrayNode = arrayNode();
        m53167b((AbstractC4920e) arrayNode);
        return arrayNode;
    }

    /* renamed from: Y */
    public C5040q m53202Y() {
        C5040q objectNode = objectNode();
        m53167b(objectNode);
        return objectNode;
    }

    /* renamed from: a */
    public C5021a m53175a(Object obj) {
        if (obj == null) {
            m53201Z();
        } else {
            m53167b(pojoNode(obj));
        }
        return this;
    }

    /* renamed from: a */
    public C5021a m53181a(C5119q qVar) {
        if (qVar == null) {
            m53201Z();
        } else {
            m53167b(rawValueNode(qVar));
        }
        return this;
    }

    /* renamed from: Z */
    public C5021a m53201Z() {
        m53167b(nullNode());
        return this;
    }

    /* renamed from: i */
    public C5021a m53161i(int i) {
        m53167b(numberNode(i));
        return this;
    }

    /* renamed from: a */
    public C5021a m53177a(Integer num) {
        if (num == null) {
            return m53201Z();
        }
        return m53167b(numberNode(num.intValue()));
    }

    /* renamed from: b */
    public C5021a m53168b(long j) {
        return m53167b(numberNode(j));
    }

    /* renamed from: a */
    public C5021a m53176a(Long l) {
        if (l == null) {
            return m53201Z();
        }
        return m53167b(numberNode(l.longValue()));
    }

    /* renamed from: a */
    public C5021a m53200a(float f) {
        return m53167b(numberNode(f));
    }

    /* renamed from: a */
    public C5021a m53178a(Float f) {
        if (f == null) {
            return m53201Z();
        }
        return m53167b(numberNode(f.floatValue()));
    }

    /* renamed from: b */
    public C5021a m53170b(double d) {
        return m53167b(numberNode(d));
    }

    /* renamed from: a */
    public C5021a m53179a(Double d) {
        if (d == null) {
            return m53201Z();
        }
        return m53167b(numberNode(d.doubleValue()));
    }

    /* renamed from: a */
    public C5021a m53174a(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return m53201Z();
        }
        return m53167b(numberNode(bigDecimal));
    }

    /* renamed from: a */
    public C5021a m53173a(BigInteger bigInteger) {
        if (bigInteger == null) {
            return m53201Z();
        }
        return m53167b(numberNode(bigInteger));
    }

    /* renamed from: s */
    public C5021a m53156s(String str) {
        if (str == null) {
            return m53201Z();
        }
        return m53167b(textNode(str));
    }

    /* renamed from: b */
    public C5021a m53165b(boolean z) {
        return m53167b(booleanNode(z));
    }

    /* renamed from: a */
    public C5021a m53180a(Boolean bool) {
        if (bool == null) {
            return m53201Z();
        }
        return m53167b(booleanNode(bool.booleanValue()));
    }

    /* renamed from: a */
    public C5021a m53171a(byte[] bArr) {
        if (bArr == null) {
            return m53201Z();
        }
        return m53167b(binaryNode(bArr));
    }

    /* renamed from: j */
    public C5021a m53160j(int i) {
        C5021a arrayNode = arrayNode();
        m53164c(i, arrayNode);
        return arrayNode;
    }

    /* renamed from: k */
    public C5040q m53159k(int i) {
        C5040q objectNode = objectNode();
        m53164c(i, objectNode);
        return objectNode;
    }

    /* renamed from: a */
    public C5021a m53189a(int i, Object obj) {
        if (obj == null) {
            return m53158l(i);
        }
        return m53164c(i, pojoNode(obj));
    }

    /* renamed from: l */
    public C5021a m53158l(int i) {
        m53164c(i, nullNode());
        return this;
    }

    /* renamed from: a */
    public C5021a m53197a(int i, int i2) {
        m53164c(i, numberNode(i2));
        return this;
    }

    /* renamed from: a */
    public C5021a m53191a(int i, Integer num) {
        if (num == null) {
            m53158l(i);
        } else {
            m53164c(i, numberNode(num.intValue()));
        }
        return this;
    }

    /* renamed from: a */
    public C5021a m53196a(int i, long j) {
        return m53164c(i, numberNode(j));
    }

    /* renamed from: a */
    public C5021a m53190a(int i, Long l) {
        if (l == null) {
            return m53158l(i);
        }
        return m53164c(i, numberNode(l.longValue()));
    }

    /* renamed from: a */
    public C5021a m53198a(int i, float f) {
        return m53164c(i, numberNode(f));
    }

    /* renamed from: a */
    public C5021a m53192a(int i, Float f) {
        if (f == null) {
            return m53158l(i);
        }
        return m53164c(i, numberNode(f.floatValue()));
    }

    /* renamed from: a */
    public C5021a m53199a(int i, double d) {
        return m53164c(i, numberNode(d));
    }

    /* renamed from: a */
    public C5021a m53193a(int i, Double d) {
        if (d == null) {
            return m53158l(i);
        }
        return m53164c(i, numberNode(d.doubleValue()));
    }

    /* renamed from: a */
    public C5021a m53187a(int i, BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return m53158l(i);
        }
        return m53164c(i, numberNode(bigDecimal));
    }

    /* renamed from: a */
    public C5021a m53186a(int i, BigInteger bigInteger) {
        if (bigInteger == null) {
            return m53158l(i);
        }
        return m53164c(i, numberNode(bigInteger));
    }

    /* renamed from: a */
    public C5021a m53188a(int i, String str) {
        if (str == null) {
            return m53158l(i);
        }
        return m53164c(i, textNode(str));
    }

    /* renamed from: a */
    public C5021a m53185a(int i, boolean z) {
        return m53164c(i, booleanNode(z));
    }

    /* renamed from: a */
    public C5021a m53194a(int i, Boolean bool) {
        if (bool == null) {
            return m53158l(i);
        }
        return m53164c(i, booleanNode(bool.booleanValue()));
    }

    /* renamed from: a */
    public C5021a m53184a(int i, byte[] bArr) {
        if (bArr == null) {
            return m53158l(i);
        }
        return m53164c(i, binaryNode(bArr));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C5021a)) {
            return this.f14874b.equals(((C5021a) obj).f14874b);
        }
        return false;
    }

    /* renamed from: b */
    protected boolean m53166b(C5021a aVar) {
        return this.f14874b.equals(aVar.f14874b);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14874b.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        StringBuilder sb = new StringBuilder((mo53072c() << 4) + 16);
        sb.append('[');
        int size = this.f14874b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(this.f14874b.get(i).toString());
        }
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: b */
    protected C5021a m53167b(AbstractC4920e eVar) {
        this.f14874b.add(eVar);
        return this;
    }

    /* renamed from: c */
    protected C5021a m53164c(int i, AbstractC4920e eVar) {
        if (i < 0) {
            this.f14874b.add(0, eVar);
        } else if (i >= this.f14874b.size()) {
            this.f14874b.add(eVar);
        } else {
            this.f14874b.add(i, eVar);
        }
        return this;
    }
}
