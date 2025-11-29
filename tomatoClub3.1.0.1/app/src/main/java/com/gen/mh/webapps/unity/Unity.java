package com.gen.mh.webapps.unity;

import android.support.v4.app.NotificationCompat;
import com.gen.mh.webapps.WebViewFragment;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class Unity {
    protected String mId;
    Map<String, Method> methodHandlers = new HashMap();
    WebViewFragment webViewFragment;

    /* loaded from: classes.dex */
    public interface Method<T> {
        void call(MethodCallback<T> methodCallback, Object... objArr);
    }

    /* loaded from: classes.dex */
    public interface MethodCallback<T> {
        void run(T t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements MethodCallback {
        final /* synthetic */ MethodCallback a;

        a(Unity unity, MethodCallback methodCallback) {
            this.a = methodCallback;
        }

        @Override // com.gen.mh.webapps.unity.Unity.MethodCallback
        public void run(Object obj) {
            MethodCallback methodCallback = this.a;
            if (methodCallback != null) {
                methodCallback.run(obj);
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements WebViewFragment.JSResponseListener {
        final /* synthetic */ MethodCallback a;

        b(Unity unity, MethodCallback methodCallback) {
            this.a = methodCallback;
        }

        @Override // com.gen.mh.webapps.WebViewFragment.JSResponseListener
        public void onResponse(Object obj) {
            MethodCallback methodCallback = this.a;
            if (methodCallback != null) {
                methodCallback.run(obj);
            }
        }
    }

    public Unity() {
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        int i = com.gen.mh.webapps.unity.a.g;
        com.gen.mh.webapps.unity.a.g = i + 1;
        sb.append(i);
        setId(sb.toString());
    }

    public void event(String str, MethodCallback methodCallback, Object... objArr) {
        if (this.mId != null && this.webViewFragment != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("type", str);
            hashMap.put("instance", Boolean.valueOf(getId().startsWith("#")));
            hashMap.put("key", getId());
            hashMap.put("params", objArr);
            this.webViewFragment.execute("unity.event", hashMap, new b(this, methodCallback));
        }
    }

    public String getId() {
        return this.mId;
    }

    public Object getMethods() {
        return this.methodHandlers.keySet().toArray();
    }

    public WebViewFragment getWebViewFragment() {
        return this.webViewFragment;
    }

    public void invokeAction(String str, MethodCallback methodCallback, Object... objArr) {
        if (this.methodHandlers.containsKey(str)) {
            this.methodHandlers.get(str).call(new a(this, methodCallback), objArr);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("success", false);
        hashMap.put(NotificationCompat.CATEGORY_MESSAGE, "no method find");
        if (methodCallback != null) {
            methodCallback.run(hashMap);
        }
    }

    public void onDestroy() {
    }

    public void onInitialize(Object obj) {
    }

    public void registerMethod(String str, Method method) {
        if (method != null) {
            this.methodHandlers.put(str, method);
        }
    }

    public void setId(String str) {
        this.mId = str;
    }

    public void setWebViewFragment(WebViewFragment webViewFragment) {
        if (webViewFragment != null) {
            this.webViewFragment = webViewFragment;
        }
    }
}
