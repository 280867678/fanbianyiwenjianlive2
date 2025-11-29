package com.trello.rxlifecycle2;

/* loaded from: classes3.dex */
public interface LifecycleProvider<E> {
    <T> LifecycleTransformer<T> bindToLifecycle();
}
