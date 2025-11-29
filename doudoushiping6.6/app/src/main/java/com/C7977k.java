package com;

import arm.y;

/* compiled from: ۖۢۢۢۖۢۢۖۖۖۢۢۢۢۢۢۢۢۢۖۖۢۢۢۢۖۖۖۖۢ */
/* renamed from: com.k */
/* loaded from: classes6.dex */
public class C7977k<T> implements y<T> {

    /* renamed from: a */
    public final Object[] f26066a;

    /* renamed from: b */
    public int f26067b;

    public C7977k(int i) {
        if (i > 0) {
            this.f26066a = new Object[i];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    /* renamed from: a */
    public T m43666a() {
        int i = this.f26067b;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.f26066a;
        T t = (T) objArr[i2];
        objArr[i2] = null;
        this.f26067b = i - 1;
        return t;
    }

    /* renamed from: a */
    public boolean m43665a(T t) {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.f26067b) {
                z = false;
                break;
            } else if (this.f26066a[i] == t) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            int i2 = this.f26067b;
            Object[] objArr = this.f26066a;
            if (i2 >= objArr.length) {
                return false;
            }
            objArr[i2] = t;
            this.f26067b = i2 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }
}
