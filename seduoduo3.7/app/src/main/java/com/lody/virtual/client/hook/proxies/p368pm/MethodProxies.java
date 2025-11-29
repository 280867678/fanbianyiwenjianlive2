package com.lody.virtual.client.hook.proxies.p368pm;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Intent;
import android.content.p003pm.IPackageDataObserver;
import android.content.p003pm.IPackageDeleteObserver2;
import android.content.p003pm.IPackageInstallerCallback;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.PermissionGroupInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Build;
import android.os.IInterface;
import android.os.Process;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.utils.MethodParameterUtils;
import com.lody.virtual.client.ipc.VPackageManager;
import com.lody.virtual.helper.collection.ArraySet;
import com.lody.virtual.helper.compat.ParceledListSliceCompat;
import com.lody.virtual.helper.utils.ArrayUtils;
import com.lody.virtual.helper.utils.EncodeUtils;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.server.IPackageInstaller;
import com.lody.virtual.server.p371pm.installer.SessionInfo;
import com.lody.virtual.server.p371pm.installer.SessionParams;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import mirror.android.content.p388pm.ParceledListSlice;

/* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies */
/* loaded from: classes2.dex */
public class MethodProxies {

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ActivitySupportsIntent */
    /* loaded from: classes2.dex */
    static class ActivitySupportsIntent extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return Boolean.valueOf(VPackageManager.get().activitySupportsIntent((ComponentName) objArr[0], (Intent) objArr[1], (String) objArr[2]));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "activitySupportsIntent";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$AddPackageToPreferred */
    /* loaded from: classes2.dex */
    static class AddPackageToPreferred extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "addPackageToPreferred";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$CheckPermission */
    /* loaded from: classes2.dex */
    static class CheckPermission extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object afterCall(Object obj, Method method, Object[] objArr, Object obj2) throws Throwable {
            super.afterCall(obj, method, objArr, obj2);
            return obj2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int myUserId = VUserHandle.myUserId();
            return Integer.valueOf(VPackageManager.get().checkPermission((String) objArr[0], (String) objArr[1], myUserId));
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

