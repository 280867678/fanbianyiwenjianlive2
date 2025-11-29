package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.c */
/* loaded from: classes4.dex */
public class C4891c {

    /* renamed from: a */
    private final JavaType f14605a;

    /* renamed from: b */
    private final C4893b[] f14606b;

    /* renamed from: c */
    private final Map<String, Object> f14607c;

    /* renamed from: d */
    private final String[] f14608d;

    /* renamed from: e */
    private final C5122t[] f14609e;

    protected C4891c(JavaType javaType, C4893b[] bVarArr, Map<String, Object> map, String[] strArr, C5122t[] tVarArr) {
        this.f14605a = javaType;
        this.f14606b = bVarArr;
        this.f14607c = map;
        this.f14608d = strArr;
        this.f14609e = tVarArr;
    }

    protected C4891c(C4891c cVar) {
        this.f14605a = cVar.f14605a;
        this.f14606b = cVar.f14606b;
        this.f14607c = cVar.f14607c;
        int length = this.f14606b.length;
        this.f14608d = new String[length];
        this.f14609e = new C5122t[length];
    }

    /* renamed from: a */
    public static C4892a m53658a(JavaType javaType) {
        return new C4892a(javaType);
    }

    /* renamed from: a */
    public C4891c m53665a() {
        return new C4891c(this);
    }

