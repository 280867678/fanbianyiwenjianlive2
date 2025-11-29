package com.gen.p172mh.webapps.listener;

/* renamed from: com.gen.mh.webapps.listener.WebappLifecycleObserver */
/* loaded from: classes4.dex */
public interface WebappLifecycleObserver {
    void onWebCreate();

    void onWebDestroy();

    void onWebPause();

    void onWebResume();

    void onWebScrollerChange(int i, int i2);
}
