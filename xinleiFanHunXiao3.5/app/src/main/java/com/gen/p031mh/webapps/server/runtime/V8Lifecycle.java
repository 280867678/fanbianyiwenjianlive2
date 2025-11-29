package com.gen.p031mh.webapps.server.runtime;

import com.eclipsesource.p029v8.C1745V8;
import java.io.File;

/* renamed from: com.gen.mh.webapps.server.runtime.V8Lifecycle */
/* loaded from: classes7.dex */
public interface V8Lifecycle {
    void afterExecute(File file);

    void beforeExecute(File file);

    void destroyWorker();

    void onInit();

    void onReady(C1745V8 v8);

    void start(File file);
}
