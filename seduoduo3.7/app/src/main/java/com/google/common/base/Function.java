package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public interface Function<F, T> {
    T apply(F f);

    boolean equals(Object obj);
}
