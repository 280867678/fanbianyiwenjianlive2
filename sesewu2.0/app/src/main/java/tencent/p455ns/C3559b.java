package tencent.p455ns;

import java.io.Serializable;

/* compiled from: Lazy.kt */
/* renamed from: tencent.ns.b */
/* loaded from: classes.dex */
public final class C3559b<T> implements AbstractC3560e<T>, Serializable {
    private final T value;

    public C3559b(T t) {
        this.value = t;
    }

    @Override // tencent.p455ns.AbstractC3560e
    public T getValue() {
        return this.value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
