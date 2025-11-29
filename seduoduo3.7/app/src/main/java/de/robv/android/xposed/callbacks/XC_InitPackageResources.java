package de.robv.android.xposed.callbacks;

import de.robv.android.xposed.IXposedHookInitPackageResources;
import de.robv.android.xposed.callbacks.XCallback;

/* loaded from: classes2.dex */
public abstract class XC_InitPackageResources extends XCallback implements IXposedHookInitPackageResources {

    /* loaded from: classes2.dex */
    public static final class InitPackageResourcesParam extends XCallback.Param {
    }

    @Override // de.robv.android.xposed.callbacks.XCallback
    public void call(XCallback.Param param) throws Throwable {
        if (param instanceof InitPackageResourcesParam) {
            mo6124a((InitPackageResourcesParam) param);
        }
    }
}
