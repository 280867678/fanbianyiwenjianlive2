package com.gen.mh.webapps.server.worker;

import android.support.v4.app.NotificationCompat;
import com.eclipsesource.v8.JavaVoidCallback;
import com.eclipsesource.v8.Releasable;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.eclipsesource.v8.utils.V8ObjectUtils;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.server.HandlerExecutor;
import com.gen.mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class Worker extends V8BaseRuntime implements Plugin.Executor {

    public interface MessageCallBack {
        void onMessage(Map map);
    }

    @Override // com.gen.mh.webapps.server.runtime.V8Lifecycle
    public void afterExecute(File file) {
    }

    @Override // com.gen.mh.webapps.server.runtime.V8Lifecycle
    public void onReady(V8 v8) {
    }

    public Worker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    @Override // com.gen.mh.webapps.server.runtime.V8Lifecycle
    public void beforeExecute(File file) {
        String str = "http://" + ResourcesLoader.WORK_HOST + file.getAbsolutePath().replace(this.webViewFragment.getWorkPath(), "");
        Logger.i("beforeExecute", str);
        this.runtime.executeScript("var scriptSrc ='" + str + "'");
        initDefault();
    }

    @Override // com.gen.mh.webapps.server.runtime.V8Lifecycle, com.gen.mh.webapps.server.runtime.V8BaseRuntime
    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            /* class com.gen.mh.webapps.server.worker.Worker.AnonymousClass1 */

            @Override // com.eclipsesource.v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > 0) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("type", "message");
                    V8Object object = v8Array.getObject(0);
                    hashMap.put("data", V8ObjectUtils.toMap(object));
                    object.close();
                    Worker.this.webViewFragment.executeEvent(Worker.this.handleKey, hashMap, null);
                }
            }
        }, "postMessage");
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            /* class com.gen.mh.webapps.server.worker.Worker.AnonymousClass2 */

            @Override // com.eclipsesource.v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() == 3) {
                    Logger.i("loadScript " + v8Array.getString(0));
                    String string = v8Array.getString(0);
                    HandlerExecutor handlerExecutor = Worker.this.handler;
                    V8Object executeObjectScript = handlerExecutor.executeObjectScript("(function(module, exports, require){\n  \n" + Worker.this.loadDataFromUrl(string) + "\n}) ", string, 0);
                    V8Array v8Array2 = new V8Array(Worker.this.runtime);
                    V8Object object = v8Array.getObject(1);
                    V8Object object2 = v8Array.getObject(2);
                    V8Object object3 = object.getObject("exports");
                    v8Array2.push((V8Value) Worker.this.runtime).push((V8Value) object).push((V8Value) object3).push((V8Value) object2);
                    executeObjectScript.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object3.close();
                    object2.close();
                    object.close();
                    v8Array2.close();
                    executeObjectScript.close();
                    v8Array.close();
                }
            }
        }, "loadScript");
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            /* class com.gen.mh.webapps.server.worker.Worker.AnonymousClass3 */

            @Override // com.eclipsesource.v8.JavaVoidCallback
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() == 3) {
                    Logger.i("loadScript2 " + v8Array.getString(0) + ".js");
                    String str = Worker.this.webViewFragment.getWorkPath() + "/" + v8Array.getString(0) + ".js";
                    V8Object executeObjectScript = Worker.this.handler.executeObjectScript("(function(data, require){\n  \n" + Worker.this.loadDataFromPath(str) + "\n})", str, 0);
                    V8Array v8Array2 = new V8Array(Worker.this.runtime);
                    Object obj = v8Array.get(2);
                    V8Object object = v8Array.getObject(1);
                    v8Array2.push((V8Value) Worker.this.runtime).push(obj).push((V8Value) object);
                    executeObjectScript.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object.close();
                    if (obj instanceof Releasable) {
                        ((Releasable) obj).close();
                    }
                    v8Array2.close();
                    executeObjectScript.close();
                }
            }
        }, "loadScript2");
    }

    public void postMessage(String str, final Map<String, Object> map) {
        this.handleKey = str;
        this.handler.post(new Runnable() {
            /* class com.gen.mh.webapps.server.worker.Worker.AnonymousClass4 */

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
