package io.reactivex.parallel;

import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.p468c.AbstractC17769c;

@AbstractC17757d
/* loaded from: classes.dex */
public enum ParallelFailureHandling implements AbstractC17769c<Long, Throwable, ParallelFailureHandling> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    public ParallelFailureHandling apply(Long l, Throwable th) {
        return this;
    }
}
