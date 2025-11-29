package com.lody.virtual.helper.ipcbus;

/* loaded from: classes2.dex */
public class IPCSingleton<T> {
    public T instance;
    public Class<?> ipcClass;

    public IPCSingleton(Class<?> cls) {
        this.ipcClass = cls;
    }

    public T get() {
        if (this.instance == null) {
            synchronized (this) {
                if (this.instance == null) {
                    this.instance = (T) IPCBus.get(this.ipcClass);
                }
            }
        }
        return this.instance;
    }
}
