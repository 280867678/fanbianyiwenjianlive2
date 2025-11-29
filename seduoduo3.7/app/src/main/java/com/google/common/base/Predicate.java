package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
/* loaded from: classes.dex */
public interface Predicate<T> {
    boolean apply(T t);

    boolean equals(Object obj);
}
