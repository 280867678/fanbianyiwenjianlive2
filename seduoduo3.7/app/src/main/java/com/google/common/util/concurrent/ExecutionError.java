package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes2.dex */
public class ExecutionError extends Error {
    public ExecutionError() {
    }

    public ExecutionError(Error error) {
        super(error);
    }
}
