package com.google.android.gms.internal.base;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* renamed from: com.google.android.gms.internal.base.n */
/* loaded from: classes.dex */
final class C3050n implements AbstractC3047k {
    private C3050n() {
    }

    @Override // com.google.android.gms.internal.base.AbstractC3047k
    @NonNull
    /* renamed from: a */
    public final ExecutorService mo18240a(int i, ThreadFactory threadFactory, int i2) {
        return Executors.newFixedThreadPool(2, threadFactory);
    }
}
