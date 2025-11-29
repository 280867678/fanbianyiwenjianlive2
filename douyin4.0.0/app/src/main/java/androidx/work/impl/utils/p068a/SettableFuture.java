package androidx.work.impl.utils.p068a;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.p177a.p178a.p179a.ListenableFuture;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.a.c */
/* loaded from: classes.dex */
public final class SettableFuture<V> extends AbstractFuture<V> {
    /* renamed from: e */
    public static <V> SettableFuture<V> m34490e() {
        return new SettableFuture<>();
    }

    @Override // androidx.work.impl.utils.p068a.AbstractFuture
    /* renamed from: a */
    public boolean mo34492a(@Nullable V v) {
        return super.mo34492a((SettableFuture<V>) v);
    }

    @Override // androidx.work.impl.utils.p068a.AbstractFuture
    /* renamed from: a */
    public boolean mo34491a(Throwable th) {
        return super.mo34491a(th);
    }

    @Override // androidx.work.impl.utils.p068a.AbstractFuture
    /* renamed from: a */
    public boolean mo34493a(ListenableFuture<? extends V> aVar) {
        return super.mo34493a((ListenableFuture) aVar);
    }

    private SettableFuture() {
    }
}
