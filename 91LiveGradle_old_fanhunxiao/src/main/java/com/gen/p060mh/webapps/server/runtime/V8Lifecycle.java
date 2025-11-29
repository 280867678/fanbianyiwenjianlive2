package com.gen.p060mh.webapps.server.runtime;

import com.eclipsesource.p057v8.C1274V8;
import java.io.File;

/* renamed from: com.gen.mh.webapps.server.runtime.V8Lifecycle */
public interface V8Lifecycle {
    void afterExecute(File file);

    void beforeExecute(File file);

    void destroyWorker();

    void onInit();

    void onReady(C1274V8 v8);

    void start(File file);
}
