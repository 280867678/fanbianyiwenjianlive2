package com.gen.p060mh.webapps.server.worker;

import com.eclipsesource.p057v8.C1274V8;
import com.eclipsesource.p057v8.JavaCallback;
import com.eclipsesource.p057v8.V8Array;
import com.eclipsesource.p057v8.V8Object;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Logger;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: com.gen.mh.webapps.server.worker.GameWorker */
public class GameWorker extends Worker {
    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.server.worker.Worker
    public void afterExecute(File file) {
    }

    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.server.worker.Worker
    public void onReady(C1274V8 v8) {
    }

    public GameWorker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void start(String str) {
        Logger.m1715w(str);
        try {
            URL url = new URL(str);
            final File file = new File((this.webViewFragment.getWorkPath() + url.getPath()).replace(this.webViewFragment.getWorkHost(), ""));
            if (file.exists()) {
                if (this.handler != null) {
                    this.handler.post(new Runnable() {
                        /* class com.gen.p060mh.webapps.server.worker.GameWorker.RunnableC18301 */

                        public void run() {
                            GameWorker.this.start(file);
                        }
                    });
                }
                Logger.m1712i("start worker", str);
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.server.worker.Worker, com.gen.p060mh.webapps.server.runtime.V8BaseRuntime
    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaCallback() {
            /* class com.gen.p060mh.webapps.server.worker.GameWorker.C18312 */

            @Override // com.eclipsesource.p057v8.JavaCallback
            public Object invoke(V8Object v8Object, V8Array v8Array) {
                return null;
            }
        }, "cancelAnimationFrame");
    }

    @Override // com.gen.p060mh.webapps.server.runtime.V8Lifecycle, com.gen.p060mh.webapps.server.worker.Worker
    public void beforeExecute(File file) {
        super.beforeExecute(file);
        this.runtime.executeScript("delete window");
        this.runtime.executeScript("var global = self;GameGlobal = self;");
        Logger.m1709e("before do something ready ");
    }
}
