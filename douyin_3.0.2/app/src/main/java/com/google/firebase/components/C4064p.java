package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.C2793aa;
import com.google.firebase.p211a.AbstractC4008b;
import com.google.firebase.p211a.AbstractC4009c;
import com.google.firebase.p211a.AbstractC4010d;
import com.google.firebase.p211a.C4007a;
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
/* loaded from: classes.dex */
class C4064p implements AbstractC4009c, AbstractC4010d {
    @GuardedBy("this")

    /* renamed from: a */
    private final Map<Class<?>, ConcurrentHashMap<AbstractC4008b<Object>, Executor>> f23038a = new HashMap();
    @GuardedBy("this")

    /* renamed from: b */
    private Queue<C4007a<?>> f23039b = new ArrayDeque();

    /* renamed from: c */
    private final Executor f23040c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4064p(Executor executor) {
        this.f23040c = executor;
    }

    @Override // com.google.firebase.p211a.AbstractC4009c
    /* renamed from: a */
    public void mo14114a(C4007a<?> aVar) {
        C2793aa.m19050a(aVar);
        synchronized (this) {
            if (this.f23039b != null) {
                this.f23039b.add(aVar);
                return;
            }
            for (Map.Entry<AbstractC4008b<Object>, Executor> entry : m14122b(aVar)) {
                entry.getValue().execute(RunnableC4065q.m14120a(entry, aVar));
            }
        }
    }

    /* renamed from: b */
    private synchronized Set<Map.Entry<AbstractC4008b<Object>, Executor>> m14122b(C4007a<?> aVar) {
        ConcurrentHashMap<AbstractC4008b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f23038a.get(aVar.m14307a());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.p211a.AbstractC4010d
    /* renamed from: a */
    public synchronized <T> void mo14124a(Class<T> cls, Executor executor, AbstractC4008b<? super T> bVar) {
        C2793aa.m19050a(cls);
        C2793aa.m19050a(bVar);
        C2793aa.m19050a(executor);
        if (!this.f23038a.containsKey(cls)) {
            this.f23038a.put(cls, new ConcurrentHashMap<>());
        }
        this.f23038a.get(cls).put(bVar, executor);
    }

    @Override // com.google.firebase.p211a.AbstractC4010d
    /* renamed from: a */
    public <T> void mo14125a(Class<T> cls, AbstractC4008b<? super T> bVar) {
        mo14124a(cls, this.f23040c, bVar);
    }

    @Override // com.google.firebase.p211a.AbstractC4010d
    /* renamed from: b */
    public synchronized <T> void mo14121b(Class<T> cls, AbstractC4008b<? super T> bVar) {
        C2793aa.m19050a(cls);
        C2793aa.m19050a(bVar);
        if (this.f23038a.containsKey(cls)) {
            ConcurrentHashMap<AbstractC4008b<Object>, Executor> concurrentHashMap = this.f23038a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f23038a.remove(cls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14126a() {
        Queue<C4007a<?>> queue;
        synchronized (this) {
            if (this.f23039b != null) {
                queue = this.f23039b;
                this.f23039b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (C4007a<?> aVar : queue) {
                mo14114a(aVar);
            }
        }
    }
}
