package androidx.work.impl.m.g;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: ConstraintTracker.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class d<T> {
    private static final String f = j.a("ConstraintTracker");

    /* renamed from: a  reason: collision with root package name */
    protected final androidx.work.impl.utils.t.a f2262a;

    /* renamed from: b  reason: collision with root package name */
    protected final Context f2263b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f2264c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private final Set<androidx.work.impl.m.a<T>> f2265d = new LinkedHashSet();
    T e;

    /* compiled from: ConstraintTracker.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ List o0;

        a(List list) {
            this.o0 = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (androidx.work.impl.m.a aVar : this.o0) {
                aVar.a(d.this.e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(@NonNull Context context, @NonNull androidx.work.impl.utils.t.a aVar) {
        this.f2263b = context.getApplicationContext();
        this.f2262a = aVar;
    }

    public abstract T a();

    public void a(androidx.work.impl.m.a<T> aVar) {
        synchronized (this.f2264c) {
            if (this.f2265d.add(aVar)) {
                if (this.f2265d.size() == 1) {
                    this.e = a();
                    j.a().a(f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.e), new Throwable[0]);
                    b();
                }
                aVar.a(this.e);
            }
        }
    }

    public abstract void b();

    public void b(androidx.work.impl.m.a<T> aVar) {
        synchronized (this.f2264c) {
            if (this.f2265d.remove(aVar) && this.f2265d.isEmpty()) {
                c();
            }
        }
    }

    public abstract void c();

    public void a(T t) {
        synchronized (this.f2264c) {
            if (this.e != t && (this.e == null || !this.e.equals(t))) {
                this.e = t;
                this.f2262a.a().execute(new a(new ArrayList(this.f2265d)));
            }
        }
    }
}
