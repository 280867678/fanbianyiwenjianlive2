package androidx.work.impl.m;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.m.e.b;
import androidx.work.impl.m.e.c;
import androidx.work.impl.m.e.e;
import androidx.work.impl.m.e.f;
import androidx.work.impl.m.e.g;
import androidx.work.impl.m.e.h;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;
import androidx.work.j;
import java.util.ArrayList;
import java.util.List;

/* compiled from: WorkConstraintsTracker.java */
/* loaded from: classes.dex */
public class d implements c.a {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2253d = j.a("WorkConstraintsTracker");
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final c f2254a;

    /* renamed from: b  reason: collision with root package name */
    private final c<?>[] f2255b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f2256c = new Object();

    public d(@NonNull Context context, @NonNull a aVar, @Nullable c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f2254a = cVar;
        this.f2255b = new c[]{new androidx.work.impl.m.e.a(applicationContext, aVar), new b(applicationContext, aVar), new h(applicationContext, aVar), new androidx.work.impl.m.e.d(applicationContext, aVar), new g(applicationContext, aVar), new f(applicationContext, aVar), new e(applicationContext, aVar)};
    }

    public void a(@NonNull Iterable<r> iterable) {
        synchronized (this.f2256c) {
            for (c<?> cVar : this.f2255b) {
                cVar.a((c.a) null);
            }
            for (c<?> cVar2 : this.f2255b) {
                cVar2.a(iterable);
            }
            for (c<?> cVar3 : this.f2255b) {
                cVar3.a((c.a) this);
            }
        }
    }

    @Override // androidx.work.impl.m.e.c.a
    public void b(@NonNull List<String> list) {
        synchronized (this.f2256c) {
            if (this.f2254a != null) {
                this.f2254a.a(list);
            }
        }
    }

    @VisibleForTesting
    d(@Nullable c cVar, c<?>[] cVarArr) {
        this.f2254a = cVar;
        this.f2255b = cVarArr;
    }

    public void a() {
        synchronized (this.f2256c) {
            for (c<?> cVar : this.f2255b) {
                cVar.a();
            }
        }
    }

    public boolean a(@NonNull String str) {
        c<?>[] cVarArr;
        synchronized (this.f2256c) {
            for (c<?> cVar : this.f2255b) {
                if (cVar.a(str)) {
                    j.a().a(f2253d, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // androidx.work.impl.m.e.c.a
    public void a(@NonNull List<String> list) {
        synchronized (this.f2256c) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (a(str)) {
                    j.a().a(f2253d, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList.add(str);
                }
            }
            if (this.f2254a != null) {
                this.f2254a.b(arrayList);
            }
        }
    }
}
