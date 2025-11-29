package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    @NonNull
    /* renamed from: a */
    Task<TContinuationResult> mo15680a(@Nullable TResult tresult) throws Exception;
}
