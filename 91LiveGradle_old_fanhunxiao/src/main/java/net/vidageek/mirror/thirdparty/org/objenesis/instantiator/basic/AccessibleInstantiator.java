package net.vidageek.mirror.thirdparty.org.objenesis.instantiator.basic;

import java.lang.reflect.Constructor;

public class AccessibleInstantiator extends ConstructorInstantiator {
    public AccessibleInstantiator(Class cls) {
        super(cls);
        Constructor constructor = this.constructor;
        if (constructor != null) {
            constructor.setAccessible(true);
        }
    }
}
