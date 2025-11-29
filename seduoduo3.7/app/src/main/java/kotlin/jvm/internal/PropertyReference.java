package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public abstract class PropertyReference extends CallableReference implements KProperty {
    public PropertyReference() {
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return mo3914h().equals(propertyReference.mo3914h()) && getName().equals(propertyReference.getName()) && mo3946j().equals(propertyReference.mo3946j()) && Intrinsics.m3933a(m3947g(), propertyReference.m3947g());
        } else if (obj instanceof KProperty) {
            return obj.equals(m3948e());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return (((mo3914h().hashCode() * 31) + getName().hashCode()) * 31) + mo3946j().hashCode();
    }

    @Override // kotlin.jvm.internal.CallableReference
    /* renamed from: i */
    public KProperty mo3912i() {
        return (KProperty) super.mo3912i();
    }

    public String toString() {
        KCallable e = m3948e();
        if (e != this) {
            return e.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    public PropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
    }
}
