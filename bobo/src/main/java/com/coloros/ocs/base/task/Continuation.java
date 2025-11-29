package com.coloros.ocs.base.task;

import androidx.annotation.NonNull;

public interface Continuation<TResult, TContinuationResult> {
    TContinuationResult then(@NonNull Task<TResult> task);
}
