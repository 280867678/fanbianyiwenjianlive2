package com.slzhibo.library.utils.rxlifecycle2;

import p481f.p482a.Observable;

/* loaded from: classes.dex */
public interface LifecycleProvider<E> {
    <T> LifecycleTransformer<T> bindToLifecycle();

    <T> LifecycleTransformer<T> bindUntilEvent(E e);

    Observable<E> lifecycle();
}
