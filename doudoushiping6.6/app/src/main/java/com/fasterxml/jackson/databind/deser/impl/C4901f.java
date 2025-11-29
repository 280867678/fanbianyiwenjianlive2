package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableAnyProperty;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.AbstractC4897e;
import java.io.IOException;
import java.util.BitSet;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.f */
/* loaded from: classes4.dex */
public class C4901f {

    /* renamed from: a */
    protected final JsonParser f14639a;

    /* renamed from: b */
    protected final DeserializationContext f14640b;

    /* renamed from: c */
    protected final ObjectIdReader f14641c;

    /* renamed from: d */
    protected final Object[] f14642d;

    /* renamed from: e */
    protected int f14643e;

    /* renamed from: f */
    protected int f14644f;

    /* renamed from: g */
    protected final BitSet f14645g;

    /* renamed from: h */
    protected AbstractC4897e f14646h;

    /* renamed from: i */
    protected Object f14647i;

    public C4901f(JsonParser jsonParser, DeserializationContext deserializationContext, int i, ObjectIdReader objectIdReader) {
        this.f14639a = jsonParser;
        this.f14640b = deserializationContext;
        this.f14643e = i;
        this.f14641c = objectIdReader;
        this.f14642d = new Object[i];
        if (i < 32) {
            this.f14645g = null;
        } else {
            this.f14645g = new BitSet();
        }
    }

    /* renamed from: a */
    public final boolean m53638a(SettableBeanProperty settableBeanProperty) {
        BitSet bitSet = this.f14645g;
        if (bitSet == null) {
            return ((this.f14644f >> settableBeanProperty.getCreatorIndex()) & 1) == 1;
        }
        return bitSet.get(settableBeanProperty.getCreatorIndex());
    }

    /* renamed from: b */
    public Object m53632b(SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        Object obj;
        if (m53638a(settableBeanProperty)) {
            obj = this.f14642d[settableBeanProperty.getCreatorIndex()];
        } else {
            Object[] objArr = this.f14642d;
            int creatorIndex = settableBeanProperty.getCreatorIndex();
            Object c = m53630c(settableBeanProperty);
            objArr[creatorIndex] = c;
            obj = c;
        }
        return (obj != null || !this.f14640b.isEnabled(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES)) ? obj : this.f14640b.reportInputMismatch(settableBeanProperty, "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_FOR_CREATOR_PARAMETERS` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.getCreatorIndex()));
    }

    /* renamed from: a */
    public Object[] m53634a(SettableBeanProperty[] settableBeanPropertyArr) throws JsonMappingException {
        if (this.f14643e > 0) {
            if (this.f14645g != null) {
                int length = this.f14642d.length;
                int i = 0;
                while (true) {
                    int nextClearBit = this.f14645g.nextClearBit(i);
                    if (nextClearBit >= length) {
                        break;
                    }
                    this.f14642d[nextClearBit] = m53630c(settableBeanPropertyArr[nextClearBit]);
                    i = nextClearBit + 1;
                }
            } else {
                int i2 = this.f14644f;
                int length2 = this.f14642d.length;
                int i3 = i2;
                int i4 = 0;
                while (i4 < length2) {
                    if ((i3 & 1) == 0) {
                        this.f14642d[i4] = m53630c(settableBeanPropertyArr[i4]);
                    }
                    i4++;
                    i3 >>= 1;
                }
            }
        }
        if (this.f14640b.isEnabled(DeserializationFeature.FAIL_ON_NULL_CREATOR_PROPERTIES)) {
            for (int i5 = 0; i5 < settableBeanPropertyArr.length; i5++) {
                if (this.f14642d[i5] == null) {
                    SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i5];
                    this.f14640b.reportInputMismatch(settableBeanProperty.getType(), "Null value for creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_NULL_FOR_CREATOR_PARAMETERS` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanPropertyArr[i5].getCreatorIndex()));
                }
            }
        }
        return this.f14642d;
    }

    /* renamed from: c */
    protected Object m53630c(SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        if (settableBeanProperty.getInjectableValueId() != null) {
            return this.f14640b.findInjectableValue(settableBeanProperty.getInjectableValueId(), settableBeanProperty, null);
        }
        if (settableBeanProperty.isRequired()) {
            this.f14640b.reportInputMismatch(settableBeanProperty, "Missing required creator property '%s' (index %d)", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.getCreatorIndex()));
        }
        if (this.f14640b.isEnabled(DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES)) {
            this.f14640b.reportInputMismatch(settableBeanProperty, "Missing creator property '%s' (index %d); `DeserializationFeature.FAIL_ON_MISSING_CREATOR_PROPERTIES` enabled", settableBeanProperty.getName(), Integer.valueOf(settableBeanProperty.getCreatorIndex()));
        }
        return settableBeanProperty.getValueDeserializer().getNullValue(this.f14640b);
    }

    /* renamed from: a */
    public boolean m53635a(String str) throws IOException {
        ObjectIdReader objectIdReader = this.f14641c;
        if (objectIdReader == null || !str.equals(objectIdReader.propertyName.getSimpleName())) {
            return false;
        }
        this.f14647i = this.f14641c.readObjectReference(this.f14639a, this.f14640b);
        return true;
    }

    /* renamed from: a */
    public Object m53640a(DeserializationContext deserializationContext, Object obj) throws IOException {
        ObjectIdReader objectIdReader = this.f14641c;
        if (objectIdReader != null) {
            Object obj2 = this.f14647i;
            if (obj2 != null) {
                deserializationContext.findObjectId(obj2, objectIdReader.generator, this.f14641c.resolver).m53625a(obj);
                SettableBeanProperty settableBeanProperty = this.f14641c.idProperty;
                if (settableBeanProperty != null) {
                    return settableBeanProperty.setAndReturn(obj, this.f14647i);
                }
            } else {
                deserializationContext.reportUnresolvedObjectId(objectIdReader, obj);
            }
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC4897e m53641a() {
        return this.f14646h;
    }

    /* renamed from: b */
    public boolean m53633b() {
        return this.f14643e <= 0;
    }

    /* renamed from: a */
    public boolean m53637a(SettableBeanProperty settableBeanProperty, Object obj) {
        int creatorIndex = settableBeanProperty.getCreatorIndex();
        this.f14642d[creatorIndex] = obj;
        BitSet bitSet = this.f14645g;
        if (bitSet == null) {
            int i = this.f14644f;
            int i2 = (1 << creatorIndex) | i;
            if (i != i2) {
                this.f14644f = i2;
                int i3 = this.f14643e - 1;
                this.f14643e = i3;
                if (i3 <= 0) {
                    return this.f14641c == null || this.f14647i != null;
                }
            }
        } else if (!bitSet.get(creatorIndex)) {
            this.f14645g.set(creatorIndex);
            this.f14643e--;
        }
        return false;
    }

    /* renamed from: b */
    public void m53631b(SettableBeanProperty settableBeanProperty, Object obj) {
        this.f14646h = new AbstractC4897e.C4900c(this.f14646h, obj, settableBeanProperty);
    }

    /* renamed from: a */
    public void m53639a(SettableAnyProperty settableAnyProperty, String str, Object obj) {
        this.f14646h = new AbstractC4897e.C4898a(this.f14646h, obj, settableAnyProperty, str);
    }

    /* renamed from: a */
    public void m53636a(Object obj, Object obj2) {
        this.f14646h = new AbstractC4897e.C4899b(this.f14646h, obj2, obj);
    }
}
