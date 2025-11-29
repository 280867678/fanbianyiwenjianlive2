package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.unity.Unity.MethodCallback;

public class Function extends Unity {
    public void invoke(MethodCallback methodCallback, Object... objArr) {
        event("invoke", methodCallback, objArr);
    }
}
