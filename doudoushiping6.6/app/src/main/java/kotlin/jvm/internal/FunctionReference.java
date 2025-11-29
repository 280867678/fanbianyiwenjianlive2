package kotlin.jvm.internal;

import kotlin.AbstractC19148ah;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19662f;

/* loaded from: classes.dex */
public class FunctionReference extends CallableReference implements AbstractC19559aa, AbstractC19662f {
    private final int arity;

    public FunctionReference(int i) {
        this.arity = i;
    }

    @AbstractC19148ah(m14484a = "1.1")
    public FunctionReference(int i, Object obj) {
        super(obj);
        this.arity = i;
    }

    @Override // kotlin.jvm.internal.AbstractC19559aa
    public int getArity() {
        return this.arity;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    @AbstractC19148ah(m14484a = "1.1")
    public AbstractC19662f getReflected() {
        return (AbstractC19662f) super.getReflected();
    }

    @Override // kotlin.jvm.internal.CallableReference
    @AbstractC19148ah(m14484a = "1.1")
    protected AbstractC19656b computeReflected() {
        return C19570al.m10699a(this);
    }

    @Override // kotlin.reflect.AbstractC19662f
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // kotlin.reflect.AbstractC19662f
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // kotlin.reflect.AbstractC19662f
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.reflect.AbstractC19662f
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            if (getOwner() != null ? getOwner().equals(functionReference.getOwner()) : functionReference.getOwner() == null) {
                if (getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && C19563ae.m10758a(getBoundReceiver(), functionReference.getBoundReceiver())) {
                    return true;
                }
            }
            return false;
        } else if (obj instanceof AbstractC19662f) {
            return obj.equals(compute());
        } else {
            return false;
        }
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    public String toString() {
        AbstractC19656b compute = compute();
        if (compute != this) {
            return compute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
