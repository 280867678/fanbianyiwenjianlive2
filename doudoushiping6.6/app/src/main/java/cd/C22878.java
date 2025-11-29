package cd;

import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22878<T> implements AbstractC22882<T> {
    private final Object[] mPool;
    private int mPoolSize;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22878(int i) {
        if (i > 0) {
            this.mPool = new Object[i];
            return;
        }
        throw new IllegalArgumentException(CryptoBox.decrypt("2DDC2AEAA9F59995D5AA25E375035A0ABF3719872AFC88DDDF36AC44E0C9E125"));
    }

    @Override // cd.AbstractC22882
    public T acquire() {
        int i = this.mPoolSize;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.mPool;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.mPoolSize = i - 1;
        return t;
    }

    @Override // cd.AbstractC22882
    public boolean release(T t) {
        int i = this.mPoolSize;
        Object[] objArr = this.mPool;
        if (i >= objArr.length) {
            return false;
        }
        objArr[i] = t;
        this.mPoolSize = i + 1;
        return true;
    }

    @Override // cd.AbstractC22882
    /* renamed from: ̗ */
    public void mo68839(T[] tArr, int i) {
        if (i > tArr.length) {
            i = tArr.length;
        }
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            int i3 = this.mPoolSize;
            Object[] objArr = this.mPool;
            if (i3 < objArr.length) {
                objArr[i3] = t;
                this.mPoolSize = i3 + 1;
            }
        }
    }

    private boolean isInPool(T t) {
        for (int i = 0; i < this.mPoolSize; i++) {
            if (this.mPool[i] == t) {
                return true;
            }
        }
        return false;
    }
}
