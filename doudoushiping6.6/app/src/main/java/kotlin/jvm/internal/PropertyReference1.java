package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19678m;

/* loaded from: classes.dex */
public abstract class PropertyReference1 extends PropertyReference implements AbstractC19678m {
    public PropertyReference1() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10693a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public Object invoke(Object obj) {
        return get(obj);
    }

    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19678m.AbstractC19679a getGetter() {
        return ((AbstractC19678m) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19678m
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate(Object obj) {
        return ((AbstractC19678m) getReflected()).getDelegate(obj);
    }
}
