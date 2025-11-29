package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.C4947h;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class CreatorCollector {

    /* renamed from: a */
    protected static final int f14570a = 0;

    /* renamed from: b */
    protected static final int f14571b = 1;

    /* renamed from: c */
    protected static final int f14572c = 2;

    /* renamed from: d */
    protected static final int f14573d = 3;

    /* renamed from: e */
    protected static final int f14574e = 4;

    /* renamed from: f */
    protected static final int f14575f = 5;

    /* renamed from: g */
    protected static final int f14576g = 6;

    /* renamed from: h */
    protected static final int f14577h = 7;

    /* renamed from: i */
    protected static final int f14578i = 8;

    /* renamed from: j */
    protected static final String[] f14579j = {"default", "from-String", "from-int", "from-long", "from-double", "from-boolean", "delegate", "property-based"};

    /* renamed from: k */
    protected final AbstractC4862b f14580k;

    /* renamed from: l */
    protected final boolean f14581l;

    /* renamed from: m */
    protected final boolean f14582m;

    /* renamed from: n */
    protected final AnnotatedWithParams[] f14583n = new AnnotatedWithParams[9];

    /* renamed from: o */
    protected int f14584o = 0;

    /* renamed from: p */
    protected boolean f14585p = false;

    /* renamed from: q */
    protected SettableBeanProperty[] f14586q;

    /* renamed from: r */
    protected SettableBeanProperty[] f14587r;

    /* renamed from: s */
    protected SettableBeanProperty[] f14588s;

    public CreatorCollector(AbstractC4862b bVar, MapperConfig<?> mapperConfig) {
        this.f14580k = bVar;
        this.f14581l = mapperConfig.canOverrideAccessModifiers();
        this.f14582m = mapperConfig.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    /* renamed from: a */
    public AbstractC4908m m53700a(DeserializationContext deserializationContext) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        JavaType a = m53699a(deserializationContext, this.f14583n[6], this.f14586q);
        JavaType a2 = m53699a(deserializationContext, this.f14583n[8], this.f14587r);
        JavaType a3 = this.f14580k.m53818a();
        AnnotatedWithParams tryToOptimize = StdTypeConstructor.tryToOptimize(this.f14583n[0]);
        StdValueInstantiator stdValueInstantiator = new StdValueInstantiator(config, a3);
        AnnotatedWithParams[] annotatedWithParamsArr = this.f14583n;
        stdValueInstantiator.configureFromObjectSettings(tryToOptimize, annotatedWithParamsArr[6], a, this.f14586q, annotatedWithParamsArr[7], this.f14588s);
        stdValueInstantiator.configureFromArraySettings(this.f14583n[8], a2, this.f14587r);
        stdValueInstantiator.configureFromStringCreator(this.f14583n[1]);
        stdValueInstantiator.configureFromIntCreator(this.f14583n[2]);
        stdValueInstantiator.configureFromLongCreator(this.f14583n[3]);
        stdValueInstantiator.configureFromDoubleCreator(this.f14583n[4]);
        stdValueInstantiator.configureFromBooleanCreator(this.f14583n[5]);
        return stdValueInstantiator;
    }

    /* renamed from: a */
    public void m53697a(AnnotatedWithParams annotatedWithParams) {
        this.f14583n[0] = (AnnotatedWithParams) m53698a((CreatorCollector) annotatedWithParams);
    }

    /* renamed from: a */
    public void m53695a(AnnotatedWithParams annotatedWithParams, boolean z) {
        m53696a(annotatedWithParams, 1, z);
    }

    /* renamed from: b */
    public void m53690b(AnnotatedWithParams annotatedWithParams, boolean z) {
        m53696a(annotatedWithParams, 2, z);
    }

    /* renamed from: c */
    public void m53688c(AnnotatedWithParams annotatedWithParams, boolean z) {
        m53696a(annotatedWithParams, 3, z);
    }

    /* renamed from: d */
    public void m53687d(AnnotatedWithParams annotatedWithParams, boolean z) {
        m53696a(annotatedWithParams, 4, z);
    }

    /* renamed from: e */
    public void m53686e(AnnotatedWithParams annotatedWithParams, boolean z) {
        m53696a(annotatedWithParams, 5, z);
    }

    /* renamed from: a */
    public void m53693a(AnnotatedWithParams annotatedWithParams, boolean z, SettableBeanProperty[] settableBeanPropertyArr, int i) {
        if (annotatedWithParams.getParameterType(i).isCollectionLikeType()) {
            if (m53696a(annotatedWithParams, 8, z)) {
                this.f14587r = settableBeanPropertyArr;
            }
        } else if (m53696a(annotatedWithParams, 6, z)) {
            this.f14586q = settableBeanPropertyArr;
        }
    }

    /* renamed from: a */
    public void m53694a(AnnotatedWithParams annotatedWithParams, boolean z, SettableBeanProperty[] settableBeanPropertyArr) {
        Integer num;
        if (m53696a(annotatedWithParams, 7, z)) {
            if (settableBeanPropertyArr.length > 1) {
                HashMap hashMap = new HashMap();
                int length = settableBeanPropertyArr.length;
                for (int i = 0; i < length; i++) {
                    String name = settableBeanPropertyArr[i].getName();
                    if ((!name.isEmpty() || settableBeanPropertyArr[i].getInjectableValueId() == null) && (num = (Integer) hashMap.put(name, Integer.valueOf(i))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", name, num, Integer.valueOf(i), C5105g.m52759i(this.f14580k.m53817b())));
                    }
                }
            }
            this.f14588s = settableBeanPropertyArr;
        }
    }

    /* renamed from: a */
    public boolean m53701a() {
        return this.f14583n[0] != null;
    }

    /* renamed from: b */
    public boolean m53692b() {
        return this.f14583n[6] != null;
    }

    /* renamed from: c */
    public boolean m53689c() {
        return this.f14583n[7] != null;
    }

    /* renamed from: a */
    private JavaType m53699a(DeserializationContext deserializationContext, AnnotatedWithParams annotatedWithParams, SettableBeanProperty[] settableBeanPropertyArr) throws JsonMappingException {
        if (!this.f14585p || annotatedWithParams == null) {
            return null;
        }
        int i = 0;
        if (settableBeanPropertyArr != null) {
            int length = settableBeanPropertyArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (settableBeanPropertyArr[i2] == null) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
        }
        DeserializationConfig config = deserializationContext.getConfig();
        JavaType parameterType = annotatedWithParams.getParameterType(i);
        AnnotationIntrospector annotationIntrospector = config.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            return parameterType;
        }
        AnnotatedParameter parameter = annotatedWithParams.getParameter(i);
        Object findDeserializer = annotationIntrospector.findDeserializer(parameter);
        if (findDeserializer != null) {
            return parameterType.withValueHandler(deserializationContext.deserializerInstance(parameter, findDeserializer));
        }
        return annotationIntrospector.refineDeserializationType(config, parameter, parameterType);
    }

    /* renamed from: a */
    private <T extends AnnotatedMember> T m53698a(T t) {
        if (t != null && this.f14581l) {
            C5105g.m52788a((Member) t.getAnnotated(), this.f14582m);
        }
        return t;
    }

    /* renamed from: a */
    protected boolean m53696a(AnnotatedWithParams annotatedWithParams, int i, boolean z) {
        boolean z2;
        int i2 = 1 << i;
        this.f14585p = true;
        AnnotatedWithParams annotatedWithParams2 = this.f14583n[i];
        if (annotatedWithParams2 != null) {
            if ((this.f14584o & i2) == 0) {
                z2 = !z;
            } else if (!z) {
                return false;
            } else {
                z2 = true;
            }
            if (z2 && annotatedWithParams2.getClass() == annotatedWithParams.getClass()) {
                Class<?> rawParameterType = annotatedWithParams2.getRawParameterType(0);
                Class<?> rawParameterType2 = annotatedWithParams.getRawParameterType(0);
                if (rawParameterType == rawParameterType2) {
                    if (m53691b(annotatedWithParams)) {
                        return false;
                    }
                    if (!m53691b(annotatedWithParams2)) {
                        Object[] objArr = new Object[4];
                        objArr[0] = f14579j[i];
                        objArr[1] = z ? "explicitly marked" : "implicitly discovered";
                        objArr[2] = annotatedWithParams2;
                        objArr[3] = annotatedWithParams;
                        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", objArr));
                    }
                } else if (rawParameterType2.isAssignableFrom(rawParameterType)) {
                    return false;
                }
            }
        }
        if (z) {
            this.f14584o |= i2;
        }
        this.f14583n[i] = (AnnotatedWithParams) m53698a((CreatorCollector) annotatedWithParams);
        return true;
    }

    /* renamed from: b */
    protected boolean m53691b(AnnotatedWithParams annotatedWithParams) {
        return annotatedWithParams.getDeclaringClass().isEnum() && "valueOf".equals(annotatedWithParams.getName());
    }

    /* loaded from: classes4.dex */
    protected static final class StdTypeConstructor extends AnnotatedWithParams implements Serializable {
        public static final int TYPE_ARRAY_LIST = 1;
        public static final int TYPE_HASH_MAP = 2;
        public static final int TYPE_LINKED_HASH_MAP = 3;
        private static final long serialVersionUID = 1;
        private final AnnotatedWithParams _base;
        private final int _type;

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public boolean equals(Object obj) {
            return obj == this;
        }

        public StdTypeConstructor(AnnotatedWithParams annotatedWithParams, int i) {
            super(annotatedWithParams, null);
            this._base = annotatedWithParams;
            this._type = i;
        }

        public static AnnotatedWithParams tryToOptimize(AnnotatedWithParams annotatedWithParams) {
            if (annotatedWithParams != null) {
                Class<?> declaringClass = annotatedWithParams.getDeclaringClass();
                if (declaringClass == List.class || declaringClass == ArrayList.class) {
                    return new StdTypeConstructor(annotatedWithParams, 1);
                }
                if (declaringClass == LinkedHashMap.class) {
                    return new StdTypeConstructor(annotatedWithParams, 3);
                }
                if (declaringClass == HashMap.class) {
                    return new StdTypeConstructor(annotatedWithParams, 2);
                }
            }
            return annotatedWithParams;
        }

        protected final Object _construct() {
            int i = this._type;
            if (i == 1) {
                return new ArrayList();
            }
            if (i == 2) {
                return new HashMap();
            }
            if (i == 3) {
                return new LinkedHashMap();
            }
            throw new IllegalStateException("Unknown type " + this._type);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public int getParameterCount() {
            return this._base.getParameterCount();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public Class<?> getRawParameterType(int i) {
            return this._base.getRawParameterType(i);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public JavaType getParameterType(int i) {
            return this._base.getParameterType(i);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        @Deprecated
        public Type getGenericParameterType(int i) {
            return this._base.getGenericParameterType(i);
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public Object call() throws Exception {
            return _construct();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public Object call(Object[] objArr) throws Exception {
            return _construct();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedWithParams
        public Object call1(Object obj) throws Exception {
            return _construct();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
        public Class<?> getDeclaringClass() {
            return this._base.getDeclaringClass();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
        public Member getMember() {
            return this._base.getMember();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
        public void setValue(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException {
            throw new UnsupportedOperationException();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
        public Object getValue(Object obj) throws UnsupportedOperationException, IllegalArgumentException {
            throw new UnsupportedOperationException();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AnnotatedMember
        public AbstractC4937a withAnnotations(C4947h hVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public AnnotatedElement getAnnotated() {
            return this._base.getAnnotated();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public int getModifiers() {
            return this._base.getMember().getModifiers();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public String getName() {
            return this._base.getName();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public JavaType getType() {
            return this._base.getType();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public Class<?> getRawType() {
            return this._base.getRawType();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public int hashCode() {
            return this._base.hashCode();
        }

        @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
        public String toString() {
            return this._base.toString();
        }
    }
}
