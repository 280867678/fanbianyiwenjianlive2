package com.lody.virtual.server.p371pm.parser;

import android.content.p003pm.PackageParser;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.fixer.ComponentFixer;
import com.lody.virtual.helper.collection.ArrayMap;
import com.lody.virtual.helper.compat.PackageParserCompat;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import com.lody.virtual.helper.utils.FileUtils;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VEnvironment;
import com.lody.virtual.server.p371pm.PackageSetting;
import com.lody.virtual.server.p371pm.PackageUserState;
import com.lody.virtual.server.p371pm.parser.VPackage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mirror.RefObject;
import mirror.android.content.p388pm.ApplicationInfoL;
import mirror.android.content.p388pm.ApplicationInfoN;
import mirror.android.content.p388pm.PackageParser;

/* renamed from: com.lody.virtual.server.pm.parser.PackageParserEx */
/* loaded from: classes2.dex */
public class PackageParserEx {
    public static final String TAG = "PackageParserEx";
    public static final ArrayMap<String, String[]> sSharedLibCache = new ArrayMap<>();

    public static void addOwner(VPackage vPackage) {
        Iterator<VPackage.ActivityComponent> it = vPackage.activities.iterator();
        while (it.hasNext()) {
            VPackage.ActivityComponent next = it.next();
            next.owner = vPackage;
            Iterator it2 = next.intents.iterator();
            while (it2.hasNext()) {
                ((VPackage.ActivityIntentInfo) it2.next()).activity = next;
            }
        }
        Iterator<VPackage.ServiceComponent> it3 = vPackage.services.iterator();
        while (it3.hasNext()) {
            VPackage.ServiceComponent next2 = it3.next();
            next2.owner = vPackage;
            Iterator it4 = next2.intents.iterator();
            while (it4.hasNext()) {
                ((VPackage.ServiceIntentInfo) it4.next()).service = next2;
            }
        }
        Iterator<VPackage.ActivityComponent> it5 = vPackage.receivers.iterator();
        while (it5.hasNext()) {
            VPackage.ActivityComponent next3 = it5.next();
            next3.owner = vPackage;
            Iterator it6 = next3.intents.iterator();
            while (it6.hasNext()) {
                ((VPackage.ActivityIntentInfo) it6.next()).activity = next3;
            }
        }
        Iterator<VPackage.ProviderComponent> it7 = vPackage.providers.iterator();
        while (it7.hasNext()) {
            VPackage.ProviderComponent next4 = it7.next();
            next4.owner = vPackage;
            Iterator it8 = next4.intents.iterator();
            while (it8.hasNext()) {
                ((VPackage.ProviderIntentInfo) it8.next()).provider = next4;
            }
        }
        Iterator<VPackage.InstrumentationComponent> it9 = vPackage.instrumentation.iterator();
        while (it9.hasNext()) {
            it9.next().owner = vPackage;
        }
        Iterator<VPackage.PermissionComponent> it10 = vPackage.permissions.iterator();
        while (it10.hasNext()) {
            it10.next().owner = vPackage;
        }
        Iterator<VPackage.PermissionGroupComponent> it11 = vPackage.permissionGroups.iterator();
        while (it11.hasNext()) {
            it11.next().owner = vPackage;
        }
    }

