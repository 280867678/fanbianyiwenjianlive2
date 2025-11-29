package com.bumptech.glide.manager;

import android.support.annotation.AbstractC0208af;

/* loaded from: classes3.dex */
class ApplicationLifecycle implements Lifecycle {
    @Override // com.bumptech.glide.manager.Lifecycle
    public void removeListener(@AbstractC0208af LifecycleListener lifecycleListener) {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void addListener(@AbstractC0208af LifecycleListener lifecycleListener) {
        lifecycleListener.onStart();
    }
}
