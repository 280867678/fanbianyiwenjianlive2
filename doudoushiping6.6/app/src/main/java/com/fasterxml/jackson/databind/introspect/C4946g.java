package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.introspect.g */
/* loaded from: classes3.dex */
public final class C4946g implements Iterable<AnnotatedMethod> {

    /* renamed from: a */
    protected Map<C4953m, AnnotatedMethod> f14759a;

    public C4946g() {
    }

    public C4946g(Map<C4953m, AnnotatedMethod> map) {
        this.f14759a = map;
    }

    /* renamed from: a */
    public int m53479a() {
        Map<C4953m, AnnotatedMethod> map = this.f14759a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: a */
    public AnnotatedMethod m53478a(String str, Class<?>[] clsArr) {
        Map<C4953m, AnnotatedMethod> map = this.f14759a;
        if (map == null) {
            return null;
        }
        return map.get(new C4953m(str, clsArr));
    }

    /* renamed from: a */
    public AnnotatedMethod m53477a(Method method) {
        Map<C4953m, AnnotatedMethod> map = this.f14759a;
        if (map == null) {
            return null;
        }
        return map.get(new C4953m(method));
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotatedMethod> iterator() {
        Map<C4953m, AnnotatedMethod> map = this.f14759a;
        if (map == null) {
            return Collections.emptyIterator();
        }
        return map.values().iterator();
    }
}
