package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19668i;
import kotlin.reflect.AbstractC19678m;

/* loaded from: classes.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements AbstractC19668i {
    public MutablePropertyReference1() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected AbstractC19656b computeReflected() {
        return C19570al.m10696a(this);
    }

    @Override // kotlin.jvm.p509a.AbstractC19518b
    public Object invoke(Object obj) {
        return get(obj);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.reflect.m$a] */
    @Override // kotlin.reflect.AbstractC19672k, kotlin.reflect.AbstractC19676l
    public AbstractC19678m.AbstractC19679a getGetter() {
        return ((AbstractC19668i) getReflected()).getGetter();
    }

    @Override // kotlin.reflect.AbstractC19664g, kotlin.reflect.AbstractC19666h
    public AbstractC19668i.AbstractC19669a getSetter() {
        return ((AbstractC19668i) getReflected()).getSetter();
    }

    @Override // kotlin.reflect.AbstractC19678m
    @AbstractC19148ah(m14484a = "1.1")
    public Object getDelegate(Object obj) {
        return ((AbstractC19668i) getReflected()).getDelegate(obj);
    }
}
