package com.gen.p172mh.webapp_extensions.unity;

import com.gen.p172mh.webapps.unity.Unity;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.gen.mh.webapp_extensions.unity.UserManager */
/* loaded from: classes4.dex */
public class UserManager extends Unity {
    Unity.Method checkSession = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UserManager.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method login = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UserManager.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            methodCallback.run(hashMap);
        }
    };
    Unity.Method getUserInfo = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UserManager.3
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put(C16398a.f51290X, false);
            methodCallback.run(hashMap);
        }
    };

    public UserManager() {
        registerMethod("checkSession", this.checkSession);
        registerMethod("login", this.login);
        registerMethod("getUserInfo", this.getUserInfo);
    }
}
