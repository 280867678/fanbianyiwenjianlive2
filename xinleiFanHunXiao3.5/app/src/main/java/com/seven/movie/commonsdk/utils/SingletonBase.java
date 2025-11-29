package com.seven.movie.commonsdk.utils;

/* loaded from: classes10.dex */
public abstract class SingletonBase<T> {
    private T instance;

    protected abstract T newInstance();

    public final T getInstance() {
        if (this.instance == null) {
            synchronized (SingletonBase.class) {
                if (this.instance == null) {
                    this.instance = newInstance();
                }
            }
        }
        return this.instance;
    }
}
