package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19666h;
import kotlin.reflect.AbstractC19676l;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements AbstractC19666h {
    public MutablePropertyReference0() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10697a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19517a
    public Object invoke() {
        return get();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.l$a] */
    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19676l.AbstractC19677a getGetter() {
        return ((AbstractC19666h) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19664g, kotlin.reflect.AbstractC19666h
    public AbstractC19666h.AbstractC19667a getSetter() {
        return ((AbstractC19666h) getReflected()).getSetter();
    }

    @Override // kotlin.reflect.AbstractC19676l
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate() {
        return ((AbstractC19666h) getReflected()).getDelegate();
    }
}
