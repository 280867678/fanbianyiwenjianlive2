package com.lody.virtual.helper.utils;

/* loaded from: classes2.dex */
public abstract class Singleton<T> {
    public T mInstance;

    public abstract T create();

    public final T get() {
        T t;
        synchronized (this) {
            if (this.mInstance == null) {
                this.mInstance = create();
            }
            t = this.mInstance;
        }
        return t;
    }
}
