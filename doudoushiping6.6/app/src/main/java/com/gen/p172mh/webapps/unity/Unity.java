package com.gen.p172mh.webapps.unity;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.listener.JSResponseListener;
import com.gen.p172mh.webapps.utils.Logger;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.unity.Unity */
/* loaded from: classes4.dex */
public abstract class Unity {
    Plugin.AbstractC5680a executor;
    protected String mId;
    Map<String, Method> methodHandlers = new HashMap();
    IWebFragmentController webViewFragment;

    /* renamed from: com.gen.mh.webapps.unity.Unity$Method */
    /* loaded from: classes4.dex */
    public interface Method<T> {
        void call(MethodCallback<T> methodCallback, Object... objArr);
    }

    /* renamed from: com.gen.mh.webapps.unity.Unity$MethodCallback */
    /* loaded from: classes4.dex */
    public interface MethodCallback<T> {
        void run(T t);
    }

    @Deprecated
    public void onDestroy() {
    }

    public void onInitialize(Object obj) {
    }

    public void setExecutor(Plugin.AbstractC5680a aVar) {
        this.executor = aVar;
    }

    public Plugin.AbstractC5680a getExecutor() {
        return this.executor;
    }

    public Unity() {
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        int i = C5815a.f16849g;
        C5815a.f16849g = i + 1;
        sb.append(i);
        setId(sb.toString());
    }

    public void setId(String str) {
        this.mId = str;
    }

    public String getId() {
        return this.mId;
    }

    public Object getMethods() {
        return this.methodHandlers.keySet().toArray();
    }

    public void registerMethod(String str, Method method) {
        if (method != null) {
            this.methodHandlers.put(str, method);
        }
    }

    public IWebFragmentController getWebViewFragment() {
        return this.webViewFragment;
    }

    public void setWebViewFragment(IWebFragmentController iWebFragmentController) {
        if (iWebFragmentController != null) {
            this.webViewFragment = iWebFragmentController;
        }
    }

    public void onReady() {
        Logger.m51440i("onReady", "onReady");
    }

    public void onShow() {
        Logger.m51440i("Unity", "onShow");
    }

    public void onHide() {
        Logger.m51440i("Unity", "onHide");
    }

    public void unload() {
        Logger.m51440i("Unity", "unload");
    }

    public void invokeAction(String str, final MethodCallback methodCallback, Object... objArr) {
        if (this.methodHandlers.containsKey(str)) {
            this.methodHandlers.get(str).call(new MethodCallback() { // from class: com.gen.mh.webapps.unity.Unity.1
                @Override // com.gen.p172mh.webapps.unity.Unity.MethodCallback
                public void run(Object obj) {
                    MethodCallback methodCallback2 = methodCallback;
                    if (methodCallback2 != null) {
                        methodCallback2.run(obj);
                    }
                }
            }, objArr);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("msg", "no method find");
        if (methodCallback != null) {
            methodCallback.run(hashMap);
        }
    }

    public void event(String str, final MethodCallback methodCallback, Object... objArr) {
        if (this.mId != null && this.webViewFragment != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", str);
            hashMap.put("instance", Boolean.valueOf(getId().startsWith("#")));
            hashMap.put(TransferTable.f7663g, getId());
            hashMap.put("params", objArr);
            this.executor.executeEvent("unity.event", hashMap, new JSResponseListener() { // from class: com.gen.mh.webapps.unity.Unity.2
                @Override // com.gen.p172mh.webapps.listener.JSResponseListener
                public void onResponse(Object obj) {
                    MethodCallback methodCallback2 = methodCallback;
                    if (methodCallback2 != null) {
                        methodCallback2.run(obj);
                    }
                }
            });
        }
    }
}
