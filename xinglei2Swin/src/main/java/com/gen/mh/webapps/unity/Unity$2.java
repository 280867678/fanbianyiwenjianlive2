package com.gen.mh.webapps.unity;

import com.gen.mh.webapps.listener.JSResponseListener;
import com.gen.mh.webapps.unity.Unity.MethodCallback;

class Unity$2 implements JSResponseListener {
    final /* synthetic */ Unity this$0;
    final /* synthetic */ MethodCallback val$listener;

    Unity$2(Unity unity, MethodCallback methodCallback) {
        this.this$0 = unity;
        this.val$listener = methodCallback;
    }

    public void onResponse(Object obj) {
        MethodCallback methodCallback = this.val$listener;
        if (methodCallback != null) {
            methodCallback.run(obj);
        }
    }
}
