package androidx.work.impl.utils.r;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import c.c.b.a.a.a;

/* compiled from: SettableFuture.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public final class c<V> extends a<V> {
    private c() {
    }

    public static <V> c<V> e() {
        return new c<>();
    }

    @Override // androidx.work.impl.utils.r.a
    public boolean a(@Nullable V v) {
        return super.a((c<V>) v);
    }

    @Override // androidx.work.impl.utils.r.a
    public boolean a(Throwable th) {
        return super.a(th);
    }

    @Override // androidx.work.impl.utils.r.a
    public boolean a(a<? extends V> aVar) {
        return super.a((a) aVar);
    }
}