    public static VPackage buildPackageCache(PackageParser.Package r5) {
        List<String> list;
        VPackage vPackage = new VPackage();
        vPackage.activities = new ArrayList<>(r5.activities.size());
        vPackage.services = new ArrayList<>(r5.services.size());
        vPackage.receivers = new ArrayList<>(r5.receivers.size());
        vPackage.providers = new ArrayList<>(r5.providers.size());
        vPackage.instrumentation = new ArrayList<>(r5.instrumentation.size());
        vPackage.permissions = new ArrayList<>(r5.permissions.size());
        vPackage.permissionGroups = new ArrayList<>(r5.permissionGroups.size());
        Iterator<PackageParser.Activity> it = r5.activities.iterator();
        while (it.hasNext()) {
            vPackage.activities.add(new VPackage.ActivityComponent(it.next()));
        }
        Iterator<PackageParser.Service> it2 = r5.services.iterator();
        while (it2.hasNext()) {
            vPackage.services.add(new VPackage.ServiceComponent(it2.next()));
        }
        Iterator<PackageParser.Activity> it3 = r5.receivers.iterator();
        while (it3.hasNext()) {
            vPackage.receivers.add(new VPackage.ActivityComponent(it3.next()));
        }
        Iterator<PackageParser.Provider> it4 = r5.providers.iterator();
        while (it4.hasNext()) {
            vPackage.providers.add(new VPackage.ProviderComponent(it4.next()));
        }
        Iterator<PackageParser.Instrumentation> it5 = r5.instrumentation.iterator();
        while (it5.hasNext()) {
            vPackage.instrumentation.add(new VPackage.InstrumentationComponent(it5.next()));
        }
        vPackage.requestedPermissions = new ArrayList<>(r5.requestedPermissions.size());
        vPackage.requestedPermissions.addAll(r5.requestedPermissions);
        RefObject<List<String>> refObject = PackageParser.Package.protectedBroadcasts;
        if (!(refObject == null || (list = refObject.get(r5)) == null)) {
            vPackage.protectedBroadcasts = new ArrayList<>(list);
            vPackage.protectedBroadcasts.addAll(list);
        }
        ApplicationInfo applicationInfo = r5.applicationInfo;
        vPackage.applicationInfo = applicationInfo;
        vPackage.applicationInfo.sharedLibraryFiles = applicationInfo.sharedLibraryFiles;
        if (Build.VERSION.SDK_INT >= 28) {
            vPackage.mSignatures = r5.mSigningDetails.signatures;
        } else {
            vPackage.mSignatures = r5.mSignatures;
        }
        Bundle bundle = r5.mAppMetaData;
        vPackage.mAppMetaData = bundle;
        vPackage.packageName = r5.packageName;
        vPackage.mPreferredOrder = r5.mPreferredOrder;
        vPackage.mVersionName = r5.mVersionName;
        vPackage.mSharedUserId = r5.mSharedUserId;
        vPackage.mSharedUserLabel = r5.mSharedUserLabel;
        vPackage.usesLibraries = r5.usesLibraries;
        vPackage.mVersionCode = r5.mVersionCode;
        vPackage.mAppMetaData = bundle;
        vPackage.configPreferences = r5.configPreferences;
        vPackage.reqFeatures = r5.reqFeatures;
        addOwner(vPackage);
        injectXposedModuleInfo(vPackage);
        return vPackage;
    }

    public static boolean checkUseInstalledOrHidden(PackageUserState packageUserState, int i) {
        return (packageUserState.installed && !packageUserState.hidden) || (i & 8192) != 0;
    }

