package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.AdManager */
public class AdManager extends Unity {
    Unity.Method click = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.AdManager.C15302 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            Logger.m1712i("Clicked Ad ", ((List) objArr[0]).get(0));
            methodCallback.run(null);
        }
    };
    Unity.Method getAd = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.AdManager.C15291 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("width", 300);
            hashMap.put("height", 90);
            hashMap.put("type", "blank");
            methodCallback.run(hashMap);
        }
    };

    public AdManager() {
        registerMethod("getAd", this.getAd);
        registerMethod("click", this.click);
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void onInitialize(Object obj) {
        super.onInitialize(obj);
    }
}
