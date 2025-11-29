package com.lody.virtual.client.core;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import com.lody.virtual.C4379R;
import com.lody.virtual.client.VClientImpl;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.env.VirtualRuntime;
import com.lody.virtual.client.fixer.ContextFixer;
import com.lody.virtual.client.hook.delegate.ComponentDelegate;
import com.lody.virtual.client.hook.delegate.PhoneInfoDelegate;
import com.lody.virtual.client.hook.delegate.TaskDescriptionDelegate;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.client.ipc.VPackageManager;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.helper.compat.BundleCompat;
import com.lody.virtual.helper.ipcbus.IPCBus;
import com.lody.virtual.helper.ipcbus.IPCSingleton;
import com.lody.virtual.helper.ipcbus.IServerCache;
import com.lody.virtual.helper.utils.BitmapUtils;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.InstallResult;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.ServiceCache;
import com.lody.virtual.server.interfaces.IAppManager;
import com.lody.virtual.server.interfaces.IAppRequestListener;
import com.lody.virtual.server.interfaces.IPackageObserver;
import com.lody.virtual.server.interfaces.IUiCallback;
import dalvik.system.DexFile;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import mirror.android.app.ActivityThread;

/* loaded from: classes2.dex */
public final class VirtualCore {
    public static final int GET_HIDDEN_APP = 1;
    @SuppressLint({"StaticFieldLeak"})
    public static VirtualCore gCore = new VirtualCore();
    public ComponentDelegate componentDelegate;
    public Context context;
    public PackageInfo hostPkgInfo;
    public String hostPkgName;
    public boolean isStartUp;
    public String mainProcessName;
    public Object mainThread;
    public PhoneInfoDelegate phoneInfoDelegate;
    public String processName;
    public ProcessType processType;
    public int systemPid;
    public TaskDescriptionDelegate taskDescriptionDelegate;
    public PackageManager unHookPackageManager;
    public final int myUid = Process.myUid();
    public IPCSingleton<IAppManager> singleton = new IPCSingleton<>(IAppManager.class);
    public ConditionVariable initLock = new ConditionVariable();

    /* renamed from: com.lody.virtual.client.core.VirtualCore$3 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C43903 {
        public static final /* synthetic */ int[] $SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType = new int[ProcessType.values().length];

