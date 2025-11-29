package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19676l;

/* loaded from: classes.dex */
public abstract class PropertyReference0 extends PropertyReference implements AbstractC19676l {
    public PropertyReference0() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10694a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    public Object invoke() {
        return get();
    }

    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19676l.AbstractC19677a getGetter() {
        return ((AbstractC19676l) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19676l
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate() {
        return ((AbstractC19676l) getReflected()).getDelegate();
    }
}
