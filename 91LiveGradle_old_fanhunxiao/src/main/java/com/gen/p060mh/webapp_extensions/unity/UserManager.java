package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapps.unity.Unity;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapp_extensions.unity.UserManager */
public class UserManager extends Unity {
    Unity.Method checkSession = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.UserManager.C16051 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method getUserInfo = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.UserManager.C16073 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("success", false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method login = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.UserManager.C16062 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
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
