package com.gen.p060mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.WebappLifecycleObserver */
public interface WebappLifecycleObserver {
    void onWebCreate();

    void onWebDestroy();

    void onWebPause();

    void onWebResume();

    void onWebScrollerChange(int i, int i2);
}
