package com.google.firebase.components;

import com.google.android.gms.common.internal.C2793aa;
import com.google.firebase.p211a.AbstractC4009c;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p213c.AbstractC4040a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.j */
/* loaded from: classes.dex */
public class C4055j extends AbstractC4041a {

    /* renamed from: a */
    private static final AbstractC4040a<Set<Object>> f23021a = C4058m.m14148b();

    /* renamed from: b */
    private final Map<C4042b<?>, C4066r<?>> f23022b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, C4066r<?>> f23023c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, C4066r<Set<?>>> f23024d = new HashMap();

    /* renamed from: e */
    private final C4064p f23025e;

    @Override // com.google.firebase.components.AbstractC4041a, com.google.firebase.components.AbstractC4048f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo14118a(Class cls) {
        return super.mo14118a(cls);
    }

    @Override // com.google.firebase.components.AbstractC4041a, com.google.firebase.components.AbstractC4048f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Set mo14117b(Class cls) {
        return super.mo14117b(cls);
    }

    public C4055j(Executor executor, Iterable<AbstractC4054i> iterable, C4042b<?>... bVarArr) {
        this.f23025e = new C4064p(executor);
        ArrayList<C4042b<?>> arrayList = new ArrayList();
        arrayList.add(C4042b.m14186a(this.f23025e, C4064p.class, AbstractC4010d.class, AbstractC4009c.class));
        for (AbstractC4054i iVar : iterable) {
            arrayList.addAll(iVar.getComponents());
        }
        Collections.addAll(arrayList, bVarArr);
        C4059n.m14147a(arrayList);
        for (C4042b<?> bVar : arrayList) {
            this.f23022b.put(bVar, new C4066r<>((AbstractC4040a<?>) C4056k.m14150a(this, bVar)));
        }
        m14156a();
        m14152b();
    }

    /* renamed from: a */
    private void m14156a() {
        for (Map.Entry<C4042b<?>, C4066r<?>> entry : this.f23022b.entrySet()) {
            C4042b<?> key = entry.getKey();
            if (key.m14176h()) {
                C4066r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m14192a()) {
                    this.f23023c.put(cls, value);
                }
            }
        }
        m14151c();
    }

    /* renamed from: b */
    private void m14152b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<C4042b<?>, C4066r<?>> entry : this.f23022b.entrySet()) {
            C4042b<?> key = entry.getKey();
            if (!key.m14176h()) {
                C4066r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m14192a()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            this.f23024d.put((Class) entry2.getKey(), new C4066r<>(C4057l.m14149a((Set) entry2.getValue())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ Set m14154a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((C4066r) it.next()).mo14113a());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: c */
    public <T> AbstractC4040a<T> mo14116c(Class<T> cls) {
        C2793aa.m19049a(cls, "Null interface requested.");
        return this.f23023c.get(cls);
    }

    @Override // com.google.firebase.components.AbstractC4048f
    /* renamed from: d */
    public <T> AbstractC4040a<Set<T>> mo14115d(Class<T> cls) {
        C4066r<Set<?>> rVar = this.f23024d.get(cls);
        return rVar != null ? rVar : (AbstractC4040a<Set<T>>) f23021a;
    }

    /* renamed from: a */
    public void m14153a(boolean z) {
        for (Map.Entry<C4042b<?>, C4066r<?>> entry : this.f23022b.entrySet()) {
            C4042b<?> key = entry.getKey();
            C4066r<?> value = entry.getValue();
            if (key.m14178f() || (key.m14177g() && z)) {
                value.mo14113a();
            }
        }
        this.f23025e.m14126a();
    }

    /* renamed from: c */
    private void m14151c() {
        for (C4042b<?> bVar : this.f23022b.keySet()) {
            for (C4063o oVar : bVar.m14185b()) {
                if (oVar.m14134b() && !this.f23023c.containsKey(oVar.m14136a())) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", bVar, oVar.m14136a()));
                }
            }
        }
    }
}
