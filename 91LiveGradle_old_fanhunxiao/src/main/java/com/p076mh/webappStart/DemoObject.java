package com.p076mh.webappStart;

import android.support.p002v4.app.NotificationCompat;
import com.gen.p060mh.webapps.unity.Function;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.List;

/* renamed from: com.mh.webappStart.DemoObject */
public class DemoObject extends Unity {
    Unity.Method testMethod = new Unity.Method() {
        /* class com.p076mh.webappStart.DemoObject.C22121 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1711i(objArr.toString());
            Function function = (Function) ((List) objArr[0]).get(0);
            Logger.m1712i("testMethod", function.getId());
            function.invoke(new Unity.MethodCallback(this) {
                /* class com.p076mh.webappStart.DemoObject.C22121.C22131 */

                @Override // com.gen.p060mh.webapps.unity.Unity.MethodCallback
                public void run(Object obj) {
                    Logger.m1712i("run response", obj);
                }
            }, "test");
            DemoObject.this.event(NotificationCompat.CATEGORY_EVENT, null, "test");
            methodCallback.run(new Unity.Method<String>(this) {
                /* class com.p076mh.webappStart.DemoObject.C22121.C22142 */

                @Override // com.gen.p060mh.webapps.unity.Unity.Method
                public void call(Unity.MethodCallback<String> methodCallback, Object... objArr) {
                    Logger.m1712i(NotificationCompat.CATEGORY_CALL, objArr.toString());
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
