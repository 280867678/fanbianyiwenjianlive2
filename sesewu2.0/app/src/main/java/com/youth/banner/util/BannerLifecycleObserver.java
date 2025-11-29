package com.youth.banner.util;

import tencent.p052b1.LifecycleObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public interface BannerLifecycleObserver extends LifecycleObserver {
    void onDestroy(LifecycleOwner gVar);

    void onStart(LifecycleOwner gVar);

    void onStop(LifecycleOwner gVar);
}
