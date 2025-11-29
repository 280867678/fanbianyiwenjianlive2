package com.google.firebase.components;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.p213c.AbstractC4040a;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.firebase.components.r */
/* loaded from: classes.dex */
public class C4066r<T> implements AbstractC4040a<T> {

    /* renamed from: a */
    private static final Object f23043a = new Object();

    /* renamed from: b */
    private volatile Object f23044b;

    /* renamed from: c */
    private volatile AbstractC4040a<T> f23045c;

    C4066r(T t) {
        this.f23044b = f23043a;
        this.f23044b = t;
    }

    public C4066r(AbstractC4040a<T> aVar) {
        this.f23044b = f23043a;
        this.f23045c = aVar;
    }

    @Override // com.google.firebase.p213c.AbstractC4040a
    /* renamed from: a */
    public T mo14113a() {
        T t = (T) this.f23044b;
        if (t == f23043a) {
            synchronized (this) {
                t = this.f23044b;
                if (t == f23043a) {
                    t = this.f23045c.mo14113a();
                    this.f23044b = t;
                    this.f23045c = null;
                }
            }
        }
        return t;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m14119b() {
        return this.f23044b != f23043a;
    }
}
