package com.lody.virtual.server.p371pm;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.fixer.ComponentFixer;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.client.stub.VASettings;
import com.lody.virtual.helper.compat.ObjectsCompat;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.VParceledListSlice;
import com.lody.virtual.server.interfaces.IPackageManager;
import com.lody.virtual.server.p371pm.installer.VPackageInstallerService;
import com.lody.virtual.server.p371pm.parser.PackageParserEx;
import com.lody.virtual.server.p371pm.parser.VPackage;
import java.io.File;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.lody.virtual.server.pm.VPackageManagerService */
/* loaded from: classes2.dex */
public class VPackageManagerService implements IPackageManager {
    public static final String TAG = "PackageManager";
    public final Map<String, VPackage> mPackages;
    public final HashMap<String, VPackage.PermissionGroupComponent> mPermissionGroups;
    public final HashMap<String, VPackage.PermissionComponent> mPermissions;
    public final ProviderIntentResolver mProviders;
    public final HashMap<String, VPackage.ProviderComponent> mProvidersByAuthority;
    public final HashMap<ComponentName, VPackage.ProviderComponent> mProvidersByComponent;
    public final ResolveInfo mResolveInfo;
    public static final Comparator<ResolveInfo> sResolvePrioritySorter = new Comparator<ResolveInfo>() { // from class: com.lody.virtual.server.pm.VPackageManagerService.1
        public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
            int i = resolveInfo.priority;
            int i2 = resolveInfo2.priority;
            if (i != i2) {
                return i > i2 ? -1 : 1;
            }
            int i3 = resolveInfo.preferredOrder;
            int i4 = resolveInfo2.preferredOrder;
            if (i3 != i4) {
                return i3 > i4 ? -1 : 1;
            }
            boolean z = resolveInfo.isDefault;
            if (z != resolveInfo2.isDefault) {
                return z ? -1 : 1;
            }
            int i5 = resolveInfo.match;
            int i6 = resolveInfo2.match;
            if (i5 != i6) {
                return i5 > i6 ? -1 : 1;
            }
            return 0;
        }
    };
    public static final AtomicReference<VPackageManagerService> gService = new AtomicReference<>();
    public static final Comparator<ProviderInfo> sProviderInitOrderSorter = new Comparator<ProviderInfo>() { // from class: com.lody.virtual.server.pm.VPackageManagerService.2
        public int compare(ProviderInfo providerInfo, ProviderInfo providerInfo2) {
            int i = providerInfo.initOrder;
            int i2 = providerInfo2.initOrder;
            if (i > i2) {
                return -1;
            }
            return i < i2 ? 1 : 0;
        }
    };
    public final ActivityIntentResolver mActivities = new ActivityIntentResolver();
    public final ServiceIntentResolver mServices = new ServiceIntentResolver();
    public final ActivityIntentResolver mReceivers = new ActivityIntentResolver();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.pm.VPackageManagerService$ActivityIntentResolver */
    /* loaded from: classes2.dex */
    public final class ActivityIntentResolver extends IntentResolver<VPackage.ActivityIntentInfo, ResolveInfo> {
        public final HashMap<ComponentName, VPackage.ActivityComponent> mActivities;
        public int mFlags;

        public ActivityIntentResolver() {
            this.mActivities = new HashMap<>();
        }

        public final void addActivity(VPackage.ActivityComponent activityComponent, String str) {
            this.mActivities.put(activityComponent.getComponentName(), activityComponent);
            int size = activityComponent.intents.size();
            for (int i = 0; i < size; i++) {
                VPackage.ActivityIntentInfo activityIntentInfo = (VPackage.ActivityIntentInfo) activityComponent.intents.get(i);
                if (activityIntentInfo.filter.getPriority() > 0 && ServiceManagerNative.ACTIVITY.equals(str)) {
                    activityIntentInfo.filter.setPriority(0);
                    Log.w(VPackageManagerService.TAG, "Package " + activityComponent.info.applicationInfo.packageName + " has activity " + activityComponent.className + " with priority > 0, forcing to 0");
                }
                addFilter(activityIntentInfo);
            }
        }

        public void dumpFilter(PrintWriter printWriter, String str, VPackage.ActivityIntentInfo activityIntentInfo) {
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public void dumpFilterLabel(PrintWriter printWriter, String str, Object obj, int i) {
        }

        public boolean isFilterStopped(VPackage.ActivityIntentInfo activityIntentInfo) {
            return false;
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public List<ResolveInfo> queryIntent(Intent intent, String str, boolean z, int i) {
            this.mFlags = z ? 65536 : 0;
            return super.queryIntent(intent, str, z, i);
        }

        public List<ResolveInfo> queryIntentForPackage(Intent intent, String str, int i, ArrayList<VPackage.ActivityComponent> arrayList, int i2) {
            if (arrayList == null) {
                return null;
            }
            this.mFlags = i;
            boolean z = (i & 65536) != 0;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                ArrayList<II> arrayList3 = arrayList.get(i3).intents;
                if (arrayList3 != 0 && arrayList3.size() > 0) {
                    VPackage.ActivityIntentInfo[] activityIntentInfoArr = new VPackage.ActivityIntentInfo[arrayList3.size()];
                    arrayList3.toArray(activityIntentInfoArr);
                    arrayList2.add(activityIntentInfoArr);
                }
            }
            return super.queryIntentFromList(intent, str, z, arrayList2, i2);
        }

        public final void removeActivity(VPackage.ActivityComponent activityComponent, String str) {
            this.mActivities.remove(activityComponent.getComponentName());
            int size = activityComponent.intents.size();
            for (int i = 0; i < size; i++) {
                removeFilter((VPackage.ActivityIntentInfo) activityComponent.intents.get(i));
            }
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public void sortResults(List<ResolveInfo> list) {
            Collections.sort(list, VPackageManagerService.sResolvePrioritySorter);
        }

        public boolean allowFilterResult(VPackage.ActivityIntentInfo activityIntentInfo, List<ResolveInfo> list) {
            ActivityInfo activityInfo = activityIntentInfo.activity.info;
            for (int size = list.size() - 1; size >= 0; size--) {
                ActivityInfo activityInfo2 = list.get(size).activityInfo;
                if (ObjectsCompat.equals(activityInfo2.name, activityInfo.name) && ObjectsCompat.equals(activityInfo2.packageName, activityInfo.packageName)) {
                    return false;
                }
            }
            return true;
        }

        public Object filterToLabel(VPackage.ActivityIntentInfo activityIntentInfo) {
            return activityIntentInfo.activity;
        }

        public boolean isPackageForFilter(String str, VPackage.ActivityIntentInfo activityIntentInfo) {
            return str.equals(activityIntentInfo.activity.owner.packageName);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public VPackage.ActivityIntentInfo[] newArray(int i) {
            return new VPackage.ActivityIntentInfo[i];
        }

        public ResolveInfo newResult(VPackage.ActivityIntentInfo activityIntentInfo, int i, int i2) {
            VPackage.ActivityComponent activityComponent = activityIntentInfo.activity;
            ActivityInfo generateActivityInfo = PackageParserEx.generateActivityInfo(activityComponent, this.mFlags, ((PackageSetting) activityComponent.owner.mExtras).readUserState(i2), i2);
            if (generateActivityInfo == null) {
                return null;
            }
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.activityInfo = generateActivityInfo;
            if ((this.mFlags & 64) != 0) {
                resolveInfo.filter = activityIntentInfo.filter;
            }
            resolveInfo.priority = activityIntentInfo.filter.getPriority();
            resolveInfo.preferredOrder = activityComponent.owner.mPreferredOrder;
            resolveInfo.match = i;
            resolveInfo.isDefault = activityIntentInfo.hasDefault;
            resolveInfo.labelRes = activityIntentInfo.labelRes;
            resolveInfo.nonLocalizedLabel = activityIntentInfo.nonLocalizedLabel;
            resolveInfo.icon = activityIntentInfo.icon;
            return resolveInfo;
        }

        public List<ResolveInfo> queryIntent(Intent intent, String str, int i, int i2) {
            this.mFlags = i;
            return super.queryIntent(intent, str, (i & 65536) != 0, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.lody.virtual.server.pm.VPackageManagerService$ServiceIntentResolver */
    /* loaded from: classes2.dex */
    public final class ServiceIntentResolver extends IntentResolver<VPackage.ServiceIntentInfo, ResolveInfo> {
        public int mFlags;
        public final HashMap<ComponentName, VPackage.ServiceComponent> mServices;

        public ServiceIntentResolver() {
            this.mServices = new HashMap<>();
        }

        public final void addService(VPackage.ServiceComponent serviceComponent) {
            this.mServices.put(serviceComponent.getComponentName(), serviceComponent);
            int size = serviceComponent.intents.size();
            for (int i = 0; i < size; i++) {
                addFilter((VPackage.ServiceIntentInfo) serviceComponent.intents.get(i));
            }
        }

        public void dumpFilter(PrintWriter printWriter, String str, VPackage.ServiceIntentInfo serviceIntentInfo) {
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public void dumpFilterLabel(PrintWriter printWriter, String str, Object obj, int i) {
        }

        public boolean isFilterStopped(VPackage.ServiceIntentInfo serviceIntentInfo) {
            return false;
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public List<ResolveInfo> queryIntent(Intent intent, String str, boolean z, int i) {
            this.mFlags = z ? 65536 : 0;
            return super.queryIntent(intent, str, z, i);
        }

        public List<ResolveInfo> queryIntentForPackage(Intent intent, String str, int i, ArrayList<VPackage.ServiceComponent> arrayList, int i2) {
            if (arrayList == null) {
                return null;
            }
            this.mFlags = i;
            boolean z = (i & 65536) != 0;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                ArrayList<II> arrayList3 = arrayList.get(i3).intents;
                if (arrayList3 != 0 && arrayList3.size() > 0) {
                    VPackage.ServiceIntentInfo[] serviceIntentInfoArr = new VPackage.ServiceIntentInfo[arrayList3.size()];
                    arrayList3.toArray(serviceIntentInfoArr);
                    arrayList2.add(serviceIntentInfoArr);
                }
            }
            return super.queryIntentFromList(intent, str, z, arrayList2, i2);
        }

        public final void removeService(VPackage.ServiceComponent serviceComponent) {
            this.mServices.remove(serviceComponent.getComponentName());
            int size = serviceComponent.intents.size();
            for (int i = 0; i < size; i++) {
                removeFilter((VPackage.ServiceIntentInfo) serviceComponent.intents.get(i));
            }
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public void sortResults(List<ResolveInfo> list) {
            Collections.sort(list, VPackageManagerService.sResolvePrioritySorter);
        }

        public boolean allowFilterResult(VPackage.ServiceIntentInfo serviceIntentInfo, List<ResolveInfo> list) {
            ServiceInfo serviceInfo = serviceIntentInfo.service.info;
            for (int size = list.size() - 1; size >= 0; size--) {
                ServiceInfo serviceInfo2 = list.get(size).serviceInfo;
                if (ObjectsCompat.equals(serviceInfo2.name, serviceInfo.name) && ObjectsCompat.equals(serviceInfo2.packageName, serviceInfo.packageName)) {
                    return false;
                }
            }
            return true;
        }

        public Object filterToLabel(VPackage.ServiceIntentInfo serviceIntentInfo) {
            return serviceIntentInfo.service;
        }

        public boolean isPackageForFilter(String str, VPackage.ServiceIntentInfo serviceIntentInfo) {
            return str.equals(serviceIntentInfo.service.owner.packageName);
        }

        @Override // com.lody.virtual.server.p371pm.IntentResolver
        public VPackage.ServiceIntentInfo[] newArray(int i) {
            return new VPackage.ServiceIntentInfo[i];
        }

        public ResolveInfo newResult(VPackage.ServiceIntentInfo serviceIntentInfo, int i, int i2) {
            VPackage.ServiceComponent serviceComponent = serviceIntentInfo.service;
            ServiceInfo generateServiceInfo = PackageParserEx.generateServiceInfo(serviceComponent, this.mFlags, ((PackageSetting) serviceComponent.owner.mExtras).readUserState(i2), i2);
            if (generateServiceInfo == null) {
                return null;
            }
            ResolveInfo resolveInfo = new ResolveInfo();
            resolveInfo.serviceInfo = generateServiceInfo;
            if ((this.mFlags & 64) != 0) {
                resolveInfo.filter = serviceIntentInfo.filter;
            }
            resolveInfo.priority = serviceIntentInfo.filter.getPriority();
            resolveInfo.preferredOrder = serviceComponent.owner.mPreferredOrder;
            resolveInfo.match = i;
            resolveInfo.isDefault = serviceIntentInfo.hasDefault;
            resolveInfo.labelRes = serviceIntentInfo.labelRes;
            resolveInfo.nonLocalizedLabel = serviceIntentInfo.nonLocalizedLabel;
            resolveInfo.icon = serviceIntentInfo.icon;
            return resolveInfo;
        }

        public List<ResolveInfo> queryIntent(Intent intent, String str, int i, int i2) {
            this.mFlags = i;
            return super.queryIntent(intent, str, (i & 65536) != 0, i2);
        }
    }

    public VPackageManagerService() {
        ProviderIntentResolver providerIntentResolver = null;
        this.mProviders = Build.VERSION.SDK_INT >= 19 ? new ProviderIntentResolver() : providerIntentResolver;
        this.mProvidersByComponent = new HashMap<>();
        this.mPermissions = new HashMap<>();
        this.mPermissionGroups = new HashMap<>();
        this.mProvidersByAuthority = new HashMap<>();
        this.mPackages = PackageCacheManager.PACKAGE_CACHE;
        Intent intent = new Intent();
        intent.setClassName(VirtualCore.get().getHostPkg(), VASettings.RESOLVER_ACTIVITY);
        this.mResolveInfo = VirtualCore.get().getUnHookPackageManager().resolveActivity(intent, 0);
    }

    private void checkUserId(int i) {
        if (!VUserManagerService.get().exists(i)) {
            throw new SecurityException("Invalid userId " + i);
        }
    }

    private ResolveInfo chooseBestActivity(Intent intent, String str, int i, List<ResolveInfo> list) {
        if (list != null) {
            int size = list.size();
            if (size == 1) {
                return list.get(0);
            }
            if (size > 1) {
                ResolveInfo resolveInfo = list.get(0);
                ResolveInfo resolveInfo2 = list.get(1);
                int i2 = resolveInfo.priority;
                if (i2 != resolveInfo2.priority || resolveInfo.preferredOrder != resolveInfo2.preferredOrder || resolveInfo.isDefault != resolveInfo2.isDefault) {
                    return list.get(0);
                }
                ResolveInfo findPreferredActivity = findPreferredActivity(intent, str, i, list, i2);
                if (findPreferredActivity != null) {
                    return findPreferredActivity;
                }
                return null;
            }
        }
        return null;
    }

    private ResolveInfo findPreferredActivity(Intent intent, String str, int i, List<ResolveInfo> list, int i2) {
        try {
            return (ResolveInfo) Class.forName("com.virtual.helper.VALibHelper").getDeclaredMethod("findPreferredActivity", Intent.class, String.class, Integer.TYPE, List.class, Integer.TYPE).invoke(null, intent, str, Integer.valueOf(i), list, Integer.valueOf(i2));
        } catch (Exception e) {
            e.printStackTrace();
            return list.get(0);
        }
    }

    private PackageInfo generatePackageInfo(VPackage vPackage, PackageSetting packageSetting, int i, int i2) {
        PackageInfo generatePackageInfo = PackageParserEx.generatePackageInfo(vPackage, updateFlagsNought(i), packageSetting.firstInstallTime, packageSetting.lastUpdateTime, packageSetting.readUserState(i2), i2);
        if (generatePackageInfo != null) {
            return generatePackageInfo;
        }
        return null;
    }

    public static VPackageManagerService get() {
        return gService.get();
    }

    public static void systemReady() {
        VPackageManagerService vPackageManagerService = new VPackageManagerService();
        new VUserManagerService(VirtualCore.get().getContext(), vPackageManagerService, new char[0], vPackageManagerService.mPackages);
        gService.set(vPackageManagerService);
    }

    private int updateFlagsNought(int i) {
        return (Build.VERSION.SDK_INT >= 24 && (i & 786432) == 0) ? i | 786432 : i;
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public boolean activitySupportsIntent(ComponentName componentName, Intent intent, String str) {
        synchronized (this.mPackages) {
            VPackage.ActivityComponent activityComponent = (VPackage.ActivityComponent) this.mActivities.mActivities.get(componentName);
            if (activityComponent == null) {
                return false;
            }
            for (int i = 0; i < activityComponent.intents.size(); i++) {
                if (((VPackage.ActivityIntentInfo) activityComponent.intents.get(i)).filter.match(intent.getAction(), str, intent.getScheme(), intent.getData(), intent.getCategories(), TAG) >= 0) {
                    return true;
                }
            }
            return false;
        }
    }

    public void analyzePackageLocked(VPackage vPackage) {
        String[] split;
        int size = vPackage.activities.size();
        for (int i = 0; i < size; i++) {
            VPackage.ActivityComponent activityComponent = vPackage.activities.get(i);
            if (activityComponent.info.processName == null) {
                ActivityInfo activityInfo = activityComponent.info;
                activityInfo.processName = activityInfo.packageName;
            }
            this.mActivities.addActivity(activityComponent, ServiceManagerNative.ACTIVITY);
        }
        int size2 = vPackage.services.size();
        for (int i2 = 0; i2 < size2; i2++) {
            VPackage.ServiceComponent serviceComponent = vPackage.services.get(i2);
            if (serviceComponent.info.processName == null) {
                ServiceInfo serviceInfo = serviceComponent.info;
                serviceInfo.processName = serviceInfo.packageName;
            }
            this.mServices.addService(serviceComponent);
        }
        int size3 = vPackage.receivers.size();
        for (int i3 = 0; i3 < size3; i3++) {
            VPackage.ActivityComponent activityComponent2 = vPackage.receivers.get(i3);
            if (activityComponent2.info.processName == null) {
                ActivityInfo activityInfo2 = activityComponent2.info;
                activityInfo2.processName = activityInfo2.packageName;
            }
            this.mReceivers.addActivity(activityComponent2, "receiver");
        }
        int size4 = vPackage.providers.size();
        for (int i4 = 0; i4 < size4; i4++) {
            VPackage.ProviderComponent providerComponent = vPackage.providers.get(i4);
            if (providerComponent.info.processName == null) {
                ProviderInfo providerInfo = providerComponent.info;
                providerInfo.processName = providerInfo.packageName;
            }
            if (Build.VERSION.SDK_INT >= 19) {
                this.mProviders.addProvider(providerComponent);
            }
            for (String str : providerComponent.info.authority.split(";")) {
                if (!this.mProvidersByAuthority.containsKey(str)) {
                    this.mProvidersByAuthority.put(str, providerComponent);
                }
            }
            this.mProvidersByComponent.put(providerComponent.getComponentName(), providerComponent);
        }
        int size5 = vPackage.permissions.size();
        for (int i5 = 0; i5 < size5; i5++) {
            VPackage.PermissionComponent permissionComponent = vPackage.permissions.get(i5);
            this.mPermissions.put(permissionComponent.className, permissionComponent);
        }
        int size6 = vPackage.permissionGroups.size();
        for (int i6 = 0; i6 < size6; i6++) {
            VPackage.PermissionGroupComponent permissionGroupComponent = vPackage.permissionGroups.get(i6);
            this.mPermissionGroups.put(permissionGroupComponent.className, permissionGroupComponent);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public int checkPermission(String str, String str2, int i) {
        if ("android.permission.INTERACT_ACROSS_USERS".equals(str) || "android.permission.INTERACT_ACROSS_USERS_FULL".equals(str)) {
            return -1;
        }
        return VirtualCore.get().getPackageManager().checkPermission(str, VirtualCore.get().getHostPkg());
    }

    public void cleanUpUser(int i) {
        for (VPackage vPackage : this.mPackages.values()) {
            ((PackageSetting) vPackage.mExtras).removeUser(i);
        }
    }

    public void createNewUser(int i, File file) {
        for (VPackage vPackage : this.mPackages.values()) {
            ((PackageSetting) vPackage.mExtras).modifyUserState(i);
        }
    }

    public void deletePackageLocked(String str) {
        VPackage vPackage = this.mPackages.get(str);
        if (vPackage != null) {
            int size = vPackage.activities.size();
            for (int i = 0; i < size; i++) {
                this.mActivities.removeActivity(vPackage.activities.get(i), ServiceManagerNative.ACTIVITY);
            }
            int size2 = vPackage.services.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.mServices.removeService(vPackage.services.get(i2));
            }
            int size3 = vPackage.receivers.size();
            for (int i3 = 0; i3 < size3; i3++) {
                this.mReceivers.removeActivity(vPackage.receivers.get(i3), "receiver");
            }
            int size4 = vPackage.providers.size();
            for (int i4 = 0; i4 < size4; i4++) {
                VPackage.ProviderComponent providerComponent = vPackage.providers.get(i4);
                if (Build.VERSION.SDK_INT >= 19) {
                    this.mProviders.removeProvider(providerComponent);
                }
                for (String str2 : providerComponent.info.authority.split(";")) {
                    this.mProvidersByAuthority.remove(str2);
                }
                this.mProvidersByComponent.remove(providerComponent.getComponentName());
            }
            int size5 = vPackage.permissions.size();
            for (int i5 = 0; i5 < size5; i5++) {
                this.mPermissions.remove(vPackage.permissions.get(i5).className);
            }
            int size6 = vPackage.permissionGroups.size();
            for (int i6 = 0; i6 < size6; i6++) {
                this.mPermissionGroups.remove(vPackage.permissionGroups.get(i6).className);
            }
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ActivityInfo getActivityInfo(ComponentName componentName, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(componentName.getPackageName());
            if (vPackage != null) {
                PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                VPackage.ActivityComponent activityComponent = (VPackage.ActivityComponent) this.mActivities.mActivities.get(componentName);
                if (activityComponent != null) {
                    ActivityInfo generateActivityInfo = PackageParserEx.generateActivityInfo(activityComponent, updateFlagsNought, packageSetting.readUserState(i2), i2);
                    ComponentFixer.fixComponentInfo(packageSetting, generateActivityInfo, i2);
                    return generateActivityInfo;
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<PermissionGroupInfo> getAllPermissionGroups(int i) {
        ArrayList arrayList;
        synchronized (this.mPackages) {
            arrayList = new ArrayList(this.mPermissionGroups.size());
            for (VPackage.PermissionGroupComponent permissionGroupComponent : this.mPermissionGroups.values()) {
                arrayList.add(new PermissionGroupInfo(permissionGroupComponent.info));
            }
        }
        return arrayList;
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ApplicationInfo getApplicationInfo(String str, int i, int i2) {
        if (!VUserManagerService.get().exists(i2)) {
            i2 = 0;
            checkUserId(0);
        }
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(str);
            if (vPackage == null) {
                return null;
            }
            return PackageParserEx.generateApplicationInfo(vPackage, updateFlagsNought, ((PackageSetting) vPackage.mExtras).readUserState(i2), i2);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public VParceledListSlice<ApplicationInfo> getInstalledApplications(int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        ArrayList arrayList = new ArrayList(this.mPackages.size());
        synchronized (this.mPackages) {
            for (VPackage vPackage : this.mPackages.values()) {
                arrayList.add(PackageParserEx.generateApplicationInfo(vPackage, updateFlagsNought, ((PackageSetting) vPackage.mExtras).readUserState(i2), i2));
            }
        }
        return new VParceledListSlice<>(arrayList);
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public VParceledListSlice<PackageInfo> getInstalledPackages(int i, int i2) {
        checkUserId(i2);
        ArrayList arrayList = new ArrayList(this.mPackages.size());
        synchronized (this.mPackages) {
            for (VPackage vPackage : this.mPackages.values()) {
                PackageInfo generatePackageInfo = generatePackageInfo(vPackage, (PackageSetting) vPackage.mExtras, i, i2);
                if (generatePackageInfo != null) {
                    arrayList.add(generatePackageInfo);
                }
            }
        }
        return new VParceledListSlice<>(arrayList);
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public String getNameForUid(int i) {
        int appId = VUserHandle.getAppId(i);
        synchronized (this.mPackages) {
            for (VPackage vPackage : this.mPackages.values()) {
                PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                if (packageSetting.appId == appId) {
                    return packageSetting.packageName;
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public PackageInfo getPackageInfo(String str, int i, int i2) {
        checkUserId(i2);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(str);
            if (vPackage == null) {
                return null;
            }
            return generatePackageInfo(vPackage, (PackageSetting) vPackage.mExtras, i, i2);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public IBinder getPackageInstaller() {
        return VPackageInstallerService.get();
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public int getPackageUid(String str, int i) {
        checkUserId(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(str);
            if (vPackage == null) {
                return -1;
            }
            return VUserHandle.getUid(i, ((PackageSetting) vPackage.mExtras).appId);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public String[] getPackagesForUid(int i) {
        String[] strArr;
        int userId = VUserHandle.getUserId(i);
        checkUserId(userId);
        synchronized (this) {
            ArrayList arrayList = new ArrayList(2);
            for (VPackage vPackage : this.mPackages.values()) {
                if (VUserHandle.getUid(userId, ((PackageSetting) vPackage.mExtras).appId) == i) {
                    arrayList.add(vPackage.packageName);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        }
        return strArr;
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public PermissionGroupInfo getPermissionGroupInfo(String str, int i) {
        synchronized (this.mPackages) {
            VPackage.PermissionGroupComponent permissionGroupComponent = this.mPermissionGroups.get(str);
            if (permissionGroupComponent == null) {
                return null;
            }
            return new PermissionGroupInfo(permissionGroupComponent.info);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public PermissionInfo getPermissionInfo(String str, int i) {
        synchronized (this.mPackages) {
            VPackage.PermissionComponent permissionComponent = this.mPermissions.get(str);
            if (permissionComponent == null) {
                return null;
            }
            return new PermissionInfo(permissionComponent.info);
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ProviderInfo getProviderInfo(ComponentName componentName, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(componentName.getPackageName());
            if (vPackage != null) {
                PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                VPackage.ProviderComponent providerComponent = this.mProvidersByComponent.get(componentName);
                if (providerComponent != null) {
                    ProviderInfo generateProviderInfo = PackageParserEx.generateProviderInfo(providerComponent, updateFlagsNought, packageSetting.readUserState(i2), i2);
                    ComponentFixer.fixComponentInfo(packageSetting, generateProviderInfo, i2);
                    return generateProviderInfo;
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ActivityInfo getReceiverInfo(ComponentName componentName, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(componentName.getPackageName());
            if (vPackage != null) {
                PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                VPackage.ActivityComponent activityComponent = (VPackage.ActivityComponent) this.mReceivers.mActivities.get(componentName);
                if (activityComponent != null) {
                    ActivityInfo generateActivityInfo = PackageParserEx.generateActivityInfo(activityComponent, updateFlagsNought, packageSetting.readUserState(i2), i2);
                    ComponentFixer.fixComponentInfo(packageSetting, generateActivityInfo, i2);
                    return generateActivityInfo;
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ServiceInfo getServiceInfo(ComponentName componentName, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(componentName.getPackageName());
            if (vPackage != null) {
                PackageSetting packageSetting = (PackageSetting) vPackage.mExtras;
                VPackage.ServiceComponent serviceComponent = (VPackage.ServiceComponent) this.mServices.mServices.get(componentName);
                if (serviceComponent != null) {
                    ServiceInfo generateServiceInfo = PackageParserEx.generateServiceInfo(serviceComponent, updateFlagsNought, packageSetting.readUserState(i2), i2);
                    ComponentFixer.fixComponentInfo(packageSetting, generateServiceInfo, i2);
                    return generateServiceInfo;
                }
            }
            return null;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<String> getSharedLibraries(String str) {
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(str);
            if (vPackage == null) {
                return null;
            }
            return vPackage.usesLibraries;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public VParceledListSlice<ProviderInfo> queryContentProviders(String str, int i, int i2) {
        int userId = VUserHandle.getUserId(i);
        checkUserId(userId);
        int updateFlagsNought = updateFlagsNought(i2);
        ArrayList arrayList = new ArrayList(3);
        synchronized (this.mPackages) {
            for (VPackage.ProviderComponent providerComponent : this.mProvidersByComponent.values()) {
                PackageSetting packageSetting = (PackageSetting) providerComponent.owner.mExtras;
                if (str == null || (packageSetting.appId == VUserHandle.getAppId(i) && providerComponent.info.processName.equals(str))) {
                    arrayList.add(PackageParserEx.generateProviderInfo(providerComponent, updateFlagsNought, packageSetting.readUserState(userId), userId));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList, sProviderInitOrderSorter);
        }
        return new VParceledListSlice<>(arrayList);
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<ResolveInfo> queryIntentActivities(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        ComponentName component = intent.getComponent();
        if (component == null && Build.VERSION.SDK_INT >= 15 && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo activityInfo = getActivityInfo(component, updateFlagsNought, i2);
            if (activityInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activityInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            String str2 = intent2.getPackage();
            if (str2 == null) {
                return this.mActivities.queryIntent(intent2, str, updateFlagsNought, i2);
            }
            VPackage vPackage = this.mPackages.get(str2);
            if (vPackage != null) {
                return this.mActivities.queryIntentForPackage(intent2, str, updateFlagsNought, vPackage.activities, i2);
            }
            return Collections.emptyList();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    @TargetApi(19)
    public List<ResolveInfo> queryIntentContentProviders(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        ComponentName component = intent.getComponent();
        if (component == null && Build.VERSION.SDK_INT >= 15 && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ProviderInfo providerInfo = getProviderInfo(component, updateFlagsNought, i2);
            if (providerInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.providerInfo = providerInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            String str2 = intent2.getPackage();
            if (str2 == null) {
                return this.mProviders.queryIntent(intent2, str, updateFlagsNought, i2);
            }
            VPackage vPackage = this.mPackages.get(str2);
            if (vPackage != null) {
                return this.mProviders.queryIntentForPackage(intent2, str, updateFlagsNought, vPackage.providers, i2);
            }
            return Collections.emptyList();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<ResolveInfo> queryIntentReceivers(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        ComponentName component = intent.getComponent();
        if (component == null && Build.VERSION.SDK_INT >= 15 && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo receiverInfo = getReceiverInfo(component, updateFlagsNought, i2);
            if (receiverInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = receiverInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            String str2 = intent2.getPackage();
            if (str2 == null) {
                return this.mReceivers.queryIntent(intent2, str, updateFlagsNought, i2);
            }
            VPackage vPackage = this.mPackages.get(str2);
            if (vPackage != null) {
                return this.mReceivers.queryIntentForPackage(intent2, str, updateFlagsNought, vPackage.receivers, i2);
            }
            return Collections.emptyList();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<ResolveInfo> queryIntentServices(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        ComponentName component = intent.getComponent();
        if (component == null && Build.VERSION.SDK_INT >= 15 && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        Intent intent2 = intent;
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ServiceInfo serviceInfo = getServiceInfo(component, updateFlagsNought, i2);
            if (serviceInfo != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.serviceInfo = serviceInfo;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.mPackages) {
            String str2 = intent2.getPackage();
            if (str2 == null) {
                return this.mServices.queryIntent(intent2, str, updateFlagsNought, i2);
            }
            VPackage vPackage = this.mPackages.get(str2);
            if (vPackage != null) {
                return this.mServices.queryIntentForPackage(intent2, str, updateFlagsNought, vPackage.services, i2);
            }
            return Collections.emptyList();
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<PermissionInfo> queryPermissionsByGroup(String str, int i) {
        synchronized (this.mPackages) {
        }
        return null;
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public List<String> querySharedPackages(String str) {
        synchronized (this.mPackages) {
            VPackage vPackage = this.mPackages.get(str);
            if (!(vPackage == null || vPackage.mSharedUserId == null)) {
                ArrayList arrayList = new ArrayList();
                for (VPackage vPackage2 : this.mPackages.values()) {
                    if (TextUtils.equals(vPackage2.mSharedUserId, vPackage.mSharedUserId)) {
                        arrayList.add(vPackage2.packageName);
                    }
                }
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ProviderInfo resolveContentProvider(String str, int i, int i2) {
        ProviderInfo generateProviderInfo;
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        synchronized (this.mPackages) {
            VPackage.ProviderComponent providerComponent = this.mProvidersByAuthority.get(str);
            if (providerComponent == null || (generateProviderInfo = PackageParserEx.generateProviderInfo(providerComponent, updateFlagsNought, ((PackageSetting) providerComponent.owner.mExtras).readUserState(i2), i2)) == null) {
                return null;
            }
            ComponentFixer.fixComponentInfo((PackageSetting) this.mPackages.get(generateProviderInfo.packageName).mExtras, generateProviderInfo, i2);
            return generateProviderInfo;
        }
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ResolveInfo resolveIntent(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        int updateFlagsNought = updateFlagsNought(i);
        return chooseBestActivity(intent, str, updateFlagsNought, queryIntentActivities(intent, str, updateFlagsNought, 0));
    }

    @Override // com.lody.virtual.server.interfaces.IPackageManager
    public ResolveInfo resolveService(Intent intent, String str, int i, int i2) {
        checkUserId(i2);
        List<ResolveInfo> queryIntentServices = queryIntentServices(intent, str, updateFlagsNought(i), i2);
        if (queryIntentServices == null || queryIntentServices.size() < 1) {
            return null;
        }
        return queryIntentServices.get(0);
    }
}
