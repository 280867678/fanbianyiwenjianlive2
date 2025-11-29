package com.p262mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.util.Log;
import com.gen.p172mh.webapps.unity.Function;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.google.gson.internal.LinkedTreeMap;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity */
/* loaded from: classes4.dex */
public class BaseUnity extends Unity {
    protected final String TAG;

    public BaseUnity() {
        this.TAG = getClass().getSimpleName().length() < 15 ? getClass().getSimpleName() : getClass().getSimpleName().substring(0, 15);
    }

    public void releaseLock(Unity.MethodCallback methodCallback) {
        String str = this.TAG;
        Log.e(str, "call: " + methodCallback);
        methodCallback.run(null);
    }

    public void releaseLockWithCallBackSuccess(Unity.MethodCallback methodCallback, Map map) {
        map.put(C16398a.f51290X, true);
        map.put("complete", true);
        methodCallback.run(map);
    }

    public void releaseLockWithCallBackSuccess(Unity.MethodCallback methodCallback, Object obj) {
        methodCallback.run(obj);
    }

    public void releaseLockWithCallBackFailure(Unity.MethodCallback methodCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("complete", true);
        methodCallback.run(hashMap);
    }

    public void releaseLockWithCallBack(Unity.MethodCallback methodCallback, Object... objArr) {
        responseFunctionWithCallBackGetSuccess(objArr);
        methodCallback.run(null);
    }

    public void responseFunctionCallBackSuccess(String str) {
        String str2 = this.TAG;
        Log.e(str2, "responseFunctionCallBackSuccess: " + str);
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        event(str, null, hashMap);
    }

    public void responseFunctionWithCallBackGetSuccess(Object... objArr) {
        Logger.m51441i("responsePropertyGetSuccess start ");
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        if (objArr.length == 0 || !(objArr[0] instanceof List)) {
            ((Function) objArr[0]).invoke(new Unity.MethodCallback() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity.1
                @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                public void run(Object obj) {
                }
            }, hashMap);
            return;
        }
        List list = (List) objArr[0];
        if (list == null || list.isEmpty()) {
            Logger.m51442e(this.TAG, "responsePropertyGetSuccess: nothing  invoke");
            return;
        }
        LinkedTreeMap linkedTreeMap = (LinkedTreeMap) list.get(0);
        if (linkedTreeMap.get(C16398a.f51290X) instanceof Function) {
            Function function = (Function) linkedTreeMap.get(C16398a.f51290X);
            Logger.m51440i("responsePropertyGetSuccess", function.getId());
            function.invoke(new Unity.MethodCallback() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity.2
                @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                public void run(Object obj) {
                }
            }, hashMap);
            return;
        }
        String str = this.TAG;
        Logger.m51442e(str, "responsePropertyGetSuccess: " + linkedTreeMap.get(C16398a.f51290X));
    }

    @Deprecated
    public void responsePropertyGetSuccess(Map map, Object... objArr) {
        map.put(C16398a.f51290X, true);
        map.put("complete", true);
        Function function = (Function) ((LinkedTreeMap) ((List) objArr[0]).get(0)).get(C16398a.f51290X);
        Logger.m51440i("responsePropertyGetSuccess", function.getId());
        function.invoke(new Unity.MethodCallback() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin.unity.BaseUnity.3
            @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
            public void run(Object obj) {
            }
        }, map);
    }

    public <T> T getParamFromJs(String str, Object... objArr) {
        return (T) ((LinkedTreeMap) ((List) objArr[0]).get(0)).get(str);
    }
}
