package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import java.util.HashMap;

public class UserManager extends Unity {
    Method checkSession = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new HashMap();
            objArr.put("success", Boolean.valueOf(false));
            methodCallback.run(objArr);
        }
    };
    Method getUserInfo = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new HashMap();
            objArr.put("success", Boolean.valueOf(false));
            methodCallback.run(objArr);
        }
    };
    Method login = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new HashMap();
            objArr.put("success", Boolean.valueOf(false));
            methodCallback.run(objArr);
        }
    };

    public UserManager() {
        registerMethod("checkSession", this.checkSession);
        registerMethod("login", this.login);
        registerMethod("getUserInfo", this.getUserInfo);
    }
}
