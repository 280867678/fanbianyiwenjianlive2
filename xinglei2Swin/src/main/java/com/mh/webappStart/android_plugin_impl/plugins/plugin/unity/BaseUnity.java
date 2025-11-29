package com.mh.webappStart.android_plugin_impl.plugins.plugin.unity;

import android.util.Log;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.internal.LinkedTreeMap;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseUnity extends Unity {
    protected final String TAG;

    public BaseUnity() {
        this.TAG = getClass().getSimpleName().length() < 15 ? getClass().getSimpleName() : getClass().getSimpleName().substring(0, 15);
    }

    public void releaseLock(MethodCallback methodCallback) {
        String str = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("call: ");
        stringBuilder.append(methodCallback);
        Log.e(str, stringBuilder.toString());
        methodCallback.run(null);
    }

    public void releaseLockWithCallBackSuccess(MethodCallback methodCallback, Map map) {
        Boolean valueOf = Boolean.valueOf(true);
        map.put("success", valueOf);
        map.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        methodCallback.run(map);
    }

    public void releaseLockWithCallBackSuccess(MethodCallback methodCallback, Object obj) {
        methodCallback.run(obj);
    }

    public void releaseLockWithCallBackFailure(MethodCallback methodCallback) {
        Map hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(false));
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
        methodCallback.run(hashMap);
    }

    public void releaseLockWithCallBack(MethodCallback methodCallback, Object... objArr) {
        responseFunctionWithCallBackGetSuccess(objArr);
        methodCallback.run(null);
    }

    public void responseFunctionCallBackSuccess(String str) {
        String str2 = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("responseFunctionCallBackSuccess: ");
        stringBuilder.append(str);
        Log.e(str2, stringBuilder.toString());
        Map hashMap = new HashMap();
        Boolean valueOf = Boolean.valueOf(true);
        hashMap.put("success", valueOf);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        event(str, null, new Object[]{hashMap});
    }

    public void responseFunctionWithCallBackGetSuccess(Object... objArr) {
        Logger.i("responsePropertyGetSuccess start ");
        Map hashMap = new HashMap();
        Boolean valueOf = Boolean.valueOf(true);
        String str = "success";
        hashMap.put(str, valueOf);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        if (objArr.length != 0) {
            if (objArr[0] instanceof List) {
                List list = (List) objArr[0];
                if (list == null || list.isEmpty()) {
                    Logger.e(this.TAG, "responsePropertyGetSuccess: nothing  invoke");
                    return;
                }
                LinkedTreeMap linkedTreeMap = (LinkedTreeMap) list.get(0);
                if (linkedTreeMap.get(str) instanceof Function) {
                    Function function = (Function) linkedTreeMap.get(str);
                    Logger.i("responsePropertyGetSuccess", function.getId());
                    function.invoke(new MethodCallback() {
                        public void run(Object obj) {
                        }
                    }, new Object[]{hashMap});
                    return;
                }
                String str2 = this.TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("responsePropertyGetSuccess: ");
                stringBuilder.append(linkedTreeMap.get(str));
                Logger.e(str2, stringBuilder.toString());
                return;
            }
        }
        ((Function) objArr[0]).invoke(new MethodCallback() {
            public void run(Object obj) {
            }
        }, new Object[]{hashMap});
    }

    @Deprecated
    public void responsePropertyGetSuccess(Map map, Object... objArr) {
        Boolean valueOf = Boolean.valueOf(true);
        String str = "success";
        map.put(str, valueOf);
        map.put(PlayRecord.FLOW_TAG_COMPLETE, valueOf);
        Function function = (Function) ((LinkedTreeMap) ((List) objArr[0]).get(0)).get(str);
        Logger.i("responsePropertyGetSuccess", function.getId());
        function.invoke(new MethodCallback() {
            public void run(Object obj) {
            }
        }, new Object[]{map});
    }

    public <T> T getParamFromJs(String str, Object... objArr) {
        return ((LinkedTreeMap) ((List) objArr[0]).get(0)).get(str);
    }
}
