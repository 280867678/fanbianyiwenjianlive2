package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapps.unity.Unity;
import java.util.HashMap;

public class UserManager extends Unity {
    Unity.Method checkSession = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UserManager.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method getUserInfo = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UserManager.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method login = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UserManager.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            methodCallback.run(hashMap);
        }
    };

    public UserManager() {
        registerMethod("checkSession", this.checkSession);
        registerMethod("login", this.login);
        registerMethod("getUserInfo", this.getUserInfo);
    }
}
