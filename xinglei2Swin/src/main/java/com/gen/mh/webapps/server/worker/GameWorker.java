package com.gen.mh.webapps.server.worker;

import com.eclipsesource.v8.JavaCallback;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.V8Array;
import com.eclipsesource.v8.V8Object;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import java.io.File;
import java.net.URL;

public class GameWorker extends Worker {
    public void afterExecute(File file) {
    }

    public void onReady(V8 v8) {
    }

    public GameWorker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void start(String str) {
        Logger.w(str);
        try {
            URL url = new URL(str);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.webViewFragment.getWorkPath());
            stringBuilder.append(url.getPath());
            File file = new File(stringBuilder.toString().replace(this.webViewFragment.getWorkHost(), ""));
            if (file.exists()) {
                if (this.handler != null) {
                    this.handler.post(new GameWorker$1(this, file));
                }
                Logger.i("start worker", str);
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaCallback() {
            public Object invoke(V8Object v8Object, V8Array v8Array) {
                return null;
            }
        }, "cancelAnimationFrame");
    }

    public void beforeExecute(File file) {
        super.beforeExecute(file);
        this.runtime.executeScript("delete window");
        this.runtime.executeScript("var global = self;GameGlobal = self;");
        Logger.e("before do something ready ");
    }
}
