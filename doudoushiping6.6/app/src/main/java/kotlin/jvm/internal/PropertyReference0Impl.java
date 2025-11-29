package kotlin.jvm.internal;

import kotlin.reflect.AbstractC19661e;

/* loaded from: classes.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    private final String name;
    private final AbstractC19661e owner;
    private final String signature;

    public PropertyReference0Impl(AbstractC19661e eVar, String str, String str2) {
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

    @Override // kotlin.reflect.AbstractC19676l
    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
