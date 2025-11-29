package com.lody.virtual.client.hook.proxies.p367am;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Application;
import android.app.IServiceConnection;
import android.app.Notification;
import android.content.ComponentName;
import android.content.IIntentReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.badger.BadgerManager;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.env.SpecialComponentList;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.delegate.TaskDescriptionDelegate;
import com.lody.virtual.client.hook.providers.ProviderHook;
import com.lody.virtual.client.hook.secondary.ServiceConnectionDelegate;
import com.lody.virtual.client.hook.utils.MethodParameterUtils;
import com.lody.virtual.client.ipc.ActivityClientRecord;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.client.ipc.VNotificationManager;
import com.lody.virtual.client.ipc.VPackageManager;
import com.lody.virtual.client.stub.ChooserActivity;
import com.lody.virtual.client.stub.StubPendingActivity;
import com.lody.virtual.client.stub.StubPendingReceiver;
import com.lody.virtual.client.stub.StubPendingService;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.helper.compat.BuildCompat;
import com.lody.virtual.helper.utils.ArrayUtils;
import com.lody.virtual.helper.utils.BitmapUtils;
import com.lody.virtual.helper.utils.ComponentUtils;
import com.lody.virtual.helper.utils.DrawableUtils;
import com.lody.virtual.helper.utils.EncodeUtils;
import com.lody.virtual.helper.utils.FileUtils;
import com.lody.virtual.helper.utils.OSUtils;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.AppTaskInfo;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.interfaces.IAppRequestListener;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.List;
import java.util.WeakHashMap;
import mirror.android.app.IActivityManager;
import mirror.android.app.LoadedApk;
import mirror.android.content.ContentProviderHolderOreo;
import mirror.android.content.IIntentReceiverJB;
import mirror.android.content.p388pm.UserInfo;

/* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies */
/* loaded from: classes2.dex */
public class MethodProxies {

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$AddPackageDependency */
    /* loaded from: classes2.dex */
    static class AddPackageDependency extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "addPackageDependency";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$AvoidOverridePendingTransition */
    /* loaded from: classes2.dex */
    static class AvoidOverridePendingTransition extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (TbsConfig.APP_WX.equals(objArr[1])) {
                return null;
            }
            objArr[2] = 17432576;
            objArr[3] = 17432577;
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "overridePendingTransition";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$BindIsolatedService */
    /* loaded from: classes2.dex */
    static class BindIsolatedService extends BindService {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean beforeCall(Object obj, Method method, Object... objArr) {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return super.beforeCall(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.BindService, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "bindIsolatedService";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$BindService */
    /* loaded from: classes2.dex */
    static class BindService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            IInterface iInterface = (IInterface) objArr[0];
            IBinder iBinder = (IBinder) objArr[1];
            Intent intent = (Intent) objArr[2];
            String str = (String) objArr[3];
            IServiceConnection iServiceConnection = (IServiceConnection) objArr[4];
            int intValue = ((Integer) objArr[5]).intValue();
            int myUserId = VUserHandle.myUserId();
            if (MethodProxy.isServerProcess()) {
                myUserId = intent.getIntExtra("_VA_|_user_id_", -10000);
            }
            int i = myUserId;
            if (i == -10000) {
                return method.invoke(obj, objArr);
            }
            ServiceInfo resolveServiceInfo = VirtualCore.get().resolveServiceInfo(intent, i);
            if (resolveServiceInfo == null) {
                return method.invoke(obj, objArr);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                intent.setComponent(new ComponentName(resolveServiceInfo.packageName, resolveServiceInfo.name));
            }
            return Integer.valueOf(VActivityManager.get().bindService(iInterface.asBinder(), iBinder, intent, str, ServiceConnectionDelegate.getDelegate(iServiceConnection), intValue, i));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "bindService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$BindServiceQ */
    /* loaded from: classes2.dex */
    static class BindServiceQ extends BindService {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.BindService, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            objArr[7] = VirtualCore.get().getHostPkg();
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.BindService, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "bindIsolatedService";
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.BindService, com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$BroadcastIntent */
    /* loaded from: classes2.dex */
    static class BroadcastIntent extends MethodProxy {
        private Intent handleInstallShortcutIntent(Intent intent) {
            ComponentName resolveActivity;
            Parcelable drawableToBitmap;
            Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
            if (!(intent2 == null || (resolveActivity = intent2.resolveActivity(VirtualCore.getPM())) == null)) {
                String packageName = resolveActivity.getPackageName();
                Intent intent3 = new Intent();
                intent3.setClassName(MethodProxy.getHostPkg(), Constants.SHORTCUT_PROXY_ACTIVITY_NAME);
                intent3.addCategory("android.intent.category.DEFAULT");
                intent3.putExtra("_VA_|_intent_", intent2);
                intent3.putExtra("_VA_|_uri_", intent2.toUri(0));
                intent3.putExtra("_VA_|_user_id_", VUserHandle.myUserId());
                intent.removeExtra("android.intent.extra.shortcut.INTENT");
                intent.putExtra("android.intent.extra.shortcut.INTENT", intent3);
                Intent.ShortcutIconResource shortcutIconResource = (Intent.ShortcutIconResource) intent.getParcelableExtra("android.intent.extra.shortcut.ICON_RESOURCE");
                if (shortcutIconResource != null && !TextUtils.equals(shortcutIconResource.packageName, MethodProxy.getHostPkg())) {
                    try {
                        Resources resources = VirtualCore.get().getResources(packageName);
                        int identifier = resources.getIdentifier(shortcutIconResource.resourceName, "drawable", packageName);
                        if (identifier > 0 && (drawableToBitmap = BitmapUtils.drawableToBitmap(resources.getDrawable(identifier))) != null) {
                            intent.removeExtra("android.intent.extra.shortcut.ICON_RESOURCE");
                            intent.putExtra("android.intent.extra.shortcut.ICON", drawableToBitmap);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            return intent;
        }

        private Intent handleIntent(Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.CREATE_SHORTCUT".equals(action) || "com.android.launcher.action.INSTALL_SHORTCUT".equals(action)) {
                if (!VASettings.ENABLE_INNER_SHORTCUT) {
                    return null;
                }
                handleInstallShortcutIntent(intent);
                return intent;
            } else if ("com.android.launcher.action.UNINSTALL_SHORTCUT".equals(action)) {
                handleUninstallShortcutIntent(intent);
                return intent;
            } else if (BadgerManager.handleBadger(intent)) {
                return null;
            } else {
                return ComponentUtils.redirectBroadcastIntent(intent, VUserHandle.myUserId());
            }
        }

        private void handleUninstallShortcutIntent(Intent intent) {
            Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
            if (intent2 != null && intent2.resolveActivity(getPM()) != null) {
                Intent intent3 = new Intent();
                intent3.putExtra("_VA_|_uri_", intent2.toUri(0));
                intent3.setClassName(MethodProxy.getHostPkg(), Constants.SHORTCUT_PROXY_ACTIVITY_NAME);
                intent3.removeExtra("android.intent.extra.shortcut.INTENT");
                intent.putExtra("android.intent.extra.shortcut.INTENT", intent3);
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            Intent intent = (Intent) objArr[1];
            intent.setDataAndType(intent.getData(), (String) objArr[2]);
            if (VirtualCore.get().getComponentDelegate() != null) {
                VirtualCore.get().getComponentDelegate().onSendBroadcast(intent);
            }
            Intent handleIntent = handleIntent(intent);
            if (handleIntent == null) {
                return 0;
            }
            objArr[1] = handleIntent;
            if ((objArr[7] instanceof String) || (objArr[7] instanceof String[])) {
                objArr[7] = null;
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "broadcastIntent";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$CheckGrantUriPermission */
    /* loaded from: classes2.dex */
    static class CheckGrantUriPermission extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "checkGrantUriPermission";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$CheckPermission */
    /* loaded from: classes2.dex */
    static class CheckPermission extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String str = (String) objArr[0];
            if (SpecialComponentList.isWhitePermission(str) || str.startsWith("com.google")) {
                return 0;
            }
            objArr[objArr.length - 1] = Integer.valueOf(MethodProxy.getRealUid());
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "checkPermission";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$CrashApplication */
    /* loaded from: classes2.dex */
    static class CrashApplication extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "crashApplication";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$FinishActivity */
    /* loaded from: classes2.dex */
    static class FinishActivity extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object afterCall(Object obj, Method method, Object[] objArr, Object obj2) throws Throwable {
            IBinder iBinder = (IBinder) objArr[0];
            ActivityClientRecord activityRecord = VActivityManager.get().getActivityRecord(iBinder);
            if (!(VActivityManager.get().onActivityDestroy(iBinder) || activityRecord == null || activityRecord.activity == null || activityRecord.info.getThemeResource() == 0)) {
                try {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme newTheme = activityRecord.activity.getResources().newTheme();
                    newTheme.applyStyle(activityRecord.info.getThemeResource(), true);
                    if (newTheme.resolveAttribute(16842926, typedValue, true)) {
                        TypedArray obtainStyledAttributes = newTheme.obtainStyledAttributes(typedValue.data, new int[]{16842938, 16842939});
                        activityRecord.activity.overridePendingTransition(obtainStyledAttributes.getResourceId(0, 0), obtainStyledAttributes.getResourceId(1, 0));
                        obtainStyledAttributes.recycle();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            super.afterCall(obj, method, objArr, obj2);
            return obj2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "finishActivity";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$ForceStopPackage */
    /* loaded from: classes2.dex */
    static class ForceStopPackage extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int myUserId = VUserHandle.myUserId();
            VActivityManager.get().killAppByPkg((String) objArr[0], myUserId);
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "forceStopPackage";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetActivityClassForToken */
    /* loaded from: classes2.dex */
    static class GetActivityClassForToken extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VActivityManager.get().getActivityForToken((IBinder) objArr[0]);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getActivityClassForToken";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetCallingActivity */
    /* loaded from: classes2.dex */
    static class GetCallingActivity extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VActivityManager.get().getCallingActivity((IBinder) objArr[0]);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getCallingActivity";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetCallingPackage */
    /* loaded from: classes2.dex */
    static class GetCallingPackage extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VActivityManager.get().getCallingPackage((IBinder) objArr[0]);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getCallingPackage";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetContentProvider */
    /* loaded from: classes2.dex */
    static class GetContentProvider extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int providerNameIndex = getProviderNameIndex();
            String str = (String) objArr[providerNameIndex];
            if (OSUtils.getInstance().isAndroidQ()) {
                MethodParameterUtils.replaceFirstAppPkg(objArr);
            }
            int myUserId = VUserHandle.myUserId();
            ProviderInfo resolveContentProvider = VPackageManager.get().resolveContentProvider(str, 0, myUserId);
            if (resolveContentProvider == null || !resolveContentProvider.enabled || !isAppPkg(resolveContentProvider.packageName)) {
                Object invoke = method.invoke(obj, objArr);
                if (invoke == null) {
                    return null;
                }
                if (BuildCompat.isOreo()) {
                    IInterface iInterface = ContentProviderHolderOreo.provider.get(invoke);
                    ProviderInfo providerInfo = ContentProviderHolderOreo.info.get(invoke);
                    if (iInterface != null) {
                        iInterface = ProviderHook.createProxy(true, providerInfo.authority, iInterface);
                    }
                    ContentProviderHolderOreo.provider.set(invoke, iInterface);
                } else {
                    IInterface iInterface2 = IActivityManager.ContentProviderHolder.provider.get(invoke);
                    ProviderInfo providerInfo2 = IActivityManager.ContentProviderHolder.info.get(invoke);
                    if (iInterface2 != null) {
                        iInterface2 = ProviderHook.createProxy(true, providerInfo2.authority, iInterface2);
                    }
                    IActivityManager.ContentProviderHolder.provider.set(invoke, iInterface2);
                }
                return invoke;
            }
            int initProcess = VActivityManager.get().initProcess(resolveContentProvider.packageName, resolveContentProvider.processName, myUserId);
            if (initProcess == -1) {
                return null;
            }
            objArr[providerNameIndex] = VASettings.getStubAuthority(initProcess);
            Object invoke2 = method.invoke(obj, objArr);
            if (invoke2 == null) {
                return null;
            }
            if (BuildCompat.isOreo()) {
                IInterface iInterface3 = ContentProviderHolderOreo.provider.get(invoke2);
                if (iInterface3 != null) {
                    iInterface3 = VActivityManager.get().acquireProviderClient(myUserId, resolveContentProvider);
                }
                ContentProviderHolderOreo.provider.set(invoke2, iInterface3);
                ContentProviderHolderOreo.info.set(invoke2, resolveContentProvider);
            } else {
                IInterface iInterface4 = IActivityManager.ContentProviderHolder.provider.get(invoke2);
                if (iInterface4 != null) {
                    iInterface4 = VActivityManager.get().acquireProviderClient(myUserId, resolveContentProvider);
                }
                IActivityManager.ContentProviderHolder.provider.set(invoke2, iInterface4);
                IActivityManager.ContentProviderHolder.info.set(invoke2, resolveContentProvider);
            }
            return invoke2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getContentProvider";
        }

        public int getProviderNameIndex() {
            return OSUtils.getInstance().isAndroidQ() ? 2 : 1;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetContentProviderExternal */
    /* loaded from: classes2.dex */
    static class GetContentProviderExternal extends GetContentProvider {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.GetContentProvider, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getContentProviderExternal";
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.GetContentProvider
        public int getProviderNameIndex() {
            return 0;
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.GetContentProvider, com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetCurrentUser */
    /* loaded from: classes2.dex */
    static class GetCurrentUser extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            try {
                return UserInfo.ctor.newInstance(0, "user", 1);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getCurrentUser";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetIntentForIntentSender */
    /* loaded from: classes2.dex */
    static class GetIntentForIntentSender extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object afterCall(Object obj, Method method, Object[] objArr, Object obj2) throws Throwable {
            super.afterCall(obj, method, objArr, obj2);
            Intent intent = (Intent) obj2;
            return (intent == null || !intent.hasExtra("_VA_|_intent_")) ? intent : intent.getParcelableExtra("_VA_|_intent_");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getIntentForIntentSender";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetIntentSender */
    /* loaded from: classes2.dex */
    static class GetIntentSender extends MethodProxy {
        private Intent redirectIntentSender(int i, String str, Intent intent) {
            Intent cloneFilter = intent.cloneFilter();
            if (i == 1) {
                cloneFilter.setClass(MethodProxy.getHostContext(), StubPendingReceiver.class);
            } else if (i != 2) {
                if (i != 4) {
                    return null;
                }
                if (VirtualCore.get().resolveServiceInfo(intent, VUserHandle.myUserId()) != null) {
                    cloneFilter.setClass(MethodProxy.getHostContext(), StubPendingService.class);
                }
            } else if (VirtualCore.get().resolveActivityInfo(intent, VUserHandle.myUserId()) != null) {
                cloneFilter.setClass(MethodProxy.getHostContext(), StubPendingActivity.class);
                cloneFilter.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            }
            cloneFilter.putExtra("_VA_|_user_id_", VUserHandle.myUserId());
            cloneFilter.putExtra("_VA_|_intent_", intent);
            cloneFilter.putExtra("_VA_|_creator_", str);
            cloneFilter.putExtra("_VA_|_from_inner_", true);
            return cloneFilter;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String str = (String) objArr[1];
            String[] strArr = (String[]) objArr[6];
            int intValue = ((Integer) objArr[0]).intValue();
            int intValue2 = ((Integer) objArr[7]).intValue();
            if (objArr[5] instanceof Intent[]) {
                Intent[] intentArr = (Intent[]) objArr[5];
                for (int i = 0; i < intentArr.length; i++) {
                    Intent intent = intentArr[i];
                    if (strArr != null && i < strArr.length) {
                        intent.setDataAndType(intent.getData(), strArr[i]);
                    }
                    Intent redirectIntentSender = redirectIntentSender(intValue, str, intent);
                    if (redirectIntentSender != null) {
                        intentArr[i] = redirectIntentSender;
                    }
                }
            }
            objArr[7] = Integer.valueOf(intValue2);
            objArr[1] = MethodProxy.getHostPkg();
            if (objArr[objArr.length - 1] instanceof Integer) {
                objArr[objArr.length - 1] = 0;
            }
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            if (!(iInterface == null || str == null)) {
                VActivityManager.get().addPendingIntent(iInterface.asBinder(), str);
            }
            return iInterface;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getIntentSender";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetPackageAskScreenCompat */
    /* loaded from: classes2.dex */
    static class GetPackageAskScreenCompat extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 15 && objArr.length > 0 && (objArr[0] instanceof String)) {
                objArr[0] = MethodProxy.getHostPkg();
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageAskScreenCompat";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetPackageForIntentSender */
    /* loaded from: classes2.dex */
    static class GetPackageForIntentSender extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String packageForIntentSender;
            IInterface iInterface = (IInterface) objArr[0];
            return (iInterface == null || (packageForIntentSender = VActivityManager.get().getPackageForIntentSender(iInterface.asBinder())) == null) ? super.call(obj, method, objArr) : packageForIntentSender;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageForIntentSender";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetPackageForToken */
    /* loaded from: classes2.dex */
    static class GetPackageForToken extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String packageForToken = VActivityManager.get().getPackageForToken((IBinder) objArr[0]);
            return packageForToken != null ? packageForToken : super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageForToken";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetPersistedUriPermissions */
    /* loaded from: classes2.dex */
    static class GetPersistedUriPermissions extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPersistedUriPermissions";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetRunningAppProcesses */
    /* loaded from: classes2.dex */
    static class GetRunningAppProcesses extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public synchronized Object call(Object obj, Method method, Object... objArr) throws Throwable {
            List<ActivityManager.RunningAppProcessInfo> list;
            list = (List) method.invoke(obj, objArr);
            if (list != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                    if (VActivityManager.get().isAppPid(runningAppProcessInfo.pid)) {
                        List<String> processPkgList = VActivityManager.get().getProcessPkgList(runningAppProcessInfo.pid);
                        String appProcessName = VActivityManager.get().getAppProcessName(runningAppProcessInfo.pid);
                        if (appProcessName != null) {
                            runningAppProcessInfo.processName = appProcessName;
                        }
                        runningAppProcessInfo.pkgList = (String[]) processPkgList.toArray(new String[processPkgList.size()]);
                        runningAppProcessInfo.uid = VUserHandle.getAppId(VActivityManager.get().getUidByPid(runningAppProcessInfo.pid));
                    }
                }
            }
            return list;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getRunningAppProcesses";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetServices */
    /* loaded from: classes2.dex */
    static class GetServices extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VActivityManager.get().getServices(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue()).getList();
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getServices";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GetTasks */
    /* loaded from: classes2.dex */
    static class GetTasks extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            List<ActivityManager.RunningTaskInfo> list = (List) method.invoke(obj, objArr);
            for (ActivityManager.RunningTaskInfo runningTaskInfo : list) {
                AppTaskInfo taskInfo = VActivityManager.get().getTaskInfo(runningTaskInfo.id);
                if (taskInfo != null) {
                    runningTaskInfo.topActivity = taskInfo.topActivity;
                    runningTaskInfo.baseActivity = taskInfo.baseActivity;
                }
            }
            return list;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getTasks";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$GrantUriPermissionFromOwner */
    /* loaded from: classes2.dex */
    static class GrantUriPermissionFromOwner extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "grantUriPermissionFromOwner";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$HandleIncomingUser */
    /* loaded from: classes2.dex */
    static class HandleIncomingUser extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int length = objArr.length - 1;
            if (objArr[length] instanceof String) {
                objArr[length] = MethodProxy.getHostPkg();
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "handleIncomingUser";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$KillApplicationProcess */
    /* loaded from: classes2.dex */
    static class KillApplicationProcess extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (objArr.length <= 1 || !(objArr[0] instanceof String) || !(objArr[1] instanceof Integer)) {
                return method.invoke(obj, objArr);
            }
            int intValue = ((Integer) objArr[1]).intValue();
            VActivityManager.get().killApplicationProcess((String) objArr[0], intValue);
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "killApplicationProcess";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$OverridePendingTransition */
    /* loaded from: classes2.dex */
    static class OverridePendingTransition extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            try {
                if (Constants.WECHAT_PACKAGE.equals((String) objArr[1])) {
                    return null;
                }
                MethodParameterUtils.replaceFirstAppPkg(objArr);
                for (int i = 0; i < objArr.length; i++) {
                    if (objArr[i] instanceof Integer) {
                        objArr[i] = 0;
                    }
                }
                return method.invoke(obj, objArr);
            } catch (Throwable th) {
                th.printStackTrace();
                return 0;
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "overridePendingTransition";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$PeekService */
    /* loaded from: classes2.dex */
    static class PeekService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return VActivityManager.get().peekService((Intent) objArr[0], (String) objArr[1]);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "peekService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$PublishContentProviders */
    /* loaded from: classes2.dex */
    static class PublishContentProviders extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "publishContentProviders";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$PublishService */
    /* loaded from: classes2.dex */
    static class PublishService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            IBinder iBinder = (IBinder) objArr[0];
            if (!VActivityManager.get().isVAServiceToken(iBinder)) {
                return method.invoke(obj, objArr);
            }
            VActivityManager.get().publishService(iBinder, (Intent) objArr[1], (IBinder) objArr[2]);
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "publishService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$ServiceDoneExecuting */
    /* loaded from: classes2.dex */
    static class ServiceDoneExecuting extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            IBinder iBinder = (IBinder) objArr[0];
            if (!VActivityManager.get().isVAServiceToken(iBinder)) {
                return method.invoke(obj, objArr);
            }
            VActivityManager.get().serviceDoneExecuting(iBinder, ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "serviceDoneExecuting";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$SetPackageAskScreenCompat */
    /* loaded from: classes2.dex */
    static class SetPackageAskScreenCompat extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT >= 15 && objArr.length > 0 && (objArr[0] instanceof String)) {
                objArr[0] = MethodProxy.getHostPkg();
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setPackageAskScreenCompat";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$SetServiceForeground */
    /* loaded from: classes2.dex */
    static class SetServiceForeground extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            boolean z;
            boolean z2;
            ComponentName componentName = (ComponentName) objArr[0];
            IBinder iBinder = (IBinder) objArr[1];
            int intValue = ((Integer) objArr[2]).intValue();
            Notification notification = (Notification) objArr[3];
            if (objArr[4] instanceof Boolean) {
                z2 = ((Boolean) objArr[4]).booleanValue();
            } else if (Build.VERSION.SDK_INT < 24 || !(objArr[4] instanceof Integer)) {
                String simpleName = SetServiceForeground.class.getSimpleName();
                VLog.m8613e(simpleName, "Unknown flag : " + objArr[4], new Object[0]);
                z = false;
                VNotificationManager.get().dealNotification(intValue, notification, MethodProxy.getAppPkg());
                if (notification != null && Build.VERSION.SDK_INT >= 23 && (Build.BRAND.equalsIgnoreCase("samsung") || Build.MANUFACTURER.equalsIgnoreCase("samsung"))) {
                    notification.icon = MethodProxy.getHostContext().getApplicationInfo().icon;
                    Reflect.m8619on(notification).call("setSmallIcon", Icon.createWithResource(MethodProxy.getHostPkg(), notification.icon));
                }
                VActivityManager.get().setServiceForeground(componentName, iBinder, intValue, notification, z);
                return 0;
            } else {
                z2 = (((Integer) objArr[4]).intValue() & 1) != 0;
            }
            z = z2;
            VNotificationManager.get().dealNotification(intValue, notification, MethodProxy.getAppPkg());
            if (notification != null) {
                notification.icon = MethodProxy.getHostContext().getApplicationInfo().icon;
                Reflect.m8619on(notification).call("setSmallIcon", Icon.createWithResource(MethodProxy.getHostPkg(), notification.icon));
            }
            VActivityManager.get().setServiceForeground(componentName, iBinder, intValue, notification, z);
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setServiceForeground";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    @TargetApi(21)
    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$SetTaskDescription */
    /* loaded from: classes2.dex */
    static class SetTaskDescription extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            Application currentApplication;
            Drawable loadIcon;
            ActivityManager.TaskDescription taskDescription = (ActivityManager.TaskDescription) objArr[1];
            String label = taskDescription.getLabel();
            Bitmap icon = taskDescription.getIcon();
            if ((label == null || icon == null) && (currentApplication = VClientImpl.get().getCurrentApplication()) != null) {
                if (label == null) {
                    try {
                        label = currentApplication.getApplicationInfo().loadLabel(currentApplication.getPackageManager()).toString();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (icon == null && (loadIcon = currentApplication.getApplicationInfo().loadIcon(currentApplication.getPackageManager())) != null) {
                    icon = DrawableUtils.drawableToBitMap(loadIcon);
                }
                taskDescription = new ActivityManager.TaskDescription(label, icon, taskDescription.getPrimaryColor());
            }
            TaskDescriptionDelegate taskDescriptionDelegate = VirtualCore.get().getTaskDescriptionDelegate();
            if (taskDescriptionDelegate != null) {
                taskDescription = taskDescriptionDelegate.getTaskDescription(taskDescription);
            }
            objArr[1] = taskDescription;
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setTaskDescription";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivities */
    /* loaded from: classes2.dex */
    static class StartActivities extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            Intent[] intentArr = (Intent[]) ArrayUtils.getFirst(objArr, Intent[].class);
            String[] strArr = (String[]) ArrayUtils.getFirst(objArr, String[].class);
            int indexOfObject = ArrayUtils.indexOfObject(objArr, IBinder.class, 2);
            return Integer.valueOf(VActivityManager.get().startActivities(intentArr, strArr, indexOfObject != -1 ? (IBinder) objArr[indexOfObject] : null, (Bundle) ArrayUtils.getFirst(objArr, Bundle.class), VUserHandle.myUserId()));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivities";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivity */
    /* loaded from: classes2.dex */
    static class StartActivity extends MethodProxy {
        public static final String SCHEME_CONTENT = "content";
        public static final String SCHEME_FILE = "file";
        public static final String SCHEME_PACKAGE = "package";

        private boolean handleInstallRequest(Intent intent) {
            InputStream inputStream;
            Throwable th;
            FileOutputStream fileOutputStream;
            IOException e;
            IAppRequestListener appRequestListener = VirtualCore.get().getAppRequestListener();
            if (appRequestListener != null) {
                Uri data = intent.getData();
                if ("file".equals(data.getScheme())) {
                    try {
                        appRequestListener.onRequestInstall(new File(data.getPath()).getPath());
                        return true;
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                } else if ("content".equals(data.getScheme())) {
                    File file = new File(MethodProxy.getHostContext().getCacheDir(), data.getLastPathSegment());
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        inputStream = MethodProxy.getHostContext().getContentResolver().openInputStream(data);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                            try {
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read <= 0) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr, 0, read);
                                    }
                                    fileOutputStream.flush();
                                } catch (IOException e3) {
                                    e = e3;
                                    e.printStackTrace();
                                    FileUtils.closeQuietly(inputStream);
                                    FileUtils.closeQuietly(fileOutputStream);
                                    appRequestListener.onRequestInstall(file.getPath());
                                    return true;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream2 = fileOutputStream;
                                FileUtils.closeQuietly(inputStream);
                                FileUtils.closeQuietly(fileOutputStream2);
                                throw th;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            FileUtils.closeQuietly(inputStream);
                            FileUtils.closeQuietly(fileOutputStream2);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        fileOutputStream = null;
                        inputStream = null;
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                    }
                    FileUtils.closeQuietly(inputStream);
                    FileUtils.closeQuietly(fileOutputStream);
                    try {
                        appRequestListener.onRequestInstall(file.getPath());
                        return true;
                    } catch (RemoteException e6) {
                        e6.printStackTrace();
                    }
                }
            }
            return false;
        }

        private boolean handleUninstallRequest(Intent intent) {
            IAppRequestListener appRequestListener = VirtualCore.get().getAppRequestListener();
            if (appRequestListener == null) {
                return false;
            }
            Uri data = intent.getData();
            if (!"package".equals(data.getScheme())) {
                return false;
            }
            try {
                appRequestListener.onRequestUninstall(data.getSchemeSpecificPart());
                return true;
            } catch (RemoteException e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int i;
            String str;
            ActivityClientRecord activityRecord;
            Log.d("Q_M", "---->StartActivity 类");
            int indexOfObject = ArrayUtils.indexOfObject(objArr, Intent.class, 1);
            if (indexOfObject < 0) {
                return -1;
            }
            int indexOfObject2 = ArrayUtils.indexOfObject(objArr, IBinder.class, 2);
            Intent intent = (Intent) objArr[indexOfObject];
            intent.setDataAndType(intent.getData(), (String) objArr[indexOfObject + 1]);
            IBinder iBinder = indexOfObject2 >= 0 ? (IBinder) objArr[indexOfObject2] : null;
            int myUserId = VUserHandle.myUserId();
            if (ComponentUtils.isStubComponent(intent)) {
                return method.invoke(obj, objArr);
            }
            if ("android.intent.action.INSTALL_PACKAGE".equals(intent.getAction()) || ("android.intent.action.VIEW".equals(intent.getAction()) && "application/vnd.android.package-archive".equals(intent.getType()))) {
                if (handleInstallRequest(intent)) {
                    return 0;
                }
            } else if (("android.intent.action.UNINSTALL_PACKAGE".equals(intent.getAction()) || "android.intent.action.DELETE".equals(intent.getAction())) && "package".equals(intent.getScheme()) && handleUninstallRequest(intent)) {
                return 0;
            }
            Bundle bundle = (Bundle) ArrayUtils.getFirst(objArr, Bundle.class);
            if (iBinder != null) {
                str = (String) objArr[indexOfObject2 + 1];
                i = ((Integer) objArr[indexOfObject2 + 2]).intValue();
            } else {
                str = null;
                i = 0;
            }
            if (ChooserActivity.check(intent)) {
                intent.setComponent(new ComponentName(MethodProxy.getHostContext(), ChooserActivity.class));
                intent.putExtra(Constants.EXTRA_USER_HANDLE, myUserId);
                intent.putExtra(ChooserActivity.EXTRA_DATA, bundle);
                intent.putExtra(ChooserActivity.EXTRA_WHO, str);
                intent.putExtra(ChooserActivity.EXTRA_REQUEST_CODE, i);
                return method.invoke(obj, objArr);
            }
            if (Build.VERSION.SDK_INT >= 18) {
                objArr[indexOfObject - 1] = MethodProxy.getHostPkg();
            }
            if (!(intent.getScheme() == null || !intent.getScheme().equals("package") || intent.getData() == null || intent.getAction() == null || !intent.getAction().startsWith("android.settings."))) {
                intent.setData(Uri.parse("package:" + MethodProxy.getHostPkg()));
            }
            ActivityInfo resolveActivityInfo = VirtualCore.get().resolveActivityInfo(intent, myUserId);
            if (resolveActivityInfo == null) {
                VLog.m8613e("VActivityManager", "Unable to resolve activityInfo : " + intent, new Object[0]);
                Log.d("Q_M", "---->StartActivity who=" + obj);
                Log.d("Q_M", "---->StartActivity intent=" + intent);
                Log.d("Q_M", "---->StartActivity resultTo=" + iBinder);
                if (intent.toString().contains(EncodeUtils.decode("bXFxb3BlbnNka2FwaQ==")) || intent.toString().contains(EncodeUtils.decode("cXEuY29t")) || intent.toString().contains(EncodeUtils.decode("bXFxd3BhJTNBLy9pbS9jaGF0"))) {
                    return 0;
                }
                if (intent.getPackage() != null && isAppPkg(intent.getPackage())) {
                    return -1;
                }
                if (!VASettings.INTERCEPT_BACK_HOME || !"android.intent.action.MAIN".equals(intent.getAction()) || !intent.getCategories().contains("android.intent.category.HOME") || iBinder == null) {
                    return method.invoke(obj, objArr);
                }
                VActivityManager.get().finishActivity(iBinder);
                return 0;
            }
            int i2 = i;
            int startActivity = VActivityManager.get().startActivity(intent, resolveActivityInfo, iBinder, bundle, str, i2, VUserHandle.myUserId());
            if (!(startActivity == 0 || iBinder == null || i2 <= 0)) {
                VActivityManager.get().sendActivityResult(iBinder, str, i2);
            }
            if (!(iBinder == null || (activityRecord = VActivityManager.get().getActivityRecord(iBinder)) == null || activityRecord.activity == null)) {
                try {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme newTheme = activityRecord.activity.getResources().newTheme();
                    newTheme.applyStyle(resolveActivityInfo.getThemeResource(), true);
                    if (newTheme.resolveAttribute(16842926, typedValue, true)) {
                        TypedArray obtainStyledAttributes = newTheme.obtainStyledAttributes(typedValue.data, new int[]{16842936, 16842937});
                        activityRecord.activity.overridePendingTransition(obtainStyledAttributes.getResourceId(0, 0), obtainStyledAttributes.getResourceId(1, 0));
                        obtainStyledAttributes.recycle();
                    }
                } catch (Throwable unused) {
                }
            }
            return Integer.valueOf(startActivity);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivity";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivityAndWait */
    /* loaded from: classes2.dex */
    static class StartActivityAndWait extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivityAndWait";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivityAsCaller */
    /* loaded from: classes2.dex */
    static class StartActivityAsCaller extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivityAsCaller";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivityAsUser */
    /* loaded from: classes2.dex */
    static class StartActivityAsUser extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            Log.e("StartActivityAsUser", (String) objArr[0]);
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivityAsUser";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivityIntentSender */
    /* loaded from: classes2.dex */
    static class StartActivityIntentSender extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivityIntentSender";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartActivityWithConfig */
    /* loaded from: classes2.dex */
    static class StartActivityWithConfig extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startActivityWithConfig";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartNextMatchingActivity */
    /* loaded from: classes2.dex */
    static class StartNextMatchingActivity extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return false;
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startNextMatchingActivity";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartService */
    /* loaded from: classes2.dex */
    static class StartService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            IInterface iInterface = (IInterface) objArr[0];
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            if (intent.getComponent() != null && MethodProxy.getHostPkg().equals(intent.getComponent().getPackageName())) {
                return method.invoke(obj, objArr);
            }
            int myUserId = VUserHandle.myUserId();
            if (intent.getBooleanExtra("_VA_|_from_inner_", false)) {
                myUserId = intent.getIntExtra("_VA_|_user_id_", myUserId);
                intent = (Intent) intent.getParcelableExtra("_VA_|_intent_");
            } else if (MethodProxy.isServerProcess()) {
                myUserId = intent.getIntExtra("_VA_|_user_id_", -10000);
            }
            intent.setDataAndType(intent.getData(), str);
            if (VirtualCore.get().resolveServiceInfo(intent, VUserHandle.myUserId()) != null) {
                return VActivityManager.get().startService(iInterface, intent, str, myUserId);
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StartVoiceActivity */
    /* loaded from: classes2.dex */
    static class StartVoiceActivity extends StartActivity {
        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.proxies.p367am.MethodProxies.StartActivity, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "startVoiceActivity";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StopService */
    /* loaded from: classes2.dex */
    static class StopService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ResolveInfo resolveService;
            ServiceInfo serviceInfo;
            IInterface iInterface = (IInterface) objArr[0];
            Intent intent = (Intent) objArr[1];
            String str = (String) objArr[2];
            intent.setDataAndType(intent.getData(), str);
            ComponentName component = intent.getComponent();
            PackageManager pm = VirtualCore.getPM();
            if (!(component != null || (resolveService = pm.resolveService(intent, 0)) == null || (serviceInfo = resolveService.serviceInfo) == null)) {
                component = new ComponentName(serviceInfo.packageName, resolveService.serviceInfo.name);
            }
            if (component == null || MethodProxy.getHostPkg().equals(component.getPackageName())) {
                return method.invoke(obj, objArr);
            }
            return Integer.valueOf(VActivityManager.get().stopService(iInterface, intent, str));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "stopService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$StopServiceToken */
    /* loaded from: classes2.dex */
    static class StopServiceToken extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            IBinder iBinder = (IBinder) objArr[1];
            if (!VActivityManager.get().isVAServiceToken(iBinder)) {
                return method.invoke(obj, objArr);
            }
            int intValue = ((Integer) objArr[2]).intValue();
            if (componentName != null) {
                return Boolean.valueOf(VActivityManager.get().stopServiceToken(componentName, iBinder, intValue));
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "stopServiceToken";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$UnbindFinished */
    /* loaded from: classes2.dex */
    static class UnbindFinished extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            VActivityManager.get().unbindFinished((IBinder) objArr[0], (Intent) objArr[1], booleanValue);
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "unbindFinished";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$UnbindService */
    /* loaded from: classes2.dex */
    static class UnbindService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ServiceConnectionDelegate removeDelegate = ServiceConnectionDelegate.removeDelegate((IServiceConnection) objArr[0]);
            if (removeDelegate == null) {
                return method.invoke(obj, objArr);
            }
            return Boolean.valueOf(VActivityManager.get().unbindService(removeDelegate));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "unbindService";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess() || MethodProxy.isServerProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$UnstableProviderDied */
    /* loaded from: classes2.dex */
    static class UnstableProviderDied extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (objArr[0] == null) {
                return 0;
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "unstableProviderDied";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$UpdateDeviceOwner */
    /* loaded from: classes2.dex */
    static class UpdateDeviceOwner extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "updateDeviceOwner";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$RegisterReceiver */
    /* loaded from: classes2.dex */
    static class RegisterReceiver extends MethodProxy {
        public static final int IDX_IIntentReceiver;
        public static final int IDX_IntentFilter;
        public static final int IDX_RequiredPermission;
        public WeakHashMap<IBinder, IIntentReceiver> mProxyIIntentReceivers = new WeakHashMap<>();

        static {
            int i = 2;
            IDX_IIntentReceiver = Build.VERSION.SDK_INT >= 15 ? 2 : 1;
            IDX_RequiredPermission = Build.VERSION.SDK_INT >= 15 ? 4 : 3;
            if (Build.VERSION.SDK_INT >= 15) {
                i = 3;
            }
            IDX_IntentFilter = i;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            final IBinder asBinder;
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            objArr[IDX_RequiredPermission] = null;
            SpecialComponentList.protectIntentFilter((IntentFilter) objArr[IDX_IntentFilter]);
            int length = objArr.length;
            int i = IDX_IIntentReceiver;
            if (length > i && IIntentReceiver.class.isInstance(objArr[i])) {
                IInterface iInterface = (IInterface) objArr[IDX_IIntentReceiver];
                if (!IIntentReceiverProxy.class.isInstance(iInterface) && (asBinder = iInterface.asBinder()) != null) {
                    asBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.lody.virtual.client.hook.proxies.am.MethodProxies.RegisterReceiver.1
                        @Override // android.os.IBinder.DeathRecipient
                        public void binderDied() {
                            asBinder.unlinkToDeath(this, 0);
                            RegisterReceiver.this.mProxyIIntentReceivers.remove(asBinder);
                        }
                    }, 0);
                    IIntentReceiver iIntentReceiver = this.mProxyIIntentReceivers.get(asBinder);
                    if (iIntentReceiver == null) {
                        iIntentReceiver = new IIntentReceiverProxy(iInterface);
                        this.mProxyIIntentReceivers.put(asBinder, iIntentReceiver);
                    }
                    WeakReference weakReference = LoadedApk.ReceiverDispatcher.InnerReceiver.mDispatcher.get(iInterface);
                    if (weakReference != null) {
                        LoadedApk.ReceiverDispatcher.mIIntentReceiver.set(weakReference.get(), iIntentReceiver);
                        objArr[IDX_IIntentReceiver] = iIntentReceiver;
                    }
                }
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "registerReceiver";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }

        /* renamed from: com.lody.virtual.client.hook.proxies.am.MethodProxies$RegisterReceiver$IIntentReceiverProxy */
        /* loaded from: classes2.dex */
        private static class IIntentReceiverProxy extends IIntentReceiver.Stub {
            public IInterface mOld;

            public IIntentReceiverProxy(IInterface iInterface) {
                this.mOld = iInterface;
            }

            private boolean accept(Intent intent) {
                int intExtra = intent.getIntExtra("_VA_|_uid_", -1);
                if (intExtra != -1) {
                    return VClientImpl.get().getVUid() == intExtra;
                }
                int intExtra2 = intent.getIntExtra("_VA_|_user_id_", -1);
                return intExtra2 == -1 || intExtra2 == VUserHandle.myUserId();
            }

            @Override // android.content.IIntentReceiver
            public void performReceive(Intent intent, int i, String str, Bundle bundle, boolean z, boolean z2, int i2) throws RemoteException {
                Intent intent2 = intent;
                if (accept(intent)) {
                    if (intent.hasExtra("_VA_|_intent_")) {
                        intent2 = (Intent) intent.getParcelableExtra("_VA_|_intent_");
                    }
                    SpecialComponentList.unprotectIntent(intent2);
                    if (Build.VERSION.SDK_INT > 16) {
                        IIntentReceiverJB.performReceive.call(this.mOld, intent2, Integer.valueOf(i), str, bundle, Boolean.valueOf(z), Boolean.valueOf(z2), Integer.valueOf(i2));
                    } else {
                        mirror.android.content.IIntentReceiver.performReceive.call(this.mOld, intent2, Integer.valueOf(i), str, bundle, Boolean.valueOf(z), Boolean.valueOf(z2));
                    }
                }
            }

            public void performReceive(Intent intent, int i, String str, Bundle bundle, boolean z, boolean z2) throws RemoteException {
                performReceive(intent, i, str, bundle, z, z2, 0);
            }
        }
    }
}
