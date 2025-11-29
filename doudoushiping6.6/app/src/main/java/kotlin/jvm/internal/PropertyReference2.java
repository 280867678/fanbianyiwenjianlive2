package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19680n;

/* loaded from: classes.dex */
public abstract class PropertyReference2 extends PropertyReference implements AbstractC19680n {
    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10692a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19529m
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19680n.AbstractC19681a getGetter() {
        return ((AbstractC19680n) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19680n
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate(Object obj, Object obj2) {
        return ((AbstractC19680n) getReflected()).getDelegate(obj, obj2);
    }
}
