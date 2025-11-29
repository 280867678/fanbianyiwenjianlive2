package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;

public class MethodFunction extends Function {
    Method method;

    public <T> MethodFunction(Method<T> method) {
        this.method = method;
        registerMethod("invoke", method);
    }

    public void invoke(MethodCallback methodCallback, Object... objArr) {
        this.method.call(methodCallback, objArr);
    }
}
