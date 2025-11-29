package com.gen.p172mh.webapps.server.worker;

import android.support.p019v4.app.NotificationCompat;
import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.JavaVoidCallback;
import com.eclipsesource.p157v8.Releasable;
import com.eclipsesource.p157v8.V8Array;
import com.eclipsesource.p157v8.V8Object;
import com.eclipsesource.p157v8.V8Value;
import com.eclipsesource.p157v8.utils.V8ObjectUtils;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.server.C5792c;
import com.gen.p172mh.webapps.server.p181a.AbstractC5775a;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.ResourcesLoader;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.server.worker.Worker */
/* loaded from: classes4.dex */
public class Worker extends AbstractC5775a implements Plugin.AbstractC5680a {

    /* renamed from: com.gen.mh.webapps.server.worker.Worker$MessageCallBack */
    /* loaded from: classes4.dex */
    public interface MessageCallBack {
        void onMessage(Map map);
    }

    public void afterExecute(File file) {
    }

    public void onReady(C4580V8 v8) {
    }

    public Worker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void beforeExecute(File file) {
        String str = "http://" + ResourcesLoader.WORK_HOST + file.getAbsolutePath().replace(this.webViewFragment.getWorkPath(), "");
        Logger.m51440i("beforeExecute", str);
        this.runtime.executeScript("var scriptSrc ='" + str + "'");
        initDefault();
    }

    @Override // com.gen.p172mh.webapps.server.p181a.AbstractC5775a, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.Worker.1
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > 0) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("type", C17720u.f56325aw);
                    V8Object object = v8Array.getObject(0);
                    hashMap.put("data", V8ObjectUtils.toMap(object));
                    object.close();
                    Worker.this.webViewFragment.executeEvent(Worker.this.handleKey, hashMap, null);
                }
            }
        }, "postMessage");
        this.runtime.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.Worker.2
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() == 3) {
                    Logger.m51441i("loadScript " + v8Array.getString(0));
                    String string = v8Array.getString(0);
                    C5792c cVar = Worker.this.handler;
                    V8Object b = cVar.m51464b("(function(module, exports, require){\n  \n" + Worker.this.loadDataFromUrl(string) + "\n}) ", string, 0);
                    V8Array v8Array2 = new V8Array(Worker.this.runtime);
                    V8Object object = v8Array.getObject(1);
                    V8Object object2 = v8Array.getObject(2);
                    V8Object object3 = object.getObject("exports");
                    v8Array2.push((V8Value) Worker.this.runtime).push((V8Value) object).push((V8Value) object3).push((V8Value) object2);
                    b.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object3.close();
                    object2.close();
                    object.close();
                    v8Array2.close();
                    b.close();
                    v8Array.close();
                }
            }
        }, "loadScript");
        this.runtime.registerJavaMethod(new JavaVoidCallback() { // from class: com.gen.mh.webapps.server.worker.Worker.3
            @Override // com.eclipsesource.p157v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                String str;
                if (v8Array.length() == 3) {
                    Logger.m51441i("loadScript2 " + v8Array.getString(0) + ".js");
                    C5792c cVar = Worker.this.handler;
                    V8Object b = cVar.m51464b("(function(data, require){\n  \n" + Worker.this.loadDataFromPath(str) + "\n})", Worker.this.webViewFragment.getWorkPath() + "/" + v8Array.getString(0) + ".js", 0);
                    V8Array v8Array2 = new V8Array(Worker.this.runtime);
                    Object obj = v8Array.get(2);
                    V8Object object = v8Array.getObject(1);
                    v8Array2.push((V8Value) Worker.this.runtime).push(obj).push((V8Value) object);
                    b.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object.close();
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).close();
                    }
                    v8Array2.close();
                    b.close();
                }
            }
        }, "loadScript2");
    }

    public void postMessage(String str, final Map<String, Object> map) {
        this.handleKey = str;
        this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.Worker.4
            @Override // java.lang.Runnable
            public void run() {
                V8Object v8Object = V8ObjectUtils.toV8Object(Worker.this.runtime, map);
                Worker.this.runtime.add("_messageData", v8Object);
                Worker.this.runtime.executeScript("superPostMessage()");
                v8Object.close();
            }
        });
    }

    public void initDefault() {
        for (File file : createWorkerBaseFile()) {
            executeFromPath(file.getAbsolutePath());
        }
    }
}
