package com.google.firebase.components;

import com.google.firebase.p231a.AbstractC4372c;
import com.google.firebase.p231a.C4370a;
import com.google.firebase.p233c.AbstractC4403a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.s */
/* loaded from: classes2.dex */
public final class C4430s extends AbstractC4404a {

    /* renamed from: a */
    private final Set<Class<?>> f25072a;

    /* renamed from: b */
    private final Set<Class<?>> f25073b;

    /* renamed from: c */
    private final Set<Class<?>> f25074c;

    /* renamed from: d */
    private final Set<Class<?>> f25075d;

    /* renamed from: e */
    private final Set<Class<?>> f25076e;

    /* renamed from: f */
    private final AbstractC4411f f25077f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4430s(C4405b<?> bVar, AbstractC4411f fVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (C4426o oVar : bVar.m16770b()) {
            if (oVar.m16715d()) {
                if (oVar.m16717c()) {
                    hashSet3.add(oVar.m16721a());
                } else {
                    hashSet.add(oVar.m16721a());
                }
            } else if (oVar.m16717c()) {
                hashSet4.add(oVar.m16721a());
            } else {
                hashSet2.add(oVar.m16721a());
            }
        }
        if (!bVar.m16765d().isEmpty()) {
            hashSet.add(AbstractC4372c.class);
        }
        this.f25072a = Collections.unmodifiableSet(hashSet);
        this.f25073b = Collections.unmodifiableSet(hashSet2);
        this.f25074c = Collections.unmodifiableSet(hashSet3);
        this.f25075d = Collections.unmodifiableSet(hashSet4);
        this.f25076e = bVar.m16765d();
        this.f25077f = fVar;
    }

    @Override // com.google.firebase.components.AbstractC4404a, com.google.firebase.components.AbstractC4411f
    /* renamed from: a */
    public <T> T mo16703a(Class<T> cls) {
        if (this.f25072a.contains(cls)) {
            T t = (T) this.f25077f.mo16703a(cls);
            return !cls.equals(AbstractC4372c.class) ? t : (T) new C4431a(this.f25076e, (AbstractC4372c) t);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: c */
    public <T> AbstractC4403a<T> mo16701c(Class<T> cls) {
        if (this.f25073b.contains(cls)) {
            return this.f25077f.mo16701c(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: d */
    public <T> AbstractC4403a<Set<T>> mo16700d(Class<T> cls) {
        if (this.f25075d.contains(cls)) {
            return this.f25077f.mo16700d(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4404a, com.google.firebase.components.AbstractC4411f
    /* renamed from: b */
    public <T> Set<T> mo16702b(Class<T> cls) {
        if (this.f25074c.contains(cls)) {
            return this.f25077f.mo16702b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.s$a */
    /* loaded from: classes2.dex */
    private static class C4431a implements AbstractC4372c {

        /* renamed from: a */
        private final Set<Class<?>> f25078a;

        /* renamed from: b */
        private final AbstractC4372c f25079b;

        public C4431a(Set<Class<?>> set, AbstractC4372c cVar) {
            this.f25078a = set;
            this.f25079b = cVar;
        }

        @Override // com.google.firebase.p231a.AbstractC4372c
        /* renamed from: a */
        public void mo16699a(C4370a<?> aVar) {
            if (this.f25078a.contains(aVar.m16892a())) {
                this.f25079b.mo16699a(aVar);
                return;
            }
            throw new IllegalArgumentException(String.format("Attempting to publish an undeclared event %s.", aVar));
        }
    }
}
