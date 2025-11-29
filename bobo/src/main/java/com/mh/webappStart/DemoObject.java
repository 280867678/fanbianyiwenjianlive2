package com.mh.webappStart;

import android.support.v4.app.NotificationCompat;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import java.util.List;

public class DemoObject extends Unity {
    Unity.Method testMethod = new Unity.Method() {
        /* class com.mh.webappStart.DemoObject.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            Function function = (Function) ((List) objArr[0]).get(0);
            Logger.i("testMethod", function.getId());
            function.invoke(new Unity.MethodCallback() {
                /* class com.mh.webappStart.DemoObject.AnonymousClass1.AnonymousClass1 */

                @Override // com.gen.mh.webapps.unity.Unity.MethodCallback
                public void run(Object obj) {
                    Logger.i("run response", obj);
                }
            }, "test");
            DemoObject.this.event("event", null, "test");
            methodCallback.run(new Unity.Method<String>() {
                /* class com.mh.webappStart.DemoObject.AnonymousClass1.AnonymousClass2 */

                @Override // com.gen.mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback<String> methodCallback, Object... objArr) {
                    Logger.i(NotificationCompat.CATEGORY_CALL, objArr.toString());
                    if (methodCallback != null) {
                        methodCallback.run(null);
                    }
                }
            });
        }
    };

    public DemoObject() {
        registerMethod("test", this.testMethod);
    }
}