    public static int extractIntPart(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ('0' > charAt || charAt > '9') {
                break;
            }
            i = (i * 10) + (charAt - '0');
        }
        return i;
    }

    public static ActivityInfo generateActivityInfo(VPackage.ActivityComponent activityComponent, int i, PackageUserState packageUserState, int i2) {
        Bundle bundle;
        if (activityComponent == null || !checkUseInstalledOrHidden(packageUserState, i)) {
            return null;
        }
        ActivityInfo activityInfo = new ActivityInfo(activityComponent.info);
        if (!((i & 128) == 0 || (bundle = activityComponent.metaData) == null)) {
            activityInfo.metaData = bundle;
        }
        activityInfo.applicationInfo = generateApplicationInfo(activityComponent.owner, i, packageUserState, i2);
        return activityInfo;
    }

    public static ApplicationInfo generateApplicationInfo(VPackage vPackage, int i, PackageUserState packageUserState, int i2) {
        if (vPackage == null || !checkUseInstalledOrHidden(packageUserState, i)) {
            return null;
        }
        ApplicationInfo applicationInfo = new ApplicationInfo(vPackage.applicationInfo);
        if ((i & 128) != 0) {
            applicationInfo.metaData = vPackage.mAppMetaData;
        }
        initApplicationAsUser(applicationInfo, i2);
        return applicationInfo;
    }

    public static InstrumentationInfo generateInstrumentationInfo(VPackage.InstrumentationComponent instrumentationComponent, int i) {
        if (instrumentationComponent == null) {
            return null;
        }
        if ((i & 128) == 0) {
            return instrumentationComponent.info;
        }
        InstrumentationInfo instrumentationInfo = new InstrumentationInfo(instrumentationComponent.info);
        instrumentationInfo.metaData = instrumentationComponent.metaData;
        return instrumentationInfo;
    }

    public static PackageInfo generatePackageInfo(VPackage vPackage, int i, long j, long j2, PackageUserState packageUserState, int i2) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        if (!checkUseInstalledOrHidden(packageUserState, i)) {
            return null;
        }
        if (vPackage.mSignatures == null) {
            readSignature(vPackage);
        }
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = vPackage.packageName;
        packageInfo.versionCode = vPackage.mVersionCode;
        int i3 = vPackage.mSharedUserLabel;
        packageInfo.sharedUserLabel = i3;
        packageInfo.versionName = vPackage.mVersionName;
        packageInfo.sharedUserId = vPackage.mSharedUserId;
        packageInfo.sharedUserLabel = i3;
        packageInfo.applicationInfo = generateApplicationInfo(vPackage, i, packageUserState, i2);
        packageInfo.firstInstallTime = j;
        packageInfo.lastUpdateTime = j2;
        ArrayList<String> arrayList = vPackage.requestedPermissions;
        if (arrayList != null && !arrayList.isEmpty()) {
            String[] strArr = new String[vPackage.requestedPermissions.size()];
            vPackage.requestedPermissions.toArray(strArr);
            packageInfo.requestedPermissions = strArr;
        }
        if ((i & 256) != 0) {
            packageInfo.gids = PackageParserCompat.GIDS;
        }
        if ((i & SKWinNTUtils.MEM_DECOMMIT) != 0) {
            ArrayList<ConfigurationInfo> arrayList2 = vPackage.configPreferences;
            int size6 = arrayList2 != null ? arrayList2.size() : 0;
            if (size6 > 0) {
                packageInfo.configPreferences = new ConfigurationInfo[size6];
                vPackage.configPreferences.toArray(packageInfo.configPreferences);
            }
            ArrayList<FeatureInfo> arrayList3 = vPackage.reqFeatures;
            int size7 = arrayList3 != null ? arrayList3.size() : 0;
            if (size7 > 0) {
                packageInfo.reqFeatures = new FeatureInfo[size7];
                vPackage.reqFeatures.toArray(packageInfo.reqFeatures);
            }
        }
        if ((i & 1) != 0 && (size5 = vPackage.activities.size()) > 0) {
            ActivityInfo[] activityInfoArr = new ActivityInfo[size5];
            int i4 = 0;
            for (int i5 = 0; i5 < size5; i5++) {
                i4++;
                activityInfoArr[i4] = generateActivityInfo(vPackage.activities.get(i5), i, packageUserState, i2);
            }
            packageInfo.activities = activityInfoArr;
        }
        if ((i & 2) != 0 && (size4 = vPackage.receivers.size()) > 0) {
            ActivityInfo[] activityInfoArr2 = new ActivityInfo[size4];
            int i6 = 0;
            for (int i7 = 0; i7 < size4; i7++) {
                i6++;
                activityInfoArr2[i6] = generateActivityInfo(vPackage.receivers.get(i7), i, packageUserState, i2);
            }
            packageInfo.receivers = activityInfoArr2;
        }
        if ((i & 4) != 0 && (size3 = vPackage.services.size()) > 0) {
            ServiceInfo[] serviceInfoArr = new ServiceInfo[size3];
            int i8 = 0;
            for (int i9 = 0; i9 < size3; i9++) {
                i8++;
                serviceInfoArr[i8] = generateServiceInfo(vPackage.services.get(i9), i, packageUserState, i2);
            }
            packageInfo.services = serviceInfoArr;
        }
        if ((i & 8) != 0 && (size2 = vPackage.providers.size()) > 0) {
            ProviderInfo[] providerInfoArr = new ProviderInfo[size2];
            int i10 = 0;
            for (int i11 = 0; i11 < size2; i11++) {
                i10++;
                providerInfoArr[i10] = generateProviderInfo(vPackage.providers.get(i11), i, packageUserState, i2);
            }
            packageInfo.providers = providerInfoArr;
        }
        if ((i & 16) != 0 && (size = vPackage.instrumentation.size()) > 0) {
            packageInfo.instrumentation = new InstrumentationInfo[size];
            for (int i12 = 0; i12 < size; i12++) {
                packageInfo.instrumentation[i12] = generateInstrumentationInfo(vPackage.instrumentation.get(i12), i);
            }
        }
        if ((i & 64) != 0) {
            Signature[] signatureArr = vPackage.mSignatures;
            int length = signatureArr != null ? signatureArr.length : 0;
            if (length > 0) {
                packageInfo.signatures = new Signature[length];
                System.arraycopy(vPackage.mSignatures, 0, packageInfo.signatures, 0, length);
            }
        }
        return packageInfo;
    }

    public static PermissionGroupInfo generatePermissionGroupInfo(VPackage.PermissionGroupComponent permissionGroupComponent, int i) {
        if (permissionGroupComponent == null) {
            return null;
        }
        if ((i & 128) == 0) {
            return permissionGroupComponent.info;
        }
        PermissionGroupInfo permissionGroupInfo = new PermissionGroupInfo(permissionGroupComponent.info);
        permissionGroupInfo.metaData = permissionGroupComponent.metaData;
        return permissionGroupInfo;
    }

    public static PermissionInfo generatePermissionInfo(VPackage.PermissionComponent permissionComponent, int i) {
        if (permissionComponent == null) {
            return null;
        }
        if ((i & 128) == 0) {
            return permissionComponent.info;
        }
        PermissionInfo permissionInfo = new PermissionInfo(permissionComponent.info);
        permissionInfo.metaData = permissionComponent.metaData;
        return permissionInfo;
    }

    public static ProviderInfo generateProviderInfo(VPackage.ProviderComponent providerComponent, int i, PackageUserState packageUserState, int i2) {
        Bundle bundle;
        if (providerComponent == null || !checkUseInstalledOrHidden(packageUserState, i)) {
            return null;
        }
        ProviderInfo providerInfo = new ProviderInfo(providerComponent.info);
        if (!((i & 128) == 0 || (bundle = providerComponent.metaData) == null)) {
            providerInfo.metaData = bundle;
        }
        if ((i & 2048) == 0) {
            providerInfo.uriPermissionPatterns = null;
        }
        providerInfo.applicationInfo = generateApplicationInfo(providerComponent.owner, i, packageUserState, i2);
        return providerInfo;
    }

    public static ServiceInfo generateServiceInfo(VPackage.ServiceComponent serviceComponent, int i, PackageUserState packageUserState, int i2) {
        Bundle bundle;
        if (serviceComponent == null || !checkUseInstalledOrHidden(packageUserState, i)) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo(serviceComponent.info);
        if (!((i & 128) == 0 || (bundle = serviceComponent.metaData) == null)) {
            serviceInfo.metaData = bundle;
        }
        serviceInfo.applicationInfo = generateApplicationInfo(serviceComponent.owner, i, packageUserState, i2);
        return serviceInfo;
    }

    public static void initApplicationAsUser(ApplicationInfo applicationInfo, int i) {
        applicationInfo.dataDir = VEnvironment.getDataUserPackageDirectory(i, applicationInfo.packageName).getPath();
        if (Build.VERSION.SDK_INT >= 21) {
            ApplicationInfoL.scanSourceDir.set(applicationInfo, applicationInfo.dataDir);
            ApplicationInfoL.scanPublicSourceDir.set(applicationInfo, applicationInfo.dataDir);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            if (i2 < 26) {
                ApplicationInfoN.deviceEncryptedDataDir.set(applicationInfo, applicationInfo.dataDir);
                ApplicationInfoN.credentialEncryptedDataDir.set(applicationInfo, applicationInfo.dataDir);
            }
            ApplicationInfoN.deviceProtectedDataDir.set(applicationInfo, applicationInfo.dataDir);
            ApplicationInfoN.credentialProtectedDataDir.set(applicationInfo, applicationInfo.dataDir);
        }
    }

    public static void initApplicationInfoBase(PackageSetting packageSetting, VPackage vPackage) {
        ApplicationInfo applicationInfo = vPackage.applicationInfo;
        applicationInfo.flags |= 4;
        if (TextUtils.isEmpty(applicationInfo.processName)) {
            applicationInfo.processName = applicationInfo.packageName;
        }
        applicationInfo.enabled = true;
        applicationInfo.nativeLibraryDir = packageSetting.libPath;
        applicationInfo.uid = packageSetting.appId;
        applicationInfo.name = ComponentFixer.fixComponentClassName(packageSetting.packageName, applicationInfo.name);
        String str = packageSetting.apkPath;
        applicationInfo.publicSourceDir = str;
        applicationInfo.sourceDir = str;
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            applicationInfo.splitSourceDirs = new String[]{str};
            applicationInfo.splitPublicSourceDirs = applicationInfo.splitSourceDirs;
            if (i >= 28) {
                applicationInfo.splitSourceDirs = null;
                applicationInfo.splitPublicSourceDirs = null;
            }
            ApplicationInfoL.scanSourceDir.set(applicationInfo, applicationInfo.dataDir);
            ApplicationInfoL.scanPublicSourceDir.set(applicationInfo, applicationInfo.dataDir);
            String str2 = ApplicationInfoL.primaryCpuAbi.get(VirtualCore.get().getContext().getApplicationInfo());
            ApplicationInfoL.primaryCpuAbi.set(applicationInfo, str2);
            VLog.m8614d(TAG, "initApplicationInfoBase hostPrimaryCpuAbi: " + str2, new Object[0]);
        }
        if (packageSetting.dependSystem) {
            String[] strArr = sSharedLibCache.get(packageSetting.packageName);
            if (strArr == null) {
                try {
                    strArr = VirtualCore.get().getUnHookPackageManager().getApplicationInfo(packageSetting.packageName, 1024).sharedLibraryFiles;
                    if (strArr == null) {
                        strArr = new String[0];
                    }
                    sSharedLibCache.put(packageSetting.packageName, strArr);
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
            }
            applicationInfo.sharedLibraryFiles = strArr;
        }
    }

    public static void injectXposedModuleInfo(VPackage vPackage) {
        Bundle bundle = vPackage.mAppMetaData;
        if (bundle != null && bundle.containsKey("xposedmodule")) {
            VPackage.XposedModule xposedModule = new VPackage.XposedModule();
            Object obj = vPackage.mAppMetaData.get("xposeddescription");
            String str = null;
            if (obj instanceof String) {
                str = ((String) obj).trim();
            } else if (obj instanceof Integer) {
                try {
                    int intValue = ((Integer) obj).intValue();
                    if (intValue != 0) {
                        str = VirtualCore.getPM().getResourcesForApplication(vPackage.applicationInfo).getString(intValue).trim();
                    }
                } catch (Exception unused) {
                }
            }
            if (str == null) {
                str = "";
            }
            xposedModule.desc = str;
            Object obj2 = vPackage.mAppMetaData.get("xposedminversion");
            if (obj2 instanceof Integer) {
                xposedModule.minVersion = ((Integer) obj2).intValue();
            } else if (obj2 instanceof String) {
                xposedModule.minVersion = extractIntPart((String) obj2);
            } else {
                xposedModule.minVersion = 0;
            }
            vPackage.xposedModule = xposedModule;
        }
    }

    public static VPackage parsePackage(File file) throws Throwable {
        android.content.p003pm.PackageParser createParser = PackageParserCompat.createParser(file);
        PackageParser.Package parsePackage = PackageParserCompat.parsePackage(createParser, file, 0);
        try {
            if (!parsePackage.requestedPermissions.contains("android.permission.FAKE_PACKAGE_SIGNATURE") || parsePackage.mAppMetaData == null || !parsePackage.mAppMetaData.containsKey(Constants.FEATURE_FAKE_SIGNATURE)) {
                PackageParserCompat.collectCertificates(createParser, parsePackage, 1, true);
            } else {
                parsePackage.mSignatures = new Signature[]{new Signature(parsePackage.mAppMetaData.getString(Constants.FEATURE_FAKE_SIGNATURE))};
                String str = TAG;
                VLog.m8614d(str, "Using fake-signature feature on : " + parsePackage.packageName, new Object[0]);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return buildPackageCache(parsePackage);
    }

    /* JADX WARN: Finally extract failed */
    public static VPackage readPackageCache(String str) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(VEnvironment.getPackageCacheFile(str));
                byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                fileInputStream.close();
                obtain.unmarshall(byteArray, 0, byteArray.length);
                obtain.setDataPosition(0);
                if (obtain.readInt() == 4) {
                    VPackage vPackage = new VPackage(obtain);
                    addOwner(vPackage);
                    obtain.recycle();
                    return vPackage;
                }
                throw new IllegalStateException("Invalid version.");
            } catch (Exception e) {
                e.printStackTrace();
                obtain.recycle();
                return null;
            }
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    public static void readSignature(VPackage vPackage) {
        File signatureFile = VEnvironment.getSignatureFile(vPackage.packageName);
        if (signatureFile.exists()) {
            Parcel obtain = Parcel.obtain();
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(signatureFile);
                    byte[] byteArray = FileUtils.toByteArray(fileInputStream);
                    fileInputStream.close();
                    obtain.unmarshall(byteArray, 0, byteArray.length);
                    obtain.setDataPosition(0);
                    vPackage.mSignatures = (Signature[]) obtain.createTypedArray(Signature.CREATOR);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } finally {
                obtain.recycle();
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    public static void savePackageCache(VPackage vPackage) {
        String str = vPackage.packageName;
        Parcel obtain = Parcel.obtain();
        try {
            try {
                obtain.writeInt(4);
                vPackage.writeToParcel(obtain, 0);
                FileOutputStream fileOutputStream = new FileOutputStream(VEnvironment.getPackageCacheFile(str));
                fileOutputStream.write(obtain.marshall());
                fileOutputStream.close();
            } finally {
                obtain.recycle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        obtain.recycle();
        Signature[] signatureArr = vPackage.mSignatures;
        if (signatureArr != null) {
            File signatureFile = VEnvironment.getSignatureFile(str);
            if (signatureFile.exists() && !signatureFile.delete()) {
                String str2 = TAG;
                VLog.m8609w(str2, "Unable to delete the signatures of " + str, new Object[0]);
            }
            obtain = Parcel.obtain();
            try {
                try {
                    obtain.writeTypedArray(signatureArr, 0);
                    FileUtils.writeParcelToFile(obtain, signatureFile);
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
