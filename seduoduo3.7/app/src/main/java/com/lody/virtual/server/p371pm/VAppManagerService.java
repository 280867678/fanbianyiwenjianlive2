package com.lody.virtual.server.p371pm;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.lody.virtual.GmsSupport;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.helper.collection.IntArray;
import com.lody.virtual.helper.utils.ArrayUtils;
import com.lody.virtual.helper.utils.FileUtils;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VEnvironment;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.InstallResult;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.sandxposed.XposedModuleProfile;
import com.lody.virtual.server.accounts.VAccountManagerService;
import com.lody.virtual.server.interfaces.IAppManager;
import com.lody.virtual.server.interfaces.IAppRequestListener;
import com.lody.virtual.server.interfaces.IPackageObserver;
import com.lody.virtual.server.p370am.BroadcastSystem;
import com.lody.virtual.server.p370am.UidSystem;
import com.lody.virtual.server.p370am.VActivityManagerService;
import com.lody.virtual.server.p371pm.parser.PackageParserEx;
import com.lody.virtual.server.p371pm.parser.VPackage;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.lody.virtual.server.pm.VAppManagerService */
/* loaded from: classes2.dex */
public class VAppManagerService implements IAppManager {
    public static final String TAG = "VAppManagerService";
    public static final AtomicReference<VAppManagerService> sService = new AtomicReference<>();
    public IAppRequestListener mAppRequestListener;
    public boolean mBooting;
    public final UidSystem mUidSystem = new UidSystem();
    public final PackagePersistenceLayer mPersistenceLayer = new PackagePersistenceLayer(this);
    public final Set<String> mVisibleOutsidePackages = new HashSet();
    public RemoteCallbackList<IPackageObserver> mRemoteCallbackList = new RemoteCallbackList<>();

    private boolean canUpdate(VPackage vPackage, VPackage vPackage2, int i) {
        if ((i & 8) == 0 || vPackage.mVersionCode >= vPackage2.mVersionCode) {
            return (i & 2) == 0 && (i & 4) != 0;
        }
        return true;
    }

