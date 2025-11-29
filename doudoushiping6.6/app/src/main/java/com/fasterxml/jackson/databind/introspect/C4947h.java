package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.AbstractC5091a;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;

/* renamed from: com.fasterxml.jackson.databind.introspect.h */
/* loaded from: classes3.dex */
public final class C4947h implements AbstractC5091a {

    /* renamed from: a */
    protected HashMap<Class<?>, Annotation> f14760a;

    public C4947h() {
    }

    /* renamed from: a */
    public static C4947h m53474a(Class<?> cls, Annotation annotation) {
        HashMap hashMap = new HashMap(4);
        hashMap.put(cls, annotation);
        return new C4947h(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4947h(HashMap<Class<?>, Annotation> hashMap) {
        this.f14760a = hashMap;
    }

    @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
    public <A extends Annotation> A get(Class<A> cls) {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        if (hashMap == null) {
            return null;
        }
        return (A) hashMap.get(cls);
    }

    @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
    public boolean has(Class<?> cls) {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        if (hashMap == null) {
            return false;
        }
        return hashMap.containsKey(cls);
    }

    @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
    public boolean hasOneOf(Class<? extends Annotation>[] clsArr) {
        if (this.f14760a != null) {
            for (Class<? extends Annotation> cls : clsArr) {
                if (this.f14760a.containsKey(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public Iterable<Annotation> m53476a() {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        if (hashMap == null || hashMap.size() == 0) {
            return Collections.emptyList();
        }
        return this.f14760a.values();
    }

    /* renamed from: a */
    public static C4947h m53475a(C4947h hVar, C4947h hVar2) {
        HashMap<Class<?>, Annotation> hashMap;
        HashMap<Class<?>, Annotation> hashMap2;
        if (hVar == null || (hashMap = hVar.f14760a) == null || hashMap.isEmpty()) {
            return hVar2;
        }
        if (hVar2 == null || (hashMap2 = hVar2.f14760a) == null || hashMap2.isEmpty()) {
            return hVar;
        }
        HashMap hashMap3 = new HashMap();
        for (Annotation annotation : hVar2.f14760a.values()) {
            hashMap3.put(annotation.annotationType(), annotation);
        }
        for (Annotation annotation2 : hVar.f14760a.values()) {
            hashMap3.put(annotation2.annotationType(), annotation2);
        }
        return new C4947h(hashMap3);
    }

    @Override // com.fasterxml.jackson.databind.util.AbstractC5091a
    public int size() {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        if (hashMap == null) {
            return 0;
        }
        return hashMap.size();
    }

    /* renamed from: a */
    public boolean m53473a(Annotation annotation) {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        if (hashMap != null && hashMap.containsKey(annotation.annotationType())) {
            return false;
        }
        m53471c(annotation);
        return true;
    }

    /* renamed from: b */
    public boolean m53472b(Annotation annotation) {
        return m53471c(annotation);
    }

    public String toString() {
        HashMap<Class<?>, Annotation> hashMap = this.f14760a;
        return hashMap == null ? "[null]" : hashMap.toString();
    }

    /* renamed from: c */
    protected final boolean m53471c(Annotation annotation) {
        if (this.f14760a == null) {
            this.f14760a = new HashMap<>();
        }
        Annotation put = this.f14760a.put(annotation.annotationType(), annotation);
        return put == null || !put.equals(annotation);
    }
}
