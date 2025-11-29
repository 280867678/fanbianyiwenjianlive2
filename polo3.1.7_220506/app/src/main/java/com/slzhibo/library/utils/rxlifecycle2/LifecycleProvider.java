package com.slzhibo.library.utils.rxlifecycle2;

import io1.reactivex.Observable;

/* loaded from: classes.dex */
public interface LifecycleProvider<E> {
    <T> LifecycleTransformer<T> bindToLifecycle();

    <T> LifecycleTransformer<T> bindUntilEvent(E e);

    Observable<E> lifecycle();
}
