package com.google.firebase.components;

import com.google.firebase.p211a.AbstractC4009c;
import com.google.firebase.p211a.C4007a;
import com.google.firebase.p213c.AbstractC4040a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.s */
/* loaded from: classes.dex */
public final class C4067s extends AbstractC4041a {

    /* renamed from: a */
    private final Set<Class<?>> f23046a;

    /* renamed from: b */
    private final Set<Class<?>> f23047b;

    /* renamed from: c */
    private final Set<Class<?>> f23048c;

    /* renamed from: d */
    private final Set<Class<?>> f23049d;

    /* renamed from: e */
    private final Set<Class<?>> f23050e;

    /* renamed from: f */
    private final AbstractC4048f f23051f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4067s(C4042b<?> bVar, AbstractC4048f fVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (C4063o oVar : bVar.m14185b()) {
            if (oVar.m14130d()) {
                if (oVar.m14132c()) {
                    hashSet3.add(oVar.m14136a());
                } else {
                    hashSet.add(oVar.m14136a());
                }
            } else if (oVar.m14132c()) {
                hashSet4.add(oVar.m14136a());
            } else {
                hashSet2.add(oVar.m14136a());
            }
        }
        if (!bVar.m14180d().isEmpty()) {
            hashSet.add(AbstractC4009c.class);
        }
        this.f23046a = Collections.unmodifiableSet(hashSet);
        this.f23047b = Collections.unmodifiableSet(hashSet2);
        this.f23048c = Collections.unmodifiableSet(hashSet3);
        this.f23049d = Collections.unmodifiableSet(hashSet4);
        this.f23050e = bVar.m14180d();
        this.f23051f = fVar;
    }

    @Override // com.google.firebase.components.AbstractC4041a, com.google.firebase.components.AbstractC4048f
    /* renamed from: a */
    public <T> T mo14118a(Class<T> cls) {
        if (this.f23046a.contains(cls)) {
            T t = (T) this.f23051f.mo14118a(cls);
            return !cls.equals(AbstractC4009c.class) ? t : (T) new C4068a(this.f23050e, (AbstractC4009c) t);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: c */
    public <T> AbstractC4040a<T> mo14116c(Class<T> cls) {
        if (this.f23047b.contains(cls)) {
            return this.f23051f.mo14116c(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: d */
    public <T> AbstractC4040a<Set<T>> mo14115d(Class<T> cls) {
        if (this.f23049d.contains(cls)) {
            return this.f23051f.mo14115d(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // com.google.firebase.components.AbstractC4041a, com.google.firebase.components.AbstractC4048f
    /* renamed from: b */
    public <T> Set<T> mo14117b(Class<T> cls) {
        if (this.f23048c.contains(cls)) {
            return this.f23051f.mo14117b(cls);
        }
        throw new IllegalArgumentException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.s$a */
    /* loaded from: classes.dex */
    private static class C4068a implements AbstractC4009c {

        /* renamed from: a */
        private final Set<Class<?>> f23052a;

        /* renamed from: b */
        private final AbstractC4009c f23053b;

        public C4068a(Set<Class<?>> set, AbstractC4009c cVar) {
            this.f23052a = set;
            this.f23053b = cVar;
        }

        @Override // com.google.firebase.p211a.AbstractC4009c
        /* renamed from: a */
        public void mo14114a(C4007a<?> aVar) {
            if (this.f23052a.contains(aVar.m14307a())) {
                this.f23053b.mo14114a(aVar);
                return;
            }
            throw new IllegalArgumentException(String.format("Attempting to publish an undeclared event %s.", aVar));
        }
    }
}
