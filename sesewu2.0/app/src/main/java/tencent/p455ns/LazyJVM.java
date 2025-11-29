package tencent.p455ns;

import java.io.Serializable;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ns.h */
/* loaded from: classes.dex */
public final class LazyJVM<T> implements AbstractC3560e<T>, Serializable {
    private Functions<? extends T> initializer;
    private volatile Object _value = C3563k.f15027a;
    private final Object lock = this;

    public LazyJVM(Functions aVar, Object obj, int i) {
        int i2 = i & 2;
        C5964j.m2153e(aVar, "initializer");
        this.initializer = aVar;
    }

    private final Object writeReplace() {
        return new C3559b(getValue());
    }

    @Override // tencent.p455ns.AbstractC3560e
    public T getValue() {
        T t;
        T t2 = (T) this._value;
        C3563k kVar = C3563k.f15027a;
        if (t2 != kVar) {
            return t2;
        }
        synchronized (this.lock) {
            t = (T) this._value;
            if (t == kVar) {
                Functions<? extends T> aVar = this.initializer;
                C5964j.m2155c(aVar);
                t = aVar.mo62b();
                this._value = t;
                this.initializer = null;
            }
        }
        return t;
    }

    public String toString() {
        return this._value != C3563k.f15027a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
