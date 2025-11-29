package p477jc.glide.manager;

import android.support.annotation.AbstractC0208af;

/* renamed from: jc.glide.manager.ApplicationLifecycle */
/* loaded from: classes.dex */
class ApplicationLifecycle implements Lifecycle {
    @Override // p477jc.glide.manager.Lifecycle
    public void removeListener(@AbstractC0208af LifecycleListener lifecycleListener) {
    }

    @Override // p477jc.glide.manager.Lifecycle
    public void addListener(@AbstractC0208af LifecycleListener lifecycleListener) {
        lifecycleListener.onStart();
    }
}
