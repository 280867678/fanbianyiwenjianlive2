package kotlin.jvm.internal;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC19148ah;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.AbstractC19656b;
import kotlin.reflect.AbstractC19661e;
import kotlin.reflect.AbstractC19682o;
import kotlin.reflect.AbstractC19684p;
import kotlin.reflect.KParameter;
import kotlin.reflect.KVisibility;

/* loaded from: classes.dex */
public abstract class CallableReference implements Serializable, AbstractC19656b {
    @AbstractC19148ah(m14484a = "1.1")
    public static final Object NO_RECEIVER = NoReceiver.f60085a;

    /* renamed from: a */
    private transient AbstractC19656b f60084a;
    @AbstractC19148ah(m14484a = "1.1")
    protected final Object receiver;

    protected abstract AbstractC19656b computeReflected();

    @AbstractC19148ah(m14484a = "1.2")
    /* loaded from: classes.dex */
    private static class NoReceiver implements Serializable {

        /* renamed from: a */
        private static final NoReceiver f60085a = new NoReceiver();

        private NoReceiver() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f60085a;
        }
    }

    public CallableReference() {
        this(NO_RECEIVER);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC19148ah(m14484a = "1.1")
    public CallableReference(Object obj) {
        this.receiver = obj;
    }

    @AbstractC19148ah(m14484a = "1.1")
    public Object getBoundReceiver() {
        return this.receiver;
    }

    @AbstractC19148ah(m14484a = "1.1")
    public AbstractC19656b compute() {
        AbstractC19656b bVar = this.f60084a;
        if (bVar != null) {
            return bVar;
        }
        AbstractC19656b computeReflected = computeReflected();
        this.f60084a = computeReflected;
        return computeReflected;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC19148ah(m14484a = "1.1")
    public AbstractC19656b getReflected() {
        AbstractC19656b compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    public AbstractC19661e getOwner() {
        throw new AbstractMethodError();
    }

    @Override // kotlin.reflect.AbstractC19656b
    public String getName() {
        throw new AbstractMethodError();
    }

    public String getSignature() {
        throw new AbstractMethodError();
    }

    @Override // kotlin.reflect.AbstractC19656b
    public List<KParameter> getParameters() {
        return getReflected().getParameters();
    }

    @Override // kotlin.reflect.AbstractC19656b
    public AbstractC19682o getReturnType() {
        return getReflected().getReturnType();
    }

    @Override // kotlin.reflect.AbstractC19655a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public List<AbstractC19684p> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.AbstractC19656b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // kotlin.reflect.AbstractC19656b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.1")
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.AbstractC19656b
    @AbstractC19148ah(m14484a = "1.3")
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }
}
