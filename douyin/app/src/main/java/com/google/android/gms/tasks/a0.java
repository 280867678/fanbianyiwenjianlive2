package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a0<TResult> implements e0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6713a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f6714b = new Object();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private g<? super TResult> f6715c;

    public a0(@NonNull Executor executor, @NonNull g<? super TResult> gVar) {
        this.f6713a = executor;
        this.f6715c = gVar;
    }

    @Override // com.google.android.gms.tasks.e0
    public final void a(@NonNull k<TResult> kVar) {
        if (kVar.e()) {
            synchronized (this.f6714b) {
                if (this.f6715c != null) {
                    this.f6713a.execute(new b0(this, kVar));
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.e0
    public final void cancel() {
        synchronized (this.f6714b) {
            this.f6715c = null;
        }
    }
}