    /* renamed from: a */
    public boolean m53660a(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj) throws IOException {
        Object obj2 = this.f14607c.get(str);
        boolean z = false;
        if (obj2 == null) {
            return false;
        }
        String G = jsonParser.mo52584G();
        if (!(obj2 instanceof List)) {
            return m53659a(jsonParser, deserializationContext, str, obj, G, ((Integer) obj2).intValue());
        }
        for (Integer num : (List) obj2) {
            if (m53659a(jsonParser, deserializationContext, str, obj, G, num.intValue())) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private final boolean m53659a(JsonParser jsonParser, DeserializationContext deserializationContext, String str, Object obj, String str2, int i) throws IOException {
        boolean z = false;
        if (!this.f14606b[i].m53651a(str)) {
            return false;
        }
        if (!(obj == null || this.f14609e[i] == null)) {
            z = true;
        }
        if (z) {
            m53661a(jsonParser, deserializationContext, obj, i, str2);
            this.f14609e[i] = null;
        } else {
            this.f14608d[i] = str2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0094, code lost:
        if (r10.f14609e[r0] != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00aa, code lost:
        if (r10.f14608d[r0] != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m53657b(com.fasterxml.jackson.core.JsonParser r11, com.fasterxml.jackson.databind.DeserializationContext r12, java.lang.String r13, java.lang.Object r14) throws java.io.IOException {
        /*
            r10 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r10.f14607c
            java.lang.Object r0 = r0.get(r13)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            boolean r2 = r0 instanceof java.util.List
            r3 = 1
            if (r2 == 0) goto L73
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r14 = r0.iterator()
            java.lang.Object r0 = r14.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            com.fasterxml.jackson.databind.deser.impl.c$b[] r1 = r10.f14606b
            int r2 = r0.intValue()
            r1 = r1[r2]
            boolean r13 = r1.m53651a(r13)
            if (r13 == 0) goto L4d
            java.lang.String r12 = r11.mo52584G()
            r11.mo53025s()
            java.lang.String[] r11 = r10.f14608d
            int r13 = r0.intValue()
            r11[r13] = r12
        L38:
            boolean r11 = r14.hasNext()
            if (r11 == 0) goto L72
            java.lang.String[] r11 = r10.f14608d
            java.lang.Object r13 = r14.next()
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r13 = r13.intValue()
            r11[r13] = r12
            goto L38
        L4d:
            com.fasterxml.jackson.databind.util.t r13 = new com.fasterxml.jackson.databind.util.t
            r13.<init>(r11, r12)
            r13.mo52625b(r11)
            com.fasterxml.jackson.databind.util.t[] r11 = r10.f14609e
            int r12 = r0.intValue()
            r11[r12] = r13
        L5d:
            boolean r11 = r14.hasNext()
            if (r11 == 0) goto L72
            com.fasterxml.jackson.databind.util.t[] r11 = r10.f14609e
            java.lang.Object r12 = r14.next()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11[r12] = r13
            goto L5d
        L72:
            return r3
        L73:
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.fasterxml.jackson.databind.deser.impl.c$b[] r2 = r10.f14606b
            r2 = r2[r0]
            boolean r13 = r2.m53651a(r13)
            if (r13 == 0) goto L98
            java.lang.String[] r13 = r10.f14608d
            java.lang.String r2 = r11.mo52584G()
            r13[r0] = r2
            r11.mo53025s()
            if (r14 == 0) goto Lad
            com.fasterxml.jackson.databind.util.t[] r13 = r10.f14609e
            r13 = r13[r0]
            if (r13 == 0) goto Lad
        L96:
            r1 = 1
            goto Lad
        L98:
            com.fasterxml.jackson.databind.util.t r13 = new com.fasterxml.jackson.databind.util.t
            r13.<init>(r11, r12)
            r13.mo52625b(r11)
            com.fasterxml.jackson.databind.util.t[] r2 = r10.f14609e
            r2[r0] = r13
            if (r14 == 0) goto Lad
            java.lang.String[] r13 = r10.f14608d
            r13 = r13[r0]
            if (r13 == 0) goto Lad
            goto L96
        Lad:
            if (r1 == 0) goto Lc2
            java.lang.String[] r13 = r10.f14608d
            r9 = r13[r0]
            r1 = 0
            r13[r0] = r1
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r14
            r8 = r0
            r4.m53661a(r5, r6, r7, r8, r9)
            com.fasterxml.jackson.databind.util.t[] r11 = r10.f14609e
            r11[r0] = r1
        Lc2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.impl.C4891c.m53657b(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext, java.lang.String, java.lang.Object):boolean");
    }

    /* renamed from: a */
    public Object m53662a(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        int length = this.f14606b.length;
        for (int i = 0; i < length; i++) {
            String str = this.f14608d[i];
            if (str == null) {
                C5122t tVar = this.f14609e[i];
                if (tVar != null) {
                    if (tVar.m52657B().isScalarValue()) {
                        JsonParser d = tVar.m52607d(jsonParser);
                        d.mo52548n();
                        SettableBeanProperty d2 = this.f14606b[i].m53648d();
                        Object deserializeIfNatural = AbstractC5000b.deserializeIfNatural(d, deserializationContext, d2.getType());
                        if (deserializeIfNatural != null) {
                            d2.set(obj, deserializeIfNatural);
                        } else if (!this.f14606b[i].m53653a()) {
                            deserializationContext.reportInputMismatch(obj.getClass(), "Missing external type id property '%s'", this.f14606b[i].m53649c());
                        } else {
                            str = this.f14606b[i].m53650b();
                        }
                    }
                }
            } else if (this.f14609e[i] == null) {
                SettableBeanProperty d3 = this.f14606b[i].m53648d();
                if (d3.isRequired() || deserializationContext.isEnabled(DeserializationFeature.FAIL_ON_MISSING_EXTERNAL_TYPE_ID_PROPERTY)) {
                    deserializationContext.reportInputMismatch(obj.getClass(), "Missing property '%s' for external type id '%s'", d3.getName(), this.f14606b[i].m53649c());
                }
                return obj;
            }
            m53661a(jsonParser, deserializationContext, obj, i, str);
        }
        return obj;
    }

    /* renamed from: a */
    public Object m53663a(JsonParser jsonParser, DeserializationContext deserializationContext, C4901f fVar, PropertyBasedCreator propertyBasedCreator) throws IOException {
        String str;
        int length = this.f14606b.length;
        Object[] objArr = new Object[length];
        for (int i = 0; i < length; i++) {
            String str2 = this.f14608d[i];
            C4893b bVar = this.f14606b[i];
            if (str2 != null) {
                str = str2;
                if (this.f14609e[i] == null) {
                    deserializationContext.reportInputMismatch(this.f14605a, "Missing property '%s' for external type id '%s'", bVar.m53648d().getName(), this.f14606b[i].m53649c());
                    str = str2;
                }
            } else if (this.f14609e[i] != null) {
                if (!bVar.m53653a()) {
                    deserializationContext.reportInputMismatch(this.f14605a, "Missing external type id property '%s'", bVar.m53649c());
                    str = str2;
                } else {
                    str = bVar.m53650b();
                }
            }
            objArr[i] = m53664a(jsonParser, deserializationContext, i, str);
            SettableBeanProperty d = bVar.m53648d();
            if (d.getCreatorIndex() >= 0) {
                fVar.m53637a(d, objArr[i]);
                SettableBeanProperty e = bVar.m53647e();
                if (e != null && e.getCreatorIndex() >= 0) {
                    Object obj = str;
                    if (!e.getType().hasRawClass(String.class)) {
                        C5122t tVar = new C5122t(jsonParser, deserializationContext);
                        tVar.mo52619b(str);
                        Object deserialize = e.getValueDeserializer().deserialize(tVar.m52658A(), deserializationContext);
                        tVar.close();
                        obj = deserialize;
                    }
                    fVar.m53637a(e, obj);
                }
            }
        }
        Object a = propertyBasedCreator.m53682a(deserializationContext, fVar);
        for (int i2 = 0; i2 < length; i2++) {
            SettableBeanProperty d2 = this.f14606b[i2].m53648d();
            if (d2.getCreatorIndex() < 0) {
                d2.set(a, objArr[i2]);
            }
        }
        return a;
    }

    /* renamed from: a */
    protected final Object m53664a(JsonParser jsonParser, DeserializationContext deserializationContext, int i, String str) throws IOException {
        JsonParser d = this.f14609e[i].m52607d(jsonParser);
        if (d.mo52548n() == JsonToken.VALUE_NULL) {
            return null;
        }
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52595q();
        tVar.mo52619b(str);
        tVar.mo52625b(d);
        tVar.mo52594r();
        JsonParser d2 = tVar.m52607d(jsonParser);
        d2.mo52548n();
        return this.f14606b[i].m53648d().deserialize(d2, deserializationContext);
    }

    /* renamed from: a */
    protected final void m53661a(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, int i, String str) throws IOException {
        JsonParser d = this.f14609e[i].m52607d(jsonParser);
        if (d.mo52548n() == JsonToken.VALUE_NULL) {
            this.f14606b[i].m53648d().set(obj, null);
            return;
        }
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52595q();
        tVar.mo52619b(str);
        tVar.mo52625b(d);
        tVar.mo52594r();
        JsonParser d2 = tVar.m52607d(jsonParser);
        d2.mo52548n();
        this.f14606b[i].m53648d().deserializeAndSet(d2, deserializationContext, obj);
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.impl.c$a */
    /* loaded from: classes4.dex */
    public static class C4892a {

        /* renamed from: a */
        private final JavaType f14610a;

        /* renamed from: b */
        private final List<C4893b> f14611b = new ArrayList();

        /* renamed from: c */
        private final Map<String, Object> f14612c = new HashMap();

        protected C4892a(JavaType javaType) {
            this.f14610a = javaType;
        }

        /* renamed from: a */
        public void m53656a(SettableBeanProperty settableBeanProperty, AbstractC5000b bVar) {
            Integer valueOf = Integer.valueOf(this.f14611b.size());
            this.f14611b.add(new C4893b(settableBeanProperty, bVar));
            m53654a(settableBeanProperty.getName(), valueOf);
            m53654a(bVar.getPropertyName(), valueOf);
        }

        /* renamed from: a */
        private void m53654a(String str, Integer num) {
            Object obj = this.f14612c.get(str);
            if (obj == null) {
                this.f14612c.put(str, num);
            } else if (obj instanceof List) {
                ((List) obj).add(num);
            } else {
                LinkedList linkedList = new LinkedList();
                linkedList.add(obj);
                linkedList.add(num);
                this.f14612c.put(str, linkedList);
            }
        }

        /* renamed from: a */
        public C4891c m53655a(BeanPropertyMap beanPropertyMap) {
            int size = this.f14611b.size();
            C4893b[] bVarArr = new C4893b[size];
            for (int i = 0; i < size; i++) {
                C4893b bVar = this.f14611b.get(i);
                SettableBeanProperty find = beanPropertyMap.find(bVar.m53649c());
                if (find != null) {
                    bVar.m53652a(find);
                }
                bVarArr[i] = bVar;
            }
            return new C4891c(this.f14610a, bVarArr, this.f14612c, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.deser.impl.c$b */
    /* loaded from: classes4.dex */
    public static final class C4893b {

        /* renamed from: a */
        private final SettableBeanProperty f14613a;

        /* renamed from: b */
        private final AbstractC5000b f14614b;

        /* renamed from: c */
        private final String f14615c;

        /* renamed from: d */
        private SettableBeanProperty f14616d;

        public C4893b(SettableBeanProperty settableBeanProperty, AbstractC5000b bVar) {
            this.f14613a = settableBeanProperty;
            this.f14614b = bVar;
            this.f14615c = bVar.getPropertyName();
        }

        /* renamed from: a */
        public void m53652a(SettableBeanProperty settableBeanProperty) {
            this.f14616d = settableBeanProperty;
        }

        /* renamed from: a */
        public boolean m53651a(String str) {
            return str.equals(this.f14615c);
        }

        /* renamed from: a */
        public boolean m53653a() {
            return this.f14614b.getDefaultImpl() != null;
        }

        /* renamed from: b */
        public String m53650b() {
            Class<?> defaultImpl = this.f14614b.getDefaultImpl();
            if (defaultImpl == null) {
                return null;
            }
            return this.f14614b.getTypeIdResolver().mo53225a((Object) null, defaultImpl);
        }

        /* renamed from: c */
        public String m53649c() {
            return this.f14615c;
        }

        /* renamed from: d */
        public SettableBeanProperty m53648d() {
            return this.f14613a;
        }

        /* renamed from: e */
        public SettableBeanProperty m53647e() {
            return this.f14616d;
        }
    }
}