        static {
            try {
                $SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType[ProcessType.Main.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType[ProcessType.VAppClient.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType[ProcessType.Server.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType[ProcessType.CHILD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface AppRequestListener {
        void onRequestInstall(String str);

        void onRequestUninstall(String str);
    }

    /* loaded from: classes2.dex */
    public interface OnEmitShortcutListener {
        Bitmap getIcon(Bitmap bitmap);

        String getName(String str);

        String getNameEx(String str, String str2, int i);
    }

    /* loaded from: classes2.dex */
    public static abstract class PackageObserver extends IPackageObserver.Stub {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum ProcessType {
        Server,
        VAppClient,
        Main,
        CHILD
    }

    /* loaded from: classes2.dex */
    public static abstract class UiCallback extends IUiCallback.Stub {
    }

    /* loaded from: classes2.dex */
    public class VReceiver extends BroadcastReceiver {
        public VReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class VirtualInitializer {
        public void onChildProcess() {
        }

        public void onMainProcess() {
        }

        public void onServerProcess() {
        }

        public void onVirtualProcess() {
        }
    }

    private void detectProcessType() {
        this.hostPkgName = this.context.getApplicationInfo().packageName;
        this.mainProcessName = this.context.getApplicationInfo().processName;
        this.processName = ActivityThread.getProcessName.call(this.mainThread, new Object[0]);
        if (this.processName.equals(this.mainProcessName)) {
            this.processType = ProcessType.Main;
        } else if (this.processName.endsWith(Constants.SERVER_PROCESS_NAME)) {
            this.processType = ProcessType.Server;
        } else if (VActivityManager.get().isAppProcess(this.processName)) {
            this.processType = ProcessType.VAppClient;
        } else {
            this.processType = ProcessType.CHILD;
        }
        if (isVAppProcess()) {
            this.systemPid = VActivityManager.get().getSystemPid();
        }
    }

    public static VirtualCore get() {
        return gCore;
    }

    public static PackageManager getPM() {
        return get().getPackageManager();
    }

    private IAppManager getService() {
        return this.singleton.get();
    }

    public static IUiCallback getUiCallback(Intent intent) {
        if (intent == null || !"android.intent.action.MAIN".equals(intent.getAction())) {
            return null;
        }
        try {
            Bundle bundleExtra = intent.getBundleExtra("_VA_|_sender_");
            if (bundleExtra != null) {
                return IUiCallback.Stub.asInterface(BundleCompat.getBinder(bundleExtra, "_VA_|_ui_callback_"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Object mainThread() {
        return get().mainThread;
    }

    public void addVisibleOutsidePackage(String str) {
        try {
            getService().addVisibleOutsidePackage(str);
        } catch (RemoteException e) {
            VirtualRuntime.crash(e);
        }
    }

    public void clearAppRequestListener() {
        try {
            getService().clearAppRequestListener();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public boolean createShortcut(int i, String str, OnEmitShortcutListener onEmitShortcutListener) {
        return createShortcut(i, str, null, onEmitShortcutListener);
    }

    public Intent fetchLJRVALaunchIntent(String str, int i) {
        VPackageManager vPackageManager = VPackageManager.get();
        Intent intent = new Intent("com.jr1024ks328uhuqzk.MAIN");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = vPackageManager.queryIntentActivities(intent, intent.resolveType(this.context), 0, i);
        ActivityInfo activityInfo = null;
        if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
            return null;
        }
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResolveInfo next = it.next();
            if (next.activityInfo.enabled) {
                activityInfo = next.activityInfo;
                break;
            }
        }
        if (activityInfo == null) {
            activityInfo = queryIntentActivities.get(0).activityInfo;
        }
        Intent intent2 = new Intent(intent);
        intent2.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public IAppRequestListener getAppRequestListener() {
        try {
            return getService().getAppRequestListener();
        } catch (RemoteException e) {
            return (IAppRequestListener) VirtualRuntime.crash(e);
        }
    }

    public ComponentDelegate getComponentDelegate() {
        ComponentDelegate componentDelegate = this.componentDelegate;
        return componentDelegate == null ? ComponentDelegate.EMPTY : componentDelegate;
    }

    public Context getContext() {
        return this.context;
    }

    public String getEngineProcessName() {
        return this.context.getString(C4379R.string.engine_process_name);
    }

    public int[] getGids() {
        return this.hostPkgInfo.gids;
    }

    public String getHostPkg() {
        return this.hostPkgName;
    }

    public ConditionVariable getInitLock() {
        return this.initLock;
    }

    public int getInstalledAppCount() {
        try {
            return getService().getInstalledAppCount();
        } catch (RemoteException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public InstalledAppInfo getInstalledAppInfo(String str, int i) {
        try {
            return getService().getInstalledAppInfo(str, i);
        } catch (RemoteException unused) {
            return null;
        }
    }

    public List<InstalledAppInfo> getInstalledApps(int i) {
        try {
            return getService().getInstalledApps(i);
        } catch (RemoteException e) {
            return (List) VirtualRuntime.crash(e);
        }
    }

    public List<InstalledAppInfo> getInstalledAppsAsUser(int i, int i2) {
        try {
            return getService().getInstalledAppsAsUser(i, i2);
        } catch (RemoteException e) {
            return (List) VirtualRuntime.crash(e);
        }
    }

    public Intent getLaunchIntent(String str, int i) {
        Intent fetchLJRVALaunchIntent = fetchLJRVALaunchIntent(str, i);
        if (fetchLJRVALaunchIntent != null) {
            return fetchLJRVALaunchIntent;
        }
        VPackageManager vPackageManager = VPackageManager.get();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.INFO");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = vPackageManager.queryIntentActivities(intent, intent.resolveType(this.context), 0, i);
        if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
            intent.removeCategory("android.intent.category.INFO");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(str);
            queryIntentActivities = vPackageManager.queryIntentActivities(intent, intent.resolveType(this.context), 0, i);
        }
        ActivityInfo activityInfo = null;
        if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
            return null;
        }
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResolveInfo next = it.next();
            if (next.activityInfo.enabled) {
                activityInfo = next.activityInfo;
                break;
            }
        }
        if (activityInfo == null) {
            activityInfo = queryIntentActivities.get(0).activityInfo;
        }
        Intent intent2 = new Intent(intent);
        intent2.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        intent2.setClassName(activityInfo.packageName, activityInfo.name);
        return intent2;
    }

    public String getMainProcessName() {
        return this.mainProcessName;
    }

    public int[] getPackageInstalledUsers(String str) {
        try {
            return getService().getPackageInstalledUsers(str);
        } catch (RemoteException e) {
            return (int[]) VirtualRuntime.crash(e);
        }
    }

    public PackageManager getPackageManager() {
        return this.context.getPackageManager();
    }

    public PhoneInfoDelegate getPhoneInfoDelegate() {
        return this.phoneInfoDelegate;
    }

    public String getProcessName() {
        return this.processName;
    }

    public Resources getResources(String str) throws Resources.NotFoundException {
        InstalledAppInfo installedAppInfo = getInstalledAppInfo(str, 0);
        if (installedAppInfo != null) {
            AssetManager newInstance = mirror.android.content.res.AssetManager.ctor.newInstance();
            mirror.android.content.res.AssetManager.addAssetPath.call(newInstance, installedAppInfo.apkPath);
            Resources resources = this.context.getResources();
            return new Resources(newInstance, resources.getDisplayMetrics(), resources.getConfiguration());
        }
        throw new Resources.NotFoundException(str);
    }

    public int getSystemPid() {
        return this.systemPid;
    }

    public TaskDescriptionDelegate getTaskDescriptionDelegate() {
        return this.taskDescriptionDelegate;
    }

    public PackageManager getUnHookPackageManager() {
        return this.unHookPackageManager;
    }

    public void initialize(VirtualInitializer virtualInitializer) {
        if (virtualInitializer != null) {
            int i = C43903.$SwitchMap$com$lody$virtual$client$core$VirtualCore$ProcessType[this.processType.ordinal()];
            if (i == 1) {
                virtualInitializer.onMainProcess();
            } else if (i == 2) {
                virtualInitializer.onVirtualProcess();
            } else if (i == 3) {
                virtualInitializer.onServerProcess();
            } else if (i == 4) {
                virtualInitializer.onChildProcess();
            }
        } else {
            throw new IllegalStateException("Initializer = NULL");
        }
    }

    public InstallResult installPackage(String str, int i) {
        try {
            return getService().installPackage(str, i);
        } catch (RemoteException e) {
            return (InstallResult) VirtualRuntime.crash(e);
        }
    }

    public boolean installPackageAsUser(int i, String str) {
        try {
            return getService().installPackageAsUser(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAppInstalled(String str) {
        try {
            return getService().isAppInstalled(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAppInstalledAsUser(int i, String str) {
        try {
            return getService().isAppInstalledAsUser(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAppRunning(String str, int i) {
        return VActivityManager.get().isAppRunning(str, i);
    }

    public boolean isChildProcess() {
        return ProcessType.CHILD == this.processType;
    }

    public boolean isEngineLaunched() {
        String engineProcessName = getEngineProcessName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) this.context.getSystemService(ServiceManagerNative.ACTIVITY)).getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.endsWith(engineProcessName)) {
                return true;
            }
        }
        return false;
    }

    public boolean isMainProcess() {
        return ProcessType.Main == this.processType;
    }

    public boolean isOutsideInstalled(String str) {
        try {
            return this.unHookPackageManager.getApplicationInfo(str, 0) != null;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public boolean isOutsidePackageVisible(String str) {
        try {
            return getService().isOutsidePackageVisible(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isPackageLaunchable(String str) {
        InstalledAppInfo installedAppInfo = getInstalledAppInfo(str, 0);
        return (installedAppInfo == null || getLaunchIntent(str, installedAppInfo.getInstalledUsers()[0]) == null) ? false : true;
    }

    public boolean isPackageLaunched(int i, String str) {
        try {
            return getService().isPackageLaunched(i, str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isServerProcess() {
        return ProcessType.Server == this.processType;
    }

    public boolean isStartup() {
        return this.isStartUp;
    }

    public boolean isVAppProcess() {
        return ProcessType.VAppClient == this.processType;
    }

    public void killAllApps() {
        VActivityManager.get().killAllApps();
    }

    public void killApp(String str, int i) {
        VActivityManager.get().killAppByPkg(str, i);
    }

    public int myUid() {
        return this.myUid;
    }

    public int myUserId() {
        return VUserHandle.getUserId(this.myUid);
    }

    @Deprecated
    public void preOpt(String str) throws IOException {
        InstalledAppInfo installedAppInfo = getInstalledAppInfo(str, 0);
        if (installedAppInfo != null && !installedAppInfo.dependSystem) {
            DexFile.loadDex(installedAppInfo.apkPath, installedAppInfo.getOdexFile().getPath(), 0).close();
        }
    }

    public void registerObserver(IPackageObserver iPackageObserver) {
        try {
            getService().registerObserver(iPackageObserver);
        } catch (RemoteException e) {
            VirtualRuntime.crash(e);
        }
    }

    public boolean removeShortcut(int i, String str, Intent intent, OnEmitShortcutListener onEmitShortcutListener) {
        String str2;
        InstalledAppInfo installedAppInfo = getInstalledAppInfo(str, 0);
        if (installedAppInfo == null) {
            return false;
        }
        try {
            String charSequence = installedAppInfo.getApplicationInfo(i).loadLabel(this.context.getPackageManager()).toString();
            if (onEmitShortcutListener == null || (str2 = onEmitShortcutListener.getNameEx(str, charSequence, i)) == null) {
                str2 = charSequence;
            }
            Intent launchIntent = getLaunchIntent(str, i);
            if (launchIntent == null) {
                return false;
            }
            Intent intent2 = new Intent();
            intent2.setClassName(getHostPkg(), Constants.SHORTCUT_PROXY_ACTIVITY_NAME);
            intent2.addCategory("android.intent.category.DEFAULT");
            if (intent != null) {
                intent2.putExtra("_VA_|_splash_", intent.toUri(0));
            }
            intent2.putExtra("_VA_|_intent_", launchIntent);
            intent2.putExtra("_VA_|_uri_", launchIntent.toUri(0));
            intent2.putExtra("_VA_|_user_id_", VUserHandle.myUserId());
            Intent intent3 = new Intent();
            intent3.putExtra("android.intent.extra.shortcut.INTENT", intent2);
            intent3.putExtra("android.intent.extra.shortcut.NAME", str2);
            intent3.setAction("com.android.launcher.action.UNINSTALL_SHORTCUT");
            this.context.sendBroadcast(intent3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void removeVisibleOutsidePackage(String str) {
        try {
            getService().removeVisibleOutsidePackage(str);
        } catch (RemoteException e) {
            VirtualRuntime.crash(e);
        }
    }

    public synchronized ActivityInfo resolveActivityInfo(Intent intent, int i) {
        ActivityInfo activityInfo;
        activityInfo = null;
        if (intent.getComponent() == null) {
            ResolveInfo resolveIntent = VPackageManager.get().resolveIntent(intent, intent.getType(), 0, i);
            if (!(resolveIntent == null || resolveIntent.activityInfo == null)) {
                activityInfo = resolveIntent.activityInfo;
                intent.setClassName(activityInfo.packageName, activityInfo.name);
            }
        } else {
            activityInfo = resolveActivityInfo(intent.getComponent(), i);
        }
        if (!(activityInfo == null || activityInfo.targetActivity == null)) {
            ComponentName componentName = new ComponentName(activityInfo.packageName, activityInfo.targetActivity);
            activityInfo = VPackageManager.get().getActivityInfo(componentName, 0, i);
            intent.setComponent(componentName);
        }
        return activityInfo;
    }

    public ServiceInfo resolveServiceInfo(Intent intent, int i) {
        try {
            ResolveInfo resolveService = VPackageManager.get().resolveService(intent, intent.getType(), 0, i);
            if (resolveService != null) {
                return resolveService.serviceInfo;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void scanApps() {
        try {
            getService().scanApps();
        } catch (RemoteException unused) {
        }
    }

    public void setAppRequestListener(final AppRequestListener appRequestListener) {
        try {
            getService().setAppRequestListener(new IAppRequestListener.Stub() { // from class: com.lody.virtual.client.core.VirtualCore.2
                @Override // com.lody.virtual.server.interfaces.IAppRequestListener
                public void onRequestInstall(final String str) {
                    VirtualRuntime.getUIHandler().post(new Runnable() { // from class: com.lody.virtual.client.core.VirtualCore.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            appRequestListener.onRequestInstall(str);
                        }
                    });
                }

                @Override // com.lody.virtual.server.interfaces.IAppRequestListener
                public void onRequestUninstall(final String str) {
                    VirtualRuntime.getUIHandler().post(new Runnable() { // from class: com.lody.virtual.client.core.VirtualCore.2.2
                        @Override // java.lang.Runnable
                        public void run() {
                            appRequestListener.onRequestUninstall(str);
                        }
                    });
                }
            });
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setComponentDelegate(ComponentDelegate componentDelegate) {
        this.componentDelegate = componentDelegate;
    }

    public void setCrashHandler(CrashHandler crashHandler) {
        VClientImpl.get().setCrashHandler(crashHandler);
    }

    public void setPackageHidden(int i, String str, boolean z) {
        try {
            getService().setPackageHidden(i, str, z);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setPhoneInfoDelegate(PhoneInfoDelegate phoneInfoDelegate) {
        this.phoneInfoDelegate = phoneInfoDelegate;
    }

    public void setTaskDescriptionDelegate(TaskDescriptionDelegate taskDescriptionDelegate) {
        this.taskDescriptionDelegate = taskDescriptionDelegate;
    }

    public void setUiCallback(Intent intent, IUiCallback iUiCallback) {
        if (iUiCallback != null) {
            Bundle bundle = new Bundle();
            BundleCompat.putBinder(bundle, "_VA_|_ui_callback_", iUiCallback.asBinder());
            intent.putExtra("_VA_|_sender_", bundle);
        }
    }

    public void startup(Context context) throws Throwable {
        if (!this.isStartUp) {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                VLog.m8613e("VirtualCore", "VirtualCore.startup() must called in main thread.", new Object[0]);
            }
            VASettings.STUB_CP_AUTHORITY = context.getPackageName() + "." + VASettings.STUB_DEF_AUTHORITY;
            ServiceManagerNative.SERVICE_CP_AUTH = context.getPackageName() + "." + ServiceManagerNative.SERVICE_DEF_AUTH;
            this.context = context;
            this.mainThread = ActivityThread.currentActivityThread.call(new Object[0]);
            this.unHookPackageManager = context.getPackageManager();
            this.hostPkgInfo = this.unHookPackageManager.getPackageInfo(context.getPackageName(), 8);
            IPCBus.initialize(new IServerCache() { // from class: com.lody.virtual.client.core.VirtualCore.1
                @Override // com.lody.virtual.helper.ipcbus.IServerCache
                public void join(String str, IBinder iBinder) {
                    ServiceCache.addService(str, iBinder);
                }

                @Override // com.lody.virtual.helper.ipcbus.IServerCache
                public IBinder query(String str) {
                    return ServiceManagerNative.getService(str);
                }
            });
            detectProcessType();
            InvocationStubManager invocationStubManager = InvocationStubManager.getInstance();
            invocationStubManager.init();
            invocationStubManager.injectAll();
            ContextFixer.fixContext(context);
            this.isStartUp = true;
            ConditionVariable conditionVariable = this.initLock;
            if (conditionVariable != null) {
                conditionVariable.open();
                this.initLock = null;
            }
        }
    }

    public boolean uninstallPackage(String str) {
        try {
            return getService().uninstallPackage(str);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public boolean uninstallPackageAsUser(String str, int i) {
        try {
            return getService().uninstallPackageAsUser(str, i);
        } catch (RemoteException unused) {
            return false;
        }
    }

    public void unregisterObserver(IPackageObserver iPackageObserver) {
        try {
            getService().unregisterObserver(iPackageObserver);
        } catch (RemoteException e) {
            VirtualRuntime.crash(e);
        }
    }

    public void waitForEngine() {
        ServiceManagerNative.ensureServerStarted();
    }

    public boolean createShortcut(int i, String str, Intent intent, OnEmitShortcutListener onEmitShortcutListener) {
        try {
            InstalledAppInfo installedAppInfo = getInstalledAppInfo(str, 0);
            if (installedAppInfo == null) {
                return false;
            }
            ApplicationInfo applicationInfo = installedAppInfo.getApplicationInfo(i);
            PackageManager packageManager = this.context.getPackageManager();
            try {
                String charSequence = applicationInfo.loadLabel(packageManager).toString();
                Bitmap drawableToBitmap = BitmapUtils.drawableToBitmap(applicationInfo.loadIcon(packageManager));
                if (onEmitShortcutListener != null) {
                    String nameEx = onEmitShortcutListener.getNameEx(str, charSequence, i);
                    if (nameEx != null) {
                        charSequence = nameEx;
                    }
                    Bitmap icon = onEmitShortcutListener.getIcon(drawableToBitmap);
                    if (icon != null) {
                        drawableToBitmap = icon;
                    }
                }
                try {
                    if (drawableToBitmap.getByteCount() > 1000000) {
                        return false;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                Intent launchIntent = getLaunchIntent(str, i);
                if (launchIntent == null) {
                    return false;
                }
                Intent intent2 = new Intent();
                intent2.setClassName(getHostPkg(), Constants.SHORTCUT_PROXY_ACTIVITY_NAME);
                intent2.addCategory("android.intent.category.DEFAULT");
                if (intent != null) {
                    intent2.putExtra("_VA_|_splash_", intent.toUri(0));
                }
                intent2.putExtra("_VA_|_intent_", launchIntent);
                intent2.putExtra("_VA_|_uri_", launchIntent.toUri(0));
                intent2.putExtra("_VA_|_user_id_", i);
                if (Build.VERSION.SDK_INT >= 26) {
                    ShortcutManager shortcutManager = (ShortcutManager) this.context.getSystemService("shortcut");
                    if (shortcutManager == null) {
                        return false;
                    }
                    if (shortcutManager.isRequestPinShortcutSupported()) {
                        try {
                            Intent intent3 = new Intent();
                            intent3.setAction("com.sk.vxpmain");
                            intent3.putExtra("pArgsToLaunch", str);
                            intent3.putExtra("dwUserID", i);
                            Context context = this.context;
                            shortcutManager.requestPinShortcut(new ShortcutInfo.Builder(context, launchIntent.toUri(0) + i).setIcon(Icon.createWithBitmap(drawableToBitmap)).setShortLabel(charSequence).setIntent(intent3).build(), PendingIntent.getBroadcast(this.context, 0, new Intent(this.context, VReceiver.class), 134217728).getIntentSender());
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                } else {
                    try {
                        Intent intent4 = new Intent();
                        intent4.putExtra("android.intent.extra.shortcut.INTENT", intent2);
                        intent4.putExtra("android.intent.extra.shortcut.NAME", charSequence);
                        intent4.putExtra("duplicate", true);
                        intent4.putExtra("android.intent.extra.shortcut.ICON", drawableToBitmap);
                        intent4.setAction("com.android.launcher.action.INSTALL_SHORTCUT");
                        this.context.sendBroadcast(intent4);
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                    }
                }
                return true;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
            return false;
        }
    }

    public ActivityInfo resolveActivityInfo(ComponentName componentName, int i) {
        return VPackageManager.get().getActivityInfo(componentName, 0, i);
    }
}
