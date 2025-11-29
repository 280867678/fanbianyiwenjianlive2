package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.unity.Unity.MethodCallback;

class Unity$1 implements MethodCallback {
    final /* synthetic */ Unity this$0;
    final /* synthetic */ MethodCallback val$cb;

    Unity$1(Unity unity, MethodCallback methodCallback) {
        this.this$0 = unity;
        this.val$cb = methodCallback;
    }

    public void run(Object obj) {
        MethodCallback methodCallback = this.val$cb;
        if (methodCallback != null) {
            methodCallback.run(obj);
        }
    }
}
