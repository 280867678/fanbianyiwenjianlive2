package com.gen.p060mh.webapps.unity;

import com.gen.p060mh.webapps.unity.Unity;

/* renamed from: com.gen.mh.webapps.unity.MethodFunction */
public class MethodFunction extends Function {
    Unity.Method method;

    public <T> MethodFunction(Unity.Method<T> method2) {
        this.method = method2;
        registerMethod("invoke", method2);
    }

    @Override // com.gen.p060mh.webapps.unity.Function
    public void invoke(Unity.MethodCallback methodCallback, Object... objArr) {
        this.method.call(methodCallback, objArr);
    }
}
