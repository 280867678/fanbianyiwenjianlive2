package net.vidageek.mirror.provider.experimental.sun15;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.vidageek.mirror.dsl.Mirror;
import net.vidageek.mirror.exception.ReflectionProviderException;
import net.vidageek.mirror.provider.FieldReflectionProvider;
import net.vidageek.mirror.provider.java.DefaultMirrorReflectionProvider;
import sun.misc.Unsafe;
import sun.reflect.FieldAccessor;
import sun.reflect.MethodAccessor;
import sun.reflect.ReflectionFactory;

public final class Sun15FieldReflectionProvider implements FieldReflectionProvider {
    private static final MethodAccessor fieldAccessorAcquirer;
    private static final long fieldAccessorFieldOffset;
    private static final Object[] objectArray = {true};
    private static final Unsafe unsafe;
    private final FieldAccessor accessor;
    private final Class<?> clazz;
    private final Field field;
    private final Object target;

    static {
        Mirror mirror = new Mirror(new DefaultMirrorReflectionProvider());
        Field field2 = mirror.mo56184on(Field.class).reflect().field("overrideFieldAccessor");
        Method withArgs = mirror.mo56184on(Field.class).reflect().method("acquireFieldAccessor").withArgs(Boolean.TYPE);
        unsafe = (Unsafe) mirror.mo56184on(Unsafe.class).get().field("theUnsafe");
        fieldAccessorFieldOffset = unsafe.objectFieldOffset(field2);
        fieldAccessorAcquirer = ReflectionFactory.getReflectionFactory().newMethodAccessor(withArgs);
    }

    public Sun15FieldReflectionProvider(Object obj, Class<?> cls, Field field2) {
        this.target = obj;
        this.clazz = cls;
        this.field = field2;
        FieldAccessor fieldAccessor = (FieldAccessor) unsafe.getObject(field2, fieldAccessorFieldOffset);
        if (fieldAccessor == null) {
            try {
                fieldAccessorAcquirer.invoke(field2, objectArray);
                fieldAccessor = (FieldAccessor) unsafe.getObject(field2, fieldAccessorFieldOffset);
            } catch (IllegalArgumentException e) {
                throw new ReflectionProviderException("Could not acquire FieldAccessor.", e);
            } catch (InvocationTargetException e2) {
                throw new ReflectionProviderException("Could not acquire FieldAccessor.", e2);
            }
        }
        this.accessor = fieldAccessor;
    }

    @Override // net.vidageek.mirror.provider.FieldReflectionProvider
    public Object getValue() {
        return this.accessor.get(this.target);
    }

    @Override // net.vidageek.mirror.provider.FieldReflectionProvider
    public void setValue(Object obj) {
        try {
            this.accessor.set(this.target, obj);
        } catch (IllegalArgumentException unused) {
            throw new ReflectionProviderException("could not set value " + obj + " on field " + this.field.getName() + " of class " + this.clazz.getName());
        } catch (IllegalAccessException unused2) {
            throw new ReflectionProviderException("could not set value " + obj + " on field " + this.field.getName() + " of class " + this.clazz.getName());
        }
    }

    @Override // net.vidageek.mirror.provider.ReflectionElementReflectionProvider
    public void setAccessible() {
        this.field.setAccessible(true);
    }
}
