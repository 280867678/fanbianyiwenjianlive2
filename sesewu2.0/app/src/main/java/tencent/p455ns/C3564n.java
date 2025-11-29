package tencent.p455ns;

import java.io.Serializable;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;

/* compiled from: Lazy.kt */
/* renamed from: tencent.ns.n */
/* loaded from: classes.dex */
public final class C3564n<T> implements AbstractC3560e<T>, Serializable {
    private Object _value = C3563k.f15027a;
    private Functions<? extends T> initializer;

    public C3564n(Functions<? extends T> aVar) {
        C5964j.m2153e(aVar, "initializer");
        this.initializer = aVar;
    }

    private final Object writeReplace() {
        return new C3559b(getValue());
    }

    @Override // tencent.p455ns.AbstractC3560e
    public T getValue() {
        if (this._value == C3563k.f15027a) {
            Functions<? extends T> aVar = this.initializer;
            C5964j.m2155c(aVar);
            this._value = aVar.mo62b();
            this.initializer = null;
        }
        return (T) this._value;
    }

    public String toString() {
        return this._value != C3563k.f15027a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
