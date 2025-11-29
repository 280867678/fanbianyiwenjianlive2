package com.google.firebase.components;

import com.google.android.gms.common.internal.C3156aa;
import com.google.firebase.p231a.AbstractC4372c;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p233c.AbstractC4403a;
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
/* loaded from: classes2.dex */
public class C4418j extends AbstractC4404a {

    /* renamed from: a */
    private static final AbstractC4403a<Set<Object>> f25047a = C4421m.m16733b();

    /* renamed from: b */
    private final Map<C4405b<?>, C4429r<?>> f25048b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, C4429r<?>> f25049c = new HashMap();

    /* renamed from: d */
    private final Map<Class<?>, C4429r<Set<?>>> f25050d = new HashMap();

    /* renamed from: e */
    private final C4427p f25051e;

    @Override // com.google.firebase.components.AbstractC4404a, com.google.firebase.components.AbstractC4411f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo16703a(Class cls) {
        return super.mo16703a(cls);
    }

    @Override // com.google.firebase.components.AbstractC4404a, com.google.firebase.components.AbstractC4411f
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Set mo16702b(Class cls) {
        return super.mo16702b(cls);
    }

    public C4418j(Executor executor, Iterable<AbstractC4417i> iterable, C4405b<?>... bVarArr) {
        this.f25051e = new C4427p(executor);
        ArrayList<C4405b<?>> arrayList = new ArrayList();
        arrayList.add(C4405b.m16771a(this.f25051e, C4427p.class, AbstractC4373d.class, AbstractC4372c.class));
        for (AbstractC4417i iVar : iterable) {
            arrayList.addAll(iVar.getComponents());
        }
        Collections.addAll(arrayList, bVarArr);
        C4422n.m16732a(arrayList);
        for (C4405b<?> bVar : arrayList) {
            this.f25048b.put(bVar, new C4429r<>((AbstractC4403a<?>) C4419k.m16735a(this, bVar)));
        }
        m16741a();
        m16737b();
    }

    /* renamed from: a */
    private void m16741a() {
        for (Map.Entry<C4405b<?>, C4429r<?>> entry : this.f25048b.entrySet()) {
            C4405b<?> key = entry.getKey();
            if (key.m16761h()) {
                C4429r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m16777a()) {
                    this.f25049c.put(cls, value);
                }
            }
        }
        m16736c();
    }

    /* renamed from: b */
    private void m16737b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<C4405b<?>, C4429r<?>> entry : this.f25048b.entrySet()) {
            C4405b<?> key = entry.getKey();
            if (!key.m16761h()) {
                C4429r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.m16777a()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            this.f25050d.put((Class) entry2.getKey(), new C4429r<>(C4420l.m16734a((Set) entry2.getValue())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static /* synthetic */ Set m16739a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((C4429r) it.next()).mo16698a());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: c */
    public <T> AbstractC4403a<T> mo16701c(Class<T> cls) {
        C3156aa.m21634a(cls, "Null interface requested.");
        return this.f25049c.get(cls);
    }

    @Override // com.google.firebase.components.AbstractC4411f
    /* renamed from: d */
    public <T> AbstractC4403a<Set<T>> mo16700d(Class<T> cls) {
        C4429r<Set<?>> rVar = this.f25050d.get(cls);
        return rVar != null ? rVar : (AbstractC4403a<Set<T>>) f25047a;
    }

    /* renamed from: a */
    public void m16738a(boolean z) {
        for (Map.Entry<C4405b<?>, C4429r<?>> entry : this.f25048b.entrySet()) {
            C4405b<?> key = entry.getKey();
            C4429r<?> value = entry.getValue();
            if (key.m16763f() || (key.m16762g() && z)) {
                value.mo16698a();
            }
        }
        this.f25051e.m16711a();
    }

    /* renamed from: c */
    private void m16736c() {
        for (C4405b<?> bVar : this.f25048b.keySet()) {
            for (C4426o oVar : bVar.m16770b()) {
                if (oVar.m16719b() && !this.f25049c.containsKey(oVar.m16721a())) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", bVar, oVar.m16721a()));
                }
            }
        }
    }
}
