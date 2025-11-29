package net.vidageek.mirror.invoke;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import net.vidageek.mirror.invoke.dsl.MethodHandler;
import net.vidageek.mirror.provider.MethodReflectionProvider;
import net.vidageek.mirror.provider.ReflectionProvider;

public final class MethodHandlerByMethod implements MethodHandler {
    private final Class<?> clazz;
    private final Method method;
    private final ReflectionProvider provider;
    private final Object target;

    public MethodHandlerByMethod(ReflectionProvider reflectionProvider, Object obj, Class<?> cls, Method method2) {
        if (cls == null) {
            throw new IllegalArgumentException("clazz cannot be null");
        } else if (method2 == null) {
            throw new IllegalArgumentException("method cannot be null");
        } else if (method2.getDeclaringClass().isAssignableFrom(cls)) {
            this.provider = reflectionProvider;
            this.target = obj;
            this.clazz = cls;
            this.method = method2;
        } else {
            throw new IllegalArgumentException("method " + method2 + " cannot be invoked on clazz " + cls.getName());
        }
    }

    @Override // net.vidageek.mirror.invoke.dsl.MethodHandler
    public Object withArgs(Object... objArr) {
        if (this.target != null || Modifier.isStatic(this.method.getModifiers())) {
            MethodReflectionProvider methodReflectionProvider = this.provider.getMethodReflectionProvider(this.target, this.clazz, this.method);
            methodReflectionProvider.setAccessible();
            return methodReflectionProvider.invoke(objArr);
        }
        throw new IllegalStateException("attempt to call instance method " + this.method.getName() + " on class " + this.clazz.getName());
    }

    @Override // net.vidageek.mirror.invoke.dsl.MethodHandler
    public Object withoutArgs() {
        return withArgs(new Object[0]);
    }
}
