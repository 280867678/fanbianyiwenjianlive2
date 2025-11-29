package com.slzhibo.library.utils.rxlifecycle2;

import io.reactivex.annotations.Nullable;

public class OutsideLifecycleException extends IllegalStateException {
    public OutsideLifecycleException(@Nullable String str) {
        super(str);
    }
}
