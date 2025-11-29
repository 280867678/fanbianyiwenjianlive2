package com.slzhibo.library.ui.view.widget.svga.wire;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

final class RuntimeEnumAdapter<E extends WireEnum> extends EnumAdapter<E> {
    private Method fromValueMethod;
    private final Class<E> type;

    RuntimeEnumAdapter(Class<E> cls) {
        super(cls);
        this.type = cls;
    }

    private Method getFromValueMethod() {
        Method method = this.fromValueMethod;
        if (method != null) {
            return method;
        }
        try {
            method = this.type.getMethod("fromValue", new Class[]{Integer.TYPE});
            this.fromValueMethod = method;
            return method;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    protected E fromValue(int i) {
        try {
            return (WireEnum) getFromValueMethod().invoke(null, new Object[]{Integer.valueOf(i)});
        } catch (IllegalAccessException e) {
            i = e;
            throw new AssertionError(i);
        } catch (InvocationTargetException e2) {
            i = e2;
            throw new AssertionError(i);
        }
    }

    public boolean equals(Object obj) {
        return ((obj instanceof RuntimeEnumAdapter) && ((RuntimeEnumAdapter) obj).type == this.type) ? true : null;
    }

    public int hashCode() {
        return this.type.hashCode();
    }
}
