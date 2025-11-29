package androidx.work.impl.p063a.p065b;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.p063a.ConstraintListener;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.d */
/* loaded from: classes.dex */
public abstract class ConstraintTracker<T> {

    /* renamed from: a */
    private static final String f9524a = Logger.m34417a("ConstraintTracker");

    /* renamed from: b */
    protected final AbstractC1391a f9525b;

    /* renamed from: c */
    protected final Context f9526c;

    /* renamed from: d */
    T f9527d;

    /* renamed from: e */
    private final Object f9528e = new Object();

    /* renamed from: f */
    private final Set<ConstraintListener<T>> f9529f = new LinkedHashSet();

    /* renamed from: c */
    public abstract T mo34797c();

    /* renamed from: d */
    public abstract void mo34804d();

    /* renamed from: e */
    public abstract void mo34803e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConstraintTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        this.f9526c = context.getApplicationContext();
        this.f9525b = aVar;
    }

    /* renamed from: a */
    public void m34809a(ConstraintListener<T> aVar) {
        synchronized (this.f9528e) {
            if (this.f9529f.add(aVar)) {
                if (this.f9529f.size() == 1) {
                    this.f9527d = mo34797c();
                    Logger.m34419a().mo34415b(f9524a, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f9527d), new Throwable[0]);
                    mo34804d();
                }
                aVar.mo34825a(this.f9527d);
            }
        }
    }

    /* renamed from: b */
    public void m34807b(ConstraintListener<T> aVar) {
        synchronized (this.f9528e) {
            if (this.f9529f.remove(aVar) && this.f9529f.isEmpty()) {
                mo34803e();
            }
        }
    }

    /* renamed from: a */
    public void m34808a(T t) {
        synchronized (this.f9528e) {
            if (this.f9527d != t && (this.f9527d == null || !this.f9527d.equals(t))) {
                this.f9527d = t;
                final ArrayList arrayList = new ArrayList(this.f9529f);
                this.f9525b.mo34481a().execute(new Runnable() { // from class: androidx.work.impl.a.b.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        for (ConstraintListener aVar : arrayList) {
                            aVar.mo34825a(ConstraintTracker.this.f9527d);
                        }
                    }
                });
            }
        }
    }
}
