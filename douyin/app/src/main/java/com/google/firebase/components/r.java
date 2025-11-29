package com.google.firebase.components;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.k.a;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class r<T> implements a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f7058c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f7059a;

    /* renamed from: b  reason: collision with root package name */
    private volatile a<T> f7060b;

    r(T t) {
        this.f7059a = f7058c;
        this.f7059a = t;
    }

    @VisibleForTesting
    boolean a() {
        return this.f7059a != f7058c;
    }

    @Override // com.google.firebase.k.a
    public T get() {
        T t = (T) this.f7059a;
        if (t == f7058c) {
            synchronized (this) {
                t = this.f7059a;
                if (t == f7058c) {
                    t = this.f7060b.get();
                    this.f7059a = t;
                    this.f7060b = null;
                }
            }
        }
        return t;
    }

    public r(a<T> aVar) {
        this.f7059a = f7058c;
        this.f7060b = aVar;
    }
}
