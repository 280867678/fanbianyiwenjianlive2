package androidx.work.impl.m.e;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.m.g.d;
import androidx.work.impl.n.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ConstraintController.java */
/* loaded from: classes.dex */
public abstract class c<T> implements androidx.work.impl.m.a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f2257a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private T f2258b;

    /* renamed from: c  reason: collision with root package name */
    private d<T> f2259c;

    /* renamed from: d  reason: collision with root package name */
    private a f2260d;

    /* compiled from: ConstraintController.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(@NonNull List<String> list);

        void b(@NonNull List<String> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(d<T> dVar) {
        this.f2259c = dVar;
    }

    public void a(@Nullable a aVar) {
        if (this.f2260d != aVar) {
            this.f2260d = aVar;
            a(this.f2260d, this.f2258b);
        }
    }

    abstract boolean a(@NonNull r rVar);

    abstract boolean b(@NonNull T t);

    public void a(@NonNull Iterable<r> iterable) {
        this.f2257a.clear();
        for (r rVar : iterable) {
            if (a(rVar)) {
                this.f2257a.add(rVar.f2308a);
            }
        }
        if (this.f2257a.isEmpty()) {
            this.f2259c.b(this);
        } else {
            this.f2259c.a((androidx.work.impl.m.a) this);
        }
        a(this.f2260d, this.f2258b);
    }

    public void a() {
        if (!this.f2257a.isEmpty()) {
            this.f2257a.clear();
            this.f2259c.b(this);
        }
    }

    public boolean a(@NonNull String str) {
        T t = this.f2258b;
        return t != null && b(t) && this.f2257a.contains(str);
    }

    private void a(@Nullable a aVar, @Nullable T t) {
        if (!this.f2257a.isEmpty() && aVar != null) {
            if (t == null || b(t)) {
                aVar.b(this.f2257a);
            } else {
                aVar.a(this.f2257a);
            }
        }
    }

    @Override // androidx.work.impl.m.a
    public void a(@Nullable T t) {
        this.f2258b = t;
        a(this.f2260d, this.f2258b);
    }
}
