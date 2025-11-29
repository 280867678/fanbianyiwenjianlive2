package com.google.firebase.components;

import com.google.firebase.i.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final class s extends com.google.firebase.components.a {

    /* renamed from: a  reason: collision with root package name */
    private final Set<Class<?>> f7061a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Class<?>> f7062b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<Class<?>> f7063c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<Class<?>> f7064d;
    private final Set<Class<?>> e;
    private final f f;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* loaded from: classes.dex */
    private static class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final Set<Class<?>> f7065a;

        /* renamed from: b  reason: collision with root package name */
        private final c f7066b;

        public a(Set<Class<?>> set, c cVar) {
            this.f7065a = set;
            this.f7066b = cVar;
        }

        @Override // com.google.firebase.i.c
        public void a(com.google.firebase.i.a<?> aVar) {
            if (this.f7065a.contains(aVar.b())) {
                this.f7066b.a(aVar);
                return;
            }
            throw new IllegalArgumentException(String.format("Attempting to publish an undeclared event %s.", aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(e<?> eVar, f fVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (o oVar : eVar.a()) {
            if (oVar.b()) {
                if (oVar.d()) {
                    hashSet3.add(oVar.a());
                } else {
                    hashSet.add(oVar.a());
                }
            } else if (oVar.d()) {
                hashSet4.add(oVar.a());
            } else {
                hashSet2.add(oVar.a());
            }
        }
        if (!eVar.d().isEmpty()) {
            hashSet.add(c.class);
        }
        this.f7061a = Collections.unmodifiableSet(hashSet);
        this.f7062b = Collections.unmodifiableSet(hashSet2);
        this.f7063c = Collections.unmodifiableSet(hashSet3);
        this.f7064d = Collections.unmodifiableSet(hashSet4);
        this.e = eVar.d();
        this.f = fVar;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.f
    public <T> T a(Class<T> cls) {
        if (this.f7061a.contains(cls)) {
            T t = (T) this.f.a(cls);
            return !cls.equals(c.class) ? t : (T) new a(this.e, (c) t);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // com.google.firebase.components.f
    public <T> com.google.firebase.k.a<T> b(Class<T> cls) {
        if (this.f7062b.contains(cls)) {
            return this.f.b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.f
    public <T> com.google.firebase.k.a<Set<T>> c(Class<T> cls) {
        if (this.f7064d.contains(cls)) {
            return this.f.c(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.f
    public <T> Set<T> d(Class<T> cls) {
        if (this.f7063c.contains(cls)) {
            return this.f.d(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }
}
