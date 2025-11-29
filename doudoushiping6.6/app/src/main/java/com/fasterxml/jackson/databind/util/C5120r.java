package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.util.r */
/* loaded from: classes3.dex */
public class C5120r extends AbstractC4949j {

    /* renamed from: b */
    protected final AnnotationIntrospector f15097b;

    /* renamed from: c */
    protected final AnnotatedMember f15098c;

    /* renamed from: d */
    protected final PropertyMetadata f15099d;

    /* renamed from: e */
    protected final PropertyName f15100e;

    /* renamed from: f */
    protected final JsonInclude.Value f15101f;

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: d */
    public boolean mo52677d() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: e */
    public boolean mo52676e() {
        return false;
    }

    protected C5120r(AnnotationIntrospector annotationIntrospector, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Value value) {
        this.f15097b = annotationIntrospector;
        this.f15098c = annotatedMember;
        this.f15100e = propertyName;
        this.f15099d = propertyMetadata == null ? PropertyMetadata.STD_OPTIONAL : propertyMetadata;
        this.f15101f = value;
    }

    /* renamed from: a */
    public static C5120r m52685a(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember) {
        return new C5120r(mapperConfig.getAnnotationIntrospector(), annotatedMember, PropertyName.construct(annotatedMember.getName()), null, f14770a);
    }

    /* renamed from: a */
    public static C5120r m52684a(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName) {
        return m52682a(mapperConfig, annotatedMember, propertyName, (PropertyMetadata) null, f14770a);
    }

    /* renamed from: a */
    public static C5120r m52683a(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Include include) {
        JsonInclude.Value value;
        if (include == null || include == JsonInclude.Include.USE_DEFAULTS) {
            value = f14770a;
        } else {
            value = JsonInclude.Value.construct(include, null);
        }
        return new C5120r(mapperConfig.getAnnotationIntrospector(), annotatedMember, propertyName, propertyMetadata, value);
    }

    /* renamed from: a */
    public static C5120r m52682a(MapperConfig<?> mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude.Value value) {
        return new C5120r(mapperConfig.getAnnotationIntrospector(), annotatedMember, propertyName, propertyMetadata, value);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: a */
    public AbstractC4949j mo52681a(String str) {
        return (!this.f15100e.hasSimpleName(str) || this.f15100e.hasNamespace()) ? new C5120r(this.f15097b, this.f15098c, new PropertyName(str), this.f15099d, this.f15101f) : this;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: a */
    public AbstractC4949j mo52686a(PropertyName propertyName) {
        return this.f15100e.equals(propertyName) ? this : new C5120r(this.f15097b, this.f15098c, propertyName, this.f15099d, this.f15101f);
    }

    /* renamed from: a */
    public AbstractC4949j m52687a(PropertyMetadata propertyMetadata) {
        return propertyMetadata.equals(this.f15099d) ? this : new C5120r(this.f15097b, this.f15098c, this.f15100e, propertyMetadata, this.f15101f);
    }

    /* renamed from: a */
    public AbstractC4949j m52688a(JsonInclude.Value value) {
        return this.f15101f == value ? this : new C5120r(this.f15097b, this.f15098c, this.f15100e, this.f15099d, value);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j, com.fasterxml.jackson.databind.util.AbstractC5115n
    public String getName() {
        return this.f15100e.getSimpleName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: a */
    public PropertyName mo52689a() {
        return this.f15100e;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: b */
    public boolean mo52679b(PropertyName propertyName) {
        return this.f15100e.equals(propertyName);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: b */
    public String mo52680b() {
        return getName();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: c */
    public PropertyName mo52678c() {
        AnnotatedMember annotatedMember;
        AnnotationIntrospector annotationIntrospector = this.f15097b;
        if (annotationIntrospector == null || (annotatedMember = this.f15098c) == null) {
            return null;
        }
        return annotationIntrospector.findWrapperName(annotatedMember);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: h */
    public PropertyMetadata mo52673h() {
        return this.f15099d;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: f */
    public JavaType mo52675f() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (annotatedMember == null) {
            return TypeFactory.unknownType();
        }
        return annotatedMember.getType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: g */
    public Class<?> mo52674g() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (annotatedMember == null) {
            return Object.class;
        }
        return annotatedMember.getRawType();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: D */
    public JsonInclude.Value mo52690D() {
        return this.f15101f;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: l */
    public boolean mo52672l() {
        return mo52668p() != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: m */
    public boolean mo52671m() {
        return mo52667q() != null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: n */
    public boolean mo52670n() {
        return this.f15098c instanceof AnnotatedField;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: o */
    public boolean mo52669o() {
        return this.f15098c instanceof AnnotatedParameter;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: p */
    public AnnotatedMethod mo52668p() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (!(annotatedMember instanceof AnnotatedMethod) || ((AnnotatedMethod) annotatedMember).getParameterCount() != 0) {
            return null;
        }
        return (AnnotatedMethod) this.f15098c;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: q */
    public AnnotatedMethod mo52667q() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (!(annotatedMember instanceof AnnotatedMethod) || ((AnnotatedMethod) annotatedMember).getParameterCount() != 1) {
            return null;
        }
        return (AnnotatedMethod) this.f15098c;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: r */
    public AnnotatedField mo52666r() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (annotatedMember instanceof AnnotatedField) {
            return (AnnotatedField) annotatedMember;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: s */
    public AnnotatedParameter mo52665s() {
        AnnotatedMember annotatedMember = this.f15098c;
        if (annotatedMember instanceof AnnotatedParameter) {
            return (AnnotatedParameter) annotatedMember;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: t */
    public Iterator<AnnotatedParameter> mo52664t() {
        AnnotatedParameter s = mo52665s();
        if (s == null) {
            return C5105g.m52812a();
        }
        return Collections.singleton(s).iterator();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4949j
    /* renamed from: x */
    public AnnotatedMember mo52663x() {
        return this.f15098c;
    }
}
