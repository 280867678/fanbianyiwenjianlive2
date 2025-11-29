package androidx.work.impl.utils.p066a;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.p157a.p158a.p159a.ListenableFuture;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.a.c */
/* loaded from: classes.dex */
public final class SettableFuture<V> extends AbstractFuture<V> {
    /* renamed from: e */
    public static <V> SettableFuture<V> m30579e() {
        return new SettableFuture<>();
    }

    @Override // androidx.work.impl.utils.p066a.AbstractFuture
    /* renamed from: a */
    public boolean mo30581a(@Nullable V v) {
        return super.mo30581a((SettableFuture<V>) v);
    }

    @Override // androidx.work.impl.utils.p066a.AbstractFuture
    /* renamed from: a */
    public boolean mo30580a(Throwable th) {
        return super.mo30580a(th);
    }

    @Override // androidx.work.impl.utils.p066a.AbstractFuture
    /* renamed from: a */
    public boolean mo30582a(ListenableFuture<? extends V> aVar) {
        return super.mo30582a((ListenableFuture) aVar);
    }

    private SettableFuture() {
    }
}
