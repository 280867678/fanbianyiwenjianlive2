package com.mh.webappStart;

import androidx.core.app.NotificationCompat;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import java.util.List;

public class DemoObject extends Unity {
    Method testMethod = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i(objArr.toString());
            Function function = (Function) ((List) objArr[0]).get(0);
            Logger.i("testMethod", function.getId());
            MethodCallback anonymousClass1 = new MethodCallback() {
                public void run(Object obj) {
                    Logger.i("run response", obj);
                }
            };
            Object[] objArr2 = new Object[1];
            objArr2[0] = "test";
            function.invoke(anonymousClass1, objArr2);
            DemoObject.this.event(NotificationCompat.CATEGORY_EVENT, null, new Object[]{"test"});
            methodCallback.run(new Method<String>() {
                public void call(MethodCallback<String> methodCallback, Object... objArr) {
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
