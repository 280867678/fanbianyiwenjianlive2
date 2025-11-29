package com.gen.p172mh.webapps.server.worker;

import com.eclipsesource.p157v8.C4580V8;
import com.eclipsesource.p157v8.JavaCallback;
import com.eclipsesource.p157v8.V8Array;
import com.eclipsesource.p157v8.V8Object;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: com.gen.mh.webapps.server.worker.GameWorker */
/* loaded from: classes4.dex */
public class GameWorker extends Worker {
    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void afterExecute(File file) {
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void onReady(C4580V8 v8) {
    }

    public GameWorker(IWebFragmentController iWebFragmentController) {
        super(iWebFragmentController);
    }

    public void start(String str) {
        Logger.m51437w(str);
        try {
            URL url = new URL(str);
            final File file = new File((this.webViewFragment.getWorkPath() + url.getPath()).replace(this.webViewFragment.getWorkHost(), ""));
            if (file.exists()) {
                if (this.handler != null) {
                    this.handler.m51470a(new Runnable() { // from class: com.gen.mh.webapps.server.worker.GameWorker.1
                        @Override // java.lang.Runnable
                        public void run() {
                            GameWorker.this.start(file);
                        }
                    });
                }
                Logger.m51440i("start worker", str);
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5775a, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void onInit() {
        super.onInit();
        this.runtime.registerJavaMethod(new JavaCallback() { // from class: com.gen.mh.webapps.server.worker.GameWorker.2
            @Override // com.eclipsesource.p157v8.JavaCallback
            public Object invoke(V8Object v8Object, V8Array v8Array) {
                return null;
            }
        }, "cancelAnimationFrame");
    }

    @Override // com.gen.p172mh.webapps.server.worker.Worker, com.gen.p172mh.webapps.server.p181a.AbstractC5788b
    public void beforeExecute(File file) {
        super.beforeExecute(file);
        this.runtime.executeScript("delete window");
        this.runtime.executeScript("var global = self;GameGlobal = self;");
        Logger.m51443e("before do something ready ");
    }
}
