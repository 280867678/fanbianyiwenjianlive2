package com.gen.p031mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.WebappLifecycleObserver */
/* loaded from: classes7.dex */
public interface WebappLifecycleObserver {
    void onWebCreate();

    void onWebDestroy();

    void onWebPause();

    void onWebResume();

    void onWebScrollerChange(int i, int i2);
}
