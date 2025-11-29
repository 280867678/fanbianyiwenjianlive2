package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import java.util.HashMap;
import java.util.List;

public class AdManager extends Unity {
    Method click = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            Logger.i("Clicked Ad ", ((List) objArr[0]).get(0));
            methodCallback.run(null);
        }
    };
    Method getAd = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            objArr = new HashMap();
            objArr.put("width", Integer.valueOf(300));
            objArr.put("height", Integer.valueOf(90));
            objArr.put("type", "blank");
            methodCallback.run(objArr);
        }
    };

    public AdManager() {
        registerMethod("getAd", this.getAd);
        registerMethod("click", this.click);
    }

    public void onInitialize(Object obj) {
        super.onInitialize(obj);
    }
}
