package tencent.p312j9;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import tencent.p157ea.Publisher;
import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;

/* renamed from: tencent.j9.e0 */
/* loaded from: classes.dex */
public final class RestrictedComponentContainer extends AbstractComponentContainer {

    /* renamed from: a */
    public final Set<Class<?>> f11686a;

    /* renamed from: b */
    public final Set<Class<?>> f11687b;

    /* renamed from: c */
    public final Set<Class<?>> f11688c;

    /* renamed from: d */
    public final Set<Class<?>> f11689d;

    /* renamed from: e */
    public final Set<Class<?>> f11690e;

    /* renamed from: f */
    public final Set<Class<?>> f11691f;

    /* renamed from: g */
    public final ComponentContainer f11692g;

    /* compiled from: RestrictedComponentContainer.java */
    /* renamed from: tencent.j9.e0$a */
    /* loaded from: classes.dex */
    public static class C2623a implements Publisher {

        /* renamed from: a */
        public final Publisher f11693a;

        public C2623a(Set<Class<?>> set, Publisher cVar) {
            this.f11693a = cVar;
        }
    }

    public RestrictedComponentContainer(Component<?> nVar, ComponentContainer oVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (Dependency vVar : nVar.f11706b) {
            int i = vVar.f11731c;
            boolean z = true;
            if (!(i == 0)) {
                if (i != 2 ? false : z) {
                    hashSet3.add(vVar.f11729a);
                } else if (vVar.m7743a()) {
                    hashSet5.add(vVar.f11729a);
                } else {
                    hashSet2.add(vVar.f11729a);
                }
            } else if (vVar.m7743a()) {
                hashSet4.add(vVar.f11729a);
            } else {
                hashSet.add(vVar.f11729a);
            }
        }
        if (!nVar.f11710f.isEmpty()) {
            hashSet.add(Publisher.class);
        }
        this.f11686a = Collections.unmodifiableSet(hashSet);
        this.f11687b = Collections.unmodifiableSet(hashSet2);
        this.f11688c = Collections.unmodifiableSet(hashSet3);
        this.f11689d = Collections.unmodifiableSet(hashSet4);
        this.f11690e = Collections.unmodifiableSet(hashSet5);
        this.f11691f = nVar.f11710f;
        this.f11692g = oVar;
    }

    @Override // tencent.p312j9.AbstractComponentContainer, tencent.p312j9.ComponentContainer
    /* renamed from: a */
    public <T> T mo7753a(Class<T> cls) {
        if (this.f11686a.contains(cls)) {
            T t = (T) this.f11692g.mo7753a(cls);
            return !cls.equals(Publisher.class) ? t : (T) new C2623a(this.f11691f, (Publisher) t);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
    }

    @Override // tencent.p312j9.AbstractComponentContainer, tencent.p312j9.ComponentContainer
    /* renamed from: b */
    public <T> Set<T> mo7752b(Class<T> cls) {
        if (this.f11689d.contains(cls)) {
            return this.f11692g.mo7752b(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: c */
    public <T> Provider<T> mo7751c(Class<T> cls) {
        if (this.f11687b.contains(cls)) {
            return this.f11692g.mo7751c(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: d */
    public <T> Provider<Set<T>> mo7750d(Class<T> cls) {
        if (this.f11690e.contains(cls)) {
            return this.f11692g.mo7750d(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // tencent.p312j9.ComponentContainer
    /* renamed from: e */
    public <T> Deferred<T> mo7749e(Class<T> cls) {
        if (this.f11688c.contains(cls)) {
            return this.f11692g.mo7749e(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", cls));
    }
}
