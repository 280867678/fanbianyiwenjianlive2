package com.google.firebase.components;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.internal.a0;
import com.google.firebase.i.a;
import com.google.firebase.i.b;
import com.google.firebase.i.c;
import com.google.firebase.i.d;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
class q implements d, c {
    @GuardedBy("this")

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, ConcurrentHashMap<b<Object>, Executor>> f7055a = new HashMap();
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    private Queue<a<?>> f7056b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    private final Executor f7057c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(Executor executor) {
        this.f7057c = executor;
    }

    private synchronized Set<Map.Entry<b<Object>, Executor>> b(a<?> aVar) {
        ConcurrentHashMap<b<Object>, Executor> concurrentHashMap;
        concurrentHashMap = this.f7055a.get(aVar.b());
        return concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
    }

    @Override // com.google.firebase.i.c
    public void a(a<?> aVar) {
        a0.a(aVar);
        synchronized (this) {
            if (this.f7056b != null) {
                this.f7056b.add(aVar);
                return;
            }
            for (Map.Entry<b<Object>, Executor> entry : b(aVar)) {
                entry.getValue().execute(p.a(entry, aVar));
            }
        }
    }

    @Override // com.google.firebase.i.d
    public synchronized <T> void b(Class<T> cls, b<? super T> bVar) {
        a0.a(cls);
        a0.a(bVar);
        if (this.f7055a.containsKey(cls)) {
            ConcurrentHashMap<b<Object>, Executor> concurrentHashMap = this.f7055a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f7055a.remove(cls);
            }
        }
    }

    @Override // com.google.firebase.i.d
    public synchronized <T> void a(Class<T> cls, Executor executor, b<? super T> bVar) {
        a0.a(cls);
        a0.a(bVar);
        a0.a(executor);
        if (!this.f7055a.containsKey(cls)) {
            this.f7055a.put(cls, new ConcurrentHashMap<>());
        }
        this.f7055a.get(cls).put(bVar, executor);
    }

    @Override // com.google.firebase.i.d
    public <T> void a(Class<T> cls, b<? super T> bVar) {
        a(cls, this.f7057c, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Queue<a<?>> queue;
        synchronized (this) {
            if (this.f7056b != null) {
                queue = this.f7056b;
                this.f7056b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (a<?> aVar : queue) {
                a(aVar);
            }
        }
    }
}
