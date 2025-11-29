package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.C3156aa;
import com.google.firebase.p231a.AbstractC4371b;
import com.google.firebase.p231a.AbstractC4372c;
import com.google.firebase.p231a.AbstractC4373d;
import com.google.firebase.p231a.C4370a;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.p */
/* loaded from: classes2.dex */
class C4427p implements AbstractC4372c, AbstractC4373d {
    @GuardedBy("this")

    /* renamed from: a */
    private final Map<Class<?>, ConcurrentHashMap<AbstractC4371b<Object>, Executor>> f25064a = new HashMap();
    @GuardedBy("this")

    /* renamed from: b */
    private Queue<C4370a<?>> f25065b = new ArrayDeque();

    /* renamed from: c */
    private final Executor f25066c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4427p(Executor executor) {
        this.f25066c = executor;
    }

    @Override // com.google.firebase.p231a.AbstractC4372c
    /* renamed from: a */
    public void mo16699a(C4370a<?> aVar) {
        C3156aa.m21635a(aVar);
        synchronized (this) {
            if (this.f25065b != null) {
                this.f25065b.add(aVar);
                return;
            }
            for (Map.Entry<AbstractC4371b<Object>, Executor> entry : m16707b(aVar)) {
                entry.getValue().execute(RunnableC4428q.m16705a(entry, aVar));
            }
        }
    }

    /* renamed from: b */
    private synchronized Set<Map.Entry<AbstractC4371b<Object>, Executor>> m16707b(C4370a<?> aVar) {
        ConcurrentHashMap<AbstractC4371b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f25064a.get(aVar.m16892a());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.p231a.AbstractC4373d
    /* renamed from: a */
    public synchronized <T> void mo16709a(Class<T> cls, Executor executor, AbstractC4371b<? super T> bVar) {
        C3156aa.m21635a(cls);
        C3156aa.m21635a(bVar);
        C3156aa.m21635a(executor);
        if (!this.f25064a.containsKey(cls)) {
            this.f25064a.put(cls, new ConcurrentHashMap<>());
        }
        this.f25064a.get(cls).put(bVar, executor);
    }

    @Override // com.google.firebase.p231a.AbstractC4373d
    /* renamed from: a */
    public <T> void mo16710a(Class<T> cls, AbstractC4371b<? super T> bVar) {
        mo16709a(cls, this.f25066c, bVar);
    }

    @Override // com.google.firebase.p231a.AbstractC4373d
    /* renamed from: b */
    public synchronized <T> void mo16706b(Class<T> cls, AbstractC4371b<? super T> bVar) {
        C3156aa.m21635a(cls);
        C3156aa.m21635a(bVar);
        if (this.f25064a.containsKey(cls)) {
            ConcurrentHashMap<AbstractC4371b<Object>, Executor> concurrentHashMap = this.f25064a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f25064a.remove(cls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m16711a() {
        Queue<C4370a<?>> queue;
        synchronized (this) {
            if (this.f25065b != null) {
                queue = this.f25065b;
                this.f25065b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (C4370a<?> aVar : queue) {
                mo16699a(aVar);
            }
        }
    }
}
