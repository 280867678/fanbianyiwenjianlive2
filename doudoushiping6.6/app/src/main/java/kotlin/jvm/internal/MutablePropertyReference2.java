package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19670j;
import kotlin.reflect.AbstractC19680n;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements AbstractC19670j {
    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10695a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.n$a] */
    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19680n.AbstractC19681a getGetter() {
        return ((AbstractC19670j) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19664g, kotlin.reflect.AbstractC19666h
    public AbstractC19670j.AbstractC19671a getSetter() {
        return ((AbstractC19670j) getReflected()).getSetter();
    }

    @Override // kotlin.reflect.AbstractC19680n
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((AbstractC19670j) getReflected()).getDelegate(obj, obj2);
    }
}
