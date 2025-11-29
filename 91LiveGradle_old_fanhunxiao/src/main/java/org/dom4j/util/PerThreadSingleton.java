package org.dom4j.util;

import java.lang.ref.WeakReference;

public class PerThreadSingleton<T> implements SingletonStrategy<T> {
    private ThreadLocal<WeakReference<T>> perThreadCache = new ThreadLocal<>();
    private String singletonClassName = null;

    @Override // org.dom4j.util.SingletonStrategy
    public void reset() {
        this.perThreadCache = new ThreadLocal<>();
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0029 */
    @Override // org.dom4j.util.SingletonStrategy
    public T instance() {
        WeakReference<T> weakReference = this.perThreadCache.get();
        if (weakReference != null && weakReference.get() != null) {
            return weakReference.get();
        }
        T t = (T) Thread.currentThread().getContextClassLoader().loadClass(this.singletonClassName).newInstance();
        try {
            t = (T) Class.forName(this.singletonClassName).newInstance();
        } catch (Exception unused) {
            t = null;
        }
        this.perThreadCache.set(new WeakReference<>(t));
        return t;
    }

    @Override // org.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String str) {
        this.singletonClassName = str;
    }
}
