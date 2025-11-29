package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;

/* loaded from: classes7.dex */
public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(@NonNull Task<TResult> task);
}
