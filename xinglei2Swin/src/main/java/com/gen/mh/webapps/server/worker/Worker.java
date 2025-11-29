package com.gen.mh.webapps.server.worker;

import androidx.core.app.NotificationCompat;
import com.eclipsesource.v8.JavaVoidCallback;
import com.eclipsesource.v8.Releasable;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.eclipsesource.v8.V8Value;
import com.eclipsesource.v8.utils.V8ObjectUtils;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.server.HandlerExecutor;
import com.gen.mh.webapps.server.runtime.V8BaseRuntime;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class Worker extends V8BaseRuntime implements Executor {
    public void afterExecute(File file) {
    }

    public void onReady(V8 v8) {
    }

    public Worker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void beforeExecute(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("http://");
        stringBuilder.append(ResourcesLoader.WORK_HOST);
        stringBuilder.append(file.getAbsolutePath().replace(this.webViewFragment.getWorkPath(), ""));
        file = stringBuilder.toString();
        Logger.i("beforeExecute", file);
        V8 v8 = this.runtime;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("var scriptSrc ='");
        stringBuilder2.append(file);
        stringBuilder2.append("'");
        v8.executeScript(stringBuilder2.toString());
        initDefault();
    }

    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() > null) {
                    v8Object = new HashMap();
                    v8Object.put("type", RED.MESSAGE);
                    v8Array = v8Array.getObject(0);
                    v8Object.put("data", V8ObjectUtils.toMap(v8Array));
                    v8Array.close();
                    Worker.this.webViewFragment.executeEvent(Worker.this.handleKey, v8Object, null);
                }
            }
        }, "postMessage");
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() == 3) {
                    v8Object = new StringBuilder();
                    v8Object.append("loadScript ");
                    v8Object.append(v8Array.getString(0));
                    Logger.i(v8Object.toString());
                    v8Object = v8Array.getString(0);
                    HandlerExecutor access$200 = Worker.this.handler;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("(function(module, exports, require){\n  \n");
                    stringBuilder.append(Worker.this.loadDataFromUrl(v8Object));
                    stringBuilder.append("\n}) ");
                    v8Object = access$200.executeObjectScript(stringBuilder.toString(), v8Object, 0);
                    V8Value v8Array2 = new V8Array(Worker.this.runtime);
                    V8Value object = v8Array.getObject(1);
                    V8Value object2 = v8Array.getObject(2);
                    V8Value object3 = object.getObject("exports");
                    v8Array2.push(Worker.this.runtime).push(object).push(object3).push(object2);
                    v8Object.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object3.close();
                    object2.close();
                    object.close();
                    v8Array2.close();
                    v8Object.close();
                    v8Array.close();
                }
            }
        }, "loadScript");
        this.runtime.registerJavaMethod(new JavaVoidCallback() {
            public void invoke(V8Object v8Object, V8Array v8Array) {
                if (v8Array.length() == 3) {
                    v8Object = new StringBuilder();
                    v8Object.append("loadScript2 ");
                    v8Object.append(v8Array.getString(0));
                    String str = ".js";
                    v8Object.append(str);
                    Logger.i(v8Object.toString());
                    v8Object = new StringBuilder();
                    v8Object.append(Worker.this.webViewFragment.getWorkPath());
                    v8Object.append("/");
                    v8Object.append(v8Array.getString(0));
                    v8Object.append(str);
                    v8Object = v8Object.toString();
                    HandlerExecutor access$600 = Worker.this.handler;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("(function(data, require){\n  \n");
                    stringBuilder.append(Worker.this.loadDataFromPath(v8Object));
                    stringBuilder.append("\n})");
                    v8Object = access$600.executeObjectScript(stringBuilder.toString(), v8Object, 0);
                    V8Value v8Array2 = new V8Array(Worker.this.runtime);
                    Object obj = v8Array.get(2);
                    V8Value object = v8Array.getObject(1);
                    v8Array2.push(Worker.this.runtime).push(obj).push(object);
                    v8Object.executeVoidFunction(NotificationCompat.CATEGORY_CALL, v8Array2);
                    object.close();
                    if ((obj instanceof Releasable) != null) {
                        ((Releasable) obj).close();
                    }
                    v8Array2.close();
                    v8Object.close();
                }
            }
        }, "loadScript2");
    }

    public void postMessage(String str, Map<String, Object> map) {
        this.handleKey = str;
        this.handler.post(new Worker$4(this, map));
    }

    public void initDefault() {
        for (File absolutePath : createWorkerBaseFile()) {
            executeFromPath(absolutePath.getAbsolutePath());
        }
    }
}
