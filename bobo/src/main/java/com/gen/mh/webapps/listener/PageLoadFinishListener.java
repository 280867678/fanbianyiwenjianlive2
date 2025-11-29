package com.gen.mh.webapps.listener;

public interface PageLoadFinishListener {
    void onLoadPageError(RuntimeException runtimeException);

    void onLoadPageFinish(String str);
}
