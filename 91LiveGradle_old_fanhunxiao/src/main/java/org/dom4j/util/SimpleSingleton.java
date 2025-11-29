package org.dom4j.util;

public class SimpleSingleton<T> implements SingletonStrategy<T> {
    private String singletonClassName = null;
    private T singletonInstance = null;

    @Override // org.dom4j.util.SingletonStrategy
    public T instance() {
        return this.singletonInstance;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0019 */
    @Override // org.dom4j.util.SingletonStrategy
    public void reset() {
        if (this.singletonClassName != null) {
            this.singletonInstance = (T) Thread.currentThread().getContextClassLoader().loadClass(this.singletonClassName).newInstance();
            try {
                this.singletonInstance = (T) Class.forName(this.singletonClassName).newInstance();
            } catch (Exception unused) {
            }
        }
    }

    @Override // org.dom4j.util.SingletonStrategy
    public void setSingletonClassName(String str) {
        this.singletonClassName = str;
        reset();
    }
}
