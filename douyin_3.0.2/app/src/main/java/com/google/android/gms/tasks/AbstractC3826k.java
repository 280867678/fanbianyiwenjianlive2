package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.k */
/* loaded from: classes.dex */
public abstract class AbstractC3826k<TResult> {
    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15588a(@NonNull Activity activity, @NonNull AbstractC3821f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15587a(@NonNull Activity activity, @NonNull AbstractC3822g<? super TResult> gVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15583a(@NonNull AbstractC3821f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15582a(@NonNull AbstractC3822g<? super TResult> gVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15576a(@NonNull Executor executor, @NonNull AbstractC3821f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC3826k<TResult> mo15575a(@NonNull Executor executor, @NonNull AbstractC3822g<? super TResult> gVar);

    @Nullable
    /* renamed from: a */
    public abstract <X extends Throwable> TResult mo15580a(@NonNull Class<X> cls) throws Throwable;

    /* renamed from: a */
    public abstract boolean mo15591a();

    /* renamed from: b */
    public abstract boolean mo15573b();

    /* renamed from: c */
    public abstract boolean mo15570c();

    @Nullable
    /* renamed from: d */
    public abstract TResult mo15569d();

    @Nullable
    /* renamed from: e */
    public abstract Exception mo15568e();

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15584a(@NonNull AbstractC3820e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15577a(@NonNull Executor executor, @NonNull AbstractC3820e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15589a(@NonNull Activity activity, @NonNull AbstractC3820e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15585a(@NonNull AbstractC3819d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15578a(@NonNull Executor executor, @NonNull AbstractC3819d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> mo15590a(@NonNull Activity activity, @NonNull AbstractC3819d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15586a(@NonNull AbstractC3818c<TResult, TContinuationResult> cVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15579a(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, TContinuationResult> cVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15572b(@NonNull AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> cVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15571b(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> cVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15581a(@NonNull AbstractC3825j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC3826k<TContinuationResult> mo15574a(@NonNull Executor executor, @NonNull AbstractC3825j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