    @SuppressLint({"PackageManagerGetSignatures"})
    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$CheckSignatures */
    /* loaded from: classes2.dex */
    static class CheckSignatures extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (objArr.length == 2 && (objArr[0] instanceof String) && (objArr[1] instanceof String)) {
                PackageManager pm = VirtualCore.getPM();
                String str = (String) objArr[0];
                String str2 = (String) objArr[1];
                try {
                    PackageInfo packageInfo = pm.getPackageInfo(str, 64);
                    PackageInfo packageInfo2 = pm.getPackageInfo(str2, 64);
                    Signature[] signatureArr = packageInfo.signatures;
                    Signature[] signatureArr2 = packageInfo2.signatures;
                    if (ArrayUtils.isEmpty(signatureArr)) {
                        if (!ArrayUtils.isEmpty(signatureArr2)) {
                            return -1;
                        }
                        return 1;
                    } else if (ArrayUtils.isEmpty(signatureArr2)) {
                        return -2;
                    } else {
                        if (Arrays.equals(signatureArr, signatureArr2)) {
                            return 0;
                        }
                        return -3;
                    }
                } catch (Throwable unused) {
                }
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "checkSignatures";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ClearPackagePersistentPreferredActivities */
    /* loaded from: classes2.dex */
    static class ClearPackagePersistentPreferredActivities extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "clearPackagePersistentPreferredActivities";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ClearPackagePreferredActivities */
    /* loaded from: classes2.dex */
    static class ClearPackagePreferredActivities extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "clearPackagePreferredActivities";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$DeleteApplicationCacheFiles */
    /* loaded from: classes2.dex */
    static class DeleteApplicationCacheFiles extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "deleteApplicationCacheFiles";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$DeletePackage */
    /* loaded from: classes2.dex */
    static class DeletePackage extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String str = (String) objArr[0];
            try {
                VirtualCore.get().uninstallPackage(str);
                IPackageDeleteObserver2 iPackageDeleteObserver2 = (IPackageDeleteObserver2) objArr[1];
                if (iPackageDeleteObserver2 != null) {
                    iPackageDeleteObserver2.onPackageDeleted(str, 0, "done.");
                }
            } catch (Throwable unused) {
            }
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "deletePackage";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$FreeStorageAndNotify */
    /* loaded from: classes2.dex */
    static class FreeStorageAndNotify extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (objArr[objArr.length - 1] instanceof IPackageDataObserver) {
                ((IPackageDataObserver) objArr[objArr.length - 1]).onRemoveCompleted(null, true);
            }
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "freeStorageAndNotify";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetActivityInfo */
    /* loaded from: classes2.dex */
    static class GetActivityInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            if (MethodProxy.getHostPkg().equals(componentName.getPackageName())) {
                return method.invoke(obj, objArr);
            }
            ActivityInfo activityInfo = VPackageManager.get().getActivityInfo(componentName, ((Integer) objArr[1]).intValue(), VUserHandle.myUserId());
            if (activityInfo != null || ((activityInfo = (ActivityInfo) method.invoke(obj, objArr)) != null && MethodProxy.isVisiblePackage(activityInfo.applicationInfo))) {
                return activityInfo;
            }
            return null;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getActivityInfo";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetApplicationBlockedSettingAsUser */
    /* loaded from: classes2.dex */
    static class GetApplicationBlockedSettingAsUser extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getApplicationBlockedSettingAsUser";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetApplicationEnabledSetting */
    /* loaded from: classes2.dex */
    static class GetApplicationEnabledSetting extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getApplicationEnabledSetting";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetApplicationInfo */
    /* loaded from: classes2.dex */
    static class GetApplicationInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String str = (String) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            if (MethodProxy.getHostPkg().equals(str)) {
                return method.invoke(obj, objArr);
            }
            ApplicationInfo applicationInfo = VPackageManager.get().getApplicationInfo(str, intValue, VUserHandle.myUserId());
            if (applicationInfo != null) {
                return applicationInfo;
            }
            ApplicationInfo applicationInfo2 = (ApplicationInfo) method.invoke(obj, objArr);
            if (applicationInfo2 == null || !MethodProxy.isVisiblePackage(applicationInfo2)) {
                return null;
            }
            return applicationInfo2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getApplicationInfo";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetComponentEnabledSetting */
    /* loaded from: classes2.dex */
    static class GetComponentEnabledSetting extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (((ComponentName) objArr[0]) != null) {
                return 1;
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getComponentEnabledSetting";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetInstalledApplications */
    /* loaded from: classes2.dex */
    static class GetInstalledApplications extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            List<ApplicationInfo> installedApplications = VPackageManager.get().getInstalledApplications(((Integer) objArr[0]).intValue(), VUserHandle.myUserId());
            return ParceledListSliceCompat.isReturnParceledListSlice(method) ? ParceledListSliceCompat.create(installedApplications) : installedApplications;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getInstalledApplications";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetInstalledPackages */
    /* loaded from: classes2.dex */
    static class GetInstalledPackages extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            List<PackageInfo> list;
            int intValue = ((Integer) objArr[0]).intValue();
            int myUserId = VUserHandle.myUserId();
            if (MethodProxy.isAppProcess()) {
                list = new ArrayList<>(VirtualCore.get().getInstalledAppCount());
            } else {
                list = VirtualCore.get().getUnHookPackageManager().getInstalledPackages(intValue);
            }
            list.addAll(VPackageManager.get().getInstalledPackages(intValue, myUserId));
            return ParceledListSliceCompat.isReturnParceledListSlice(method) ? ParceledListSliceCompat.create(list) : list;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getInstalledPackages";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetInstallerPackageName */
    /* loaded from: classes2.dex */
    static class GetInstallerPackageName extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return "com.android.vending";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getInstallerPackageName";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageGids */
    /* loaded from: classes2.dex */
    static class GetPackageGids extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageGids";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageGidsEtc */
    /* loaded from: classes2.dex */
    static class GetPackageGidsEtc extends GetPackageGids {
        @Override // com.lody.virtual.client.hook.proxies.p368pm.MethodProxies.GetPackageGids, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return super.getMethodName() + "Etc";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageInfo */
    /* loaded from: classes2.dex */
    static final class GetPackageInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean beforeCall(Object obj, Method method, Object... objArr) {
            return (objArr == null || objArr[0] == null) ? false : true;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int intValue = ((Integer) objArr[1]).intValue();
            int myUserId = VUserHandle.myUserId();
            PackageInfo packageInfo = VPackageManager.get().getPackageInfo((String) objArr[0], intValue, myUserId);
            if (packageInfo != null) {
                return packageInfo;
            }
            PackageInfo packageInfo2 = (PackageInfo) method.invoke(obj, objArr);
            if (packageInfo2 == null || !MethodProxy.isVisiblePackage(packageInfo2.applicationInfo)) {
                return null;
            }
            return packageInfo2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageInfo";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageInstaller */
    /* loaded from: classes2.dex */
    static class GetPackageInstaller extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            IInterface iInterface = (IInterface) method.invoke(obj, objArr);
            final IPackageInstaller packageInstaller = VPackageManager.get().getPackageInstaller();
            return Proxy.newProxyInstance(iInterface.getClass().getClassLoader(), iInterface.getClass().getInterfaces(), new InvocationHandler() { // from class: com.lody.virtual.client.hook.proxies.pm.MethodProxies.GetPackageInstaller.1
                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj2, Method method2, Object[] objArr2) throws Throwable {
                    char c;
                    String name = method2.getName();
                    switch (name.hashCode()) {
                        case -663066834:
                            if (name.equals("getSessionInfo")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case -652885011:
                            if (name.equals("updateSessionAppIcon")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case -403218424:
                            if (name.equals("registerCallback")) {
                                c = '\b';
                                break;
                            }
                            c = 65535;
                            break;
                        case -93516191:
                            if (name.equals("abandonSession")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case -63461894:
                            if (name.equals("createSession")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        case 938656808:
                            if (name.equals("getAllSessions")) {
                                c = 6;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1170196863:
                            if (name.equals("setPermissionsResult")) {
                                c = '\n';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1238099456:
                            if (name.equals("updateSessionAppLabel")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1568181855:
                            if (name.equals("getMySessions")) {
                                c = 7;
                                break;
                            }
                            c = 65535;
                            break;
                        case 1738611873:
                            if (name.equals("unregisterCallback")) {
                                c = '\t';
                                break;
                            }
                            c = 65535;
                            break;
                        case 1788161260:
                            if (name.equals("openSession")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    SessionParams sessionParams = null;
                    switch (c) {
                        case 0:
                            if (Build.VERSION.SDK_INT >= 21) {
                                sessionParams = SessionParams.create((PackageInstaller.SessionParams) objArr2[0]);
                            }
                            return Integer.valueOf(packageInstaller.createSession(sessionParams, (String) objArr2[1], VUserHandle.myUserId()));
                        case 1:
                            packageInstaller.updateSessionAppIcon(((Integer) objArr2[0]).intValue(), (Bitmap) objArr2[1]);
                            return 0;
                        case 2:
                            packageInstaller.updateSessionAppLabel(((Integer) objArr2[0]).intValue(), (String) objArr2[1]);
                            return 0;
                        case 3:
                            packageInstaller.abandonSession(((Integer) objArr2[0]).intValue());
                            return 0;
                        case 4:
                            return packageInstaller.openSession(((Integer) objArr2[0]).intValue());
                        case 5:
                            SessionInfo sessionInfo = packageInstaller.getSessionInfo(((Integer) objArr2[0]).intValue());
                            if (sessionInfo != null) {
                                return sessionInfo.alloc();
                            }
                            return null;
                        case 6:
                            return ParceledListSliceCompat.create(packageInstaller.getAllSessions(((Integer) objArr2[0]).intValue()).getList());
                        case 7:
                            int intValue = ((Integer) objArr2[1]).intValue();
                            return ParceledListSliceCompat.create(packageInstaller.getMySessions((String) objArr2[0], intValue).getList());
                        case '\b':
                            packageInstaller.registerCallback((IPackageInstallerCallback) objArr2[0], VUserHandle.myUserId());
                            return 0;
                        case '\t':
                            packageInstaller.unregisterCallback((IPackageInstallerCallback) objArr2[0]);
                            return 0;
                        case '\n':
                            packageInstaller.setPermissionsResult(((Integer) objArr2[0]).intValue(), ((Boolean) objArr2[1]).booleanValue());
                            return 0;
                        default:
                            throw new RuntimeException("Not support PackageInstaller method : " + method2.getName());
                    }
                }
            });
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageInstaller";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageUid */
    /* loaded from: classes2.dex */
    static class GetPackageUid extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            String str = (String) objArr[0];
            if (str.equals(MethodProxy.getHostPkg())) {
                return method.invoke(obj, objArr);
            }
            return Integer.valueOf(VUserHandle.getAppId(VPackageManager.get().getPackageUid(str, 0)));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageUid";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageUidAsUser */
    /* loaded from: classes2.dex */
    static class GetPackageUidAsUser extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackageUidAsUser";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackageUidEtc */
    /* loaded from: classes2.dex */
    static class GetPackageUidEtc extends GetPackageUid {
        @Override // com.lody.virtual.client.hook.proxies.p368pm.MethodProxies.GetPackageUid, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return super.getMethodName() + "Etc";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPackagesForUid */
    /* loaded from: classes2.dex */
    static class GetPackagesForUid extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int intValue = ((Integer) objArr[0]).intValue();
            int callingUid = Binder.getCallingUid();
            if (intValue == VirtualCore.get().myUid()) {
                intValue = MethodProxy.getBaseVUid();
            }
            String[] packagesForUid = VPackageManager.get().getPackagesForUid(callingUid);
            String[] packagesForUid2 = VPackageManager.get().getPackagesForUid(intValue);
            String[] packagesForUid3 = VPackageManager.get().getPackagesForUid(Process.myUid());
            ArraySet arraySet = new ArraySet(2);
            if (packagesForUid != null && packagesForUid.length > 0) {
                arraySet.addAll(Arrays.asList(packagesForUid));
            }
            if (packagesForUid2 != null && packagesForUid2.length > 0) {
                arraySet.addAll(Arrays.asList(packagesForUid2));
            }
            if (packagesForUid3 != null && packagesForUid3.length > 0) {
                arraySet.addAll(Arrays.asList(packagesForUid3));
            }
            return arraySet.toArray(new String[arraySet.size()]);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPackagesForUid";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    @TargetApi(17)
    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPermissionFlags */
    /* loaded from: classes2.dex */
    static class GetPermissionFlags extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPermissionFlags";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPermissionGroupInfo */
    /* loaded from: classes2.dex */
    static class GetPermissionGroupInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            PermissionGroupInfo permissionGroupInfo = VPackageManager.get().getPermissionGroupInfo((String) objArr[0], ((Integer) objArr[1]).intValue());
            return permissionGroupInfo != null ? permissionGroupInfo : super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPermissionGroupInfo";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPermissions */
    /* loaded from: classes2.dex */
    static class GetPermissions extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPermissions";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetPreferredActivities */
    /* loaded from: classes2.dex */
    static class GetPreferredActivities extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceLastAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPreferredActivities";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetProviderInfo */
    /* loaded from: classes2.dex */
    static class GetProviderInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            int intValue = ((Integer) objArr[1]).intValue();
            if (MethodProxy.getHostPkg().equals(componentName.getPackageName())) {
                return method.invoke(obj, objArr);
            }
            ProviderInfo providerInfo = VPackageManager.get().getProviderInfo(componentName, intValue, VUserHandle.myUserId());
            if (providerInfo != null || ((providerInfo = (ProviderInfo) method.invoke(obj, objArr)) != null && MethodProxy.isVisiblePackage(providerInfo.applicationInfo))) {
                return providerInfo;
            }
            return null;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getProviderInfo";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetReceiverInfo */
    /* loaded from: classes2.dex */
    static class GetReceiverInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ComponentName componentName = (ComponentName) objArr[0];
            if (MethodProxy.getHostPkg().equals(componentName.getPackageName())) {
                return method.invoke(obj, objArr);
            }
            ActivityInfo receiverInfo = VPackageManager.get().getReceiverInfo(componentName, ((Integer) objArr[1]).intValue(), 0);
            if (receiverInfo != null || ((receiverInfo = (ActivityInfo) method.invoke(obj, objArr)) != null && MethodProxy.isVisiblePackage(receiverInfo.applicationInfo))) {
                return receiverInfo;
            }
            return null;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getReceiverInfo";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$GetServiceInfo */
    /* loaded from: classes2.dex */
    static class GetServiceInfo extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            int intValue = ((Integer) objArr[1]).intValue();
            int myUserId = VUserHandle.myUserId();
            ServiceInfo serviceInfo = VPackageManager.get().getServiceInfo((ComponentName) objArr[0], intValue, myUserId);
            if (serviceInfo != null) {
                return serviceInfo;
            }
            ServiceInfo serviceInfo2 = (ServiceInfo) method.invoke(obj, objArr);
            if (serviceInfo2 == null || !MethodProxy.isVisiblePackage(serviceInfo2.applicationInfo)) {
                return null;
            }
            return serviceInfo2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getServiceInfo";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$IsPackageAvailable */
    /* loaded from: classes2.dex */
    static class IsPackageAvailable extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (isAppPkg((String) objArr[0])) {
                return true;
            }
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "isPackageAvailable";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$IsPackageForzen */
    /* loaded from: classes2.dex */
    static class IsPackageForzen extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return false;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "isPackageForzen";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$QueryContentProviders */
    /* loaded from: classes2.dex */
    static class QueryContentProviders extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            List<ProviderInfo> queryContentProviders = VPackageManager.get().queryContentProviders((String) objArr[0], ((Integer) objArr[2]).intValue(), 0);
            return ParceledListSliceCompat.isReturnParceledListSlice(method) ? ParceledListSliceCompat.create(queryContentProviders) : queryContentProviders;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "queryContentProviders";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$QueryIntentActivities */
    /* loaded from: classes2.dex */
    static class QueryIntentActivities extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ActivityInfo activityInfo;
            boolean isReturnParceledListSlice = ParceledListSliceCompat.isReturnParceledListSlice(method);
            List<ResolveInfo> queryIntentActivities = VPackageManager.get().queryIntentActivities((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            Object invoke = method.invoke(obj, objArr);
            if (invoke != null) {
                if (isReturnParceledListSlice) {
                    invoke = ParceledListSlice.getList.call(invoke, new Object[0]);
                }
                List list = (List) invoke;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ResolveInfo resolveInfo = (ResolveInfo) it.next();
                        if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || !MethodProxy.isVisiblePackage(activityInfo.applicationInfo)) {
                            it.remove();
                        }
                    }
                    queryIntentActivities.addAll(list);
                }
            }
            return isReturnParceledListSlice ? ParceledListSliceCompat.create(queryIntentActivities) : queryIntentActivities;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "queryIntentActivities";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    @TargetApi(19)
    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$QueryIntentContentProviders */
    /* loaded from: classes2.dex */
    static class QueryIntentContentProviders extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ProviderInfo providerInfo;
            boolean isReturnParceledListSlice = ParceledListSliceCompat.isReturnParceledListSlice(method);
            List<ResolveInfo> queryIntentContentProviders = VPackageManager.get().queryIntentContentProviders((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            Object invoke = method.invoke(obj, objArr);
            if (isReturnParceledListSlice) {
                invoke = ParceledListSlice.getList.call(invoke, new Object[0]);
            }
            List list = (List) invoke;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ResolveInfo resolveInfo = (ResolveInfo) it.next();
                    if (resolveInfo == null || (providerInfo = resolveInfo.providerInfo) == null || !MethodProxy.isVisiblePackage(providerInfo.applicationInfo)) {
                        it.remove();
                    }
                }
                queryIntentContentProviders.addAll(list);
            }
            return ParceledListSliceCompat.isReturnParceledListSlice(method) ? ParceledListSliceCompat.create(queryIntentContentProviders) : queryIntentContentProviders;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "queryIntentContentProviders";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$QueryIntentReceivers */
    /* loaded from: classes2.dex */
    static class QueryIntentReceivers extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ActivityInfo activityInfo;
            boolean isReturnParceledListSlice = ParceledListSliceCompat.isReturnParceledListSlice(method);
            List<ResolveInfo> queryIntentReceivers = VPackageManager.get().queryIntentReceivers((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            Object invoke = method.invoke(obj, objArr);
            if (isReturnParceledListSlice) {
                invoke = ParceledListSlice.getList.call(invoke, new Object[0]);
            }
            List list = (List) invoke;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ResolveInfo resolveInfo = (ResolveInfo) it.next();
                    if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || !MethodProxy.isVisiblePackage(activityInfo.applicationInfo)) {
                        it.remove();
                    }
                }
                queryIntentReceivers.addAll(list);
            }
            return isReturnParceledListSlice ? ParceledListSliceCompat.create(queryIntentReceivers) : queryIntentReceivers;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "queryIntentReceivers";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$QueryIntentServices */
    /* loaded from: classes2.dex */
    static class QueryIntentServices extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ServiceInfo serviceInfo;
            boolean isReturnParceledListSlice = ParceledListSliceCompat.isReturnParceledListSlice(method);
            List<ResolveInfo> queryIntentServices = VPackageManager.get().queryIntentServices((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            Object invoke = method.invoke(obj, objArr);
            if (invoke != null) {
                if (isReturnParceledListSlice) {
                    invoke = ParceledListSlice.getList.call(invoke, new Object[0]);
                }
                List list = (List) invoke;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ResolveInfo resolveInfo = (ResolveInfo) it.next();
                        if (resolveInfo == null || (serviceInfo = resolveInfo.serviceInfo) == null || !MethodProxy.isVisiblePackage(serviceInfo.applicationInfo)) {
                            it.remove();
                        }
                    }
                    queryIntentServices.addAll(list);
                }
            }
            return isReturnParceledListSlice ? ParceledListSliceCompat.create(queryIntentServices) : queryIntentServices;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "queryIntentServices";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$RemovePackageFromPreferred */
    /* loaded from: classes2.dex */
    static class RemovePackageFromPreferred extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "removePackageFromPreferred";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ResolveContentProvider */
    /* loaded from: classes2.dex */
    static class ResolveContentProvider extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ProviderInfo resolveContentProvider = VPackageManager.get().resolveContentProvider((String) objArr[0], ((Integer) objArr[1]).intValue(), VUserHandle.myUserId());
            if (resolveContentProvider != null || (resolveContentProvider = (ProviderInfo) method.invoke(obj, objArr)) == null || MethodProxy.isVisiblePackage(resolveContentProvider.applicationInfo)) {
            }
            return resolveContentProvider;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "resolveContentProvider";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ResolveIntent */
    /* loaded from: classes2.dex */
    static class ResolveIntent extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ResolveInfo resolveIntent = VPackageManager.get().resolveIntent((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            return resolveIntent == null ? (ResolveInfo) method.invoke(obj, objArr) : resolveIntent;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "resolveIntent";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$ResolveService */
    /* loaded from: classes2.dex */
    static class ResolveService extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ResolveInfo resolveService = VPackageManager.get().resolveService((Intent) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue(), VUserHandle.myUserId());
            return resolveService == null ? (ResolveInfo) method.invoke(obj, objArr) : resolveService;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "resolveService";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$RevokeRuntimePermission */
    /* loaded from: classes2.dex */
    static class RevokeRuntimePermission extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "revokeRuntimePermission";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$SetApplicationBlockedSettingAsUser */
    /* loaded from: classes2.dex */
    static class SetApplicationBlockedSettingAsUser extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setApplicationBlockedSettingAsUser";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$SetApplicationEnabledSetting */
    /* loaded from: classes2.dex */
    static class SetApplicationEnabledSetting extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setApplicationEnabledSetting";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$SetComponentEnabledSetting */
    /* loaded from: classes2.dex */
    static class SetComponentEnabledSetting extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return EncodeUtils.decode("c2V0Q29tcG9uZW50RW5hYmxlZFNldHRpbmc=");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$SetPackageStoppedState */
    /* loaded from: classes2.dex */
    static class SetPackageStoppedState extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            MethodParameterUtils.replaceFirstAppPkg(objArr);
            return method.invoke(obj, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "setPackageStoppedState";
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public boolean isEnable() {
            return MethodProxy.isAppProcess();
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$checkUidSignatures */
    /* loaded from: classes2.dex */
    static class checkUidSignatures extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            ((Integer) objArr[0]).intValue();
            ((Integer) objArr[1]).intValue();
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "checkUidSignatures";
        }
    }

    /* renamed from: com.lody.virtual.client.hook.proxies.pm.MethodProxies$getNameForUid */
    /* loaded from: classes2.dex */
    static class getNameForUid extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VPackageManager.get().getNameForUid(((Integer) objArr[0]).intValue());
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getNameForUid";
        }
    }
}
