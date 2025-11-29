package com.gen.mh.webapps.listener;

/* loaded from: classes6.dex */
public interface WebappLifecycleObserver {
    void onWebCreate();

    void onWebDestroy();

    void onWebPause();

    void onWebResume();

    void onWebScrollerChange(int i, int i2);
}
