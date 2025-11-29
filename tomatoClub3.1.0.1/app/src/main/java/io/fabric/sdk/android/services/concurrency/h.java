package io.fabric.sdk.android.services.concurrency;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PriorityTask.java */
/* loaded from: classes2.dex */
public class h implements b<j>, g, j {
    private final List<j> a = new ArrayList();
    private final AtomicBoolean b = new AtomicBoolean(false);
    private final AtomicReference<Throwable> c = new AtomicReference<>(null);

    @Override // io.fabric.sdk.android.services.concurrency.b
    public boolean b() {
        for (j jVar : c()) {
            if (!jVar.a()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.fabric.sdk.android.services.concurrency.b
    public synchronized Collection<j> c() {
        return Collections.unmodifiableCollection(this.a);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Priority.compareTo(this, obj);
    }

    public Priority getPriority() {
        return Priority.NORMAL;
    }

    public synchronized void a(j jVar) {
        this.a.add(jVar);
    }

    public static boolean b(Object obj) {
        try {
            return (((b) obj) == null || ((j) obj) == null || ((g) obj) == null) ? false : true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public synchronized void a(boolean z) {
        this.b.set(z);
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public boolean a() {
        return this.b.get();
    }

    @Override // io.fabric.sdk.android.services.concurrency.j
    public void a(Throwable th) {
        this.c.set(th);
    }
}
