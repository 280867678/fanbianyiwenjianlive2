package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.util.Collections;

/* loaded from: classes3.dex */
public abstract class AnnotatedMember extends AbstractC4937a implements Serializable {
    private static final long serialVersionUID = 1;
    protected final transient C4947h _annotations;
    protected final transient AbstractC4970q _typeContext;

    public abstract Class<?> getDeclaringClass();

    public abstract Member getMember();

    public abstract Object getValue(Object obj) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract void setValue(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException;

    public abstract AbstractC4937a withAnnotations(C4947h hVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public AnnotatedMember(AbstractC4970q qVar, C4947h hVar) {
        this._typeContext = qVar;
        this._annotations = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AnnotatedMember(AnnotatedMember annotatedMember) {
        this._typeContext = annotatedMember._typeContext;
        this._annotations = annotatedMember._annotations;
    }

    public String getFullName() {
        return getDeclaringClass().getName() + "#" + getName();
    }

    @Deprecated
    public AbstractC4970q getTypeContext() {
        return this._typeContext;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        C4947h hVar = this._annotations;
        if (hVar == null) {
            return null;
        }
        return (A) hVar.get(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public final boolean hasAnnotation(Class<?> cls) {
        C4947h hVar = this._annotations;
        if (hVar == null) {
            return false;
        }
        return hVar.has(cls);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
        C4947h hVar = this._annotations;
        if (hVar == null) {
            return false;
        }
        return hVar.hasOneOf(clsArr);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4937a
    @Deprecated
    public Iterable<Annotation> annotations() {
        C4947h hVar = this._annotations;
        if (hVar == null) {
            return Collections.emptyList();
        }
        return hVar.m53476a();
    }

    public C4947h getAllAnnotations() {
        return this._annotations;
    }

    public final void fixAccess(boolean z) {
        Member member = getMember();
        if (member != null) {
            C5105g.m52788a(member, z);
        }
    }
}
