package com.tencent.tinker.loader.hotplug.interceptor;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;

/* loaded from: classes3.dex */
public abstract class Interceptor<T_TARGET> {
    private static final String TAG = "Tinker.Interceptor";
    private T_TARGET mTarget = null;
    private volatile boolean mInstalled = false;

    /* loaded from: classes3.dex */
    protected interface ITinkerHotplugProxy {
    }

    @AbstractC0208af
    protected T_TARGET decorate(@AbstractC0209ag T_TARGET t_target) throws Throwable {
        return t_target;
    }

    @AbstractC0209ag
    protected abstract T_TARGET fetchTarget() throws Throwable;

    protected abstract void inject(@AbstractC0209ag T_TARGET t_target) throws Throwable;

    public synchronized void install() throws InterceptFailedException {
        InterceptFailedException interceptFailedException;
        try {
            T_TARGET fetchTarget = fetchTarget();
            this.mTarget = fetchTarget;
            T_TARGET decorate = decorate(fetchTarget);
            if (decorate != fetchTarget) {
                inject(decorate);
            } else {
                Log.w(TAG, "target: " + fetchTarget + " was already hooked.");
            }
            this.mInstalled = true;
        } finally {
        }
    }

    public synchronized void uninstall() throws InterceptFailedException {
        if (this.mInstalled) {
            inject(this.mTarget);
            this.mTarget = null;
            this.mInstalled = false;
        }
    }
}
