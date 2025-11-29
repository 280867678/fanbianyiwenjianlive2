package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.util.concurrent.AbstractFuture;

@GwtCompatible
/* loaded from: classes2.dex */
public final class SettableFuture<V> extends AbstractFuture.TrustedFuture<V> {
    /* renamed from: i */
    public static <V> SettableFuture<V> m16731i() {
        return new SettableFuture<>();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: a */
    public boolean mo16734a(Throwable th) {
        return super.mo16734a(th);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: b */
    public boolean mo16733b(V v) {
        return super.mo16733b((SettableFuture<V>) v);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @Beta
    /* renamed from: c */
    public boolean mo16732c(ListenableFuture<? extends V> listenableFuture) {
        return super.mo16732c((ListenableFuture) listenableFuture);
    }
}
