package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.unity.Unity;

public class MethodFunction extends Function {
    Unity.Method method;

    public <T> MethodFunction(Unity.Method<T> method2) {
        this.method = method2;
        registerMethod("invoke", method2);
    }

    @Override // com.gen.mh.webapps.unity.Function
    public void invoke(Unity.MethodCallback methodCallback, Object... objArr) {
        this.method.call(methodCallback, objArr);
    }
}
