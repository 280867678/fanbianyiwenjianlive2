package net.vidageek.mirror.list;

import java.lang.reflect.Method;
import net.vidageek.mirror.list.dsl.Matcher;

public final class EqualMethodRemover implements Matcher<Method> {
    private final Method method;

    public EqualMethodRemover(Method method2) {
        this.method = method2;
    }

    public boolean accepts(Method method2) {
        return !sameMethodName(method2) && !sameArgs(method2);
    }

    private boolean sameArgs(Method method2) {
        if (method2.getParameterTypes().length != this.method.getParameterTypes().length) {
            return false;
        }
        int i = 0;
        for (Class<?> cls : this.method.getParameterTypes()) {
            if (method2.getParameterTypes()[i] != cls) {
                return false;
            }
            i++;
        }
        return true;
    }

    private boolean sameMethodName(Method method2) {
        return method2.getName().equals(this.method);
    }
}
