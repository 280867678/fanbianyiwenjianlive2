package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* compiled from: com.google.firebase:firebase-components@@16.0.0 */
/* loaded from: classes2.dex */
public class Lazy<T> implements Provider<T> {

    /* renamed from: a */
    public static final Object f26803a = new Object();

    /* renamed from: b */
    public volatile Object f26804b = f26803a;

    /* renamed from: c */
    public volatile Provider<T> f26805c;

    public Lazy(Provider<T> provider) {
        this.f26805c = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        T t = (T) this.f26804b;
        if (t == f26803a) {
            synchronized (this) {
                t = this.f26804b;
                if (t == f26803a) {
                    t = this.f26805c.get();
                    this.f26804b = t;
                    this.f26805c = null;
                }
            }
        }
        return t;
    }
}
