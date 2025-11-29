package com.coloros.ocs.base.p129b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.g */
/* loaded from: classes2.dex */
public abstract class AbstractC4032g<TResult> {
    @NonNull
    /* renamed from: a */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57104a(@NonNull AbstractC4023a<TResult, TContinuationResult> aVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57103a(@NonNull AbstractC4027b bVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57102a(@NonNull AbstractC4028c<TResult> cVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57101a(@NonNull AbstractC4029d dVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57100a(@NonNull AbstractC4030e<? super TResult> eVar);

    @NonNull
    /* renamed from: a */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57099a(@NonNull AbstractC4031f<TResult, TContinuationResult> fVar);

    @NonNull
    /* renamed from: a */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57095a(@NonNull Executor executor, @NonNull AbstractC4023a<TResult, TContinuationResult> aVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57094a(@NonNull Executor executor, @NonNull AbstractC4027b bVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57093a(@NonNull Executor executor, @NonNull AbstractC4028c<TResult> cVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57092a(@NonNull Executor executor, @NonNull AbstractC4029d dVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4032g<TResult> mo57091a(@NonNull Executor executor, @NonNull AbstractC4030e<? super TResult> eVar);

    @NonNull
    /* renamed from: a */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57090a(@NonNull Executor executor, @NonNull AbstractC4031f<TResult, TContinuationResult> fVar);

    @Nullable
    /* renamed from: a */
    public abstract <X extends Throwable> TResult mo57098a(@NonNull Class<X> cls) throws Throwable, Throwable;

    /* renamed from: a */
    public abstract boolean mo57105a();

    @NonNull
    /* renamed from: b */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57088b(@NonNull AbstractC4023a<TResult, AbstractC4032g<TContinuationResult>> aVar);

    @NonNull
    /* renamed from: b */
    public abstract <TContinuationResult> AbstractC4032g<TContinuationResult> mo57085b(@NonNull Executor executor, @NonNull AbstractC4023a<TResult, AbstractC4032g<TContinuationResult>> aVar);

    /* renamed from: b */
    public abstract boolean mo57089b();

    /* renamed from: c */
    public abstract boolean mo57084c();

    @Nullable
    /* renamed from: d */
    public abstract TResult mo57083d();

    @Nullable
    /* renamed from: e */
    public abstract Exception mo57082e();
}
