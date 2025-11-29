package com.google.firebase.components;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.p233c.AbstractC4403a;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.firebase.components.r */
/* loaded from: classes2.dex */
public class C4429r<T> implements AbstractC4403a<T> {

    /* renamed from: a */
    private static final Object f25069a = new Object();

    /* renamed from: b */
    private volatile Object f25070b;

    /* renamed from: c */
    private volatile AbstractC4403a<T> f25071c;

    C4429r(T t) {
        this.f25070b = f25069a;
        this.f25070b = t;
    }

    public C4429r(AbstractC4403a<T> aVar) {
        this.f25070b = f25069a;
        this.f25071c = aVar;
    }

    @Override // com.google.firebase.p233c.AbstractC4403a
    /* renamed from: a */
    public T mo16698a() {
        T t = (T) this.f25070b;
        if (t == f25069a) {
            synchronized (this) {
                t = this.f25070b;
                if (t == f25069a) {
                    t = this.f25071c.mo16698a();
                    this.f25070b = t;
                    this.f25071c = null;
                }
            }
        }
        return t;
    }

    @VisibleForTesting
    /* renamed from: b */
    boolean m16704b() {
        return this.f25070b != f25069a;
    }
}
