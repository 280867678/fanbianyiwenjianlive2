package kotlin.jvm.internal;

import kotlin.reflect.AbstractC19661e;

/* loaded from: classes.dex */
public class MutablePropertyReference1Impl extends MutablePropertyReference1 {
    private final String name;
    private final AbstractC19661e owner;
    private final String signature;

    public MutablePropertyReference1Impl(AbstractC19661e eVar, String str, String str2) {
        this.owner = eVar;
        this.name = str;
        this.signature = str2;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public AbstractC19661e getOwner() {
        return this.owner;
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.AbstractC19656b
    public String getName() {
        return this.name;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.AbstractC19678m
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    @Override // kotlin.reflect.AbstractC19668i
    public void set(Object obj, Object obj2) {
        getSetter().call(obj, obj2);
    }
}
