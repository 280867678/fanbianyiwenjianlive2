package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.unity.Unity;

/* loaded from: classes7.dex */
public class MethodFunction extends Function {
    Unity.Method method;

    public <T> MethodFunction(Unity.Method<T> method) {
        this.method = method;
        registerMethod("invoke", method);
    }

    @Override // com.gen.mh.webapps.unity.Function
    public void invoke(Unity.MethodCallback methodCallback, Object... objArr) {
        this.method.call(methodCallback, objArr);
    }
}
