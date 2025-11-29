package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19672k;

/* loaded from: classes.dex */
public abstract class PropertyReference extends CallableReference implements AbstractC19672k {
    public PropertyReference() {
    }

    @AbstractC19148ah(m14484a = "1.1")
    public PropertyReference(Object obj) {
        super(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    @AbstractC19148ah(m14484a = "1.1")
    public AbstractC19672k getReflected() {
        return (AbstractC19672k) super.getReflected();
    }

    @Override // kotlin.reflect.AbstractC19672k
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    @Override // kotlin.reflect.AbstractC19672k
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isConst() {
        return getReflected().isConst();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return getOwner().equals(propertyReference.getOwner()) && getName().equals(propertyReference.getName()) && getSignature().equals(propertyReference.getSignature()) && C19563ae.m10758a(getBoundReceiver(), propertyReference.getBoundReceiver());
        } else if (obj instanceof AbstractC19672k) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        AbstractC19656b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