    private void chmodPackageDictionary(File file) {
        try {
            if (Build.VERSION.SDK_INT >= 21 && !FileUtils.isSymlink(file)) {
                FileUtils.chmod(file.getParentFile().getAbsolutePath(), 493);
                FileUtils.chmod(file.getAbsolutePath(), 493);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cleanUpResidualFiles(PackageSetting packageSetting) {
        FileUtils.deleteDir(VEnvironment.getDataAppPackageDirectory(packageSetting.packageName));
        for (int i : VUserManagerService.get().getUserIds()) {
            FileUtils.deleteDir(VEnvironment.getDataUserPackageDirectory(i, packageSetting.packageName));
        }
    }

    public static VAppManagerService get() {
        return sService.get();
    }

    private boolean loadPackageInnerLocked(PackageSetting packageSetting) {
        if (packageSetting.dependSystem && !VirtualCore.get().isOutsideInstalled(packageSetting.packageName)) {
            return false;
        }
        File packageCacheFile = VEnvironment.getPackageCacheFile(packageSetting.packageName);
        VPackage vPackage = null;
        try {
            vPackage = PackageParserEx.readPackageCache(packageSetting.packageName);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (vPackage == null || vPackage.packageName == null) {
            return false;
        }
        chmodPackageDictionary(packageCacheFile);
        PackageCacheManager.put(vPackage, packageSetting);
        BroadcastSystem.get().startApp(vPackage);
        return true;
    }

    private void notifyAppInstalled(PackageSetting packageSetting, int i) {
        String str = packageSetting.packageName;
        int beginBroadcast = this.mRemoteCallbackList.beginBroadcast();
        while (true) {
            int i2 = beginBroadcast - 1;
            if (beginBroadcast > 0) {
                if (i == -1) {
                    try {
                        sendInstalledBroadcast(str);
                        this.mRemoteCallbackList.getBroadcastItem(i2).onPackageInstalled(str);
                        this.mRemoteCallbackList.getBroadcastItem(i2).onPackageInstalledAsUser(0, str);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.mRemoteCallbackList.getBroadcastItem(i2).onPackageInstalledAsUser(i, str);
                }
                beginBroadcast = i2;
            } else {
                this.mRemoteCallbackList.finishBroadcast();
                VAccountManagerService.get().refreshAuthenticatorCache(null);
                return;
            }
        }
    }

    private void notifyAppUninstalled(PackageSetting packageSetting, int i) {
        String str = packageSetting.packageName;
        int beginBroadcast = this.mRemoteCallbackList.beginBroadcast();
        while (true) {
            int i2 = beginBroadcast - 1;
            if (beginBroadcast > 0) {
                if (i == -1) {
                    try {
                        sendUninstalledBroadcast(str);
                        this.mRemoteCallbackList.getBroadcastItem(i2).onPackageUninstalled(str);
                        this.mRemoteCallbackList.getBroadcastItem(i2).onPackageUninstalledAsUser(0, str);
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.mRemoteCallbackList.getBroadcastItem(i2).onPackageUninstalledAsUser(i, str);
                }
                beginBroadcast = i2;
            } else {
                this.mRemoteCallbackList.finishBroadcast();
                VAccountManagerService.get().refreshAuthenticatorCache(null);
                return;
            }
        }
    }

    private void sendInstalledBroadcast(String str) {
        Intent intent = new Intent("android.intent.action.PACKAGE_ADDED");
        intent.setData(Uri.parse("package:" + str));
        VActivityManagerService.get().sendBroadcastAsUser(intent, VUserHandle.ALL);
    }

    private void sendUninstalledBroadcast(String str) {
        Intent intent = new Intent("android.intent.action.PACKAGE_REMOVED");
        intent.setData(Uri.parse("package:" + str));
        VActivityManagerService.get().sendBroadcastAsUser(intent, VUserHandle.ALL);
    }

    public static void systemReady() {
        VEnvironment.systemReady();
        VAppManagerService vAppManagerService = new VAppManagerService();
        vAppManagerService.mUidSystem.initUidList();
        sService.set(vAppManagerService);
    }

    private void uninstallPackageFully(PackageSetting packageSetting) {
        String str = packageSetting.packageName;
        try {
            try {
                BroadcastSystem.get().stopApp(str);
                VActivityManagerService.get().killAppByPkg(str, -1);
                VEnvironment.getPackageResourcePath(str).delete();
                FileUtils.deleteDir(VEnvironment.getDataAppPackageDirectory(str));
                VEnvironment.getOdexFile(str).delete();
                for (int i : VUserManagerService.get().getUserIds()) {
                    FileUtils.deleteDir(VEnvironment.getDataUserPackageDirectory(i, str));
                }
                PackageCacheManager.remove(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            notifyAppUninstalled(packageSetting, -1);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void addVisibleOutsidePackage(String str) {
        if (str != null) {
            this.mVisibleOutsidePackages.add(str);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void clearAppRequestListener() {
        this.mAppRequestListener = null;
    }

    public int getAppId(String str) {
        PackageSetting setting = PackageCacheManager.getSetting(str);
        if (setting != null) {
            return setting.appId;
        }
        return -1;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public IAppRequestListener getAppRequestListener() {
        return this.mAppRequestListener;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public int getInstalledAppCount() {
        return PackageCacheManager.PACKAGE_CACHE.size();
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public InstalledAppInfo getInstalledAppInfo(String str, int i) {
        synchronized (PackageCacheManager.class) {
            if (str != null) {
                PackageSetting setting = PackageCacheManager.getSetting(str);
                if (setting != null) {
                    return setting.getAppInfo();
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public List<InstalledAppInfo> getInstalledApps(int i) {
        ArrayList arrayList = new ArrayList(getInstalledAppCount());
        boolean z = true;
        boolean z2 = (268435456 & i) != 0;
        boolean z3 = (536870912 & i) != 0;
        if ((i & InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE) == 0) {
            z = false;
        }
        for (VPackage vPackage : PackageCacheManager.PACKAGE_CACHE.values()) {
            if (z3) {
                if (vPackage.xposedModule == null) {
                    arrayList.add(((PackageSetting) vPackage.mExtras).getAppInfo());
                }
            } else if (!z2 || vPackage.xposedModule != null) {
                if (!z || (XposedModuleProfile.isXposedEnable() && XposedModuleProfile.isModuleEnable(vPackage.packageName))) {
                    PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                    if (!GmsSupport.GOOGLE_SERVICE.contains(packageSetting.getAppInfo().packageName) && !GmsSupport.GOOGLE_APP.contains(packageSetting.getAppInfo().packageName)) {
                        arrayList.add(packageSetting.getAppInfo());
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public List<InstalledAppInfo> getInstalledAppsAsUser(int i, int i2) {
        ArrayList arrayList = new ArrayList(getInstalledAppCount());
        for (VPackage vPackage : PackageCacheManager.PACKAGE_CACHE.values()) {
            PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
            boolean isInstalled = packageSetting.isInstalled(i);
            if ((i2 & 1) == 0 && packageSetting.isHidden(i)) {
                isInstalled = false;
            }
            if (isInstalled) {
                arrayList.add(packageSetting.getAppInfo());
            }
        }
        return arrayList;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public int[] getPackageInstalledUsers(String str) {
        int[] userIds;
        PackageSetting setting = PackageCacheManager.getSetting(str);
        if (setting == null) {
            return new int[0];
        }
        IntArray intArray = new IntArray(5);
        for (int i : VUserManagerService.get().getUserIds()) {
            if (setting.readUserState(i).installed) {
                intArray.add(i);
            }
        }
        return intArray.getAll();
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public InstallResult installPackage(String str, int i) {
        return installPackage(str, i, true);
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public synchronized boolean installPackageAsUser(int i, String str) {
        PackageSetting setting;
        if (!VUserManagerService.get().exists(i) || (setting = PackageCacheManager.getSetting(str)) == null || setting.isInstalled(i)) {
            return false;
        }
        setting.setInstalled(i, true);
        notifyAppInstalled(setting, i);
        this.mPersistenceLayer.save();
        return true;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public boolean isAppInstalled(String str) {
        return str != null && PackageCacheManager.PACKAGE_CACHE.containsKey(str);
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public boolean isAppInstalledAsUser(int i, String str) {
        PackageSetting setting;
        if (str == null || !VUserManagerService.get().exists(i) || (setting = PackageCacheManager.getSetting(str)) == null) {
            return false;
        }
        return setting.isInstalled(i);
    }

    public boolean isBooting() {
        return this.mBooting;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public boolean isOutsidePackageVisible(String str) {
        return str != null && this.mVisibleOutsidePackages.contains(str);
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public boolean isPackageLaunched(int i, String str) {
        PackageSetting setting = PackageCacheManager.getSetting(str);
        return setting != null && setting.isLaunched(i);
    }

    public synchronized void loadPackage(PackageSetting packageSetting) {
        if (!loadPackageInnerLocked(packageSetting)) {
            cleanUpResidualFiles(packageSetting);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void registerObserver(IPackageObserver iPackageObserver) {
        try {
            this.mRemoteCallbackList.register(iPackageObserver);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void removeVisibleOutsidePackage(String str) {
        if (str != null) {
            this.mVisibleOutsidePackages.remove(str);
        }
    }

    public void restoreFactoryState() {
        VLog.m8609w(TAG, "Warning: Restore the factory state...", new Object[0]);
        VEnvironment.getDalvikCacheDirectory().delete();
        VEnvironment.getUserSystemDirectory().delete();
        VEnvironment.getDataAppDirectory().delete();
    }

    public void savePersistenceData() {
        this.mPersistenceLayer.save();
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void scanApps() {
        if (!this.mBooting) {
            synchronized (this) {
                this.mBooting = true;
                this.mPersistenceLayer.read();
                PrivilegeAppOptimizer.get().performOptimizeAllApps();
                this.mBooting = false;
            }
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void setAppRequestListener(final IAppRequestListener iAppRequestListener) {
        this.mAppRequestListener = iAppRequestListener;
        if (iAppRequestListener != null) {
            try {
                iAppRequestListener.asBinder().linkToDeath(new IBinder.DeathRecipient() { // from class: com.lody.virtual.server.pm.VAppManagerService.1
                    @Override // android.os.IBinder.DeathRecipient
                    public void binderDied() {
                        iAppRequestListener.asBinder().unlinkToDeath(this, 0);
                        VAppManagerService.this.mAppRequestListener = null;
                    }
                }, 0);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void setPackageHidden(int i, String str, boolean z) {
        PackageSetting setting = PackageCacheManager.getSetting(str);
        if (setting != null && VUserManagerService.get().exists(i)) {
            setting.setHidden(i, z);
            this.mPersistenceLayer.save();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public synchronized boolean uninstallPackage(String str) {
        PackageSetting setting = PackageCacheManager.getSetting(str);
        if (setting == null) {
            return false;
        }
        uninstallPackageFully(setting);
        return true;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public synchronized boolean uninstallPackageAsUser(String str, int i) {
        if (!VUserManagerService.get().exists(i)) {
            return false;
        }
        PackageSetting setting = PackageCacheManager.getSetting(str);
        if (setting == null) {
            return false;
        }
        int[] packageInstalledUsers = getPackageInstalledUsers(str);
        if (!ArrayUtils.contains(packageInstalledUsers, i)) {
            return false;
        }
        if (packageInstalledUsers.length == 1) {
            uninstallPackageFully(setting);
        } else {
            VActivityManagerService.get().killAppByPkg(str, i);
            setting.setInstalled(i, false);
            notifyAppUninstalled(setting, i);
            this.mPersistenceLayer.save();
            FileUtils.deleteDir(VEnvironment.getDataUserPackageDirectory(i, str));
        }
        return true;
    }

    @Override // com.lody.virtual.server.interfaces.IAppManager
    public void unregisterObserver(IPackageObserver iPackageObserver) {
        try {
            this.mRemoteCallbackList.unregister(iPackageObserver);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.lody.virtual.remote.InstallResult installPackage(java.lang.String r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.server.p371pm.VAppManagerService.installPackage(java.lang.String, int, boolean):com.lody.virtual.remote.InstallResult");
    }
}
