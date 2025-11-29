package io.fabric.sdk.android.services.concurrency;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.fabric.sdk.android.services.concurrency.i */
/* loaded from: classes.dex */
public class C17662i implements AbstractC17653b<AbstractC17672k>, AbstractC17660g, AbstractC17672k {

    /* renamed from: a */
    private final List<AbstractC17672k> f56038a = new ArrayList();

    /* renamed from: b */
    private final AtomicBoolean f56039b = new AtomicBoolean(false);

    /* renamed from: c */
    private final AtomicReference<Throwable> f56040c = new AtomicReference<>(null);

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17653b
    /* renamed from: d */
    public synchronized Collection<AbstractC17672k> mo17715d() {
        return Collections.unmodifiableCollection(this.f56038a);
    }

    /* renamed from: a */
    public synchronized void mo17716c(AbstractC17672k kVar) {
        this.f56038a.add(kVar);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17653b
    /* renamed from: e */
    public boolean mo17714e() {
        for (AbstractC17672k kVar : mo17715d()) {
            if (!kVar.mo17683h()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: b */
    public synchronized void mo17684b(boolean z) {
        this.f56039b.set(z);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: h */
    public boolean mo17683h() {
        return this.f56039b.get();
    }

    /* renamed from: b */
    public Priority mo17717b() {
        return Priority.NORMAL;
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: a */
    public void mo17685a(Throwable th) {
        this.f56040c.set(th);
    }

    @Override // io.fabric.sdk.android.services.concurrency.AbstractC17672k
    /* renamed from: i */
    public Throwable mo17682i() {
        return this.f56040c.get();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Priority.compareTo(this, obj);
    }

    /* renamed from: a */
    public static boolean m17718a(Object obj) {
        try {
            return (((AbstractC17653b) obj) == null || ((AbstractC17672k) obj) == null || ((AbstractC17660g) obj) == null) ? false : true;
        } catch (ClassCastException unused) {
            return false;
        }
    }
}
