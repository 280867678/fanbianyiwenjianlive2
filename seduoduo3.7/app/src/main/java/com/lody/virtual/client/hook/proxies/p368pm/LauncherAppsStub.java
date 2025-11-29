package com.lody.virtual.client.hook.proxies.p368pm;

import android.os.IInterface;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.ReplaceCallingPkgMethodProxy;
import mirror.android.content.p388pm.LauncherApps;

/* renamed from: com.lody.virtual.client.hook.proxies.pm.LauncherAppsStub */
/* loaded from: classes2.dex */
public class LauncherAppsStub extends BinderInvocationProxy {
    public LauncherAppsStub() {
        super(getInterface(), "launcherapps");
    }

    public static IInterface getInterface() {
        return LauncherApps.mService.get((android.content.pm.LauncherApps) VirtualCore.get().getContext().getSystemService("launcherapps"));
    }

    @Override // com.lody.virtual.client.hook.base.BinderInvocationProxy, com.lody.virtual.client.hook.base.MethodInvocationProxy, com.lody.virtual.client.interfaces.IInjector
    public void inject() throws Throwable {
        super.inject();
        LauncherApps.mService.set((android.content.pm.LauncherApps) VirtualCore.get().getContext().getSystemService("launcherapps"), getInvocationStub().getProxyInterface());
    }

    @Override // com.lody.virtual.client.hook.base.MethodInvocationProxy
    public void onBindMethods() {
        super.onBindMethods();
        addMethodProxy(new ReplaceCallingPkgMethodProxy("addOnAppsChangedListener"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getLauncherActivities"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("resolveActivity"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("startActivityAsUser"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("showAppDetailsAsUser"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isPackageEnabled"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("isActivityEnabled"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getApplicationInfo"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getShortcuts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("pinShortcuts"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("startShortcut"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getShortcutIconResId"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getShortcutIconFd"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("hasShortcutHostPermission"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getShortcutConfigActivities"));
        addMethodProxy(new ReplaceCallingPkgMethodProxy("getShortcutConfigActivityIntent"));
    }
}
