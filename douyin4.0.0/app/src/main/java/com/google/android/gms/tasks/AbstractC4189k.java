package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.tasks.k */
/* loaded from: classes.dex */
public abstract class AbstractC4189k<TResult> {
    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18173a(@NonNull Activity activity, @NonNull AbstractC4184f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18172a(@NonNull Activity activity, @NonNull AbstractC4185g<? super TResult> gVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18168a(@NonNull AbstractC4184f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18167a(@NonNull AbstractC4185g<? super TResult> gVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18161a(@NonNull Executor executor, @NonNull AbstractC4184f fVar);

    @NonNull
    /* renamed from: a */
    public abstract AbstractC4189k<TResult> mo18160a(@NonNull Executor executor, @NonNull AbstractC4185g<? super TResult> gVar);

    @Nullable
    /* renamed from: a */
    public abstract <X extends Throwable> TResult mo18165a(@NonNull Class<X> cls) throws Throwable;

    /* renamed from: a */
    public abstract boolean mo18176a();

    /* renamed from: b */
    public abstract boolean mo18158b();

    /* renamed from: c */
    public abstract boolean mo18155c();

    @Nullable
    /* renamed from: d */
    public abstract TResult mo18154d();

    @Nullable
    /* renamed from: e */
    public abstract Exception mo18153e();

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18169a(@NonNull AbstractC4183e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18162a(@NonNull Executor executor, @NonNull AbstractC4183e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18174a(@NonNull Activity activity, @NonNull AbstractC4183e<TResult> eVar) {
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18170a(@NonNull AbstractC4182d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18163a(@NonNull Executor executor, @NonNull AbstractC4182d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> mo18175a(@NonNull Activity activity, @NonNull AbstractC4182d dVar) {
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented.");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18171a(@NonNull AbstractC4181c<TResult, TContinuationResult> cVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18164a(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, TContinuationResult> cVar) {
        throw new UnsupportedOperationException("continueWith is not implemented");
    }

    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18157b(@NonNull AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> cVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18156b(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> cVar) {
        throw new UnsupportedOperationException("continueWithTask is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18166a(@NonNull AbstractC4188j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }

    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4189k<TContinuationResult> mo18159a(@NonNull Executor executor, @NonNull AbstractC4188j<TResult, TContinuationResult> jVar) {
        throw new UnsupportedOperationException("onSuccessTask is not implemented");
    }
}
