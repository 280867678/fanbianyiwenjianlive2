package com.google.gson.internal;

import java.lang.reflect.Method;

class UnsafeAllocator$3 extends UnsafeAllocator {
    final /* synthetic */ Method val$newInstance;

    UnsafeAllocator$3(Method method) {
        this.val$newInstance = method;
    }

    public <T> T newInstance(Class<T> cls) throws Exception {
        UnsafeAllocator.assertInstantiable(cls);
        return this.val$newInstance.invoke(null, new Object[]{cls, Object.class});
    }
}
